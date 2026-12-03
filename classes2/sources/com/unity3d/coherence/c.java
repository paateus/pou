package com.unity3d.coherence;

import defpackage.av;
import defpackage.dv;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class c implements dv {
    public final long a;
    public final ReentrantReadWriteLock b = new ReentrantReadWriteLock();
    public final AtomicInteger c = new AtomicInteger();
    public byte[] d;
    public long[] e;
    public boolean f;

    public c(long j, byte[] bArr, int i) throws av {
        if (bArr == null || bArr.length == 0) {
            throw new av(5, "wasmBytes is null or empty");
        }
        if (i < 1) {
            throw new av(5, "concurrency must be >= 1");
        }
        this.a = j;
        this.d = (byte[]) bArr.clone();
        this.e = new long[i];
        try {
            a();
        } catch (av e) {
            b(this.e);
            throw e;
        }
    }

    @Override // defpackage.dv
    public byte[] E(byte[] bArr) {
        this.b.readLock().lock();
        try {
            if (this.f) {
                throw new av(3, "pipeline closed");
            }
            if (this.e.length == 0) {
                throw new av(3, "no VMs");
            }
            int iFloorMod = Math.floorMod(this.c.getAndIncrement(), this.e.length);
            long j = this.e[iFloorMod];
            if (j == 0) {
                throw new av(3, "slot " + iFloorMod + " has no VM");
            }
            if (bArr == null) {
                bArr = new byte[0];
            }
            try {
                VmInvokeResult vmInvokeResultVmInvokeMain = CoherenceBridge.vmInvokeMain(this.a, j, bArr);
                if (vmInvokeResultVmInvokeMain.status == 0) {
                    byte[] bArr2 = vmInvokeResultVmInvokeMain.bytes;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    return bArr2;
                }
                int i = vmInvokeResultVmInvokeMain.status;
                String str = vmInvokeResultVmInvokeMain.errorMessage;
                if (str == null) {
                    str = "";
                }
                throw new av(i, str);
            } catch (Throwable th) {
                throw new av(6, th.toString());
            }
        } finally {
            this.b.readLock().unlock();
        }
    }

    @Override // defpackage.dv
    public void N(byte[] bArr) throws av {
        if (bArr == null || bArr.length == 0) {
            throw new av(5, "wasmBytes is null or empty");
        }
        this.b.writeLock().lock();
        try {
            if (this.f) {
                throw new av(3, "pipeline closed");
            }
            this.d = (byte[]) bArr.clone();
            String strVmLastError = null;
            int i = -1;
            int i2 = 0;
            while (true) {
                long[] jArr = this.e;
                if (i2 >= jArr.length) {
                    break;
                }
                long j = jArr[i2];
                if (j != 0) {
                    CoherenceBridge.vmDrop(this.a, j);
                    this.e[i2] = 0;
                }
                long jVmCreate = CoherenceBridge.vmCreate(this.a, this.d);
                if (jVmCreate == 0 && strVmLastError == null) {
                    strVmLastError = CoherenceBridge.vmLastError(this.a);
                    i = i2;
                }
                this.e[i2] = jVmCreate;
                i2++;
            }
            if (strVmLastError == null) {
                this.b.writeLock().unlock();
                return;
            }
            throw new av(2, "create_vm failed on slot " + i + ": " + strVmLastError);
        } catch (Throwable th) {
            this.b.writeLock().unlock();
            throw th;
        }
    }

    public final void a() throws av {
        for (int i = 0; i < this.e.length; i++) {
            long jVmCreate = CoherenceBridge.vmCreate(this.a, this.d);
            if (jVmCreate == 0) {
                throw new av(2, "create_vm failed on slot " + i + ": " + CoherenceBridge.vmLastError(this.a));
            }
            this.e[i] = jVmCreate;
        }
    }

    public final void b(long[] jArr) {
        if (jArr == null) {
            return;
        }
        for (int i = 0; i < jArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                CoherenceBridge.vmDrop(this.a, j);
                jArr[i] = 0;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.b.writeLock().lock();
        try {
            if (!this.f) {
                this.f = true;
                b(this.e);
                this.e = new long[0];
            }
        } finally {
            this.b.writeLock().unlock();
        }
    }
}
