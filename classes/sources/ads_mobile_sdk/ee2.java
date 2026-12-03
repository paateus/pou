package ads_mobile_sdk;

import android.view.View;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ee2 extends lt2 implements nm0 {
    public final /* synthetic */ je2 a;
    public final /* synthetic */ defpackage.lv3 b;
    public final /* synthetic */ View c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee2(je2 je2Var, defpackage.lv3 lv3Var, View view, r10 r10Var) {
        super(1, r10Var);
        this.a = je2Var;
        this.b = lv3Var;
        this.c = view;
    }

    public final r10 create(r10 r10Var) {
        return new ee2(this.a, this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj) {
        return create((r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        this.a.e.a(this.b, this.c);
        return j03.a;
    }
}
