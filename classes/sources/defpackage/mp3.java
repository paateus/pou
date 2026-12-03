package defpackage;

import ads_mobile_sdk.hr3;
import ads_mobile_sdk.zr0;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class mp3 {
    public static hr3 a(JsonObject jsonObject) {
        zr0 zr0Var;
        if (jsonObject == null) {
            return null;
        }
        JsonElement jsonElementE = jsonObject.E("fill_definition");
        int iG = jsonElementE != null ? jsonElementE.g() : 0;
        zr0.b.getClass();
        zr0[] zr0VarArrValues = zr0.values();
        int length = zr0VarArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                zr0Var = null;
                break;
            }
            zr0Var = zr0VarArrValues[i];
            if (zr0Var.a == iG) {
                break;
            }
            i++;
        }
        if (zr0Var == null) {
            zr0Var = zr0.c;
        }
        zr0 zr0Var2 = zr0Var;
        if (zr0Var2 == zr0.c) {
            return null;
        }
        JsonElement jsonElementE2 = jsonObject.E("nofill_retention_time_ms");
        long jO = jsonElementE2 != null ? jsonElementE2.o() : 0L;
        JsonElement jsonElementE3 = jsonObject.E("callback_delay_ms");
        long jO2 = jsonElementE3 != null ? jsonElementE3.o() : 50L;
        JsonElement jsonElementE4 = jsonObject.E("nofills_before_throttle");
        int iG2 = jsonElementE4 != null ? jsonElementE4.g() : 0;
        JsonElement jsonElementE5 = jsonObject.E("post_throttle_nofills_before_throttle");
        Integer numValueOf = jsonElementE5 != null ? Integer.valueOf(jsonElementE5.g()) : null;
        a aVar = s80.b;
        w80 w80Var = w80.d;
        return new hr3(iG2, numValueOf, u80.t(jO, w80Var), u80.t(jO2, w80Var), zr0Var2);
    }
}
