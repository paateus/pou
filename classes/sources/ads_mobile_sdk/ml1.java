package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.initialization.OnAdapterInitializationCompleteListener;
import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ml1 extends s10 {
    public Object a;
    public Object b;
    public a12 c;
    public ng1 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ cm1 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml1(cm1 cm1Var, r10 r10Var) {
        super(r10Var);
        this.f = cm1Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.a((OnAdapterInitializationCompleteListener) null, (r10) this);
    }
}
