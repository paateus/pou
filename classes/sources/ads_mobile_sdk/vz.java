package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.initialization.ConfigLoaderRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vz extends s10 {
    public o00 a;
    public ConfigLoaderRequest b;
    public e81 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ o00 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz(o00 o00Var, r10 r10Var) {
        super(r10Var);
        this.e = o00Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a((ConfigLoaderRequest) null, (r10) this);
    }
}
