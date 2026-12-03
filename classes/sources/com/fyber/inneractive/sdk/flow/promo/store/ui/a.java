package com.fyber.inneractive.sdk.flow.promo.store.ui;

import android.view.ViewGroup;
import android.view.animation.Animation;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a implements Animation.AnimationListener {
    public final /* synthetic */ c a;

    public a(c cVar) {
        this.a = cVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        c cVar = this.a;
        ViewGroup viewGroup = cVar.b;
        if (viewGroup != null) {
            viewGroup.removeView(cVar.a);
            this.a.b.setAnimation(null);
            this.a.b.setVisibility(8);
        }
        com.fyber.inneractive.sdk.flow.promo.a aVar = this.a.f;
        if (aVar != null) {
            aVar.a(false);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
