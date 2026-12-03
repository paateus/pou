package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import android.os.Bundle;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.internal.common.ParentAdConfig;
import com.google.android.libraries.ads.mobile.sdk.internal.common.ParentCommonConfig;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.unity3d.services.core.device.MimeTypes;
import defpackage.m04;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class Signals {
    public static final m04 n2 = new m04();

    @SerializedName("rc_br")
    public Integer A;

    @SerializedName("vnm")
    public String A0;

    @SerializedName("disable_image_loading")
    public Boolean A1;

    @SerializedName("tag_for_child_directed_treatment")
    public int B;

    @SerializedName("dl")
    public String B0;

    @SerializedName("preferred_ad_choices_position")
    public Integer B1;

    @SerializedName("tfat")
    public Integer C;

    @SerializedName("request_id")
    public String C0;

    @SerializedName("nrwv")
    public Integer C1;

    @SerializedName("eco")
    public JsonObject D;

    @SerializedName("rtb")
    public String D0;

    @SerializedName("ibrr")
    public Boolean D1;

    @SerializedName("test_request")
    public boolean E;
    public List E0;

    @SerializedName("iconad")
    public Boolean E1;

    @SerializedName("d_imp_hdr")
    public boolean F;

    @SerializedName("gmp_app_id")
    public String F0;

    @SerializedName("picture_in_picture")
    public Boolean F1;

    @SerializedName("ppid")
    public String G;

    @SerializedName("fbs_aiid")
    public String G0;

    @SerializedName("iconad_placement")
    public Integer G1;

    @SerializedName("url")
    public String H;

    @SerializedName("fbs_aeid")
    public String H0;

    @SerializedName("iconad_faids")
    public String H1;

    @SerializedName("neighboring_content_urls")
    public Set<String> I;

    @SerializedName("apm_id_origin")
    public String I0;

    @SerializedName("correlation_id")
    public String I1;

    @SerializedName("custom_targeting")
    public Map<String, String> J;

    @SerializedName("app_wp_code")
    public String J0;

    @SerializedName("uses_media_view")
    public Boolean J1;

    @SerializedName("request_agent")
    public String K;

    @SerializedName("app_code")
    public String K0;

    @SerializedName("ins_pn")
    public String K1;

    @SerializedName("tag_for_under_age_of_consent")
    public int L;

    @SerializedName("js")
    public String L0;

    @SerializedName("ini_pn")
    public String L1;

    @SerializedName("max_ad_content_rating")
    public String M;

    @SerializedName("is_nonagon")
    public final boolean M0;

    @SerializedName("signal_type")
    public String M1;

    @SerializedName("arek")
    public String N;

    @SerializedName("is_decagon")
    public boolean N0;

    @SerializedName("scar")
    public Boolean N1;

    @SerializedName("ms")
    public String O;

    @SerializedName("extra_caps")
    public String O0;

    @SerializedName("ppt_p13n")
    public Integer O1;

    @SerializedName("ad_types")
    public final ArrayList<String> P;

    @SerializedName("target_api")
    public Integer P0;

    @SerializedName("lft")
    public Integer P1;

    @SerializedName("installed_adapter_data")
    public final Map<String, AdapterVersionData> Q;

    @SerializedName("ev")
    public String Q0;

    @SerializedName("p_signals")
    public Map<String, String> Q1;

    @SerializedName("app_switched")
    public Boolean R;

    @SerializedName("sdk_env")
    public final SdkEnvironment R0;

    @SerializedName("is_sdk_preload")
    public Boolean R1;

    @SerializedName("android_permissions")
    public final ArrayList<String> S;

    @SerializedName("cog")
    public Boolean S0;

    @SerializedName("dspct")
    public Integer S1;

    @SerializedName("pii")
    public final PersonallyIdentifiableInformation T;

    @SerializedName("coh")
    public Boolean T0;

    @SerializedName("l_signals")
    public JsonObject T1;

    @SerializedName("quality_signals")
    public QualitySignals U;

    @SerializedName("gl")
    public String U0;

    @SerializedName("holding_hand")
    public String U1;

    @SerializedName("am")
    public int V;

    @SerializedName("dgl")
    public String V0;

    @SerializedName("idh")
    public Boolean V1;

    @SerializedName("ma")
    public boolean W;

    @SerializedName("simulator")
    public Boolean W0;

    @SerializedName("phone_orientation")
    public Integer W1;

    @SerializedName("sp")
    public boolean X;

    @SerializedName("is_latchsky")
    public boolean X0;

    @SerializedName("parent_ad_config")
    public ParentAdConfig X1;

    @SerializedName("muv")
    public int Y;

    @SerializedName("hl")
    public String Y0;

    @SerializedName("m_state")
    public Map<String, String> Y1;

    @SerializedName("muv_min")
    public Integer Z;

    @SerializedName("client_hl")
    public String Z0;

    @SerializedName("max_num_ads")
    public Integer Z1;

    @SerializedName("adid_p")
    public String a;

    @SerializedName("muv_max")
    public Integer a0;

    @SerializedName("hl_list")
    public final ArrayList<String> a1;

    @SerializedName("csrb_output")
    public ClientRequestBuildingData a2;

    @SerializedName("valid_ad_sizes")
    public final ArrayList<AdSizeBundle> b;

    @SerializedName("muv_percent")
    public Double b0;

    @SerializedName("dlc")
    public String b1;

    @SerializedName("parent_common_config")
    public ParentCommonConfig b2;

    @SerializedName("is_greater_than_max_allowed_banner_size")
    public boolean c;

    @SerializedName("rm")
    public int c0;

    @SerializedName("mv")
    public String c1;

    @SerializedName("tsi")
    private Long c2;

    @SerializedName("rafmt")
    public String d;

    @SerializedName("riv")
    public int d0;

    @SerializedName("submodel")
    public String d1;

    @SerializedName("s2s_rr")
    private Integer d2;

    @SerializedName("inline_adaptive_slot")
    public Boolean e;

    @SerializedName("android_app_volume")
    public float e0;

    @SerializedName("is_bstar")
    public Boolean e1;

    @SerializedName("ic")
    private Boolean e2;

    @SerializedName("format")
    public String f;

    @SerializedName("android_app_muted")
    public boolean f0;

    @SerializedName("build_api_level")
    public Integer f1;

    @SerializedName("isi")
    public Boolean f2;

    @SerializedName("fluid")
    public String g;

    @SerializedName("device")
    public final DeviceSignals g0;

    @SerializedName("osver")
    public String g1;

    @SerializedName("max_shd_s")
    public Integer g2;

    @SerializedName("sz")
    public String h;

    @SerializedName("cldut")
    public long h0;

    @SerializedName("carrier")
    public String h1;

    @SerializedName("max_w")
    public Integer h2;

    @SerializedName("u_sd")
    public float i;

    @SerializedName("fwd_cld")
    public String i0;

    @SerializedName("cnt")
    public Integer i1;

    @SerializedName("max_h")
    public Integer i2;

    @SerializedName("sw")
    public int j;

    @SerializedName("fwd_cld_obj")
    public JsonArray j0;

    @SerializedName("gnt")
    public Integer j1;

    @SerializedName("pcr")
    public Boolean j2;

    @SerializedName("sh")
    public int k;

    @SerializedName("fwd_common_cld")
    public String k0;

    @SerializedName("pt")
    public Integer k1;

    @SerializedName("cpr")
    public Boolean k2;

    @SerializedName("u_w")
    public int l;

    @SerializedName("fwd_common_cld_obj")
    public JsonObject l0;

    @SerializedName("eid")
    public String l1;

    @SerializedName("client_eoid")
    public String l2;

    @SerializedName("u_h")
    public int m;

    @SerializedName("shared_pref")
    public Bundle m0;

    @SerializedName("support_transparent_background")
    public Boolean m1;

    @SerializedName("client_eoid_timestamp")
    public Long m2;

    @SerializedName("u_so")
    public String n;

    @SerializedName("gct")
    public String n0;

    @SerializedName("session_id")
    public String n1;

    @SerializedName("slotname")
    public String o;

    @SerializedName("de")
    public String o0;

    @SerializedName("ad_unit_quality_signals")
    public AdUnitQualitySignals o1;

    @SerializedName("rbv")
    public Boolean p;

    @SerializedName("collect_response_logs")
    public Boolean p0;

    @SerializedName("extras")
    public Bundle p1;

    @SerializedName("rbi")
    public Boolean q;

    @SerializedName("test_mode")
    public int q0;

    @SerializedName("native_version")
    public Integer q1;

    @SerializedName("start_signals_timestamp")
    public long r;

    @SerializedName("linked_device")
    public int r0;

    @SerializedName("native_templates")
    public List<String> r1;

    @SerializedName("kw")
    public ArrayList<String> s;

    @SerializedName("inspector_extras")
    public String s0;

    @SerializedName("native_custom_templates")
    public List<String> s1;

    @SerializedName("sam_l")
    public Integer t;

    @SerializedName("risd")
    public Integer t0;

    @SerializedName("enable_native_media_orientation")
    public Boolean t1;

    @SerializedName("sam_t")
    public Integer u;

    @SerializedName("omid_v")
    public String u0;

    @SerializedName("native_media_orientation")
    public String u1;

    @SerializedName("sam_r")
    public Integer v;

    @SerializedName("client_omid_v")
    public String v0;

    @SerializedName("use_custom_mute")
    public Boolean v1;

    @SerializedName("sam_b")
    public Integer w;

    @SerializedName("client_omid_p")
    public String w0;

    @SerializedName("ccg_on")
    public Boolean w1;

    @SerializedName("rc_tl")
    public Integer x;

    @SerializedName("pn")
    public String x0;

    @SerializedName("sccg_dir")
    public Integer x1;

    @SerializedName("rc_tr")
    public Integer y;

    @SerializedName("vc")
    public Integer y0;

    @SerializedName("sccg_tap")
    public Boolean y1;

    @SerializedName("rc_bl")
    public Integer z;

    @SerializedName("an")
    public String z0;

    @SerializedName(MimeTypes.BASE_TYPE_VIDEO)
    public VideoOptionsSignal z1;

    public Signals(String str, ArrayList arrayList, boolean z, String str2, Boolean bool, String str3, String str4, String str5, float f, int i, int i2, int i3, int i4, String str6, String str7, Boolean bool2, Boolean bool3, long j, ArrayList arrayList2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, int i5, Integer num9, JsonObject jsonObject, boolean z2, boolean z3, String str8, String str9, Set set, Map map, String str10, int i6, String str11, String str12, String str13, ArrayList arrayList3, Map map2, Boolean bool4, ArrayList arrayList4, PersonallyIdentifiableInformation personallyIdentifiableInformation, QualitySignals qualitySignals, int i7, boolean z4, boolean z5, int i8, Integer num10, Integer num11, Double d, int i9, int i10, float f2, boolean z6, DeviceSignals deviceSignals, long j2, String str14, JsonArray jsonArray, String str15, JsonObject jsonObject2, Bundle bundle, String str16, String str17, Boolean bool5, int i11, int i12, String str18, Integer num12, String str19, String str20, String str21, String str22, Integer num13, String str23, String str24, String str25, String str26, String str27, List list, String str28, String str29, String str30, String str31, String str32, String str33, String str34, boolean z7, boolean z8, String str35, Integer num14, String str36, SdkEnvironment sdkEnvironment, Boolean bool6, Boolean bool7, String str37, String str38, Boolean bool8, boolean z9, String str39, String str40, ArrayList arrayList5, String str41, String str42, String str43, Boolean bool9, Integer num15, String str44, String str45, Integer num16, Integer num17, Integer num18, String str46, Boolean bool10, String str47, AdUnitQualitySignals adUnitQualitySignals, Bundle bundle2, Integer num19, List list2, List list3, Boolean bool11, String str48, Boolean bool12, Boolean bool13, Integer num20, Boolean bool14, VideoOptionsSignal videoOptionsSignal, Boolean bool15, Integer num21, Integer num22, Boolean bool16, Boolean bool17, Boolean bool18, Integer num23, String str49, String str50, Boolean bool19, String str51, String str52, String str53, Boolean bool20, Integer num24, Integer num25, Map map3, Boolean bool21, Integer num26, JsonObject jsonObject3, String str54, Boolean bool22, Integer num27, ParentAdConfig parentAdConfig, Map map4, Integer num28, ClientRequestBuildingData clientRequestBuildingData, ParentCommonConfig parentCommonConfig, Long l, Integer num29, Boolean bool23, Boolean bool24, Integer num30, Integer num31, Integer num32, Boolean bool25, Boolean bool26, String str55, Long l2) {
        this.a = str;
        this.b = arrayList;
        this.c = z;
        this.d = str2;
        this.e = bool;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = f;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = i4;
        this.n = str6;
        this.o = str7;
        this.p = bool2;
        this.q = bool3;
        this.r = j;
        this.s = arrayList2;
        this.t = num;
        this.u = num2;
        this.v = num3;
        this.w = num4;
        this.x = num5;
        this.y = num6;
        this.z = num7;
        this.A = num8;
        this.B = i5;
        this.C = num9;
        this.D = jsonObject;
        this.E = z2;
        this.F = z3;
        this.G = str8;
        this.H = str9;
        this.I = set;
        this.J = map;
        this.K = str10;
        this.L = i6;
        this.M = str11;
        this.N = str12;
        this.O = str13;
        this.P = arrayList3;
        this.Q = map2;
        this.R = bool4;
        this.S = arrayList4;
        this.T = personallyIdentifiableInformation;
        this.U = qualitySignals;
        this.V = i7;
        this.W = z4;
        this.X = z5;
        this.Y = i8;
        this.Z = num10;
        this.a0 = num11;
        this.b0 = d;
        this.c0 = i9;
        this.d0 = i10;
        this.e0 = f2;
        this.f0 = z6;
        this.g0 = deviceSignals;
        this.h0 = j2;
        this.i0 = str14;
        this.j0 = jsonArray;
        this.k0 = str15;
        this.l0 = jsonObject2;
        this.m0 = bundle;
        this.n0 = str16;
        this.o0 = str17;
        this.p0 = bool5;
        this.q0 = i11;
        this.r0 = i12;
        this.s0 = str18;
        this.t0 = num12;
        this.u0 = str19;
        this.v0 = str20;
        this.w0 = str21;
        this.x0 = str22;
        this.y0 = num13;
        this.z0 = str23;
        this.A0 = str24;
        this.B0 = str25;
        this.C0 = str26;
        this.D0 = str27;
        this.E0 = list;
        this.F0 = str28;
        this.G0 = str29;
        this.H0 = str30;
        this.I0 = str31;
        this.J0 = str32;
        this.K0 = str33;
        this.L0 = str34;
        this.M0 = z7;
        this.N0 = z8;
        this.O0 = str35;
        this.P0 = num14;
        this.Q0 = str36;
        this.R0 = sdkEnvironment;
        this.S0 = bool6;
        this.T0 = bool7;
        this.U0 = str37;
        this.V0 = str38;
        this.W0 = bool8;
        this.X0 = z9;
        this.Y0 = str39;
        this.Z0 = str40;
        this.a1 = arrayList5;
        this.b1 = str41;
        this.c1 = str42;
        this.d1 = str43;
        this.e1 = bool9;
        this.f1 = num15;
        this.g1 = str44;
        this.h1 = str45;
        this.i1 = num16;
        this.j1 = num17;
        this.k1 = num18;
        this.l1 = str46;
        this.m1 = bool10;
        this.n1 = str47;
        this.o1 = adUnitQualitySignals;
        this.p1 = bundle2;
        this.q1 = num19;
        this.r1 = list2;
        this.s1 = list3;
        this.t1 = bool11;
        this.u1 = str48;
        this.v1 = bool12;
        this.w1 = bool13;
        this.x1 = num20;
        this.y1 = bool14;
        this.z1 = videoOptionsSignal;
        this.A1 = bool15;
        this.B1 = num21;
        this.C1 = num22;
        this.D1 = bool16;
        this.E1 = bool17;
        this.F1 = bool18;
        this.G1 = num23;
        this.H1 = str49;
        this.I1 = str50;
        this.J1 = bool19;
        this.K1 = str51;
        this.L1 = str52;
        this.M1 = str53;
        this.N1 = bool20;
        this.O1 = num24;
        this.P1 = num25;
        this.Q1 = map3;
        this.R1 = bool21;
        this.S1 = num26;
        this.T1 = jsonObject3;
        this.U1 = str54;
        this.V1 = bool22;
        this.W1 = num27;
        this.X1 = parentAdConfig;
        this.Y1 = map4;
        this.Z1 = num28;
        this.a2 = clientRequestBuildingData;
        this.b2 = parentCommonConfig;
        this.c2 = l;
        this.d2 = num29;
        this.e2 = bool23;
        this.f2 = bool24;
        this.g2 = num30;
        this.h2 = num31;
        this.i2 = num32;
        this.j2 = bool25;
        this.k2 = bool26;
        this.l2 = str55;
        this.m2 = l2;
    }

    public final List a() {
        return this.E0;
    }

    public final void b(Long l) {
        this.c2 = l;
    }

    public final void c(List list) {
        this.E0 = list;
    }

    public final void d() {
        this.e2 = Boolean.TRUE;
    }

    public final void e() {
        this.d2 = 1;
    }

    public /* synthetic */ Signals() {
        this("0", new ArrayList(), false, null, null, null, null, null, 0.0f, 0, 0, 0, 0, null, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, null, null, 0L, null, null, null, null, null, null, null, null, null, 0, null, null, false, false, null, null, null, null, null, 0, null, null, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, new ArrayList(), new LinkedHashMap(), null, new ArrayList(), new PersonallyIdentifiableInformation(0), null, 0, false, false, 0, null, null, null, 0, 0, 0.0f, false, new DeviceSignals(0), 0L, null, null, null, null, new Bundle(), null, null, null, 0, 0, null, null, null, null, null, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, null, null, null, null, null, null, null, null, null, null, null, null, null, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, false, true, null, null, null, new SdkEnvironment(0), null, null, null, null, null, false, null, null, new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
