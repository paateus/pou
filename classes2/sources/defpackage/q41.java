package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class q41 extends s {
    public final ArrayList f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q41(v21 v21Var, nm0 nm0Var) {
        super(v21Var, nm0Var, null);
        v21Var.getClass();
        nm0Var.getClass();
        this.f = new ArrayList();
    }

    @Override // defpackage.vi1
    public String b0(y82 y82Var, int i) {
        y82Var.getClass();
        return String.valueOf(i);
    }

    @Override // defpackage.s
    public i31 r0() {
        return new w21(this.f);
    }

    @Override // defpackage.s
    public void s0(String str, i31 i31Var) throws NumberFormatException {
        str.getClass();
        i31Var.getClass();
        this.f.add(Integer.parseInt(str), i31Var);
    }
}
