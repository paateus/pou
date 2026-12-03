package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import defpackage.bd3;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wv implements defpackage.v14 {
    public final String a;
    public final String b;
    public final JsonObject c;
    public final long d;

    public wv(String str, String str2, JsonObject jsonObject, long j) {
        this.a = str;
        this.b = str2;
        this.c = jsonObject;
        this.d = j;
    }

    @Override // defpackage.v14
    public final void a(Signals signals) {
        JsonArray jsonArray;
        signals.getClass();
        String str = this.a;
        signals.i0 = str;
        signals.k0 = this.b;
        signals.l0 = this.c;
        signals.h0 = this.d;
        if (str != null) {
            ds1 ds1Var = ds1.a;
            try {
                JsonObject jsonObject = (JsonObject) new Gson().fromJson(this.a, JsonObject.class);
                jsonArray = new JsonArray();
                jsonArray.x(jsonObject);
            } catch (Exception e) {
                List list = bd3.a(e, "t", e).s;
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getName();
                }
                list.add(message);
                jsonArray = null;
            }
            signals.j0 = jsonArray;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wv)) {
            return false;
        }
        wv wvVar = (wv) obj;
        return vz0.a(this.a, wvVar.a) && vz0.a(this.b, wvVar.b) && vz0.a(this.c, wvVar.c) && this.d == wvVar.d;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        JsonObject jsonObject = this.c;
        return Long.hashCode(this.d) + ((iHashCode2 + (jsonObject != null ? jsonObject.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "CldSignal(adUnitRequestSignals=" + this.a + ", commonCldSignals=" + this.b + ", commonCldObject=" + this.c + ", timeSinceCldUpdateInMs=" + this.d + ")";
    }
}
