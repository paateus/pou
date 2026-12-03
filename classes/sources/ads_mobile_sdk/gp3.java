package ads_mobile_sdk;

import defpackage.c34;
import defpackage.i64;
import java.util.Optional;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gp3 implements defpackage.r04 {
    public final o20 a;
    public final i2 b;
    public final v3 c;
    public final defpackage.rn3 d;
    public final i64 e;
    public final Optional f;
    public volatile b21 g;

    public gp3(o20 o20Var, i2 i2Var, v3 v3Var, defpackage.rn3 rn3Var, i64 i64Var, Optional optional) {
        o20Var.getClass();
        i2Var.getClass();
        v3Var.getClass();
        rn3Var.getClass();
        i64Var.getClass();
        optional.getClass();
        this.a = o20Var;
        this.b = i2Var;
        this.c = v3Var;
        this.d = rn3Var;
        this.e = i64Var;
        this.f = optional;
    }

    public final void a() {
        if (this.f.isPresent()) {
            if (((c34) this.f.get()).b() && this.b.q0 == h2.g) {
                o20 o20Var = this.a;
                to3 to3Var = new to3(this, null);
                sb0 sb0Var = sb0.a;
                o20Var.getClass();
                sb0Var.getClass();
                zn.d(o20Var, sb0Var, (s20) null, new ws3(to3Var, null), 2, (Object) null);
            }
        } else if (this.b.q0 != h2.f || this.g != null) {
            o20 o20Var2 = this.a;
            uo3 uo3Var = new uo3(this, null);
            sb0 sb0Var2 = sb0.a;
            o20Var2.getClass();
            sb0Var2.getClass();
            zn.d(o20Var2, sb0Var2, (s20) null, new ws3(uo3Var, null), 2, (Object) null);
        }
        b21 b21Var = this.g;
        if (b21Var != null) {
            a.a(b21Var, (CancellationException) null, 1, (Object) null);
        }
    }
}
