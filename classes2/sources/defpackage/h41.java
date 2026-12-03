package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class h41 extends s {
    public i31 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h41(v21 v21Var, nm0 nm0Var) {
        super(v21Var, nm0Var, null);
        v21Var.getClass();
        nm0Var.getClass();
        Z("primitive");
    }

    @Override // defpackage.s
    public i31 r0() {
        i31 i31Var = this.f;
        if (i31Var != null) {
            return i31Var;
        }
        kn.a("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
        return null;
    }

    @Override // defpackage.s
    public void s0(String str, i31 i31Var) {
        str.getClass();
        i31Var.getClass();
        if (str != "primitive") {
            kn.a("This output can only consume primitives with 'primitive' tag");
        } else if (this.f == null) {
            this.f = i31Var;
        } else {
            kn.a("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
        }
    }
}
