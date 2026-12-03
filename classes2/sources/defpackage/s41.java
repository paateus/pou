package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class s41 extends o41 {
    public String g;
    public boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s41(v21 v21Var, nm0 nm0Var) {
        super(v21Var, nm0Var);
        v21Var.getClass();
        nm0Var.getClass();
        this.h = true;
    }

    @Override // defpackage.o41, defpackage.s
    public i31 r0() {
        return new b41(t0());
    }

    @Override // defpackage.o41, defpackage.s
    public void s0(String str, i31 i31Var) {
        str.getClass();
        i31Var.getClass();
        if (!this.h) {
            Map mapT0 = t0();
            String str2 = this.g;
            if (str2 == null) {
                vz0.l("tag");
                str2 = null;
            }
            mapT0.put(str2, i31Var);
            this.h = true;
            return;
        }
        if (i31Var instanceof f41) {
            this.g = ((f41) i31Var).d();
            this.h = false;
        } else {
            if (i31Var instanceof b41) {
                throw r31.d(d41.a.getDescriptor());
            }
            if (i31Var instanceof w21) {
                throw r31.d(x21.a.getDescriptor());
            }
            iq3.a();
        }
    }
}
