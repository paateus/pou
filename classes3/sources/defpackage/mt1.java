package defpackage;

import defpackage.qb1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class mt1 {
    public final q23 a = new q23();
    public final q23 b = new q23();
    public float c;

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

    public void a(s00 s00Var, dx2 dx2Var, dx2 dx2Var2, int i) {
        p42 p42Var = dx2Var.b;
        p42 p42Var2 = dx2Var2.b;
        q23 q23Var = s00Var.a[i];
        int i2 = a.a[s00Var.l.ordinal()];
        if (i2 == 1) {
            q23 q23Var2 = s00Var.c;
            q23 q23Var3 = s00Var.a[0];
            float f = p42Var.b;
            float f2 = q23Var2.a;
            float f3 = p42Var.a;
            float f4 = q23Var2.b;
            q23 q23Var4 = dx2Var.a;
            float f5 = ((f * f2) - (f3 * f4)) + q23Var4.a;
            float f6 = (f3 * f2) + (f * f4) + q23Var4.b;
            float f7 = p42Var2.b;
            float f8 = q23Var3.a;
            float f9 = p42Var2.a;
            float f10 = q23Var3.b;
            q23 q23Var5 = dx2Var2.a;
            float f11 = ((f7 * f8) - (f9 * f10)) + q23Var5.a;
            float f12 = (f9 * f8) + (f7 * f10) + q23Var5.b;
            q23 q23Var6 = this.a;
            float f13 = f11 - f5;
            q23Var6.a = f13;
            float f14 = f12 - f6;
            q23Var6.b = f14;
            q23Var6.l();
            q23 q23Var7 = this.b;
            q23Var7.a = (f5 + f11) * 0.5f;
            q23Var7.b = (f6 + f12) * 0.5f;
            q23 q23Var8 = this.a;
            this.c = (((f13 * q23Var8.a) + (f14 * q23Var8.b)) - s00Var.m) - s00Var.n;
            return;
        }
        if (i2 == 2) {
            q23 q23Var9 = s00Var.b;
            q23 q23Var10 = s00Var.c;
            q23 q23Var11 = this.a;
            float f15 = p42Var.b;
            float f16 = q23Var9.a * f15;
            float f17 = p42Var.a;
            float f18 = q23Var9.b;
            float f19 = f16 - (f17 * f18);
            q23Var11.a = f19;
            float f20 = (q23Var9.a * f17) + (f18 * f15);
            q23Var11.b = f20;
            float f21 = q23Var10.a;
            float f22 = q23Var10.b;
            q23 q23Var12 = dx2Var.a;
            float f23 = ((f15 * f21) - (f17 * f22)) + q23Var12.a;
            float f24 = (f17 * f21) + (f15 * f22) + q23Var12.b;
            float f25 = p42Var2.b;
            float f26 = q23Var.a;
            float f27 = p42Var2.a;
            float f28 = q23Var.b;
            q23 q23Var13 = dx2Var2.a;
            float f29 = ((f25 * f26) - (f27 * f28)) + q23Var13.a;
            float f30 = (f27 * f26) + (f25 * f28) + q23Var13.b;
            this.c = ((((f29 - f23) * f19) + ((f30 - f24) * f20)) - s00Var.m) - s00Var.n;
            q23 q23Var14 = this.b;
            q23Var14.a = f29;
            q23Var14.b = f30;
            return;
        }
        if (i2 != 3) {
            return;
        }
        q23 q23Var15 = s00Var.b;
        q23 q23Var16 = s00Var.c;
        q23 q23Var17 = this.a;
        float f31 = p42Var2.b;
        float f32 = q23Var15.a * f31;
        float f33 = p42Var2.a;
        float f34 = q23Var15.b;
        float f35 = f32 - (f33 * f34);
        q23Var17.a = f35;
        float f36 = (q23Var15.a * f33) + (f34 * f31);
        q23Var17.b = f36;
        float f37 = q23Var16.a;
        float f38 = q23Var16.b;
        q23 q23Var18 = dx2Var2.a;
        float f39 = ((f31 * f37) - (f33 * f38)) + q23Var18.a;
        float f40 = (f33 * f37) + (f31 * f38) + q23Var18.b;
        float f41 = p42Var.b;
        float f42 = q23Var.a;
        float f43 = p42Var.a;
        float f44 = q23Var.b;
        q23 q23Var19 = dx2Var.a;
        float f45 = ((f41 * f42) - (f43 * f44)) + q23Var19.a;
        float f46 = (f43 * f42) + (f41 * f44) + q23Var19.b;
        this.c = ((((f45 - f39) * f35) + ((f46 - f40) * f36)) - s00Var.m) - s00Var.n;
        q23 q23Var20 = this.b;
        q23Var20.a = f45;
        q23Var20.b = f46;
        q23Var17.a *= -1.0f;
        q23Var17.b *= -1.0f;
    }
}
