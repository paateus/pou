package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface up extends uk1 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements up {
        public final nm0 a;

        public a(nm0 nm0Var) {
            this.a = nm0Var;
        }

        @Override // defpackage.up
        public void f(Throwable th) {
            this.a.invoke(th);
        }

        public String toString() {
            return "CancelHandler.UserSupplied[" + u40.a(this.a) + '@' + u40.b(this) + ']';
        }
    }

    void f(Throwable th);
}
