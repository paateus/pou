package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class g41 extends r {
    public final f41 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g41(v21 v21Var, f41 f41Var) {
        super(v21Var, f41Var, null);
        v21Var.getClass();
        f41Var.getClass();
        this.f = f41Var;
        X("primitive");
    }

    @Override // defpackage.r
    public i31 e0(String str) {
        str.getClass();
        if (str == "primitive") {
            return s0();
        }
        kn.a("This input can only handle primitives with 'primitive' tag");
        return null;
    }

    @Override // defpackage.xx
    public int i(y82 y82Var) {
        y82Var.getClass();
        return 0;
    }

    @Override // defpackage.r
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public f41 s0() {
        return this.f;
    }
}
