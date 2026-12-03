package ads_mobile_sdk;

import android.view.View;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class re2 extends lt2 implements nm0 {
    public final /* synthetic */ ze2 a;
    public final /* synthetic */ aq1 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ tx0 d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re2(ze2 ze2Var, aq1 aq1Var, View view, tx0 tx0Var, String str, r10 r10Var) {
        super(1, r10Var);
        this.a = ze2Var;
        this.b = aq1Var;
        this.c = view;
        this.d = tx0Var;
        this.e = str;
    }

    public final r10 create(r10 r10Var) {
        return new re2(this.a, this.b, this.c, this.d, this.e, r10Var);
    }

    public final Object invoke(Object obj) {
        return create((r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        kd2 kd2Var = this.a.c;
        aq1 aq1Var = this.b;
        View view = this.c;
        tx0 tx0Var = this.d;
        String str = this.e;
        kd2Var.getClass();
        aq1Var.getClass();
        view.getClass();
        tx0Var.getClass();
        return (j03) kd2Var.f.b("AddFriendlyObstructionToJavaScriptSessionService", new tc2(aq1Var, view, tx0Var, str));
    }
}
