package defpackage;

import defpackage.pu0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class qu0 {
    public static final a c = new a(null);
    public final xn a;
    public long b;

    public qu0(xn xnVar) {
        xnVar.getClass();
        this.a = xnVar;
        this.b = 262144L;
    }

    public final pu0 a() {
        pu0.a aVar = new pu0.a();
        while (true) {
            String strB = b();
            if (strB.length() == 0) {
                return aVar.d();
            }
            aVar.b(strB);
        }
    }

    public final String b() {
        String strU = this.a.U(this.b);
        this.b -= strU.length();
        return strU;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public a() {
        }
    }
}
