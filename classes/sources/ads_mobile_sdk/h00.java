package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h00 extends s10 {
    public /* synthetic */ Object a;
    public final /* synthetic */ o00 b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h00(o00 o00Var, r10 r10Var) {
        super(r10Var);
        this.b = o00Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return o00.a(this.b, (BaseRequest) null, (r10) this);
    }
}
