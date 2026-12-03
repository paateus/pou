package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterStatus;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.AdapterVersionData;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import defpackage.z94;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rd1 {
    public final hf a;
    public final z94 b;

    public rd1(hf hfVar, z94 z94Var) {
        hfVar.getClass();
        z94Var.getClass();
        this.a = hfVar;
        this.b = z94Var;
        tg1.a(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(rd1 rd1Var, r10 r10Var) {
        qd1 qd1Var;
        JsonArray jsonArray;
        Object objA;
        if (r10Var instanceof qd1) {
            qd1Var = (qd1) r10Var;
            int i = qd1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                qd1Var.e = i - Integer.MIN_VALUE;
            } else {
                qd1Var = new qd1(rd1Var, r10Var);
            }
        }
        Object obj = qd1Var.c;
        Object objF = xz0.f();
        int i2 = qd1Var.e;
        if (i2 == 0) {
            n32.b(obj);
            jsonArray = new JsonArray();
            hf hfVar = rd1Var.a;
            qd1Var.a = rd1Var;
            qd1Var.b = jsonArray;
            qd1Var.e = 1;
            hfVar.getClass();
            objA = hf.a(hfVar, qd1Var);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            JsonArray jsonArray2 = qd1Var.b;
            rd1 rd1Var2 = qd1Var.a;
            n32.b(obj);
            jsonArray = jsonArray2;
            rd1Var = rd1Var2;
            objA = obj;
        }
        for (Map.Entry entry : ((Map) objA).entrySet()) {
            String str = (String) entry.getKey();
            yd ydVar = (yd) entry.getValue();
            try {
                AdapterStatus adapterStatus = ydVar.a;
                AdapterVersionData adapterVersionData = ydVar.b;
                rd1Var.getClass();
                jsonArray.x(a(str, adapterStatus, adapterVersionData));
            } catch (Exception e) {
                ((as3) rd1Var.b).a("InspectorAdapterInfo.updateAdapters", (Throwable) e);
            }
        }
        return jsonArray;
    }

    public static JsonObject a(String str, AdapterStatus adapterStatus, AdapterVersionData adapterVersionData) {
        String str2;
        String str3;
        JsonObject jsonObject = new JsonObject();
        jsonObject.B("adapterClassName", str);
        String str4 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        if (adapterVersionData == null || (str2 = adapterVersionData.a) == null) {
            str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        jsonObject.B("version", str2);
        if (adapterVersionData != null && (str3 = adapterVersionData.b) != null) {
            str4 = str3;
        }
        jsonObject.B("sdkVersion", str4);
        jsonObject.z("status", Integer.valueOf(adapterStatus.getInitializationState() == AdapterStatus.InitializationState.d ? 1 : 0));
        jsonObject.B("description", adapterStatus.getDescription());
        jsonObject.z("initializationLatencyMillis", Integer.valueOf(adapterStatus.getLatency()));
        jsonObject.y("supportsInitialization", Boolean.valueOf(adapterVersionData != null));
        return jsonObject;
    }
}
