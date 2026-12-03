package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class js1 {
    public Object a;

    public final Object a(String str) {
        Object obj;
        str.getClass();
        synchronized (this) {
            obj = this.a;
            if (obj == null) {
                throw new IllegalStateException(str.toString());
            }
        }
        return obj;
    }

    public final boolean b() {
        return this.a != null;
    }

    public final Object a() {
        return a("The backing field has not yet been initialized.");
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this) {
            this.a = obj;
            j03 j03Var = j03.a;
        }
    }
}
