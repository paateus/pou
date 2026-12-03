package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class sh0 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements mh0 {
        public final /* synthetic */ Object a;

        public a(Object obj) {
            this.a = obj;
        }

        @Override // defpackage.mh0
        public Object collect(nh0 nh0Var, r10 r10Var) {
            Object objEmit = nh0Var.emit(this.a, r10Var);
            return objEmit == xz0.f() ? objEmit : j03.a;
        }
    }

    public static final mh0 a(bn0 bn0Var) {
        return new np(bn0Var, null, 0, null, 14, null);
    }

    public static final mh0 b(bn0 bn0Var) {
        return new ds(bn0Var, null, 0, null, 14, null);
    }

    public static final mh0 c(bn0 bn0Var) {
        return new b62(bn0Var);
    }

    public static final mh0 d(Object obj) {
        return new a(obj);
    }
}
