package defpackage;

import defpackage.qb1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class va3 {
    public final q23 c = new q23();
    public final q23 d = new q23();
    public final q23 a = new q23();
    public final q23[] b = new q23[2];

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[qb1.a.values().length];
            a = iArr;
            try {
                iArr[qb1.a.CIRCLES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[qb1.a.FACE_A.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[qb1.a.FACE_B.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public va3() {
        for (int i = 0; i < 2; i++) {
            this.b[i] = new q23();
        }
    }

    public final void a(qb1 qb1Var, dx2 dx2Var, float f, dx2 dx2Var2, float f2) {
        if (qb1Var.e == 0) {
            return;
        }
        int i = a.a[qb1Var.d.ordinal()];
        int i2 = 0;
        if (i == 1) {
            q23 q23Var = this.c;
            q23 q23Var2 = this.d;
            q23 q23Var3 = this.a;
            q23Var3.a = 1.0f;
            q23Var3.b = 0.0f;
            dx2.a(dx2Var, qb1Var.c, q23Var);
            dx2.a(dx2Var2, qb1Var.a[0].a, q23Var2);
            if (fd1.f(q23Var, q23Var2) > 1.4210855E-14f) {
                q23 q23Var4 = this.a;
                q23Var4.a = q23Var2.a - q23Var.a;
                q23Var4.b = q23Var2.b - q23Var.b;
                q23Var4.l();
            }
            q23 q23Var5 = this.a;
            float f3 = q23Var5.a;
            float f4 = (f3 * f) + q23Var.a;
            float f5 = q23Var5.b;
            float f6 = (f * f5) + q23Var.b;
            float f7 = ((-f3) * f2) + q23Var2.a;
            float f8 = ((-f5) * f2) + q23Var2.b;
            q23 q23Var6 = this.b[0];
            q23Var6.a = (f4 + f7) * 0.5f;
            q23Var6.b = (f6 + f8) * 0.5f;
            return;
        }
        if (i == 2) {
            q23 q23Var7 = this.c;
            p42.d(dx2Var.b, qb1Var.b, this.a);
            dx2.a(dx2Var, qb1Var.c, q23Var7);
            q23 q23Var8 = this.d;
            while (i2 < qb1Var.e) {
                dx2.a(dx2Var2, qb1Var.a[i2].a, q23Var8);
                float f9 = q23Var8.a;
                float f10 = f9 - q23Var7.a;
                q23 q23Var9 = this.a;
                float f11 = q23Var9.a;
                float f12 = q23Var8.b;
                float f13 = f12 - q23Var7.b;
                float f14 = q23Var9.b;
                float f15 = f - ((f10 * f11) + (f13 * f14));
                float f16 = (f11 * f15) + f9;
                float f17 = (f15 * f14) + f12;
                float f18 = ((-f11) * f2) + f9;
                float f19 = ((-f14) * f2) + f12;
                q23 q23Var10 = this.b[i2];
                q23Var10.a = (f16 + f18) * 0.5f;
                q23Var10.b = (f17 + f19) * 0.5f;
                i2++;
            }
            return;
        }
        if (i != 3) {
            return;
        }
        q23 q23Var11 = this.c;
        p42.d(dx2Var2.b, qb1Var.b, this.a);
        dx2.a(dx2Var2, qb1Var.c, q23Var11);
        q23 q23Var12 = this.d;
        while (i2 < qb1Var.e) {
            dx2.a(dx2Var, qb1Var.a[i2].a, q23Var12);
            float f20 = q23Var12.a;
            float f21 = f20 - q23Var11.a;
            q23 q23Var13 = this.a;
            float f22 = q23Var13.a;
            float f23 = q23Var12.b;
            float f24 = f23 - q23Var11.b;
            float f25 = q23Var13.b;
            float f26 = f2 - ((f21 * f22) + (f24 * f25));
            float f27 = (f22 * f26) + f20;
            float f28 = (f26 * f25) + f23;
            float f29 = ((-f22) * f) + f20;
            float f30 = ((-f25) * f) + f23;
            q23 q23Var14 = this.b[i2];
            q23Var14.a = (f29 + f27) * 0.5f;
            q23Var14.b = (f30 + f28) * 0.5f;
            i2++;
        }
        q23 q23Var15 = this.a;
        q23Var15.a = -q23Var15.a;
        q23Var15.b = -q23Var15.b;
    }
}
