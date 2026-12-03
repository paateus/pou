package com.fyber.inneractive.sdk.flow.promo.store.ui;

import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.r;
import com.fyber.inneractive.sdk.util.o;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c {
    public View a;
    public ViewGroup b;
    public final Animation c;
    public final Animation d;
    public b e;
    public com.fyber.inneractive.sdk.flow.promo.a f;
    public final float g;
    public int h = -1;
    public final a i = new a(this);

    public c(Context context, com.fyber.inneractive.sdk.flow.promo.c cVar, com.fyber.inneractive.sdk.flow.promo.a aVar) throws Resources.NotFoundException {
        float f;
        this.a = cVar;
        this.c = AnimationUtils.loadAnimation(context, R.anim.store_promo_appear_anim);
        this.d = AnimationUtils.loadAnimation(context, R.anim.store_promo_disappear_anim);
        r rVar = IAConfigManager.Q.u.b;
        rVar.getClass();
        try {
            f = Float.parseFloat(rVar.a("dtx_store_promo_height", Float.toString(0.7f)));
        } catch (Throwable unused) {
            f = 0.7f;
        }
        this.g = Math.max(f, 0.7f);
        this.f = aVar;
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.dt_store_promo_layout, (ViewGroup) null);
        this.b = viewGroup;
        viewGroup.setOnClickListener(null);
        this.b.setBackgroundColor(context.getResources().getColor(R.color.dtx_store_promo_bg_fade));
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        this.a.setLayoutParams(layoutParams2);
        this.b.setVisibility(8);
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup2.setLayoutParams(layoutParams);
            this.b.addView(this.a);
        }
        if (this.e == null) {
            b bVar = new b(this);
            this.e = bVar;
            o.a.registerReceiver(bVar, new IntentFilter("android.intent.action.CONFIGURATION_CHANGED"));
        }
    }

    public final boolean a() {
        View view;
        return (this.b == null || (view = this.a) == null || view.getParent() == null || this.b.getVisibility() != 0) ? false : true;
    }

    public final void b() {
        View view;
        int iB = o.b();
        if (iB == this.h || (view = this.a) == null || view.getLayoutParams() == null) {
            return;
        }
        this.h = iB;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.a.getLayoutParams();
        layoutParams.height = iB == 2 ? o.d() : (int) (o.c() * this.g);
        this.a.setLayoutParams(layoutParams);
    }
}
