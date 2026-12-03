package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b12 extends lt2 implements bn0 {
    public final /* synthetic */ g12 a;
    public final /* synthetic */ JsonObject b;
    public final /* synthetic */ s02 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b12(s02 s02Var, g12 g12Var, JsonObject jsonObject, r10 r10Var) {
        super(2, r10Var);
        this.a = g12Var;
        this.b = jsonObject;
        this.c = s02Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new b12(this.c, this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.ArrayList] */
    public final Object invokeSuspend(Object obj) {
        ?? L;
        JsonObject jsonObjectA;
        JsonArray jsonArrayE;
        String strA;
        String strA2;
        xz0.f();
        n32.b(obj);
        g52 g52Var = this.a.d;
        JsonObject jsonObject = this.b;
        g52Var.getClass();
        jsonObject.getClass();
        hm1 hm1Var = null;
        JsonObject jsonObjectA2 = ds1.a(jsonObject, "mute", (JsonObject) null);
        if (jsonObjectA2 == null || (jsonArrayE = ds1.e(jsonObjectA2, "reasons")) == null) {
            L = tv.l();
        } else {
            L = new ArrayList();
            Iterator<JsonElement> it = jsonArrayE.iterator();
            while (it.hasNext()) {
                try {
                    JsonObject jsonObjectI = it.next().i();
                    jsonObjectI.getClass();
                    strA = ds1.a(jsonObjectI, "reason", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                    strA2 = ds1.a(jsonObjectI, "ping_url", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                } catch (Exception unused) {
                }
                hm1 hm1Var2 = (es2.f0(strA) || es2.f0(strA2)) ? null : new hm1(strA, strA2);
                if (hm1Var2 != null) {
                    L.add(hm1Var2);
                }
            }
        }
        Iterator it2 = L.iterator();
        while (it2.hasNext()) {
            this.c.p.add((hm1) it2.next());
        }
        s02 s02Var = this.c;
        g52 g52Var2 = this.a.d;
        JsonObject jsonObject2 = this.b;
        g52Var2.getClass();
        jsonObject2.getClass();
        JsonObject jsonObjectA3 = ds1.a(jsonObject2, "mute", (JsonObject) null);
        if (jsonObjectA3 != null && (jsonObjectA = ds1.a(jsonObjectA3, "default_reason", (JsonObject) null)) != null) {
            String strA3 = ds1.a(jsonObjectA, "reason", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            String strA4 = ds1.a(jsonObjectA, "ping_url", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            if (!es2.f0(strA3) && !es2.f0(strA4)) {
                hm1Var = new hm1(strA3, strA4);
            }
        }
        s02Var.q = hm1Var;
        return j03.a;
    }
}
