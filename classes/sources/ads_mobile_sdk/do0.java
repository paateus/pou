package ads_mobile_sdk;

import defpackage.aw3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class do0 implements defpackage.vl3, aw3 {
    public static final Object c = new Object();
    public static final /* synthetic */ boolean d = true;
    public volatile defpackage.vl3 a;
    public volatile Object b = c;

    public do0(defpackage.vl3 vl3Var) {
        if (d || vl3Var != null) {
            this.a = vl3Var;
        } else {
            defpackage.cl3.a();
            throw null;
        }
    }

    public static aw3 a(defpackage.vl3 vl3Var) {
        if (vl3Var instanceof aw3) {
            return (aw3) vl3Var;
        }
        vl3Var.getClass();
        return new do0(vl3Var);
    }

    @Override // defpackage.kj3
    public final Object get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.get();
                    Object obj4 = this.b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.b = obj;
                    this.a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
