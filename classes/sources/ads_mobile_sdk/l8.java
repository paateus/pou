package ads_mobile_sdk;

import defpackage.ja4;
import java.net.URL;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l8 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ n8 b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8(n8 n8Var, String str, r10 r10Var) {
        super(2, r10Var);
        this.b = n8Var;
        this.c = str;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new l8(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new l8(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            defpackage.dm3 dm3Var = this.b.d;
            URL url = new URL(this.c);
            this.a = 1;
            obj = dm3Var.a(url, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        ja4 ja4Var = (ja4) obj;
        if (ja4Var instanceof q01) {
            ((h81) ((q01) ja4Var).b).getClass();
        }
        return j03.a;
    }
}
