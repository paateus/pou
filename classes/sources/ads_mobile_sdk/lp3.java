package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import defpackage.t04;
import defpackage.wg4;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lp3 implements wg4 {
    public final o20 a;
    public final v3 b;
    public final defpackage.r04 c;
    public final t04 d;
    public final f0 e;
    public final AtomicBoolean f;

    public lp3(o20 o20Var, v3 v3Var, defpackage.r04 r04Var, t04 t04Var, f0 f0Var) {
        o20Var.getClass();
        v3Var.getClass();
        r04Var.getClass();
        t04Var.getClass();
        f0Var.getClass();
        this.a = o20Var;
        this.b = v3Var;
        this.c = r04Var;
        this.d = t04Var;
        this.e = f0Var;
        this.f = new AtomicBoolean(false);
    }

    @Override // defpackage.wg4
    public final void a(Context context, boolean z, boolean z2) {
        context.getClass();
        if (this.f.getAndSet(true)) {
            f01.a("This ad has already been shown.", (Throwable) null);
            xs3.a(this.a, new ip3(this, null));
            xs3.a("The ad has already been shown", null, 6);
            return;
        }
        if (context instanceof Activity) {
            this.e.a((Activity) context, r.e);
        }
        try {
            this.d.showAd(context);
            o20 o20Var = this.a;
            kp3 kp3Var = new kp3(this, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(kp3Var, null), 2, (Object) null);
        } catch (Exception e) {
            xs3.a("Mediation Fullscreen Ad failed to show.", e, 4);
            xs3.a(this.a, new jp3(this, null));
        }
    }
}
