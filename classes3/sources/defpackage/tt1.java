package defpackage;

import android.content.Intent;
import android.graphics.Canvas;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class tt1 extends wx0 {
    public final boolean l;
    public ez2 m;

    public tt1(fn1 fn1Var, boolean z) {
        super(fn1Var, null, "Pou 3D");
        this.l = true;
    }

    @Override // defpackage.wx0, defpackage.l60
    public void a(Canvas canvas) {
        super.a(canvas);
        ez2 ez2Var = this.m;
        if (ez2Var != null) {
            ez2Var.f(canvas);
        }
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        if (k()) {
            return;
        }
        j();
    }

    public final boolean h() {
        return this.b.getPackageManager().getLaunchIntentForPackage("me.pou.app3d") != null;
    }

    public void i() {
        StringBuilder sb = new StringBuilder("icons/pou3d");
        sb.append(this.l ? "" : "x");
        sb.append(".png");
        f(n23.t(sb.toString()));
        if (h()) {
            return;
        }
        ez2 ez2VarO = new ez2(n23.t("icons/app_ad.png")).o();
        this.m = ez2VarO;
        ez2VarO.x(this.h - ez2VarO.e, 0.0f);
    }

    public final void j() {
        int iE2 = this.b.e2();
        if (iE2 < 13) {
        }
        if (iE2 >= 18) {
        }
        this.b.o3("https://play.google.com/store/apps/details?id=me.pou.app3d");
    }

    public final boolean k() {
        try {
            Intent launchIntentForPackage = this.b.getPackageManager().getLaunchIntentForPackage("me.pou.app3d");
            if (launchIntentForPackage == null) {
                return false;
            }
            this.b.startActivity(launchIntentForPackage);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
