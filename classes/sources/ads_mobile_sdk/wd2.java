package ads_mobile_sdk;

import android.view.View;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wd2 extends lt2 implements nm0 {
    public int a;
    public final /* synthetic */ je2 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ tx0 d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd2(je2 je2Var, View view, tx0 tx0Var, String str, r10 r10Var) {
        super(1, r10Var);
        this.b = je2Var;
        this.c = view;
        this.d = tx0Var;
        this.e = str;
    }

    public final r10 create(r10 r10Var) {
        return new wd2(this.b, this.c, this.d, this.e, r10Var);
    }

    public final Object invoke(Object obj) {
        return create((r10) obj).invokeSuspend(j03.a);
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
        ze2 ze2Var = this.b.g;
        View view = this.c;
        tx0 tx0Var = this.d;
        String str = this.e;
        this.a = 1;
        ze2Var.getClass();
        Object objA = ze2.a(ze2Var, view, tx0Var, str, this);
        return objA == objF ? objF : objA;
    }
}
