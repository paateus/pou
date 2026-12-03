package ads_mobile_sdk;

import android.webkit.WebResourceRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d41 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ defpackage.w24 b;
    public final /* synthetic */ g41 c;
    public final /* synthetic */ WebResourceRequest d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d41(defpackage.w24 w24Var, g41 g41Var, WebResourceRequest webResourceRequest, r10 r10Var) {
        super(2, r10Var);
        this.b = w24Var;
        this.c = g41Var;
        this.d = webResourceRequest;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new d41(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                n32.b(obj);
                return obj;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        defpackage.w24 w24Var = this.b;
        r31 r31Var = this.c.b;
        WebResourceRequest webResourceRequest = this.d;
        this.a = 1;
        Object objA = ((ry1) w24Var).a(r31Var, webResourceRequest, this);
        return objA == objF ? objF : objA;
    }
}
