package com.vungle.ads.internal.ui.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.IntentFilter;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.vungle.ads.NativeVideoPlaybackError;
import com.vungle.ads.R;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.j2;
import com.vungle.ads.internal.n1;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.ui.view.m;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.internal.util.v;
import com.vungle.ads.internal.util.w;
import defpackage.dc1;
import defpackage.j03;
import defpackage.l32;
import defpackage.n32;
import defpackage.vz0;
import defpackage.xx2;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class m extends e implements com.vungle.ads.nativead.a, com.vungle.ads.nativead.b, v {
    public d d;
    public ImageView e;
    public WeakReference f;
    public final AtomicBoolean g;
    public final AtomicBoolean h;
    public final AtomicBoolean i;
    public final AtomicBoolean j;
    public final AtomicBoolean k;
    public final AtomicBoolean l;
    public final j2 m;
    public final w n;
    public final AtomicBoolean o;
    public final AtomicBoolean p;
    public final l q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, n1 n1Var) {
        super(context, n1Var);
        context.getClass();
        n1Var.getClass();
        this.g = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        this.i = new AtomicBoolean(false);
        this.j = new AtomicBoolean(false);
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        this.m = new j2(Sdk.SDKMetric.SDKMetricType.NATIVE_VIDEO_PREPARE_DURATION_MS);
        this.n = new w();
        this.o = new AtomicBoolean(false);
        this.p = new AtomicBoolean(false);
        this.q = new l(this);
    }

    @Override // com.vungle.ads.internal.ui.view.e
    public final void a(Context context) throws IllegalStateException {
        Object objB;
        Activity activity;
        context.getClass();
        boolean z = u.a;
        t.a("NativeAd-VideoContentView", "initView");
        ImageView imageView$vungle_ads_release = getImageView$vungle_ads_release();
        if (imageView$vungle_ads_release != null) {
            imageView$vungle_ads_release.setVisibility(8);
        }
        com.vungle.ads.internal.util.d dVar = com.vungle.ads.internal.util.d.f;
        com.vungle.ads.internal.util.a.a(this.q);
        boolean zT = getInternal().t();
        t.a("NativeAd-VideoContentView", "startMuted=" + zT);
        d dVar2 = new d(context);
        this.d = dVar2;
        dVar2.setMuted(zT);
        d dVar3 = this.d;
        if (dVar3 != null) {
            dVar3.setLooping(false);
        }
        d dVar4 = this.d;
        if (dVar4 != null) {
            dVar4.m();
        }
        d dVar5 = this.d;
        if (dVar5 != null) {
            dVar5.setVideoLifecycleCallback(this);
        }
        d dVar6 = this.d;
        if (dVar6 != null) {
            dVar6.setVideoTransformCallback$vungle_ads_release(new b() { // from class: tx3
                @Override // com.vungle.ads.internal.ui.view.b
                public final void a(float f, float f2) {
                    m.a(this.a, f, f2);
                }
            });
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        d dVar7 = this.d;
        if (dVar7 != null) {
            dVar7.setLayoutParams(layoutParams);
        }
        addView(this.d);
        this.e = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(5);
        layoutParams2.addRule(6);
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setLayoutParams(layoutParams2);
        }
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setClickable(true);
        }
        ImageView imageView3 = this.e;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: vx3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m.a(this.a, view);
                }
            });
        }
        ImageView imageView4 = this.e;
        if (zT) {
            if (imageView4 != null) {
                imageView4.setImageResource(R.drawable.liftoff_icon_mute);
            }
        } else if (imageView4 != null) {
            imageView4.setImageResource(R.drawable.liftoff_icon_unmute);
        }
        addView(this.e);
        ImageView imageView5 = this.e;
        if (imageView5 != null) {
            imageView5.bringToFront();
        }
        requestLayout();
        j03 j03Var = null;
        try {
            l32.a aVar = l32.b;
            if (!(context instanceof Activity)) {
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                        break;
                    } else if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                        context.getClass();
                    }
                }
            } else {
                activity = (Activity) context;
            }
            if (activity != null) {
                this.f = new WeakReference(activity);
            }
            boolean z2 = u.a;
            StringBuilder sb = new StringBuilder();
            sb.append("adActivity=");
            WeakReference weakReference = this.f;
            sb.append(weakReference != null ? (Activity) weakReference.get() : null);
            l32.b(Integer.valueOf(t.a("NativeAd-VideoContentView", sb.toString())));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            l32.b(n32.a(th));
        }
        this.m.e();
        try {
            Uri uri = Uri.parse(getInternal().n());
            uri.getClass();
            d dVar8 = this.d;
            if (dVar8 != null) {
                dVar8.setSource(uri);
            }
            d dVar9 = this.d;
            if (dVar9 != null) {
                dVar9.i();
                j03Var = j03.a;
            }
            objB = l32.b(j03Var);
        } catch (Throwable th2) {
            l32.a aVar3 = l32.b;
            objB = l32.b(n32.a(th2));
        }
        Throwable thE = l32.e(objB);
        if (thE != null) {
            a(String.valueOf(thE.getLocalizedMessage()), -2);
        }
    }

    public final void b() {
        this.m.d();
        AnalyticsClient.a(AnalyticsClient.INSTANCE, this.m, getInternal().m, 4);
    }

    public int getCurrentTime() {
        d dVar = this.d;
        if (dVar != null) {
            return dVar.getCurrentPositionMs();
        }
        return 0;
    }

    public int getDuration() {
        d dVar = this.d;
        if (dVar != null) {
            return dVar.getDurationMs();
        }
        return 0;
    }

    public final d getVideoView() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Object objB;
        super.onAttachedToWindow();
        try {
            l32.a aVar = l32.b;
            if (!this.o.getAndSet(true)) {
                boolean z = u.a;
                t.a("NativeAd-VideoContentView", "registerReceiver()");
                this.p.set(false);
                this.n.a(this);
                getContext().registerReceiver(this.n, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
            }
            objB = l32.b(j03.a);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Throwable thE = l32.e(objB);
        if (thE != null) {
            boolean z2 = u.a;
            t.a("NativeAd-VideoContentView", "registerReceiver", thE);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Object objB;
        super.onDetachedFromWindow();
        try {
            l32.a aVar = l32.b;
            if (this.o.getAndSet(false)) {
                boolean z = u.a;
                t.a("NativeAd-VideoContentView", "unregisterReceiver()");
                this.n.a(null);
                getContext().unregisterReceiver(this.n);
            }
            objB = l32.b(j03.a);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Throwable thE = l32.e(objB);
        if (thE != null) {
            boolean z2 = u.a;
            t.a("NativeAd-VideoContentView", "unregisterReceiver", thE);
        }
    }

    public final void setVideoView(d dVar) {
        this.d = dVar;
    }

    public static /* synthetic */ void getVideoView$annotations() {
    }

    public static final void a(m mVar, View view) {
        mVar.getClass();
        d dVar = mVar.d;
        if (dVar != null) {
            boolean z = dVar.o;
            dVar.setMuted(!z);
            ImageView imageView = mVar.e;
            if (z) {
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.liftoff_icon_unmute);
                }
            } else if (imageView != null) {
                imageView.setImageResource(R.drawable.liftoff_icon_mute);
            }
        }
    }

    public static final void a(m mVar, float f, float f2) {
        mVar.getClass();
        ImageView imageView = mVar.e;
        if (imageView != null) {
            imageView.setTranslationX(f);
        }
        ImageView imageView2 = mVar.e;
        if (imageView2 == null) {
            return;
        }
        imageView2.setTranslationY(f2);
    }

    @Override // com.vungle.ads.internal.util.v
    public final void a(boolean z) {
        d dVar;
        d dVar2 = this.d;
        Boolean boolValueOf = dVar2 != null ? Boolean.valueOf(dVar2.o) : null;
        boolean z2 = u.a;
        t.a("NativeAd-VideoContentView", "silentModeEnabled=" + z + " currentIsMuted=" + boolValueOf);
        if (!this.p.getAndSet(true) || boolValueOf == null || vz0.a(Boolean.valueOf(z), boolValueOf) || (dVar = this.d) == null) {
            return;
        }
        boolean z3 = dVar.o;
        dVar.setMuted(!z3);
        ImageView imageView = this.e;
        if (z3) {
            if (imageView != null) {
                imageView.setImageResource(R.drawable.liftoff_icon_unmute);
            }
        } else if (imageView != null) {
            imageView.setImageResource(R.drawable.liftoff_icon_mute);
        }
    }

    public final void a(int i) {
        if (1 <= i && i < 25) {
            if (this.g.compareAndSet(false, true)) {
                int duration = getDuration();
                lo1 lo1VarA = xx2.a("OM_KEY_DURATION", Integer.valueOf(duration));
                d dVar = this.d;
                Map mapL = dc1.l(lo1VarA, xx2.a("OM_KEY_VOLUME", Integer.valueOf(!vz0.a(dVar != null ? Boolean.valueOf(dVar.o) : null, Boolean.TRUE) ? 1 : 0)));
                getInternal().a(String.valueOf(duration));
                getInternal().a(4, mapL);
                return;
            }
            return;
        }
        if (25 <= i && i < 50) {
            if (this.h.compareAndSet(false, true)) {
                n1.a(getInternal(), "checkpoint.25");
                getInternal().a(5, (Map) null);
                return;
            }
            return;
        }
        if (50 <= i && i < 75) {
            if (this.i.compareAndSet(false, true)) {
                n1.a(getInternal(), "checkpoint.50");
                getInternal().a(6, (Map) null);
                return;
            }
            return;
        }
        if (75 <= i && i < 100) {
            if (this.j.compareAndSet(false, true)) {
                n1.a(getInternal(), "checkpoint.75");
                getInternal().a(7, (Map) null);
                return;
            }
            return;
        }
        if (i < 100 || !this.k.compareAndSet(false, true)) {
            return;
        }
        n1.a(getInternal(), "checkpoint.100");
    }

    public final void a(String str, int i) {
        str.getClass();
        if (this.l.getAndSet(true)) {
            return;
        }
        Context context = getContext();
        context.getClass();
        super.a(context);
        ImageView imageView$vungle_ads_release = getImageView$vungle_ads_release();
        if (imageView$vungle_ads_release != null) {
            imageView$vungle_ads_release.setVisibility(0);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        d dVar = this.d;
        if (dVar != null) {
            dVar.setVisibility(8);
        }
        new NativeVideoPlaybackError("w=" + i + " e=" + str + " url=" + getInternal().o()).setLogEntry$vungle_ads_release(getInternal().e()).logErrorNoReturnValue$vungle_ads_release();
    }

    @Override // com.vungle.ads.internal.ui.view.e
    public final void a() throws IllegalStateException {
        Object objB;
        boolean z = u.a;
        t.a("NativeAd-VideoContentView", "destroy()");
        try {
            l32.a aVar = l32.b;
            if (this.o.getAndSet(false)) {
                t.a("NativeAd-VideoContentView", "unregisterReceiver()");
                this.n.a(null);
                getContext().unregisterReceiver(this.n);
            }
            objB = l32.b(j03.a);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Throwable thE = l32.e(objB);
        if (thE != null) {
            boolean z2 = u.a;
            t.a("NativeAd-VideoContentView", "unregisterReceiver", thE);
        }
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f = null;
        com.vungle.ads.internal.util.d dVar = com.vungle.ads.internal.util.d.f;
        com.vungle.ads.internal.util.a.b(this.q);
        d dVar2 = this.d;
        if (dVar2 != null) {
            dVar2.l();
        }
        this.d = null;
        super.a();
    }
}
