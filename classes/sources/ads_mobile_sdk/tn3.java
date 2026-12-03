package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tn3 {
    public final nm0 a;
    public Object b;

    public tn3(nm0 nm0Var, Object obj) {
        this.a = nm0Var;
        this.b = obj;
    }

    public final Object getValue(Object obj, v61 v61Var) {
        Object obj2;
        obj.getClass();
        v61Var.getClass();
        synchronized (this) {
            obj2 = this.b;
        }
        return obj2;
    }

    public final void setValue(Object obj, v61 v61Var, Object obj2) {
        obj.getClass();
        v61Var.getClass();
        synchronized (this) {
            this.b = obj2;
            nm0 nm0Var = this.a;
            if (nm0Var != null) {
                nm0Var.invoke(obj2);
                j03 j03Var = j03.a;
            }
        }
    }

    public /* synthetic */ tn3(Object obj) {
        this(null, obj);
    }
}
