package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.VideoController;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wq3 extends lt2 implements bn0 {
    public final /* synthetic */ VideoController.VideoLifecycleCallbacks a;
    public final /* synthetic */ boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq3(VideoController.VideoLifecycleCallbacks videoLifecycleCallbacks, r10 r10Var, boolean z) {
        super(2, r10Var);
        this.a = videoLifecycleCallbacks;
        this.b = z;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new wq3(this.a, r10Var, this.b);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new wq3(this.a, (r10) obj2, this.b).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        defpackage.wx3 wx3Var = o21.f;
        zn.d(p20.a(rk1.b.plus(getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new vq3(this.a, null, this.b), 3, (Object) null);
        return j03.a;
    }
}
