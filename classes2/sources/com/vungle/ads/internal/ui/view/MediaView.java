package com.vungle.ads.internal.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.i2;
import com.vungle.ads.internal.n1;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.nativead.NativeVideoListener;
import defpackage.d50;
import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class MediaView extends RelativeLayout {
    public NativeVideoListener a;
    public e b;

    public /* synthetic */ MediaView(Context context, AttributeSet attributeSet, int i, int i2, d50 d50Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final com.vungle.ads.nativead.a getVideoControl() {
        ViewParent viewParent = this.b;
        if (viewParent instanceof com.vungle.ads.nativead.a) {
            return (com.vungle.ads.nativead.a) viewParent;
        }
        return null;
    }

    public final void a(n1 n1Var) throws Throwable {
        n1Var.getClass();
        boolean zR = n1Var.r();
        e eVar = this.b;
        if (zR) {
            if (eVar == null) {
                Context context = getContext();
                context.getClass();
                m mVar = new m(context, n1Var);
                mVar.setNativeVideoListener(this.a);
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                i2 i2Var = new i2(Sdk.SDKMetric.SDKMetricType.NATIVE_PLAY_ASSET_TYPE);
                i2Var.a((Long) 1L);
                AnalyticsClient.a(analyticsClient, i2Var, n1Var.e(), 4);
                this.b = mVar;
            }
        } else if (eVar == null) {
            Context context2 = getContext();
            context2.getClass();
            e eVar2 = new e(context2, n1Var);
            AnalyticsClient analyticsClient2 = AnalyticsClient.INSTANCE;
            i2 i2Var2 = new i2(Sdk.SDKMetric.SDKMetricType.NATIVE_PLAY_ASSET_TYPE);
            i2Var2.a((Long) 2L);
            AnalyticsClient.a(analyticsClient2, i2Var2, n1Var.e(), 4);
            this.b = eVar2;
        }
        e eVar3 = this.b;
        if (eVar3 != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            eVar3.setLayoutParams(layoutParams);
            if (!vz0.a(eVar3.getParent(), this)) {
                ViewGroup viewGroup = (ViewGroup) eVar3.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(eVar3);
                }
                addView(eVar3);
            }
            Context context3 = getContext();
            context3.getClass();
            eVar3.a(context3);
        }
    }

    public final int getCurrentTime() {
        com.vungle.ads.nativead.a videoControl = getVideoControl();
        return (videoControl != null ? ((m) videoControl).getCurrentTime() : 0) / UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT;
    }

    public final int getDuration() {
        com.vungle.ads.nativead.a videoControl = getVideoControl();
        return (videoControl != null ? ((m) videoControl).getDuration() : 0) / UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT;
    }

    public final void setNativeVideoListener(NativeVideoListener nativeVideoListener) {
        nativeVideoListener.getClass();
        this.a = nativeVideoListener;
        e eVar = this.b;
        m mVar = eVar instanceof m ? (m) eVar : null;
        if (mVar == null) {
            return;
        }
        mVar.setNativeVideoListener(nativeVideoListener);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
    }

    public final void a() {
        setOnClickListener(null);
        setOnTouchListener(null);
        removeAllViews();
        e eVar = this.b;
        if (eVar != null) {
            eVar.a();
        }
        this.b = null;
    }
}
