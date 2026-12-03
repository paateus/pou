package defpackage;

import ads_mobile_sdk.au;
import ads_mobile_sdk.bu;
import ads_mobile_sdk.ex0;
import ads_mobile_sdk.kj3;
import ads_mobile_sdk.y11;
import ads_mobile_sdk.yr;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class xn3 {
    public static long a(ex0 ex0Var, y11 y11Var) {
        ex0Var.getClass();
        y11Var.getClass();
        ex0Var.getClass();
        JsonObject jsonObject = ex0.D;
        jsonObject.getClass();
        return b((JsonObject) ex0Var.a("gads:signal_source_timeouts_ms", jsonObject, yr.i), jsonObject, y11Var, kj3.c.a);
    }

    public static long b(JsonObject jsonObject, JsonObject jsonObject2, y11 y11Var, long j) {
        try {
            try {
                a aVar = s80.b;
                JsonElement jsonElementE = jsonObject.E(String.valueOf(y11Var.getNumber()));
                jsonElementE.getClass();
                return u80.t(jsonElementE.o(), w80.d);
            } catch (Exception unused) {
                a aVar2 = s80.b;
                JsonElement jsonElementE2 = jsonObject2.E(String.valueOf(y11Var.getNumber()));
                jsonElementE2.getClass();
                return u80.t(jsonElementE2.o(), w80.d);
            }
        } catch (Exception unused2) {
            if (au.a() == bu.a) {
                return j;
            }
            throw new Exception("No default value for signal: " + y11Var);
        }
    }

    public static boolean c(JsonObject jsonObject, JsonObject jsonObject2, y11 y11Var) {
        try {
            try {
                JsonElement jsonElementE = jsonObject.E(String.valueOf(y11Var.getNumber()));
                jsonElementE.getClass();
                return jsonElementE.d();
            } catch (Exception unused) {
                if (au.a() == bu.a) {
                    return false;
                }
                throw new Exception("No default value for signal: " + y11Var);
            }
        } catch (Exception unused2) {
            JsonElement jsonElementE2 = jsonObject2.E(String.valueOf(y11Var.getNumber()));
            jsonElementE2.getClass();
            return jsonElementE2.d();
        }
    }
}
