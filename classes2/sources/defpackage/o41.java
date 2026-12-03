package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class o41 extends s {
    public final Map f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o41(v21 v21Var, nm0 nm0Var) {
        super(v21Var, nm0Var, null);
        v21Var.getClass();
        nm0Var.getClass();
        this.f = new LinkedHashMap();
    }

    @Override // defpackage.s
    public i31 r0() {
        return new b41(this.f);
    }

    @Override // defpackage.s
    public void s0(String str, i31 i31Var) {
        str.getClass();
        i31Var.getClass();
        this.f.put(str, i31Var);
    }

    public final Map t0() {
        return this.f;
    }

    @Override // defpackage.ju2, defpackage.yx
    public void x(y82 y82Var, int i, l92 l92Var, Object obj) {
        y82Var.getClass();
        l92Var.getClass();
        if (obj != null || this.d.f()) {
            super.x(y82Var, i, l92Var, obj);
        }
    }
}
