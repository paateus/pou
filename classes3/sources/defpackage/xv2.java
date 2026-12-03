package defpackage;

import defpackage.k70;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class xv2 {
    public static int k;
    public static int l;
    public static int m;
    public static int n;
    public static int o;
    public final k70.d a = new k70.d();
    public final l70 b = new l70();
    public final dx2 c = new dx2();
    public final dx2 d = new dx2();
    public final o70 e = new o70();
    public final o82 f = new o82();
    public final int[] g = new int[2];
    public final mt2 h = new mt2();
    public final mt2 i = new mt2();
    public final vx0 j;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a {
        public final k70.b a = new k70.b();
        public final k70.b b = new k70.b();
        public final mt2 c = new mt2();
        public final mt2 d = new mt2();
        public float e;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b {
        public c a;
        public float b;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum c {
        UNKNOWN,
        FAILED,
        OVERLAPPED,
        TOUCHING,
        SEPARATED
    }

    public xv2(vx0 vx0Var) {
        this.j = vx0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00ef, code lost:
    
        r21 = r3;
        r20 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(b bVar, a aVar) {
        float f;
        int i;
        int i2;
        xv2 xv2Var = this;
        int i3 = 1;
        k++;
        bVar.a = c.UNKNOWN;
        bVar.b = aVar.e;
        k70.b bVar2 = aVar.a;
        k70.b bVar3 = aVar.b;
        xv2Var.h.d(aVar.c);
        xv2Var.i.d(aVar.d);
        xv2Var.h.c();
        xv2Var.i.c();
        float f2 = aVar.e;
        float fI = fd1.i(0.005f, (bVar2.c + bVar3.c) - 0.015f);
        int i4 = 0;
        xv2Var.a.b = 0;
        l70 l70Var = xv2Var.b;
        l70Var.a = aVar.a;
        l70Var.b = aVar.b;
        l70Var.e = false;
        float f3 = 0.0f;
        float f4 = 0.0f;
        int i5 = 0;
        while (true) {
            xv2Var.h.b(xv2Var.c, f4);
            xv2Var.i.b(xv2Var.d, f4);
            l70 l70Var2 = xv2Var.b;
            l70Var2.c = xv2Var.c;
            l70Var2.d = xv2Var.d;
            xv2Var.j.n().a(xv2Var.e, xv2Var.a, xv2Var.b);
            float f5 = xv2Var.e.c;
            if (f5 > f3) {
                float f6 = 0.00125f;
                float f7 = fI + 0.00125f;
                if (f5 >= f7) {
                    xv2Var.f.c(xv2Var.a, bVar2, xv2Var.h, bVar3, xv2Var.i, f4);
                    float f8 = f2;
                    int i6 = i4;
                    while (true) {
                        float fB = xv2Var.f.b(xv2Var.g, f8);
                        if (fB > f7) {
                            bVar.a = c.SEPARATED;
                            bVar.b = f2;
                            f = f2;
                            i = i3;
                            i2 = i4;
                            break;
                        }
                        float f9 = fI - f6;
                        if (fB > f9) {
                            f = f2;
                            i = i3;
                            f4 = f8;
                            i3 = i4;
                            i2 = i3;
                            break;
                        }
                        o82 o82Var = xv2Var.f;
                        i2 = i4;
                        int[] iArr = xv2Var.g;
                        float f10 = f6;
                        float fA = o82Var.a(iArr[i2], iArr[i3], f4);
                        if (fA < f9) {
                            bVar.a = c.FAILED;
                            bVar.b = f4;
                            break;
                        }
                        if (fA <= f7) {
                            bVar.a = c.TOUCHING;
                            bVar.b = f4;
                            break;
                        }
                        float f11 = f8;
                        float f12 = f4;
                        int i7 = i2;
                        while (true) {
                            float f13 = fA;
                            float f14 = (i7 & 1) == i3 ? (((fI - f13) * (f11 - f12)) / (fB - f13)) + f12 : 0.5f * (f12 + f11);
                            i = i3;
                            o82 o82Var2 = xv2Var.f;
                            f = f2;
                            int[] iArr2 = xv2Var.g;
                            float fA2 = o82Var2.a(iArr2[i2], iArr2[i], f14);
                            if (fd1.a(fA2 - fI) < f10) {
                                f8 = f14;
                                break;
                            }
                            if (fA2 > fI) {
                                f12 = f14;
                                fA = fA2;
                            } else {
                                fB = fA2;
                                f11 = f14;
                                fA = f13;
                            }
                            i7++;
                            n++;
                            if (i7 == 50) {
                                break;
                            }
                            xv2Var = this;
                            i3 = i;
                            f2 = f;
                        }
                        o = fd1.j(o, i7);
                        i6++;
                        if (i6 == 8) {
                            i3 = i2;
                            break;
                        }
                        xv2Var = this;
                        i4 = i2;
                        f6 = f10;
                        i3 = i;
                        f2 = f;
                    }
                    i5++;
                    l++;
                    if (i3 != 0) {
                        break;
                    }
                    if (i5 == 1000) {
                        bVar.a = c.FAILED;
                        bVar.b = f4;
                        break;
                    } else {
                        xv2Var = this;
                        i4 = i2;
                        i3 = i;
                        f2 = f;
                        f3 = 0.0f;
                    }
                } else {
                    bVar.a = c.TOUCHING;
                    bVar.b = f4;
                    break;
                }
            } else {
                bVar.a = c.OVERLAPPED;
                bVar.b = f3;
                break;
            }
        }
        m = fd1.j(m, i5);
    }
}
