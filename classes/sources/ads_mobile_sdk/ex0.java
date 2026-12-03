package ads_mobile_sdk;

import android.util.Base64;
import com.google.android.gms.ads.AdSize;
import com.google.gson.JsonObject;
import defpackage.hc4;
import defpackage.le3;
import defpackage.m74;
import defpackage.md4;
import defpackage.vm3;
import defpackage.wc4;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ex0 extends yr {
    public static final long A;
    public static final int B;
    public static final List C;
    public static final JsonObject D;
    public static final JsonObject E;
    public static final JsonObject F;
    public static final JsonObject G;
    public static final JsonObject H;
    public static final JsonObject I;
    public static final JsonObject J;
    public static final long z;
    public final wc4 r;
    public final vm3 s;
    public final defpackage.jw3 t;
    public final m74 u;
    public final defpackage.cj3 v;
    public boolean w;
    public double x;
    public int y;

    static {
        le3 le3Var = new le3();
        a aVar = s80.b;
        defpackage.w80 w80Var = defpackage.w80.e;
        z = u80.s(20, w80Var);
        A = u80.s(1, w80Var);
        B = mm0.TIER_LOW.getNumber();
        C = tv.o(new String[]{"addtl_consent", "gdpr", "gdpr_consent", "gpp", "gpp_sid", "ltd", "npa", "rdp", "tfcd", "tfua", "us_privacy", "c", "correlator"});
        JsonObject jsonObject = new JsonObject();
        y11 y11Var = y11.AD_ID_INFO;
        jsonObject.z(String.valueOf(y11Var.getNumber()), 500);
        y11 y11Var2 = y11.AD_REQUEST;
        kj3 kj3Var = kj3.b;
        le3.b(le3Var, jsonObject, y11Var2, kj3Var);
        y11 y11Var3 = y11.AD_SPAM;
        kj3 kj3Var2 = kj3.e;
        le3.b(le3Var, jsonObject, y11Var3, kj3Var2);
        le3.b(le3Var, jsonObject, y11.AD_SIZE, kj3Var);
        le3.b(le3Var, jsonObject, y11.AD_TYPE, kj3Var);
        le3.b(le3Var, jsonObject, y11.APP_OPEN, kj3Var);
        le3.b(le3Var, jsonObject, y11.APP_PERMISSIONS, kj3Var);
        le3.b(le3Var, jsonObject, y11.APP_SET_ID, kj3Var);
        y11 y11Var4 = y11.AUDIO;
        kj3 kj3Var3 = kj3.d;
        le3.b(le3Var, jsonObject, y11Var4, kj3Var3);
        y11 y11Var5 = y11.BATTERY;
        le3.b(le3Var, jsonObject, y11Var5, kj3Var);
        y11 y11Var6 = y11.CLD;
        kj3 kj3Var4 = kj3.c;
        le3.b(le3Var, jsonObject, y11Var6, kj3Var4);
        y11 y11Var7 = y11.COARSE_LOCATION;
        le3.b(le3Var, jsonObject, y11Var7, kj3Var);
        le3.b(le3Var, jsonObject, y11.DEBUG_SIGNAL, kj3Var);
        le3.b(le3Var, jsonObject, y11.EXPERIMENT_IDS, kj3Var);
        le3.b(le3Var, jsonObject, y11.IN_MEMORY_SDK_CORE_DATA, kj3Var);
        le3.b(le3Var, jsonObject, y11.MEMORY, kj3Var);
        le3.b(le3Var, jsonObject, y11.OMID, kj3Var);
        le3.b(le3Var, jsonObject, y11.PACKAGE_INFO, kj3Var);
        le3.b(le3Var, jsonObject, y11.PER_APP_ID_V1, kj3Var);
        le3.b(le3Var, jsonObject, y11.PER_APP_ID_V2, kj3Var);
        le3.b(le3Var, jsonObject, y11.STATIC_DEVICE, kj3Var);
        le3.b(le3Var, jsonObject, y11.TELEPHONY, kj3Var);
        le3.b(le3Var, jsonObject, y11.CONSENT_STRINGS, kj3Var);
        le3.b(le3Var, jsonObject, y11.AD_ID_PERMISSION, kj3Var);
        le3.b(le3Var, jsonObject, y11.QUALITY, kj3Var);
        le3.b(le3Var, jsonObject, y11.REQUEST_ID, kj3Var);
        le3.b(le3Var, jsonObject, y11.SDK_ENV, kj3Var);
        le3.b(le3Var, jsonObject, y11.ADAPTER_VERSIONS, kj3Var);
        le3.b(le3Var, jsonObject, y11.RTB_SIGNAL, kj3Var2);
        le3.b(le3Var, jsonObject, y11.SESSION_ID, kj3Var);
        y11 y11Var8 = y11.TRUSTLESS_TOKEN;
        le3.b(le3Var, jsonObject, y11Var8, kj3Var);
        le3.b(le3Var, jsonObject, y11.FIREBASE_ANALYTICS, kj3Var4);
        le3.b(le3Var, jsonObject, y11.HAND_HELD, kj3Var4);
        le3.b(le3Var, jsonObject, y11.PHONE_ORIENTATION, kj3Var);
        le3.b(le3Var, jsonObject, y11.IS_DEVICE_HELD, kj3Var3);
        le3.b(le3Var, jsonObject, y11.INSPECTOR_SIGNAL, kj3Var4);
        le3.b(le3Var, jsonObject, y11.AMAZON_FIRE_AD_ID, kj3Var);
        le3.b(le3Var, jsonObject, y11.DISPLAY_COUNT, kj3Var);
        le3.b(le3Var, jsonObject, y11.CSRB_ECO_DATA, kj3Var);
        le3.b(le3Var, jsonObject, y11.PARENT_AD_CONFIG, kj3Var);
        le3.b(le3Var, jsonObject, y11.NATIVE_AD, kj3Var4);
        le3.b(le3Var, jsonObject, y11.ICON_AD, kj3Var);
        y11 y11Var9 = y11.UNDEFINED;
        le3.b(le3Var, jsonObject, y11Var9, kj3Var4);
        le3.b(le3Var, jsonObject, y11.AD_RESPONSE_ENCRYPTION_KEY, kj3Var3);
        le3.b(le3Var, jsonObject, y11.SCAR_SIGNAL_TYPE, kj3Var);
        le3.b(le3Var, jsonObject, y11.DEVICE_TIER, kj3Var);
        le3.b(le3Var, jsonObject, y11.PICTURE_IN_PICTURE_AD_REQUEST, kj3Var);
        le3.b(le3Var, jsonObject, y11.EOID, kj3Var);
        D = jsonObject;
        JsonObject jsonObject2 = new JsonObject();
        String strValueOf = String.valueOf(y11Var.getNumber());
        Boolean bool = Boolean.TRUE;
        jsonObject2.y(strValueOf, bool);
        String strValueOf2 = String.valueOf(y11Var4.getNumber());
        Boolean bool2 = Boolean.FALSE;
        jsonObject2.y(strValueOf2, bool2);
        jsonObject2.y(String.valueOf(y11Var5.getNumber()), bool2);
        jsonObject2.y(String.valueOf(y11Var7.getNumber()), bool2);
        jsonObject2.y(String.valueOf(y11Var8.getNumber()), bool2);
        jsonObject2.y(String.valueOf(y11Var9.getNumber()), bool2);
        E = jsonObject2;
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.y(String.valueOf(y11Var.getNumber()), bool);
        jsonObject3.y(String.valueOf(y11Var4.getNumber()), bool2);
        jsonObject3.y(String.valueOf(y11Var5.getNumber()), bool2);
        jsonObject3.y(String.valueOf(y11Var7.getNumber()), bool2);
        jsonObject3.y(String.valueOf(y11Var8.getNumber()), bool2);
        jsonObject3.y(String.valueOf(y11Var9.getNumber()), bool2);
        F = jsonObject3;
        JsonObject jsonObject4 = new JsonObject();
        jsonObject4.z(String.valueOf(y11Var.getNumber()), 0);
        jsonObject4.z(String.valueOf(y11Var4.getNumber()), 0);
        jsonObject4.z(String.valueOf(y11Var5.getNumber()), 0);
        jsonObject4.z(String.valueOf(y11Var7.getNumber()), 0);
        jsonObject4.z(String.valueOf(y11Var8.getNumber()), Long.valueOf(s80.y(u80.s(30, w80Var))));
        jsonObject4.z(String.valueOf(y11Var9.getNumber()), 0);
        G = jsonObject4;
        JsonObject jsonObject5 = new JsonObject();
        defpackage.w80 w80Var2 = defpackage.w80.f;
        jsonObject5.z(String.valueOf(y11Var.getNumber()), Long.valueOf(s80.y(u80.s(10, w80Var2))));
        jsonObject5.z(String.valueOf(y11Var4.getNumber()), Long.valueOf(s80.y(u80.s(30, w80Var))));
        jsonObject5.z(String.valueOf(y11Var5.getNumber()), Long.valueOf(s80.y(u80.s(5, w80Var2))));
        jsonObject5.z(String.valueOf(y11Var7.getNumber()), Long.valueOf(s80.y(u80.s(10, w80Var2))));
        jsonObject5.z(String.valueOf(y11Var8.getNumber()), Long.valueOf(s80.y(u80.s(AdSize.MEDIUM_RECTANGLE_WIDTH, w80Var))));
        jsonObject5.z(String.valueOf(y11Var9.getNumber()), 0);
        H = jsonObject5;
        JsonObject jsonObject6 = new JsonObject();
        jsonObject6.y(String.valueOf(y11Var.getNumber()), bool);
        jsonObject6.y(String.valueOf(y11Var4.getNumber()), bool2);
        jsonObject6.y(String.valueOf(y11Var5.getNumber()), bool2);
        jsonObject6.y(String.valueOf(y11Var7.getNumber()), bool2);
        jsonObject6.y(String.valueOf(y11Var8.getNumber()), bool);
        jsonObject6.y(String.valueOf(y11Var9.getNumber()), bool2);
        I = jsonObject6;
        JsonObject jsonObject7 = new JsonObject();
        jsonObject7.y(String.valueOf(y11Var.getNumber()), bool2);
        jsonObject7.y(String.valueOf(y11Var4.getNumber()), bool2);
        jsonObject7.y(String.valueOf(y11Var5.getNumber()), bool2);
        jsonObject7.y(String.valueOf(y11Var7.getNumber()), bool2);
        jsonObject7.y(String.valueOf(y11Var8.getNumber()), bool2);
        jsonObject7.y(String.valueOf(y11Var9.getNumber()), bool2);
        J = jsonObject7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex0(wc4 wc4Var, vm3 vm3Var, defpackage.jw3 jw3Var, m74 m74Var, defpackage.cj3 cj3Var, md4 md4Var) {
        super(md4Var);
        wc4Var.getClass();
        vm3Var.getClass();
        jw3Var.getClass();
        m74Var.getClass();
        cj3Var.getClass();
        md4Var.getClass();
        this.r = wc4Var;
        this.s = vm3Var;
        this.t = jw3Var;
        this.u = m74Var;
        this.v = cj3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(ex0 ex0Var, a20 a20Var, o20 o20Var, r10 r10Var) {
        bx0 bx0Var;
        if (r10Var instanceof bx0) {
            bx0Var = (bx0) r10Var;
            int i = bx0Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bx0Var.d = i - Integer.MIN_VALUE;
            } else {
                bx0Var = new bx0(ex0Var, r10Var);
            }
        }
        Object obj = bx0Var.b;
        Object objF = xz0.f();
        int i2 = bx0Var.d;
        if (i2 == 0) {
            n32.b(obj);
            md4 md4Var = ex0Var.a;
            bx0Var.a = ex0Var;
            bx0Var.d = 1;
            hr hrVar = (hr) md4Var;
            hrVar.getClass();
            Object objG = zn.g(a20Var, new sq(hrVar, o20Var, null), bx0Var);
            if (objG != xz0.f()) {
                objG = j03.a;
            }
            if (objG == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ex0Var = bx0Var.a;
            n32.b(obj);
        }
        Boolean bool = (Boolean) ((hr) ex0Var.a).a("gads:csrb:enabled", yr.b);
        ex0Var.w = bool != null ? bool.booleanValue() : true;
        Double d = (Double) ((hr) ex0Var.a).a("gads:csrb_abtest_enabled:ratio", cx0.a);
        ex0Var.x = d != null ? d.doubleValue() : 0.0d;
        Integer num = (Integer) ((hr) ex0Var.a).a("gads:csrb_break_glass_mode", dx0.a);
        ex0Var.y = num != null ? num.intValue() : 0;
        return j03.a;
    }

    public final List A() {
        List listE = sv.e("1");
        listE.getClass();
        return (List) a("gads:pact_navigation_event_to_request_channel", listE, yr.g);
    }

    public final boolean A0() {
        return ((Boolean) a("gads:restore_reduced_ua:enabled", Boolean.TRUE, yr.b)).booleanValue();
    }

    public final long B() {
        a aVar = s80.b;
        return ((s80) a("gads:banner_refresh_time:seconds", hc4.a(60, defpackage.w80.e, "gads:banner_refresh_time:seconds", "key"), yr.j)).W();
    }

    public final long B0() {
        a aVar = s80.b;
        return ((s80) a("(gads:rtb_v1_1:signal_timeout_ms", hc4.a(900, defpackage.w80.d, "(gads:rtb_v1_1:signal_timeout_ms", "key"), yr.j)).W();
    }

    public final long C() {
        return ((s80) a("gads:http_url_connection_factory:timeout_millis", s80.k(z), yr.j)).W();
    }

    public final double C0() {
        return ((Number) a("gads:rtb_timeout_multiplier", Double.valueOf(0.95d), yr.c)).doubleValue();
    }

    public final long D() {
        a aVar = s80.b;
        return ((s80) a("gads:banner_refresh_load_ad_delay:seconds", hc4.a(30, defpackage.w80.e, "gads:banner_refresh_load_ad_delay:seconds", "key"), yr.j)).W();
    }

    public final boolean D0() {
        return ((Boolean) a("gad:scar_encryption_allowlist:enabled", Boolean.FALSE, yr.b)).booleanValue();
    }

    public final boolean E() {
        return ((Boolean) a("gads:disable_network_request_tracing", Boolean.FALSE, yr.b)).booleanValue();
    }

    public final boolean E0() {
        return ((Boolean) a("gads:paw_cache:enabled", Boolean.TRUE, yr.b)).booleanValue();
    }

    public final boolean F() {
        return ((Boolean) a("gads:webview_sound_effects:disabled", Boolean.TRUE, yr.b)).booleanValue();
    }

    public final long F0() {
        a aVar = s80.b;
        return ((s80) a("gads:paw_cache:ttl_ms", hc4.a(60, defpackage.w80.e, "gads:paw_cache:ttl_ms", "key"), yr.j)).W();
    }

    public final boolean G() {
        return ((Boolean) a("gads:disable_webview_request_network_tracing", Boolean.FALSE, yr.b)).booleanValue();
    }

    public final List G0() {
        List listE = sv.e("8");
        listE.getClass();
        return (List) a("gad:scar_rtb_signal:enabled_list", listE, yr.g);
    }

    public final boolean H() {
        return ((Boolean) a("gads:ad_close_listener:enabled", Boolean.FALSE, yr.b)).booleanValue();
    }

    public final long H0() {
        a aVar = s80.b;
        return ((s80) a("gad:signal_collection_timeout_ms", hc4.a(60, defpackage.w80.e, "gad:signal_collection_timeout_ms", "key"), yr.j)).W();
    }

    public final boolean I() {
        return ((Boolean) a("gads:cct_v2_optimization:enabled", Boolean.FALSE, yr.b)).booleanValue();
    }

    public final int I0() {
        return ((Number) a("gads:maximum_query_json_cache_size", 200, yr.f)).intValue();
    }

    public final boolean J() {
        return ((Boolean) a("gads:cct_v2_connection:enabled", Boolean.FALSE, yr.b)).booleanValue();
    }

    public final long J0() {
        a aVar = s80.b;
        return ((s80) a("gads:timeout_query_json_cache:millis", hc4.a(6, defpackage.w80.g, "gads:timeout_query_json_cache:millis", "key"), yr.j)).W();
    }

    public final boolean K() {
        return ((Boolean) a("gads:csrb_abtest_exception:enabled", Boolean.FALSE, yr.b)).booleanValue();
    }

    public final long K0() {
        return ((s80) a("gads:integration_signal_timeout:ms", s80.k(s80.b.c()), yr.j)).W();
    }

    public final boolean L() {
        return ((Boolean) a("gads:enable_pclm_interaction_ping:enabled", Boolean.FALSE, yr.b)).booleanValue();
    }

    public final List L0() {
        List listE = sv.e(2);
        listE.getClass();
        return (List) a("gads:swipeable_interstitial_unsupported_s2s_request_types", listE, yr.h);
    }

    public final boolean M() {
        return ((Boolean) a("gads:post_click_lifecycle_monitoring:enabled", Boolean.FALSE, yr.b)).booleanValue();
    }

    public final boolean M0() {
        return ((Boolean) a("gads:url_encode_scar_ad_response_payload", Boolean.FALSE, yr.b)).booleanValue();
    }

    public final String N0() {
        return (String) a("pps_rg", "\\d+=([a-zA-Z0-9]+)(\\|[a-zA-Z0-9]+)*$", yr.o);
    }

    public final boolean O() {
        return ((Boolean) a("gads:enable_stop_api:enabled", Boolean.TRUE, yr.b)).booleanValue();
    }

    public final boolean O0() {
        return ((Boolean) a("gads:ad_event_value:validate_domain:enabled", Boolean.FALSE, yr.b)).booleanValue();
    }

    public final List P() {
        List listE = sv.e("2");
        listE.getClass();
        return (List) a("gad:scar_encryption:enabled_list", listE, yr.g);
    }

    public final boolean P0() {
        return ((Boolean) a("gads:viewability_activity_lifecycle:enabled", Boolean.TRUE, yr.b)).booleanValue();
    }

    public final String Q() {
        return (String) a("gads:firebase_analytics_class_name", "com.google.android.gms.measurement.api.AppMeasurementSdk", yr.o);
    }

    public final String Q0() {
        return (String) a("gads:webview_cookie_url", "https://googleads.g.doubleclick.net", yr.o);
    }

    public final String R() {
        return (String) a("gads_firebase_analytics_url_macro", "%5Bgw_fbsaeid%5D", yr.o);
    }

    public final boolean S() {
        return this.w;
    }

    public final vm3 T() {
        return this.s;
    }

    public final List U() {
        List listO = tv.o(new String[]{"2", "8"});
        listO.getClass();
        return (List) a("gad:scar_gks:enabled_list", listO, yr.g);
    }

    public final boolean X() {
        return ((Boolean) a("gads:hsdp_service_trigger_on_ad_clicked:enabled", Boolean.TRUE, yr.b)).booleanValue();
    }

    public final long Y() {
        a aVar = s80.b;
        return ((s80) a("gads:immersive_video_media_data_timeout_ms", hc4.a(5, defpackage.w80.e, "gads:immersive_video_media_data_timeout_ms", "key"), yr.j)).W();
    }

    public final boolean Z() {
        return ((Boolean) a("gads:include_ping_attempts:enabled", Boolean.TRUE, yr.b)).booleanValue();
    }

    public final boolean a0() {
        return ((Boolean) a("gads:inspector:enabled", Boolean.TRUE, yr.b)).booleanValue();
    }

    public final boolean b() {
        return ((Boolean) a("gads:inspector:s2s_enabled", Boolean.FALSE, yr.b)).booleanValue();
    }

    public final int b0() {
        return ((Number) a("gads:is_device_held:max_samples", 5, yr.f)).intValue();
    }

    public final String c() {
        return (String) a("gads:ad_manager_beta_app_id_regex", "^(\\/\\d+)~(.*)$", yr.o);
    }

    public final List c0() {
        List listO = tv.o(new String[]{"true", "t", "yes", "y", "1"});
        listO.getClass();
        return (List) a("gads:is_trueish_values", listO, yr.g);
    }

    public final String d() {
        return (String) a("gads:ad_mob_ad_unit_pattern", "^(ca-app-pub-[a-zA-Z0-9\\-]+)\\/([a-zA-Z0-9_\\-]+)(\\/.*)?$", yr.o);
    }

    public final List d0() {
        List listO = tv.o(new String[]{"com.google.ads.mediation.inmobi.InMobiMediationAdapter", "com.google.ads.mediation.imobile.IMobileMediationAdapter", "com.google.ads.mediation.nend.NendMediationAdapter", "com.google.ads.mediation.adcolony.AdColonyMediationAdapter", "com.google.ads.mediation.facebook.FacebookMediationAdapter", "com.google.ads.mediation.mopub.MoPubMediationAdapter", "com.google.ads.mediation.applovin.AppLovinMediationAdapter", "com.google.ads.mediation.tapjoy.TapjoyMediationAdapter", "com.google.ads.mediation.vungle.VungleMediationAdapter", "com.google.ads.mediation.unity.UnityMediationAdapter", "com.google.ads.mediation.chartboost.ChartboostMediationAdapter", "com.google.ads.mediation.mytarget.MyTargetMediationAdapter", "com.google.ads.mediation.maio.MaioMediationAdapter", "com.google.ads.mediation.ironsource.IronSourceMediationAdapter", "com.google.ads.mediation.fyber.FyberMediationAdapter", "com.google.ads.mediation.verizon.VerizonMediationAdapter"});
        listO.getClass();
        return (List) a("gads:logged_adapter_version_classes", listO, yr.n);
    }

    public final String e() {
        return (String) a("gads:ad_mob_app_id_regex", "^(ca-app-pub-[a-zA-Z0-9\\-]+)~(.*)$", yr.o);
    }

    public final int e0() {
        return ((Number) a("gads:maximum_number_of_ads_allowed_for_icon_ad", 5, yr.f)).intValue();
    }

    public final String f0() {
        return (String) a("gad:mraid:version", "3.0", yr.o);
    }

    public final boolean g0() {
        return ((Boolean) a("gads:nas_collect_alpha:enabled", Boolean.TRUE, yr.b)).booleanValue();
    }

    public final boolean h0() {
        return ((Boolean) a("gads:nas_collect_layout_params:enabled", Boolean.FALSE, yr.b)).booleanValue();
    }

    public final List i0() {
        List listO = tv.o(new String[]{"1.5.2", "1.4.14"});
        listO.getClass();
        return (List) a("gads:omid_instant_app_incompatible_versions", listO, yr.g);
    }

    public final String j0() {
        return (String) a("gads:omid_partner_name_prefix", "Google/", yr.o);
    }

    public final boolean k0() {
        return ((Boolean) a("gads:inspector:out_of_context_testing_request_params_enabled", Boolean.TRUE, yr.b)).booleanValue();
    }

    public final String l0() {
        return (String) a("gads:pact_active_exp_id:enabled", "[]", yr.o);
    }

    public final hj2 m0() {
        return (hj2) ((hr) this.a).l.get();
    }

    public final boolean n() {
        return ((Boolean) a("gads:ad_request_preconnect_during_signals_enabled", Boolean.FALSE, yr.b)).booleanValue();
    }

    public final Map n0() {
        defpackage.lo1 lo1VarA = xx2.a(String.valueOf(s11.CUI_NAME_SIGNAL.getNumber()), Double.valueOf(0.003d));
        defpackage.lo1 lo1VarA2 = xx2.a(String.valueOf(s11.CUI_NAME_SIGNAL_UPDATE_SIGNALS.getNumber()), Double.valueOf(3.0E-4d));
        String strValueOf = String.valueOf(s11.CUI_NAME_ADREQUEST.getNumber());
        Double dValueOf = Double.valueOf(0.1d);
        defpackage.lo1 lo1VarA3 = xx2.a(strValueOf, dValueOf);
        defpackage.lo1 lo1VarA4 = xx2.a(String.valueOf(s11.CUI_NAME_SDKINIT_SDKCORE.getNumber()), dValueOf);
        defpackage.lo1 lo1VarA5 = xx2.a(String.valueOf(s11.CUI_NAME_WEBVIEW_INITIALIZATION.getNumber()), dValueOf);
        defpackage.lo1 lo1VarA6 = xx2.a(String.valueOf(s11.CUI_NAME_WEBVIEW_LOAD.getNumber()), dValueOf);
        String strValueOf2 = String.valueOf(s11.CUI_NAME_INSTALL_REFERRER_DETAILS.getNumber());
        Double dValueOf2 = Double.valueOf(1.0d);
        Map mapL = dc1.l(new defpackage.lo1[]{lo1VarA, lo1VarA2, lo1VarA3, lo1VarA4, lo1VarA5, lo1VarA6, xx2.a(strValueOf2, dValueOf2), xx2.a(String.valueOf(s11.CUI_NAME_INSTALL_REFERRER_TASK.getNumber()), dValueOf2), xx2.a(String.valueOf(s11.CUI_NAME_POST_CLICK_LIFECYCLE_MONITORING.getNumber()), dValueOf2), xx2.a(String.valueOf(s11.CUI_NAME_HSDP_SERVICE.getNumber()), dValueOf2), xx2.a(String.valueOf(s11.CUI_NAME_AD_INSPECTOR_DISABLED.getNumber()), dValueOf2), xx2.a(String.valueOf(s11.CUI_NAME_AD_INSPECTOR_GLOBAL_ALLOWLIST_OVERRIDE.getNumber()), dValueOf2)});
        mapL.getClass();
        return (Map) a("gads:per_trace_sample_rate", mapL, yr.q);
    }

    public final String o() {
        return (String) a("gads:ad_unit_id_chars_to_escape", "<([{\\^=$!|]})?*+.>-", yr.o);
    }

    public final yp2 o0() {
        return (yp2) ((hr) this.a).m.get();
    }

    public final long p() {
        a aVar = s80.b;
        return ((s80) a("gads:adapter_initialization:timeout", hc4.a(30, defpackage.w80.e, "gads:adapter_initialization:timeout", "key"), yr.l)).W();
    }

    public final int q() {
        return ((Number) a("gads:app_event_queue_size", 20, yr.f)).intValue();
    }

    public final String r() {
        return (String) a("gads:gads:blob_encryption_public_key", "MIGdMA0GCSqGSIb3DQEBAQUAA4GLADCBhwKBgQDILejyvRuVmPUcwUTpEVaE8A_-D7bZPnTOMs91 WZ0iSLQrK0lcICNKeWom1jWNBxjw89oyra30BlZCDEu7nfGacaTmzX74wD_RJV3xh81_9l2PWr46 0J9DJcXSi4yGzJyyUYp7Q1YXam8J6DYWV6PoemmP71T2fbm9i1VQy1NFgQIBAw", yr.o);
    }

    public final String s() {
        String strEncodeToString = Base64.encodeToString(new byte[]{0, 19, -48, -88, -79}, 0);
        strEncodeToString.getClass();
        strEncodeToString.getClass();
        return (String) a("gads:blob_encryption_public_key_first_hashed_bytes", strEncodeToString, yr.o);
    }

    public final String t() {
        return (String) a("gads:blob_url_key", "blob", yr.o);
    }

    public final boolean u() {
        return ((Boolean) a("gads:clear_webview_cache:enabled", Boolean.FALSE, yr.b)).booleanValue();
    }

    public final String v() {
        return (String) a("gads:client_default_content_url_domain_suffix", "adsenseformobileapps.com", yr.o);
    }

    public final Map w() {
        return (Map) ((hr) this.a).n.get();
    }

    public final String w0() {
        return (String) a("gads:remote_capture_service_url", "https://pagead2.googlesyndication.com/pagead/ping?e=2&f=1", yr.o);
    }

    public final long x() {
        return ((s80) a("gads:cronet_init_timeout:seconds", s80.k(A), yr.l)).W();
    }

    public final boolean x0() {
        return ((Boolean) a("gads:request_throttler:enabled", Boolean.TRUE, yr.b)).booleanValue();
    }

    public final int y() {
        return ((Number) a("gads:cronet_max_redirects", 5, yr.f)).intValue();
    }

    public final long y0() {
        a aVar = s80.b;
        return ((s80) a("gads:request_throttler_retry_delay_ms", hc4.a(500, defpackage.w80.d, "gads:request_throttler_retry_delay_ms", "key"), yr.j)).W();
    }

    public final String z() {
        return (String) a("gads:sdk_csi_server", "https://csi.gstatic.com/csi", yr.o);
    }

    public final List a() {
        List listO = tv.o(new String[]{"doubleclick.net", "google.com", "googleadservices.com"});
        listO.getClass();
        return (List) a("gads:ad_event_value:trusted_domains", listO, yr.g);
    }
}
