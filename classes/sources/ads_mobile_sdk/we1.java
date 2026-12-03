package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.OnAdInspectorClosedListener;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class we1 extends lt2 implements bn0 {
    public final /* synthetic */ OnAdInspectorClosedListener a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we1(r10 r10Var, OnAdInspectorClosedListener onAdInspectorClosedListener) {
        super(2, r10Var);
        this.a = onAdInspectorClosedListener;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new we1(r10Var, this.a);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new we1((r10) obj2, this.a).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        this.a.a(if1.O);
        return j03.a;
    }
}
