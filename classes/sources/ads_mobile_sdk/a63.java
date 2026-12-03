package ads_mobile_sdk;

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a63 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ c63 b;
    public final /* synthetic */ Uri c;
    public final /* synthetic */ i2 d;
    public final /* synthetic */ zy e;
    public final /* synthetic */ v3 f;
    public final /* synthetic */ Boolean g;
    public final /* synthetic */ ks3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a63(c63 c63Var, Uri uri, i2 i2Var, zy zyVar, v3 v3Var, Boolean bool, ks3 ks3Var, r10 r10Var) {
        super(2, r10Var);
        this.b = c63Var;
        this.c = uri;
        this.d = i2Var;
        this.e = zyVar;
        this.f = v3Var;
        this.g = bool;
        this.h = ks3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new a63(this.b, this.c, this.d, this.e, this.f, this.g, this.h, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            c63 c63Var = this.b;
            Uri uri = this.c;
            ga2 ga2Var = this.d.x0;
            ga2Var.getClass();
            ha2 ha2Var = ga2Var.a;
            a aVar = s80.b;
            long jS = u80.s(0, defpackage.w80.d);
            String str = this.e.h;
            c63 c63Var2 = this.b;
            Map mapA = c63Var2.g.a(this.c);
            v3 v3Var = this.f;
            i2 i2Var = this.d;
            Boolean bool = this.g;
            ks3 ks3Var = this.h;
            this.a = 1;
            if (c63Var.a(uri, ha2Var, 1, jS, str, mapA, v3Var, i2Var, bool, ks3Var, this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }
}
