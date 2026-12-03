package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import defpackage.ja4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ni1 extends s10 {
    public /* synthetic */ Object a;
    public int b;
    public nh0 c;
    public final /* synthetic */ oi1 d;
    public ja4 e;
    public ResponseInfo f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni1(oi1 oi1Var, r10 r10Var) {
        super(r10Var);
        this.d = oi1Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.d.emit(null, this);
    }
}
