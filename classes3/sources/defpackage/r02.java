package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class r02 implements wn {
    public final jm2 a;
    public final pn b;
    public boolean c;

    public r02(jm2 jm2Var) {
        jm2Var.getClass();
        this.a = jm2Var;
        this.b = new pn();
    }

    @Override // defpackage.wn
    public wn B() {
        if (this.c) {
            t72.a("closed");
            return null;
        }
        long size = this.b.size();
        if (size > 0) {
            this.a.m0(this.b, size);
        }
        return this;
    }

    @Override // defpackage.wn
    public wn J0(long j) {
        if (this.c) {
            t72.a("closed");
            return null;
        }
        this.b.J0(j);
        return S();
    }

    @Override // defpackage.wn
    public long R(cp2 cp2Var) {
        cp2Var.getClass();
        long j = 0;
        while (true) {
            long j2 = cp2Var.read(this.b, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
            S();
        }
    }

    @Override // defpackage.wn
    public wn S() {
        if (this.c) {
            t72.a("closed");
            return null;
        }
        long jF = this.b.f();
        if (jF > 0) {
            this.a.m0(this.b, jF);
        }
        return this;
    }

    public wn a(int i) {
        if (this.c) {
            t72.a("closed");
            return null;
        }
        this.b.B0(i);
        return S();
    }

    @Override // defpackage.jm2, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.c) {
            return;
        }
        try {
            if (this.b.size() > 0) {
                jm2 jm2Var = this.a;
                pn pnVar = this.b;
                jm2Var.m0(pnVar, pnVar.size());
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.a.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.wn
    public wn d0(String str) {
        str.getClass();
        if (this.c) {
            t72.a("closed");
            return null;
        }
        this.b.d0(str);
        return S();
    }

    @Override // defpackage.wn, defpackage.jm2, java.io.Flushable
    public void flush() {
        if (this.c) {
            t72.a("closed");
            return;
        }
        if (this.b.size() > 0) {
            jm2 jm2Var = this.a;
            pn pnVar = this.b;
            jm2Var.m0(pnVar, pnVar.size());
        }
        this.a.flush();
    }

    @Override // defpackage.wn
    public pn i() {
        return this.b;
    }

    @Override // defpackage.wn
    public wn i0(uo uoVar) {
        uoVar.getClass();
        if (this.c) {
            t72.a("closed");
            return null;
        }
        this.b.i0(uoVar);
        return S();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.c;
    }

    @Override // defpackage.jm2
    public void m0(pn pnVar, long j) {
        pnVar.getClass();
        if (this.c) {
            t72.a("closed");
        } else {
            this.b.m0(pnVar, j);
            S();
        }
    }

    @Override // defpackage.wn
    public wn n0(long j) {
        if (this.c) {
            t72.a("closed");
            return null;
        }
        this.b.n0(j);
        return S();
    }

    @Override // defpackage.jm2
    public cw2 timeout() {
        return this.a.timeout();
    }

    public String toString() {
        return "buffer(" + this.a + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (this.c) {
            t72.a("closed");
            return 0;
        }
        int iWrite = this.b.write(byteBuffer);
        S();
        return iWrite;
    }

    @Override // defpackage.wn
    public wn writeByte(int i) {
        if (this.c) {
            t72.a("closed");
            return null;
        }
        this.b.writeByte(i);
        return S();
    }

    @Override // defpackage.wn
    public wn writeInt(int i) {
        if (this.c) {
            t72.a("closed");
            return null;
        }
        this.b.writeInt(i);
        return S();
    }

    @Override // defpackage.wn
    public wn writeShort(int i) {
        if (this.c) {
            t72.a("closed");
            return null;
        }
        this.b.writeShort(i);
        return S();
    }

    @Override // defpackage.wn
    public wn write(byte[] bArr) {
        bArr.getClass();
        if (!this.c) {
            this.b.write(bArr);
            return S();
        }
        t72.a("closed");
        return null;
    }

    @Override // defpackage.wn
    public wn write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        if (!this.c) {
            this.b.write(bArr, i, i2);
            return S();
        }
        t72.a("closed");
        return null;
    }
}
