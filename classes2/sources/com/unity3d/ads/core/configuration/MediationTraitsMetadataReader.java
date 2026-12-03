package com.unity3d.ads.core.configuration;

import com.unity3d.ads.core.data.model.InitializationConfigurationInternal;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.services.core.misc.JsonStorage;
import defpackage.d50;
import defpackage.es2;
import defpackage.zr2;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class MediationTraitsMetadataReader extends MetadataReader<JSONObject> {
    public static final String ASYNC_TOKEN_SIGNALS = "asyncTokenSignals";
    public static final String BOLD_SDK_ENABLED = "boldSdkEnabled";
    public static final Companion Companion = new Companion(null);
    public static final String HTTP_CLIENT_FETCH_TIMEOUT_MS = "httpClientFetchTimeoutMs";
    public static final String LAZY_STATIC_DEVICE_INFO = "lazyStaticDeviceInfo";
    public static final String MEDIATION_TRAITS = "mediation.traits.value";
    public static final String REPORT_CAPABILITIES = "reportCapabilities";
    public static final String USE_FAST_INIT = "useFastInit";
    public static final String USE_HTTP_CLIENT = "useHttpClient";
    private final SessionRepository sessionRepository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediationTraitsMetadataReader(JsonStorage jsonStorage, SessionRepository sessionRepository) {
        super(jsonStorage, MEDIATION_TRAITS);
        jsonStorage.getClass();
        sessionRepository.getClass();
        this.sessionRepository = sessionRepository;
    }

    private final String extra(String str) {
        Map<String, String> extras;
        InitializationConfigurationInternal initializationConfiguration = this.sessionRepository.getInitializationConfiguration();
        if (initializationConfiguration == null || (extras = initializationConfiguration.getExtras()) == null) {
            return null;
        }
        return extras.get(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean getBooleanTrait(String str) {
        Boolean boolZ0;
        str.getClass();
        String strExtra = extra(str);
        if (strExtra != null && (boolZ0 = es2.Z0(strExtra)) != null) {
            return boolZ0;
        }
        Object obj = getJsonStorage().get(getKey());
        if (obj == null) {
            obj = null;
        } else {
            if (!(obj instanceof JSONObject)) {
                obj = null;
            }
            if (obj == null) {
            }
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject != null) {
            if (!jSONObject.has(str)) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                return Boolean.valueOf(jSONObject.optBoolean(str));
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Long getLongTrait(String str) {
        Long lS;
        str.getClass();
        String strExtra = extra(str);
        if (strExtra != null && (lS = zr2.s(strExtra)) != null) {
            return lS;
        }
        Object obj = getJsonStorage().get(getKey());
        if (obj == null) {
            obj = null;
        } else {
            if (!(obj instanceof JSONObject)) {
                obj = null;
            }
            if (obj == null) {
            }
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject != null) {
            if (!jSONObject.has(str)) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                return Long.valueOf(jSONObject.optLong(str));
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getStringTrait(String str) {
        JSONObject jSONObject;
        str.getClass();
        String strExtra = extra(str);
        if (strExtra == null) {
            Object obj = getJsonStorage().get(getKey());
            strExtra = null;
            if (obj == null) {
                obj = null;
                jSONObject = (JSONObject) obj;
                if (jSONObject != null) {
                    if (!jSONObject.has(str)) {
                        jSONObject = null;
                    }
                    if (jSONObject != null) {
                        return jSONObject.optString(str);
                    }
                }
            } else {
                if (!(obj instanceof JSONObject)) {
                    obj = null;
                }
                if (obj == null) {
                }
                jSONObject = (JSONObject) obj;
                if (jSONObject != null) {
                }
            }
        }
        return strExtra;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        private Companion() {
        }
    }
}
