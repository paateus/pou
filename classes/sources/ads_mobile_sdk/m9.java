package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class m9 {
    public final xh2 a;
    public final xh2 b;
    public final boolean c;
    public final l40 d;
    public final x91 e;

    public m9(l40 l40Var, x91 x91Var, xh2 xh2Var, xh2 xh2Var2, boolean z) {
        this.d = l40Var;
        this.e = x91Var;
        this.a = xh2Var;
        if (xh2Var2 == null) {
            this.b = xh2.d;
        } else {
            this.b = xh2Var2;
        }
        this.c = z;
    }

    public static m9 a(l40 l40Var, x91 x91Var, xh2 xh2Var, xh2 xh2Var2, boolean z) {
        if (l40Var == null) {
            kn.a("CreativeType is null");
            return null;
        }
        if (x91Var == null) {
            kn.a("ImpressionType is null");
            return null;
        }
        if (xh2Var == null) {
            kn.a("Impression owner is null");
            return null;
        }
        if (xh2Var == xh2.d) {
            kn.a("Impression owner is none");
            return null;
        }
        if (l40Var == l40.b && xh2Var == xh2.b) {
            kn.a("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
            return null;
        }
        if (x91Var != x91.b || xh2Var != xh2.b) {
            return new m9(l40Var, x91Var, xh2Var, xh2Var2, z);
        }
        kn.a("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        return null;
    }
}
