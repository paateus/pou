package ads_mobile_sdk;

import androidx.webkit.Profile;
import defpackage.d74;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a14 extends lt2 implements bn0 {
    public r14 a;
    public int b;
    public final /* synthetic */ r14 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a14(r14 r14Var, r10 r10Var) {
        super(2, r10Var);
        this.c = r14Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new a14(this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new a14(this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        r14 r14Var;
        Object objF = xz0.f();
        int i = this.b;
        try {
            if (i == 0) {
                n32.b(obj);
                this.c.i.getClass();
                if (!d74.a()) {
                    xs3.a("MultiProfile is not supported", null, 6);
                    return j03.a;
                }
                String str = this.c.g() ? "GMA_WEBVIEW_PROFILE" : "Default";
                r14 r14Var2 = this.c;
                a20 a20Var = r14Var2.d;
                z04 z04Var = new z04(this.c, str, null);
                this.a = r14Var2;
                this.b = 1;
                obj = zn.g(a20Var, z04Var, this);
                if (obj == objF) {
                    return objF;
                }
                r14Var = r14Var2;
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r14Var = this.a;
                n32.b(obj);
            }
            r14Var.m = (Profile) obj;
        } catch (Throwable th) {
            xs3.a("Failed to initialize Profile: " + th.getMessage(), null, 6);
        }
        return j03.a;
    }
}
