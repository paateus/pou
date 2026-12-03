package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.bn3;
import defpackage.ja4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c00 extends lt2 implements nm0 {
    public int a;
    public final /* synthetic */ o00 b;
    public final /* synthetic */ JsonObject c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c00(o00 o00Var, JsonObject jsonObject, r10 r10Var) {
        super(1, r10Var);
        this.b = o00Var;
        this.c = jsonObject;
    }

    public final r10 create(r10 r10Var) {
        return new c00(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj) {
        return new c00(this.b, this.c, (r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) throws ok1 {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            bn3 bn3Var = this.b.h;
            JsonObject jsonObject = this.c;
            this.a = 1;
            bn3Var.getClass();
            String string = jsonObject.toString();
            string.getClass();
            obj = ((rp0) bn3Var).a("google.afma.config.fetchAppSettings", string, (r10) this);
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
            return (JsonObject) ((q01) ja4Var).b;
        }
        if (ja4Var instanceof i01) {
            xs3.a((i01) ja4Var, false);
            return null;
        }
        defpackage.iq3.a();
        return null;
    }
}
