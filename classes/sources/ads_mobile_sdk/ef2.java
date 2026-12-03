package ads_mobile_sdk;

import android.view.View;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ef2 extends lt2 implements cn0 {
    public /* synthetic */ defpackage.lv3 a;
    public final /* synthetic */ vf2 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ tx0 d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef2(vf2 vf2Var, View view, tx0 tx0Var, String str, r10 r10Var) {
        super(3, r10Var);
        this.b = vf2Var;
        this.c = view;
        this.d = tx0Var;
        this.e = str;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ef2 ef2Var = new ef2(this.b, this.c, this.d, this.e, (r10) obj3);
        ef2Var.a = (defpackage.lv3) obj2;
        return ef2Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        defpackage.lv3 lv3Var = this.a;
        kd2 kd2Var = this.b.f;
        View view = this.c;
        tx0 tx0Var = this.d;
        String str = this.e;
        kd2Var.getClass();
        lv3Var.getClass();
        view.getClass();
        tx0Var.getClass();
        return j03.a;
    }
}
