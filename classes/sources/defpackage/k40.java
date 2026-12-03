package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k40 extends aq2 {
    public final Object a;
    public final int b;

    public k40(Object obj, int i) {
        super(null);
        this.a = obj;
        this.b = i;
    }

    public final void a() {
        Object obj = this.a;
        if ((obj != null ? obj.hashCode() : 0) == this.b) {
            return;
        }
        t72.a("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
    }

    public final Object b() {
        return this.a;
    }
}
