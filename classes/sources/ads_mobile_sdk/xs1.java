package ads_mobile_sdk;

import android.webkit.WebSettings;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xs1 extends lt2 implements bn0 {
    public final /* synthetic */ r31 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ at1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs1(r31 r31Var, int i, int i2, at1 at1Var, r10 r10Var) {
        super(2, r10Var);
        this.a = r31Var;
        this.b = i;
        this.c = i2;
        this.d = at1Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new xs1(this.a, this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        this.a.a(new v14(u14.b, this.b, this.c, 8));
        WebSettings settings = this.a.getSettings();
        ex0 ex0Var = this.d.a;
        ex0Var.getClass();
        Boolean bool = Boolean.FALSE;
        ir irVar = yr.b;
        settings.setUseWideViewPort(((Boolean) ex0Var.a("gads:use_wide_viewport:enabled", bool, irVar)).booleanValue());
        WebSettings settings2 = this.a.getSettings();
        ex0 ex0Var2 = this.d.a;
        ex0Var2.getClass();
        settings2.setLoadWithOverviewMode(((Boolean) ex0Var2.a("gads:load_with_overview_mode:enabled", bool, irVar)).booleanValue());
        return j03.a;
    }
}
