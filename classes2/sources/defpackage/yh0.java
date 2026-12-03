package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class yh0 {
    public static final nm0 a = new nm0() { // from class: wh0
        @Override // defpackage.nm0
        public final Object invoke(Object obj) {
            return yh0.d(obj);
        }
    };
    public static final bn0 b = new bn0() { // from class: xh0
        @Override // defpackage.bn0
        public final Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(yh0.c(obj, obj2));
        }
    };

    public static final boolean c(Object obj, Object obj2) {
        return vz0.a(obj, obj2);
    }

    public static final mh0 e(mh0 mh0Var) {
        return mh0Var instanceof bq2 ? mh0Var : f(mh0Var, a, b);
    }

    public static final mh0 f(mh0 mh0Var, nm0 nm0Var, bn0 bn0Var) {
        if (mh0Var instanceof p70) {
            p70 p70Var = (p70) mh0Var;
            if (p70Var.b == nm0Var && p70Var.c == bn0Var) {
                return mh0Var;
            }
        }
        return new p70(mh0Var, nm0Var, bn0Var);
    }

    public static final Object d(Object obj) {
        return obj;
    }
}
