package ads_mobile_sdk;

import android.os.Bundle;
import android.os.Parcelable;
import com.google.common.base.Splitter;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import defpackage.bd3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ds1 {
    public static final ds1 a = new ds1();

    static {
        tv.o(new String[]{"true", "t", "yes", "y", "1"});
    }

    public static void a(JsonArray jsonArray, Bundle bundle, String str) {
        if (jsonArray.isEmpty()) {
            Splitter splitter = f01.a;
            f01.c("Unable to parse empty JsonArray for key: " + str, null);
            return;
        }
        JsonElement jsonElement = (JsonElement) bw.T(jsonArray);
        int i = 0;
        if (jsonElement.v()) {
            ArrayList arrayList = new ArrayList(uv.w(jsonArray, 10));
            Iterator<JsonElement> it = jsonArray.iterator();
            while (it.hasNext()) {
                JsonObject jsonObjectI = it.next().i();
                jsonObjectI.getClass();
                arrayList.add(b(jsonObjectI));
            }
            bundle.putParcelableArray(str, (Parcelable[]) arrayList.toArray(new Bundle[0]));
            return;
        }
        if (!jsonElement.w()) {
            Splitter splitter2 = f01.a;
            f01.c("Unable to parse array element type: " + jsonElement, null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(uv.w(jsonArray, 10));
        Iterator<JsonElement> it2 = jsonArray.iterator();
        while (it2.hasNext()) {
            JsonPrimitive jsonPrimitiveK = it2.next().k();
            jsonPrimitiveK.getClass();
            Object objA = a(jsonPrimitiveK);
            objA.getClass();
            arrayList2.add(objA);
        }
        if (bw.U(arrayList2) instanceof String) {
            ArrayList arrayList3 = new ArrayList(uv.w(arrayList2, 10));
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                arrayList3.add(obj.toString());
            }
            bundle.putStringArray(str, (String[]) arrayList3.toArray(new String[0]));
            return;
        }
        if (bw.U(arrayList2) instanceof Integer) {
            int size2 = arrayList2.size();
            int[] iArr = new int[size2];
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                obj2.getClass();
                iArr[i] = ((Integer) obj2).intValue();
                i++;
            }
            bundle.putIntArray(str, iArr);
            return;
        }
        if (bw.U(arrayList2) instanceof Double) {
            int size3 = arrayList2.size();
            double[] dArr = new double[size3];
            while (i < size3) {
                Object obj3 = arrayList2.get(i);
                obj3.getClass();
                dArr[i] = ((Double) obj3).doubleValue();
                i++;
            }
            bundle.putDoubleArray(str, dArr);
            return;
        }
        if (!(bw.U(arrayList2) instanceof Boolean)) {
            Splitter splitter3 = f01.a;
            f01.c("Unable to parse array element type: " + bw.U(arrayList2), null);
            return;
        }
        int size4 = arrayList2.size();
        boolean[] zArr = new boolean[size4];
        while (i < size4) {
            Object obj4 = arrayList2.get(i);
            obj4.getClass();
            zArr[i] = ((Boolean) obj4).booleanValue();
            i++;
        }
        bundle.putBooleanArray(str, zArr);
    }

    public static JsonObject b(JsonObject jsonObject, String str) {
        jsonObject.getClass();
        str.getClass();
        JsonObject jsonObjectA = a(jsonObject, str, (JsonObject) null);
        if (jsonObjectA != null) {
            return jsonObjectA;
        }
        JsonObject jsonObject2 = new JsonObject();
        jsonObject.x(str, jsonObject2);
        return jsonObject2;
    }

    public static Bundle c(JsonObject jsonObject) {
        jsonObject.getClass();
        try {
            Bundle bundle = new Bundle();
            for (String str : jsonObject.J()) {
                JsonElement jsonElementE = jsonObject.E(str);
                if (jsonElementE.w()) {
                    JsonPrimitive jsonPrimitiveK = jsonElementE.k();
                    jsonPrimitiveK.getClass();
                    str.getClass();
                    a(jsonPrimitiveK, bundle, str);
                } else if (jsonElementE.s()) {
                    JsonArray jsonArrayH = jsonElementE.h();
                    jsonArrayH.getClass();
                    str.getClass();
                    a(jsonArrayH, bundle, str);
                } else if (jsonElementE.v()) {
                    JsonObject jsonObjectI = jsonElementE.i();
                    jsonObjectI.getClass();
                    bundle.putBundle(str, b(jsonObjectI));
                }
            }
            return bundle;
        } catch (Exception e) {
            List list = bd3.a(e, "t", e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
            return null;
        }
    }

    public static JsonArray e(JsonObject jsonObject, String str) {
        str.getClass();
        if (jsonObject == null) {
            return null;
        }
        try {
            return jsonObject.F(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static long g(JsonObject jsonObject, String str) {
        str.getClass();
        if (jsonObject == null) {
            return 0L;
        }
        try {
            str.getClass();
            return jsonObject.E(str).o();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static Bundle b(JsonObject jsonObject) {
        jsonObject.getClass();
        Bundle bundleC = c(jsonObject);
        return bundleC == null ? new Bundle() : bundleC;
    }

    public static boolean a(JsonObject jsonObject) {
        jsonObject.getClass();
        return jsonObject.E("isSuccessful").d();
    }

    public static Object a(JsonPrimitive jsonPrimitive) {
        if (jsonPrimitive.B()) {
            return Boolean.valueOf(jsonPrimitive.d());
        }
        if (jsonPrimitive.D()) {
            Number numberQ = jsonPrimitive.q();
            int iIntValue = numberQ.intValue();
            double dDoubleValue = numberQ.doubleValue();
            if (iIntValue == dDoubleValue) {
                return Integer.valueOf(iIntValue);
            }
            return Double.valueOf(dDoubleValue);
        }
        if (jsonPrimitive.E()) {
            return jsonPrimitive.r();
        }
        Splitter splitter = f01.a;
        f01.c("Unexpected primitive json type: " + jsonPrimitive, null);
        return null;
    }

    public static String a(JsonObject jsonObject, String str) {
        jsonObject.getClass();
        str.getClass();
        String strR = jsonObject.E(str).r();
        strR.getClass();
        return strR;
    }

    public static boolean a(JsonElement jsonElement, List list) {
        list.getClass();
        if (jsonElement != null && !jsonElement.u() && jsonElement.w()) {
            JsonPrimitive jsonPrimitiveK = jsonElement.k();
            if (jsonPrimitiveK.B()) {
                return jsonPrimitiveK.d();
            }
            if (jsonPrimitiveK.D()) {
                return jsonPrimitiveK.o() != 0;
            }
            if (jsonPrimitiveK.E()) {
                String strR = jsonPrimitiveK.r();
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (as2.z((String) it.next(), strR, true)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static Bundle a(String str) {
        str.getClass();
        try {
            JsonObject jsonObjectI = JsonParser.c(str).i();
            jsonObjectI.getClass();
            return c(jsonObjectI);
        } catch (Exception e) {
            List list = bd3.a(e, "t", e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
            return null;
        }
    }

    public static JsonObject a(JsonElement jsonElement) {
        if (jsonElement == null) {
            return null;
        }
        try {
            return jsonElement.i();
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean a(JsonObject jsonObject, String str, boolean z) {
        str.getClass();
        if (jsonObject != null) {
            try {
                str.getClass();
                return jsonObject.E(str).d();
            } catch (Exception unused) {
            }
        }
        return z;
    }

    public static double a(JsonObject jsonObject, String str, double d) {
        str.getClass();
        if (jsonObject != null) {
            try {
                str.getClass();
                return jsonObject.E(str).e();
            } catch (Exception unused) {
            }
        }
        return d;
    }

    public static int a(JsonObject jsonObject, String str, int i) {
        str.getClass();
        if (jsonObject != null) {
            try {
                str.getClass();
                return jsonObject.E(str).g();
            } catch (Exception unused) {
            }
        }
        return i;
    }

    public static JsonObject a(JsonObject jsonObject, String str, JsonObject jsonObject2) {
        str.getClass();
        if (jsonObject == null) {
            return jsonObject2;
        }
        try {
            return jsonObject.H(str);
        } catch (Exception unused) {
            return jsonObject2;
        }
    }

    public static JsonObject a(JsonArray jsonArray, int i) {
        if (jsonArray == null || i >= jsonArray.size()) {
            return null;
        }
        try {
            return jsonArray.B(i).i();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String a(JsonObject jsonObject, String str, String str2) {
        str.getClass();
        str2.getClass();
        if (jsonObject != null) {
            try {
                str.getClass();
                String strR = jsonObject.E(str).r();
                strR.getClass();
                return strR;
            } catch (Exception unused) {
            }
        }
        return str2;
    }

    public static void a(JsonObject jsonObject, String str, JsonElement jsonElement) {
        jsonObject.getClass();
        str.getClass();
        if (jsonElement == null || jsonElement.u()) {
            return;
        }
        jsonObject.x(str, jsonElement);
    }

    public static void a(JsonPrimitive jsonPrimitive, Bundle bundle, String str) {
        if (jsonPrimitive.B()) {
            bundle.putBoolean(str, jsonPrimitive.d());
            return;
        }
        if (jsonPrimitive.D()) {
            Number numberQ = jsonPrimitive.q();
            int iIntValue = numberQ.intValue();
            double dDoubleValue = numberQ.doubleValue();
            if (iIntValue == dDoubleValue) {
                bundle.putInt(str, iIntValue);
                return;
            } else {
                bundle.putDouble(str, dDoubleValue);
                return;
            }
        }
        if (jsonPrimitive.E()) {
            bundle.putString(str, jsonPrimitive.r());
            return;
        }
        Splitter splitter = f01.a;
        f01.c("Unexpected primitive json type: " + jsonPrimitive, null);
    }
}
