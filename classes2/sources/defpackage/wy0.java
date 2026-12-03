package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class wy0 extends ns1 {
    public final boolean m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wy0(String str, hp0 hp0Var) {
        super(str, hp0Var, 1);
        str.getClass();
        hp0Var.getClass();
        this.m = true;
    }

    @Override // defpackage.ns1
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wy0)) {
            return false;
        }
        y82 y82Var = (y82) obj;
        if (!vz0.a(a(), y82Var.a())) {
            return false;
        }
        wy0 wy0Var = (wy0) obj;
        if (!wy0Var.isInline() || !Arrays.equals(o(), wy0Var.o()) || e() != y82Var.e()) {
            return false;
        }
        int iE = e();
        for (int i = 0; i < iE; i++) {
            if (!vz0.a(h(i).a(), y82Var.h(i).a()) || !vz0.a(h(i).getKind(), y82Var.h(i).getKind())) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.ns1
    public int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // defpackage.ns1, defpackage.y82
    public boolean isInline() {
        return this.m;
    }
}
