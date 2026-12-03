package com.fyber.inneractive.sdk.config;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.google.android.gms.ads.RequestConfiguration;
import com.unity3d.services.core.device.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c1 {
    public com.fyber.inneractive.sdk.cache.session.e a;
    public e b;
    public a1 e;
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;

    public final JSONArray a(UnitDisplayType unitDisplayType) throws JSONException {
        int i;
        UnitDisplayType unitDisplayType2 = unitDisplayType;
        com.fyber.inneractive.sdk.cache.session.e eVar = this.a;
        if (eVar == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            com.fyber.inneractive.sdk.cache.session.enums.c[] cVarArrValues = com.fyber.inneractive.sdk.cache.session.enums.c.values();
            int length = cVarArrValues.length;
            int i2 = 0;
            while (i2 < length) {
                com.fyber.inneractive.sdk.cache.session.enums.c cVar = cVarArrValues[i2];
                if (cVar != com.fyber.inneractive.sdk.cache.session.enums.c.NONE && (unitDisplayType2 == null || cVar.a() == unitDisplayType2)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", cVar.a().value());
                    jSONObject.put("subType", cVar.name().toLowerCase(Locale.US).contains(MimeTypes.BASE_TYPE_VIDEO) ? MimeTypes.BASE_TYPE_VIDEO : "display");
                    com.fyber.inneractive.sdk.cache.session.k kVar = (com.fyber.inneractive.sdk.cache.session.k) eVar.b.get(cVar);
                    try {
                        i = Integer.parseInt(IAConfigManager.Q.u.b.a("number_of_sessions", Integer.toString(5)));
                    } catch (Throwable unused) {
                        i = 5;
                    }
                    int i3 = i >= 0 ? i : 5;
                    if (i3 > 0 && kVar != null && kVar.size() >= i3) {
                        boolean zB = cVar.b();
                        JSONArray jSONArray2 = new JSONArray();
                        ArrayList arrayList = new ArrayList(kVar);
                        Collections.sort(arrayList, new com.fyber.inneractive.sdk.cache.session.j());
                        int size = arrayList.size();
                        int i4 = 0;
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            jSONArray2.put(((com.fyber.inneractive.sdk.cache.session.g) obj).a(false, zB));
                            i4++;
                            if (i4 >= i3) {
                                break;
                            }
                        }
                        jSONObject.put("sessionData", jSONArray2);
                        jSONArray.put(jSONObject);
                    }
                }
                i2++;
                unitDisplayType2 = unitDisplayType;
            }
        } catch (Exception unused2) {
        }
        return jSONArray;
    }

    public final void a(UnitDisplayType unitDisplayType, String str, String str2) {
        Map map = (Map) this.c.get(unitDisplayType);
        if (map == null) {
            map = new HashMap();
            this.c.put(unitDisplayType, map);
        }
        map.put(str, str2);
        a1 a1Var = this.e;
        if (a1Var == null || !this.f) {
            return;
        }
        ((com.fyber.inneractive.sdk.bidder.b) a1Var).d();
    }

    public final String a(UnitDisplayType unitDisplayType, String str) {
        Map map = (Map) this.c.get(unitDisplayType);
        return (map == null || map.get(str) == null) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : (String) map.get(str);
    }
}
