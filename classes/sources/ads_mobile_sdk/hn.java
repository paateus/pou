package ads_mobile_sdk;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import defpackage.bd3;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hn extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ pn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn(pn pnVar, r10 r10Var) {
        super(2, r10Var);
        this.b = pnVar;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new hn(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new hn(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bb, code lost:
    
        if (r1.a(r8, r2, (r10) r7) == r0) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        JsonObject jsonObject = null;
        if (i == 0) {
            n32.b(obj);
            mh0 data = ((defpackage.n40) this.b.b.a.get()).getData();
            this.a = 1;
            obj = rh0.t(data, this);
            if (obj != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i == 2) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        jm jmVar = (jm) obj;
        if (jmVar == null) {
            return j03.a;
        }
        String strB = jmVar.B();
        strB.getClass();
        if (strB.length() == 0) {
            return j03.a;
        }
        if (jmVar.C() < 2) {
            return j03.a;
        }
        ex0 ex0Var = this.b.d;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gads:app_settings_expiry_check_on_init:enabled", Boolean.FALSE, yr.b)).booleanValue() && !this.b.a(jmVar)) {
            return j03.a;
        }
        ds1 ds1Var = ds1.a;
        try {
            Object objFromJson = new Gson().fromJson(jmVar.B(), JsonObject.class);
            objFromJson.getClass();
            jsonObject = (JsonObject) objFromJson;
        } catch (Exception e) {
            List list = bd3.a(e, "t", e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
        }
        if (jsonObject != null) {
            pn pnVar = this.b;
            this.a = 2;
        }
        return j03.a;
    }
}
