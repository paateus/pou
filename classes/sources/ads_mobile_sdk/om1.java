package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdLoaderCallback;
import defpackage.sd4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class om1 extends s10 {
    public NativeAdLoaderCallback a;
    public /* synthetic */ Object b;
    public final /* synthetic */ pm1 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om1(pm1 pm1Var, r10 r10Var) {
        super(r10Var);
        this.c = pm1Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a((sd4) null, (r10) this);
    }
}
