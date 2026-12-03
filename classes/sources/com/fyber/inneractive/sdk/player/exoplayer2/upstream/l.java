package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l implements b {
    public int b;
    public int c;
    public int d = 0;
    public a[] e = new a[100];
    public final a[] a = new a[1];

    public final synchronized void a(a[] aVarArr) {
        try {
            int i = this.d;
            int length = aVarArr.length + i;
            a[] aVarArr2 = this.e;
            if (length >= aVarArr2.length) {
                this.e = (a[]) Arrays.copyOf(aVarArr2, Math.max(aVarArr2.length * 2, i + aVarArr.length));
            }
            for (a aVar : aVarArr) {
                byte[] bArr = aVar.a;
                if (bArr != null && bArr.length != 65536) {
                    throw new IllegalArgumentException();
                }
                a[] aVarArr3 = this.e;
                int i2 = this.d;
                this.d = i2 + 1;
                aVarArr3[i2] = aVar;
            }
            this.c -= aVarArr.length;
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a(int i) {
        boolean z = i < this.b;
        this.b = i;
        if (z) {
            a();
        }
    }

    public final synchronized void a() {
        int i = this.b;
        int i2 = com.fyber.inneractive.sdk.player.exoplayer2.util.z.a;
        int iMax = Math.max(0, ((i + 65535) / 65536) - this.c);
        int i3 = this.d;
        if (iMax >= i3) {
            return;
        }
        Arrays.fill(this.e, iMax, i3, (Object) null);
        this.d = iMax;
    }
}
