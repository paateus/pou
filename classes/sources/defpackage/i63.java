package defpackage;

import android.content.pm.PackageInfo;
import android.os.Build;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import defpackage.md;
import defpackage.xp2;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class i63 {
    public static final md.b a = new md.b(WebViewFeature.VISUAL_STATE_CALLBACK, WebViewFeature.VISUAL_STATE_CALLBACK);
    public static final md.b b = new md.b(WebViewFeature.OFF_SCREEN_PRERASTER, WebViewFeature.OFF_SCREEN_PRERASTER);
    public static final md.e c = new md.e(WebViewFeature.SAFE_BROWSING_ENABLE, WebViewFeature.SAFE_BROWSING_ENABLE);
    public static final md.c d = new md.c(WebViewFeature.DISABLED_ACTION_MODE_MENU_ITEMS, WebViewFeature.DISABLED_ACTION_MODE_MENU_ITEMS);
    public static final md.f e = new md.f(WebViewFeature.START_SAFE_BROWSING, WebViewFeature.START_SAFE_BROWSING);
    public static final md.f f = new md.f(WebViewFeature.SAFE_BROWSING_WHITELIST, WebViewFeature.SAFE_BROWSING_WHITELIST);
    public static final md.f g = new md.f(WebViewFeature.SAFE_BROWSING_WHITELIST, WebViewFeature.SAFE_BROWSING_ALLOWLIST);
    public static final md.f h = new md.f(WebViewFeature.SAFE_BROWSING_ALLOWLIST, WebViewFeature.SAFE_BROWSING_WHITELIST);
    public static final md.f i = new md.f(WebViewFeature.SAFE_BROWSING_ALLOWLIST, WebViewFeature.SAFE_BROWSING_ALLOWLIST);
    public static final md.f j = new md.f(WebViewFeature.SAFE_BROWSING_PRIVACY_POLICY_URL, WebViewFeature.SAFE_BROWSING_PRIVACY_POLICY_URL);
    public static final md.c k = new md.c(WebViewFeature.SERVICE_WORKER_BASIC_USAGE, WebViewFeature.SERVICE_WORKER_BASIC_USAGE);
    public static final md.c l = new md.c(WebViewFeature.SERVICE_WORKER_CACHE_MODE, WebViewFeature.SERVICE_WORKER_CACHE_MODE);
    public static final md.c m = new md.c(WebViewFeature.SERVICE_WORKER_CONTENT_ACCESS, WebViewFeature.SERVICE_WORKER_CONTENT_ACCESS);
    public static final md.c n = new md.c(WebViewFeature.SERVICE_WORKER_FILE_ACCESS, WebViewFeature.SERVICE_WORKER_FILE_ACCESS);
    public static final md.c o = new md.c(WebViewFeature.SERVICE_WORKER_BLOCK_NETWORK_LOADS, WebViewFeature.SERVICE_WORKER_BLOCK_NETWORK_LOADS);
    public static final md.c p = new md.c(WebViewFeature.SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST, WebViewFeature.SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST);
    public static final md.b q = new md.b(WebViewFeature.RECEIVE_WEB_RESOURCE_ERROR, WebViewFeature.RECEIVE_WEB_RESOURCE_ERROR);
    public static final md.b r = new md.b(WebViewFeature.RECEIVE_HTTP_ERROR, WebViewFeature.RECEIVE_HTTP_ERROR);
    public static final md.c s = new md.c(WebViewFeature.SHOULD_OVERRIDE_WITH_REDIRECTS, WebViewFeature.SHOULD_OVERRIDE_WITH_REDIRECTS);
    public static final md.f t = new md.f(WebViewFeature.SAFE_BROWSING_HIT, WebViewFeature.SAFE_BROWSING_HIT);
    public static final md.c u = new md.c(WebViewFeature.WEB_RESOURCE_REQUEST_IS_REDIRECT, WebViewFeature.WEB_RESOURCE_REQUEST_IS_REDIRECT);
    public static final md.b v = new md.b(WebViewFeature.WEB_RESOURCE_ERROR_GET_DESCRIPTION, WebViewFeature.WEB_RESOURCE_ERROR_GET_DESCRIPTION);
    public static final md.b w = new md.b(WebViewFeature.WEB_RESOURCE_ERROR_GET_CODE, WebViewFeature.WEB_RESOURCE_ERROR_GET_CODE);
    public static final md.f x = new md.f(WebViewFeature.SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY, WebViewFeature.SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY);
    public static final md.f y = new md.f(WebViewFeature.SAFE_BROWSING_RESPONSE_PROCEED, WebViewFeature.SAFE_BROWSING_RESPONSE_PROCEED);
    public static final md.f z = new md.f(WebViewFeature.SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL, WebViewFeature.SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL);
    public static final md.b A = new md.b(WebViewFeature.WEB_MESSAGE_PORT_POST_MESSAGE, WebViewFeature.WEB_MESSAGE_PORT_POST_MESSAGE);
    public static final md.b B = new md.b(WebViewFeature.WEB_MESSAGE_PORT_CLOSE, WebViewFeature.WEB_MESSAGE_PORT_CLOSE);
    public static final md.d C = new md.d(WebViewFeature.WEB_MESSAGE_ARRAY_BUFFER, WebViewFeature.WEB_MESSAGE_ARRAY_BUFFER);
    public static final md.b D = new md.b(WebViewFeature.WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK, WebViewFeature.WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK);
    public static final md.b E = new md.b(WebViewFeature.CREATE_WEB_MESSAGE_CHANNEL, WebViewFeature.CREATE_WEB_MESSAGE_CHANNEL);
    public static final md.b F = new md.b(WebViewFeature.POST_WEB_MESSAGE, WebViewFeature.POST_WEB_MESSAGE);
    public static final md.b G = new md.b(WebViewFeature.WEB_MESSAGE_CALLBACK_ON_MESSAGE, WebViewFeature.WEB_MESSAGE_CALLBACK_ON_MESSAGE);
    public static final md.e H = new md.e(WebViewFeature.GET_WEB_VIEW_CLIENT, WebViewFeature.GET_WEB_VIEW_CLIENT);
    public static final md.e I = new md.e(WebViewFeature.GET_WEB_CHROME_CLIENT, WebViewFeature.GET_WEB_CHROME_CLIENT);
    public static final md.h J = new md.h(WebViewFeature.GET_WEB_VIEW_RENDERER, WebViewFeature.GET_WEB_VIEW_RENDERER);
    public static final md.h K = new md.h(WebViewFeature.WEB_VIEW_RENDERER_TERMINATE, WebViewFeature.WEB_VIEW_RENDERER_TERMINATE);
    public static final md.g L = new md.g(WebViewFeature.TRACING_CONTROLLER_BASIC_USAGE, WebViewFeature.TRACING_CONTROLLER_BASIC_USAGE);
    public static final xp2.b M = new xp2.b(WebViewFeature.STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX, WebViewFeature.STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX);
    public static final xp2.a N = new xp2.a(WebViewFeature.STARTUP_FEATURE_SET_DIRECTORY_BASE_PATHS, "STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH");
    public static final xp2.a O = new xp2.a(WebViewFeature.STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES, WebViewFeature.STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES);
    public static final md.h P = new md.h(WebViewFeature.WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE, WebViewFeature.WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE);
    public static final md.i Q = new a(WebViewFeature.ALGORITHMIC_DARKENING, WebViewFeature.ALGORITHMIC_DARKENING);
    public static final md.d R = new md.d(WebViewFeature.PROXY_OVERRIDE, "PROXY_OVERRIDE:3");
    public static final md.d S = new md.d(WebViewFeature.MULTI_PROCESS, "MULTI_PROCESS_QUERY");
    public static final md.h T = new md.h(WebViewFeature.FORCE_DARK, WebViewFeature.FORCE_DARK);
    public static final md.d U = new md.d(WebViewFeature.FORCE_DARK_STRATEGY, "FORCE_DARK_BEHAVIOR");
    public static final md.d V = new md.d(WebViewFeature.WEB_MESSAGE_LISTENER, WebViewFeature.WEB_MESSAGE_LISTENER);
    public static final md.d W = new md.d(WebViewFeature.DOCUMENT_START_SCRIPT, "DOCUMENT_START_SCRIPT:1");
    public static final md.d X = new md.d(WebViewFeature.PROXY_OVERRIDE_REVERSE_BYPASS, WebViewFeature.PROXY_OVERRIDE_REVERSE_BYPASS);
    public static final md.d Y = new md.d(WebViewFeature.GET_VARIATIONS_HEADER, WebViewFeature.GET_VARIATIONS_HEADER);
    public static final md.d Z = new md.d(WebViewFeature.ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY, WebViewFeature.ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY);
    public static final md.d a0 = new md.d(WebViewFeature.GET_COOKIE_INFO, WebViewFeature.GET_COOKIE_INFO);
    public static final md.d b0 = new md.d(WebViewFeature.REQUESTED_WITH_HEADER_ALLOW_LIST, WebViewFeature.REQUESTED_WITH_HEADER_ALLOW_LIST);
    public static final md.d c0 = new md.d(WebViewFeature.USER_AGENT_METADATA, WebViewFeature.USER_AGENT_METADATA);
    public static final md.d d0 = new b(WebViewFeature.USER_AGENT_METADATA_FORM_FACTORS, WebViewFeature.USER_AGENT_METADATA);
    public static final md.d e0 = new c(WebViewFeature.MULTI_PROFILE, WebViewFeature.MULTI_PROFILE);
    public static final md.d f0 = new md.d(WebViewFeature.ATTRIBUTION_REGISTRATION_BEHAVIOR, "ATTRIBUTION_BEHAVIOR");
    public static final md.d g0 = new md.d(WebViewFeature.WEBVIEW_MEDIA_INTEGRITY_API_STATUS, "WEBVIEW_INTEGRITY_API_STATUS");
    public static final md.d h0 = new md.d(WebViewFeature.MUTE_AUDIO, WebViewFeature.MUTE_AUDIO);
    public static final md.d i0 = new md.d(WebViewFeature.WEB_AUTHENTICATION, WebViewFeature.WEB_AUTHENTICATION);
    public static final md.d j0 = new md.d(WebViewFeature.SPECULATIVE_LOADING, "SPECULATIVE_LOADING");
    public static final md.d k0 = new md.d(WebViewFeature.BACK_FORWARD_CACHE, WebViewFeature.BACK_FORWARD_CACHE);
    public static final md.d l0 = new md.d(WebViewFeature.BACK_FORWARD_CACHE_SETTINGS, WebViewFeature.BACK_FORWARD_CACHE_SETTINGS);
    public static final md.d m0 = new md.d(WebViewFeature.DELETE_BROWSING_DATA, "WEB_STORAGE_DELETE_BROWSING_DATA");
    public static final md.d n0 = new d(WebViewFeature.PROFILE_URL_PREFETCH, WebViewFeature.PROFILE_URL_PREFETCH);
    public static final md.d o0 = new md.d("IMPLEMENTATION_ONLY_FEATURE", "ASYNC_WEBVIEW_STARTUP");
    public static final md.d p0 = new md.d("IMPLEMENTATION_ONLY_FEATURE", "ASYNC_WEBVIEW_STARTUP_ASYNC_STARTUP_LOCATIONS");
    public static final md.d q0 = new md.d(WebViewFeature.DEFAULT_TRAFFICSTATS_TAGGING, WebViewFeature.DEFAULT_TRAFFICSTATS_TAGGING);
    public static final md.d r0 = new md.d(WebViewFeature.PRERENDER_WITH_URL, "PRERENDER_URL_V3");
    public static final md.d s0 = new md.d(WebViewFeature.SPECULATIVE_LOADING_CONFIG, WebViewFeature.SPECULATIVE_LOADING_CONFIG);
    public static final md.d t0 = new md.d(WebViewFeature.SAVE_STATE, WebViewFeature.SAVE_STATE);
    public static final md.d u0 = new md.d(WebViewFeature.NAVIGATION_CALLBACK_BASIC, WebViewFeature.NAVIGATION_CALLBACK_BASIC);
    public static final md.d v0 = new md.d(WebViewFeature.NAVIGATION_LISTENER_V1, "WEB_VIEW_NAVIGATION_LISTENER_V1");
    public static final md.d w0 = new md.d(WebViewFeature.PROVIDER_WEAKLY_REF_WEBVIEW, WebViewFeature.PROVIDER_WEAKLY_REF_WEBVIEW);
    public static final md.d x0 = new md.d(WebViewFeature.PAYMENT_REQUEST, WebViewFeature.PAYMENT_REQUEST);
    public static final md.d y0 = new md.d(WebViewFeature.WEBVIEW_BUILDER_EXPERIMENTAL_V1, "WEBVIEW_BUILDER_V1");
    public static final md.d z0 = new md.d(WebViewFeature.COOKIE_INTERCEPT, WebViewFeature.COOKIE_INTERCEPT);
    public static final md.d A0 = new md.d(WebViewFeature.WARM_UP_RENDERER_PROCESS, WebViewFeature.WARM_UP_RENDERER_PROCESS);
    public static final md.d B0 = new md.d(WebViewFeature.ORIGIN_MATCHED_HEADERS, "EXTRA_HEADER_FOR_ORIGINS");
    public static final md.d C0 = new md.d(WebViewFeature.CUSTOM_REQUEST_HEADERS, WebViewFeature.CUSTOM_REQUEST_HEADERS);
    public static final xp2.a D0 = new xp2.a(WebViewFeature.STARTUP_FEATURE_SET_PROFILES_TO_LOAD, WebViewFeature.STARTUP_FEATURE_SET_PROFILES_TO_LOAD);
    public static final xp2.a E0 = new xp2.a(WebViewFeature.STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE, WebViewFeature.STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE);
    public static final xp2.a F0 = new xp2.a(WebViewFeature.STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2, WebViewFeature.STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2);
    public static final md.d G0 = new md.d(WebViewFeature.PRECONNECT, WebViewFeature.PRECONNECT);
    public static final md.d H0 = new md.d(WebViewFeature.ADD_QUIC_HINTS_V1, "ADD_QUIC_HINTS_V1");
    public static final md.d I0 = new md.d(WebViewFeature.HYPERLINK_CONTEXT_MENU_ITEMS, WebViewFeature.HYPERLINK_CONTEXT_MENU_ITEMS);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends md.i {
        public final Pattern d;

        public a(String str, String str2) {
            super(str, str2);
            this.d = Pattern.compile("\\A\\d+");
        }

        @Override // defpackage.md
        public boolean c() {
            boolean zC = super.c();
            if (!zC || Build.VERSION.SDK_INT >= 29) {
                return zC;
            }
            PackageInfo currentLoadedWebViewPackage = WebViewCompat.getCurrentLoadedWebViewPackage();
            if (currentLoadedWebViewPackage == null) {
                return false;
            }
            Matcher matcher = this.d.matcher(currentLoadedWebViewPackage.versionName);
            return matcher.find() && Integer.parseInt(currentLoadedWebViewPackage.versionName.substring(matcher.start(), matcher.end())) >= 105;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b extends md.d {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.md
        public boolean c() {
            PackageInfo currentLoadedWebViewPackage;
            return super.c() && (currentLoadedWebViewPackage = WebViewCompat.getCurrentLoadedWebViewPackage()) != null && co1.a(currentLoadedWebViewPackage) >= 636700000;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c extends md.d {
        public c(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.md
        public boolean c() {
            if (super.c() && WebViewFeature.a(WebViewFeature.MULTI_PROCESS)) {
                return WebViewCompat.isMultiProcessEnabled();
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d extends md.d {
        public d(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.md
        public boolean c() {
            if (WebViewFeature.a(WebViewFeature.MULTI_PROFILE)) {
                return super.c();
            }
            return false;
        }
    }

    public static UnsupportedOperationException a() {
        return new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static boolean b(String str) {
        return c(str, md.d());
    }

    public static boolean c(String str, Collection collection) {
        HashSet hashSet = new HashSet();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ky kyVar = (ky) it.next();
            if (kyVar.a().equals(str)) {
                hashSet.add(kyVar);
            }
        }
        if (hashSet.isEmpty()) {
            bg0.a("Unknown feature ", str);
            return false;
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            if (((ky) it2.next()).isSupported()) {
                return true;
            }
        }
        return false;
    }
}
