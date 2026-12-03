package com.fyber.inneractive.sdk.config.remote;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.unity3d.services.core.device.MimeTypes;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e {
    public a a;
    public List b = null;
    public String c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static e a(JSONObject jSONObject) {
        a aVar;
        JSONArray jSONArray;
        int i;
        String str;
        String str2;
        String str3;
        ArrayList arrayList;
        int i2;
        String str4;
        g gVar;
        String str5 = null;
        String strOptString = jSONObject.optString("updateHash", null);
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        e eVar = new e();
        eVar.c = strOptString;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app");
        int iOptInt = jSONObjectOptJSONObject == null ? -1 : jSONObjectOptJSONObject.optInt("id", -1);
        String str6 = "isActive";
        if (iOptInt == -1) {
            aVar = null;
        } else {
            aVar = new a();
            aVar.a = String.valueOf(iOptInt);
            aVar.b = jSONObjectOptJSONObject.optString("publisherId", null);
            aVar.c = f.a(jSONObjectOptJSONObject.optJSONObject("monitor"));
            aVar.d = j.a(jSONObjectOptJSONObject.optJSONObject(MimeTypes.BASE_TYPE_VIDEO));
            aVar.e = b.a(jSONObjectOptJSONObject.optJSONObject("display"));
            aVar.f = k.a(jSONObjectOptJSONObject.optJSONObject("viewability"));
            aVar.g = jSONObjectOptJSONObject.optString("isActive", null);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("native");
            if (jSONObjectOptJSONObject2 != null) {
                UnitDisplayType.fromValue(jSONObjectOptJSONObject2.optString("unitDisplayType"));
            }
        }
        if (aVar == null) {
            return null;
        }
        eVar.a = aVar;
        ArrayList arrayList2 = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("spots");
        if (jSONArrayOptJSONArray != null) {
            int i3 = 0;
            while (i3 < jSONArrayOptJSONArray.length()) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject3 == null) {
                    jSONArray = jSONArrayOptJSONArray;
                    String str7 = str5;
                    i = i3;
                    str = str6;
                    str2 = str7;
                    str3 = str7;
                } else {
                    String strOptString2 = jSONObjectOptJSONObject3.optString("id", str5);
                    if (!TextUtils.isEmpty(strOptString2)) {
                        h hVar = new h();
                        hVar.a = strOptString2;
                        hVar.b = jSONObjectOptJSONObject3.optString(str6, str5);
                        hVar.c = b.a(jSONObjectOptJSONObject3.optJSONObject("display"));
                        hVar.d = f.a(jSONObjectOptJSONObject3.optJSONObject("monitor"));
                        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("native");
                        if (jSONObjectOptJSONObject4 != null) {
                            UnitDisplayType.fromValue(jSONObjectOptJSONObject4.optString("unitDisplayType"));
                        }
                        hVar.e = j.a(jSONObjectOptJSONObject3.optJSONObject(MimeTypes.BASE_TYPE_VIDEO));
                        hVar.f = k.a(jSONObjectOptJSONObject3.optJSONObject("viewability"));
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("units");
                        if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() == 0) {
                            jSONArray = jSONArrayOptJSONArray;
                            i = i3;
                            str = str6;
                            str2 = str5;
                            arrayList = new ArrayList();
                        } else {
                            arrayList = new ArrayList();
                            jSONArray = jSONArrayOptJSONArray;
                            int i4 = 0;
                            while (i4 < jSONArrayOptJSONArray2.length()) {
                                JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray2.optJSONObject(i4);
                                int i5 = i4;
                                if (jSONObjectOptJSONObject5 != null) {
                                    i iVar = new i();
                                    i2 = i3;
                                    str4 = str6;
                                    iVar.a = jSONObjectOptJSONObject5.optString("id", null);
                                    iVar.b = jSONObjectOptJSONObject5.optString("spotId", null);
                                    iVar.c = b.a(jSONObjectOptJSONObject5.optJSONObject("display"));
                                    iVar.d = f.a(jSONObjectOptJSONObject5.optJSONObject("monitor"));
                                    JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject("native");
                                    if (jSONObjectOptJSONObject6 == null) {
                                        gVar = null;
                                        iVar.e = gVar;
                                        iVar.f = j.a(jSONObjectOptJSONObject5.optJSONObject(MimeTypes.BASE_TYPE_VIDEO));
                                        iVar.g = k.a(jSONObjectOptJSONObject5.optJSONObject("viewability"));
                                        arrayList.add(iVar);
                                    } else {
                                        g gVar2 = new g();
                                        if (UnitDisplayType.fromValue(jSONObjectOptJSONObject6.optString("unitDisplayType")) != null) {
                                            gVar = gVar2;
                                        }
                                        iVar.e = gVar;
                                        iVar.f = j.a(jSONObjectOptJSONObject5.optJSONObject(MimeTypes.BASE_TYPE_VIDEO));
                                        iVar.g = k.a(jSONObjectOptJSONObject5.optJSONObject("viewability"));
                                        arrayList.add(iVar);
                                    }
                                } else {
                                    i2 = i3;
                                    str4 = str6;
                                }
                                i4 = i5 + 1;
                                str6 = str4;
                                i3 = i2;
                            }
                            i = i3;
                            str = str6;
                            str2 = null;
                        }
                        hVar.g = arrayList;
                        str3 = hVar;
                    }
                }
                if (str3 != null) {
                    arrayList2.add(str3);
                }
                str5 = str2;
                str6 = str;
                i3 = i + 1;
                jSONArrayOptJSONArray = jSONArray;
            }
        }
        eVar.b = arrayList2;
        return eVar;
    }
}
