package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hd1 extends s10 {
    public md1 a;
    public ResponseInfo b;
    public ng1 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ md1 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd1(md1 md1Var, r10 r10Var) {
        super(r10Var);
        this.e = md1Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return md1.a(this.e, (ResponseInfo) null, (r10) this);
    }
}
