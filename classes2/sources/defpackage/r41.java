package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class r41 extends n41 {
    public final b41 k;
    public final List l;
    public final int m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r41(v21 v21Var, b41 b41Var) {
        super(v21Var, b41Var, null, null, 12, null);
        v21Var.getClass();
        b41Var.getClass();
        this.k = b41Var;
        List listV0 = bw.v0(s0().keySet());
        this.l = listV0;
        this.m = listV0.size() * 2;
        this.n = -1;
    }

    @Override // defpackage.n41, defpackage.ui1
    public String a0(y82 y82Var, int i) {
        y82Var.getClass();
        return (String) this.l.get(i / 2);
    }

    @Override // defpackage.n41, defpackage.r, defpackage.xx
    public void b(y82 y82Var) {
        y82Var.getClass();
    }

    @Override // defpackage.n41, defpackage.r
    public i31 e0(String str) {
        str.getClass();
        return this.n % 2 == 0 ? k31.c(str) : (i31) dc1.j(s0(), str);
    }

    @Override // defpackage.n41, defpackage.xx
    public int i(y82 y82Var) {
        y82Var.getClass();
        int i = this.n;
        if (i >= this.m - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.n = i2;
        return i2;
    }

    @Override // defpackage.n41, defpackage.r
    /* renamed from: w0, reason: merged with bridge method [inline-methods] */
    public b41 s0() {
        return this.k;
    }
}
