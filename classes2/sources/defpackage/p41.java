package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class p41 extends r {
    public final w21 f;
    public final int g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p41(v21 v21Var, w21 w21Var) {
        super(v21Var, w21Var, null);
        v21Var.getClass();
        w21Var.getClass();
        this.f = w21Var;
        this.g = s0().size();
        this.h = -1;
    }

    @Override // defpackage.ui1
    public String a0(y82 y82Var, int i) {
        y82Var.getClass();
        return String.valueOf(i);
    }

    @Override // defpackage.r
    public i31 e0(String str) {
        str.getClass();
        return s0().get(Integer.parseInt(str));
    }

    @Override // defpackage.xx
    public int i(y82 y82Var) {
        y82Var.getClass();
        int i = this.h;
        if (i >= this.g - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.h = i2;
        return i2;
    }

    @Override // defpackage.r
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public w21 s0() {
        return this.f;
    }
}
