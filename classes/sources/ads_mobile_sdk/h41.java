package ads_mobile_sdk;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.v04;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h41 extends FrameLayout {
    public final r31 a;
    public v04 b;
    public nm0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h41(r31 r31Var) {
        super(r31Var.getContext());
        r31Var.getClass();
        this.a = r31Var;
        setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        addView(r31Var);
        setBackgroundColor(0);
    }

    public final r31 a() {
        return this.a;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        v04 v04Var = this.b;
        if (v04Var != null) {
            ((tk0) v04Var).a(motionEvent);
        }
        nm0 nm0Var = this.c;
        if (nm0Var != null) {
            return ((Boolean) nm0Var.invoke(motionEvent)).booleanValue();
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        f01.b("Attempting to remove ad from its container, this should not be done unless the ad is destroyed.", null);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        view.getClass();
        f01.b("Attempting to remove ad from its container, this should not be done unless the ad is destroyed.", null);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        f01.b("Attempting to remove ad from its container, this should not be done unless the ad is destroyed.", null);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        f01.b("Attempting to remove ad from its container, this should not be done unless the ad is destroyed.", null);
        super.removeViews(i, i2);
    }
}
