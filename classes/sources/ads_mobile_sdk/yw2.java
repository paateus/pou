package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import defpackage.ja4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yw2 extends s10 {
    public /* synthetic */ Object a;
    public int b;
    public nh0 c;
    public final /* synthetic */ zw2 d;
    public Object e;
    public ja4 f;
    public ResponseInfo g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw2(zw2 zw2Var, r10 r10Var) {
        super(r10Var);
        this.d = zw2Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.d.emit(null, this);
    }
}
