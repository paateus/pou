package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class j32 extends ok {
    public j32(r10 r10Var) {
        super(r10Var);
        if (r10Var == null || r10Var.getContext() == sb0.a) {
            return;
        }
        kn.a("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // defpackage.r10
    public a20 getContext() {
        return sb0.a;
    }
}
