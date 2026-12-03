package com.fyber.inneractive.sdk.serverapi.extradata;

import android.util.Base64;
import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import com.fyber.inneractive.sdk.bidder.k;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.global.features.g;
import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.config.v;
import com.fyber.inneractive.sdk.config.x;
import com.fyber.inneractive.sdk.config.y;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.network.t;
import com.fyber.inneractive.sdk.network.w;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d {
    public r f;
    public final ConcurrentHashMap a = new ConcurrentHashMap();
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final ConcurrentHashMap d = new ConcurrentHashMap();
    public final ConcurrentHashMap e = new ConcurrentHashMap();
    public int g = -1;

    public final Object a(Object obj, c cVar) throws JSONException {
        Integer num;
        int i;
        r rVar = this.f;
        if (rVar != null) {
            Boolean boolC = ((g) rVar.a(g.class)).c("enable");
            boolean zBooleanValue = boolC != null ? boolC.booleanValue() : false;
            IAlog.a("ExtraDataFeature %s", String.valueOf(zBooleanValue));
            if (zBooleanValue) {
                if (this.d.isEmpty()) {
                    return null;
                }
                for (Map.Entry entry : this.d.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (this.e.containsKey(str)) {
                        if (this.g == -1) {
                            v vVar = IAConfigManager.Q.u;
                            if (vVar == null) {
                                IAlog.b("%sGlobalConfigResolver is null, cannot resolve ExtraDataValueMaxLength", new Object[0]);
                            } else {
                                com.fyber.inneractive.sdk.config.r rVar2 = vVar.b;
                                rVar2.getClass();
                                try {
                                    i = Integer.parseInt(rVar2.a("edvml", Integer.toString(512)));
                                } catch (Throwable unused) {
                                    i = 512;
                                }
                                int i2 = i >= 1 ? i : 512;
                                this.g = i2;
                                IAlog.a("%sExtraDataValueMaxLength: %s", "UserExtraDataManager", Integer.valueOf(i2));
                            }
                        }
                        if (str2.length() > this.g) {
                            if (str != null) {
                                Set hashSet = (Set) this.a.get("value_too_long_keys");
                                if (hashSet == null) {
                                    hashSet = new HashSet();
                                }
                                hashSet.add(str);
                                this.a.put("value_too_long_keys", hashSet);
                            }
                            IAlog.a("%sCould not set extra data for key: %s, value is too long", "UserExtraDataManager", str);
                            this.d.remove(str);
                        } else {
                            if (str != null && (num = (Integer) this.e.get(str)) != null) {
                                if (num.intValue() == 1) {
                                    if (!InneractiveAdManager.isCurrentUserAChild()) {
                                        y yVar = x.a.b;
                                        if (yVar != null ? yVar.b : false) {
                                        }
                                    }
                                }
                                try {
                                    cVar.a(str, str2, obj);
                                } catch (Exception e) {
                                    IAlog.b("%sCouldn't process entry for %s. %s", "UserExtraDataManager", str, e.getMessage());
                                }
                            }
                            IAlog.a("%sCould not set extra data for key: %s, limited tracking is on", "UserExtraDataManager", str);
                            this.d.remove(str);
                        }
                    } else {
                        if (str != null) {
                            Set hashSet2 = (Set) this.a.get("unsupported_keys");
                            if (hashSet2 == null) {
                                hashSet2 = new HashSet();
                            }
                            hashSet2.add(str);
                            this.a.put("unsupported_keys", hashSet2);
                        }
                        IAlog.a("%sCould not set extra data for unsupported key: %s", "UserExtraDataManager", str);
                        this.d.remove(str);
                    }
                }
                if (!this.a.isEmpty() && this.b.compareAndSet(false, true)) {
                    HashMap map = new HashMap();
                    map.put("reason", "Publisher failed to set extra data");
                    for (Map.Entry entry2 : this.a.entrySet()) {
                        if (entry2.getValue() != null) {
                            map.put((String) entry2.getKey(), new JSONArray((Collection) new ArrayList((Collection) entry2.getValue())));
                        }
                    }
                    a(map);
                }
                if (cVar.a(obj)) {
                    return null;
                }
                return obj;
            }
        }
        IAlog.a("%sFeature is disabled, not providing extra data", "UserExtraDataManager");
        return null;
    }

    public final TokenParametersOuterClass$TokenParameters a(int i) throws JSONException {
        if (i <= 0) {
            IAlog.a("%sExtra data size limit is invalid: %s", "UserExtraDataManager", Integer.valueOf(i));
            return null;
        }
        IAlog.a("%sExtra data token size limit: %s", "UserExtraDataManager", Integer.valueOf(i));
        k kVar = (k) a(TokenParametersOuterClass$TokenParameters.newBuilder(), new a());
        if (kVar == null) {
            IAlog.a("%sExtra data token is empty", "UserExtraDataManager");
            return null;
        }
        TokenParametersOuterClass$TokenParameters tokenParametersOuterClass$TokenParameters = (TokenParametersOuterClass$TokenParameters) kVar.a();
        String strEncodeToString = Base64.encodeToString(tokenParametersOuterClass$TokenParameters.toByteArray(), 2);
        if (strEncodeToString == null) {
            return null;
        }
        int length = strEncodeToString.length();
        IAlog.a("%sExtra data token size is: %s", "UserExtraDataManager", Integer.valueOf(length));
        if (length > i) {
            IAlog.a("%sTrimming extra data from token", "UserExtraDataManager");
            if (this.c.compareAndSet(false, true)) {
                HashMap map = new HashMap();
                map.put("reason", "Token with extra data exceeded limit");
                map.put("keys", new JSONArray((Collection) this.d.keySet()));
                a(map);
            }
            return null;
        }
        IAlog.a("%sReturning extra data token", "UserExtraDataManager");
        return tokenParametersOuterClass$TokenParameters;
    }

    public static void a(HashMap map) throws JSONException {
        w wVar = new w(t.FIRST_PARTY_EXTRA_DATA_ERROR);
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            try {
                jSONObject.put(str, value);
            } catch (Exception unused) {
                IAlog.f("Got exception adding param to json object: %s, %s", str, value);
            }
        }
        wVar.f.put(jSONObject);
        wVar.a((String) null);
    }
}
