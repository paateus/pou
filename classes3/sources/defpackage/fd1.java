package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class fd1 extends hs1 {
    public static final float[] a = new float[zj2.g];

    static {
        for (int i = 0; i < zj2.g; i++) {
            a[i] = (float) Math.sin(i * 1.1E-4f);
        }
    }

    public static final float a(float f) {
        return zj2.a ? f > 0.0f ? f : -f : Math.abs(f);
    }

    public static final float b(float f, float f2) {
        return zj2.d ? g(f, f2) : (float) StrictMath.atan2(f, f2);
    }

    public static final float c(float f, float f2, float f3) {
        return i(f2, k(f, f3));
    }

    public static final float d(float f) {
        return zj2.f ? o(1.5707964f - f) : (float) StrictMath.cos(f);
    }

    public static final float e(q23 q23Var, q23 q23Var2) {
        return p(f(q23Var, q23Var2));
    }

    public static final float f(q23 q23Var, q23 q23Var2) {
        float f = q23Var.a - q23Var2.a;
        float f2 = q23Var.b - q23Var2.b;
        return (f * f) + (f2 * f2);
    }

    public static final float g(float f, float f2) {
        if (f2 == 0.0f) {
            if (f > 0.0f) {
                return 1.5707964f;
            }
            return f == 0.0f ? 0.0f : -1.5707964f;
        }
        float f3 = f / f2;
        if (a(f3) < 1.0f) {
            float f4 = f3 / (((0.28f * f3) * f3) + 1.0f);
            return f2 < 0.0f ? f < 0.0f ? f4 - 3.1415927f : f4 + 3.1415927f : f4;
        }
        float f5 = 1.5707964f - (f3 / ((f3 * f3) + 0.28f));
        return f < 0.0f ? f5 - 3.1415927f : f5;
    }

    public static final int h(float f) {
        if (!zj2.b) {
            return (int) Math.floor(f);
        }
        int i = (int) f;
        return (f >= 0.0f || f == ((float) i)) ? i : i - 1;
    }

    public static final float i(float f, float f2) {
        return f > f2 ? f : f2;
    }

    public static final int j(int i, int i2) {
        return i > i2 ? i : i2;
    }

    public static final float k(float f, float f2) {
        return f < f2 ? f : f2;
    }

    public static final int l(int i, int i2) {
        return i < i2 ? i : i2;
    }

    public static final int m(float f) {
        return zj2.c ? h(f + 0.5f) : StrictMath.round(f);
    }

    public static final float n(float f) {
        return zj2.f ? o(f) : (float) StrictMath.sin(f);
    }

    public static final float o(float f) {
        float f2;
        float f3;
        float f4 = f % 6.2831855f;
        if (f4 < 0.0f) {
            f4 += 6.2831855f;
        }
        if (!zj2.h) {
            return a[m(f4 / 1.1E-4f) % zj2.g];
        }
        float f5 = f4 / 1.1E-4f;
        int i = (int) f5;
        if (i != 0) {
            f5 %= i;
        }
        if (i == zj2.g - 1) {
            float[] fArr = a;
            f2 = (1.0f - f5) * fArr[i];
            f3 = fArr[0];
        } else {
            float[] fArr2 = a;
            f2 = (1.0f - f5) * fArr2[i];
            f3 = fArr2[i + 1];
        }
        return f2 + (f5 * f3);
    }

    public static final float p(float f) {
        return (float) StrictMath.sqrt(f);
    }
}
