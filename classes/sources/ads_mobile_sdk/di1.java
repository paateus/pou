package ads_mobile_sdk;

import android.content.Context;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class di1 extends lt2 implements bn0 {
    public final /* synthetic */ ck1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di1(ck1 ck1Var, r10 r10Var) {
        super(2, r10Var);
        this.a = ck1Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new di1(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new di1(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        ck1 ck1Var = this.a;
        AdSize adSizeM = ck1Var.m();
        Context context = ck1Var.n.getContext();
        context.getClass();
        o53 o53Var = new o53(context, adSizeM);
        o53Var.addView(ck1Var.n);
        return o53Var;
    }
}
