package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterInitializationConfig;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class bn extends s10 {
    public pn a;
    public AdapterInitializationConfig b;
    public /* synthetic */ Object c;
    public final /* synthetic */ pn d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(pn pnVar, r10 r10Var) {
        super(r10Var);
        this.d = pnVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.a((AdapterInitializationConfig) null, (r10) this);
    }
}
