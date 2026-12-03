package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.OnAdInspectorClosedListener;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qe1 extends s10 {
    public if1 a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public /* synthetic */ Object g;
    public final /* synthetic */ if1 h;
    public int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe1(if1 if1Var, r10 r10Var) {
        super(r10Var);
        this.h = if1Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.g = obj;
        this.i |= Integer.MIN_VALUE;
        return if1.a(this.h, (ae1) null, (OnAdInspectorClosedListener) null, (r10) this);
    }
}
