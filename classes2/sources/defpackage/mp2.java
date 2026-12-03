package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class mp2 extends g33 {
    public Paint k0;
    public ez2 l0;
    public boolean m0;
    public boolean n0;
    public float o0;
    public float p0;

    public mp2(App app) {
        super(app, null);
    }

    @Override // defpackage.g33
    public void F() {
        super.F();
        if (this.n0 && (this.o0 != AppView.j || this.p0 != AppView.k)) {
            this.k0.setColor(-1);
        }
        this.l0.s(this.d, this.e);
        this.m0 = true;
    }

    public boolean R() {
        return true;
    }

    public void S(boolean z) {
        this.n0 = false;
        this.m0 = true;
        this.k0.setColor(z ? -1 : -1426063361);
    }

    @Override // defpackage.g33
    public boolean a() {
        return false;
    }

    @Override // defpackage.g33
    public void b(Canvas canvas, float f) {
        super.b(canvas, f);
        this.m0 = false;
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.k0);
        this.l0.f(canvas);
        this.n0 = true;
        this.o0 = AppView.j;
        this.p0 = AppView.k;
    }

    @Override // defpackage.g33
    public int g() {
        return 0;
    }

    @Override // defpackage.g33
    public void l() {
        Paint paint = new Paint();
        this.k0 = paint;
        paint.setColor(-16777216);
        this.l0 = new ez2(n23.t("pou/icon150.png"));
    }
}
