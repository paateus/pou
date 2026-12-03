package com.fyber.inneractive.sdk.ignite;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public enum o {
    FAILED_TO_BIND_SERVICE("failed to bind"),
    FAILED_TO_RETRIEVE_CREDENTIALS("failed to retrieve credentials"),
    FAILED_TO_AUTHENTICATE("failed to authenticate"),
    INSTALL_TIMEOUT("install timeout"),
    WEBPAGE_NOT_LOADED_BEFORE_SHOW("webpage not loaded before show"),
    LOAD_WEBPAGE_TIMEOUT("webpage timeout"),
    NOT_CONNECTED("not connected"),
    NO_INTERNET_CONNECTION("No Internet Connection"),
    SESSION_EXPIRED("session expired"),
    DOWNLOAD_IS_CANCELLED("Download is cancelled"),
    INSTALL_STALLED("install stalled"),
    LOAD_WEBPAGE_HTTP_ERROR("webpage http error"),
    INVALID_IGNITE_PROMO_MODEL("invalid ignite promo model"),
    CREDENTIALS_ERROR("Unable to retrieve credentials for ignite request"),
    NO_PARENT_LAYOUT("no parent layout - could not resolve a foreground Activity to show the promo on"),
    IGNITE_PROMO_MANAGER_NULL("Ignite promo manager is null");

    private static final Map<String, o> CONSTANTS = new HashMap();
    private final String value;

    static {
        for (o oVar : values()) {
            CONSTANTS.put(oVar.value, oVar);
        }
    }

    o(String str) {
        this.value = str;
    }

    public final String a() {
        return this.value;
    }
}
