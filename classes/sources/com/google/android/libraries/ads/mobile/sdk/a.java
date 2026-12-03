package com.google.android.libraries.ads.mobile.sdk;

import com.google.android.libraries.ads.mobile.sdk.MobileAds;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a extends s10 {
    public MobileAds.Companion t;
    public SignalRequest u;
    public /* synthetic */ Object v;
    public final /* synthetic */ MobileAds.Companion w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(MobileAds.Companion companion, r10 r10Var) {
        super(r10Var);
        this.w = companion;
    }

    public final Object invokeSuspend(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.b(null, this);
    }
}
