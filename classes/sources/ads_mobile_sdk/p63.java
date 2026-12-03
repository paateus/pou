package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p63 extends lt2 implements nm0 {
    public final /* synthetic */ o03 a;
    public final /* synthetic */ AdLoadCallback b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p63(o03 o03Var, AdLoadCallback adLoadCallback, r10 r10Var) {
        super(1, r10Var);
        this.a = o03Var;
        this.b = adLoadCallback;
    }

    public final r10 create(r10 r10Var) {
        return new p63(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj) {
        return new p63(this.a, this.b, (r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        this.a.a(new vn1(this.b, o63.a));
        return j03.a;
    }
}
