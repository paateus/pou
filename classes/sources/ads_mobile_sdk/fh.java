package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fh extends vz0 implements ea4 {
    public static final int A = 29;
    public static final int A0 = 96;
    public static final int B = 31;
    public static final int B0 = 82;
    public static final int C = 32;
    public static final int C0 = 83;
    public static final int D = 33;
    public static final int D0 = 84;
    private static final fh DEFAULT_INSTANCE;
    public static final int E = 34;
    public static final int E0 = 85;
    public static final int F = 35;
    public static final int F0 = 86;
    public static final int G = 36;
    public static final int G0 = 87;
    public static final int H = 37;
    public static final int H0 = 97;
    public static final int I = 38;
    public static final int I0 = 88;
    public static final int J = 39;
    public static final int J0 = 89;
    public static final int K = 40;
    public static final int K0 = 103;
    public static final int L = 41;
    public static final int L0 = 90;
    public static final int M = 42;
    public static final int M0 = 91;
    public static final int N = 44;
    public static final int N0 = 92;
    public static final int O = 45;
    public static final int O0 = 93;
    public static final int P = 46;
    public static final int P0 = 94;
    public static final int Q = 47;
    public static final int Q0 = 98;
    public static final int R = 74;
    public static final int R0 = 99;
    public static final int S = 48;
    public static final int S0 = 100;
    public static final int T = 49;
    public static final int T0 = 101;
    public static final int U = 51;
    public static final int U0 = 102;
    public static final int V = 52;
    public static final int V0 = 104;
    public static final int W = 53;
    public static final int W0 = 105;
    public static final int X = 54;
    public static final int X0 = 21;
    public static final int Y = 55;
    public static final int Y0 = 24;
    public static final int Z = 56;
    public static final int Z0 = 26;
    public static final int a0 = 50;
    public static final int a1 = 28;
    public static final int b0 = 43;
    public static final int b1 = 30;
    public static final int c = 1;
    public static final int c0 = 57;
    public static final int c1 = 25;
    public static final int d = 2;
    public static final int d0 = 58;
    public static final int d1 = 201;
    public static final int e = 3;
    public static final int e0 = 59;
    public static final int e1 = 301;
    public static final int f = 4;
    public static final int f0 = 60;
    public static final int f1 = 302;
    public static final int g = 5;
    public static final int g0 = 61;
    public static final int g1 = 106;
    public static final int h = 6;
    public static final int h0 = 71;
    public static final int h1 = 107;
    public static final int i = 7;
    public static final int i0 = 72;
    public static final int i1 = 108;
    public static final int j = 8;
    public static final int j0 = 62;
    public static final int j1 = 109;
    public static final int k = 9;
    public static final int k0 = 63;
    public static final int k1 = 110;
    public static final int l = 10;
    public static final int l0 = 67;
    public static final int l1 = 111;
    public static final int m = 11;
    public static final int m0 = 64;
    public static final int n = 12;
    public static final int n0 = 65;
    public static final int o = 13;
    public static final int o0 = 66;
    public static final int p = 14;
    public static final int p0 = 95;
    public static final int q = 15;
    public static final int q0 = 68;
    public static final int r = 16;
    public static final int r0 = 69;
    public static final int s = 17;
    public static final int s0 = 70;
    public static final int t = 18;
    public static final int t0 = 73;
    public static final int u = 19;
    public static final int u0 = 76;
    public static final int v = 20;
    public static final int v0 = 77;
    public static final int w = 22;
    public static final int w0 = 78;
    public static final int x = 23;
    public static final int x0 = 79;
    public static final int y = 27;
    public static final int y0 = 80;
    public static final int z = 75;
    public static final int z0 = 81;
    private long actSignal_;
    private long acxSignal_;
    private long acySignal_;
    private long aczSignal_;
    private hh adAttestationSignal_;
    private long attSignal_;
    private long atvSignal_;
    private int bitField0_;
    private int bitField1_;
    private int bitField2_;
    private int bitField3_;
    private long btlSignal_;
    private long btsSignal_;
    private int debuggerStateSignal_;
    private boolean didOptOut_;
    private int encryptionMethod_;
    private long evtTime_;
    private int fallbackSignalsType_;
    private jg hwInfo_;
    private lg inputEvent_;
    private boolean iomSignal_;
    private long jbkSignal_;
    private ng keyEvent_;
    private long keyId_;
    private long lastKnownDeviceTrustworthiness_;
    private long lastKnownHumannessScore_;
    private int mpSignal_;
    private int navigationTriggerType_;
    private long netSignal_;
    private int niSignal_;
    private long ornSignal_;
    private int protoName_;
    private long psnSignal_;
    private xh rawAdAttestationSignal_;
    private long reqType_;
    private zh requestData_;
    private yg screenInfo_;
    private ah soundInfoSignal_;
    private long swzSignal_;
    private long tctSignal_;
    private long tcxSignal_;
    private long tcySignal_;
    private ch touch_;
    private long uhSignal_;
    private long uptSignal_;
    private long usgSignal_;
    private long utzSignal_;
    private long uwSignal_;
    private long vcdSignal_;
    private long visSignal_;
    private eh visibilitySignal_;
    private int activeExperimentIdsMemoizedSerializedSize = -1;
    private String osVersion_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String afmaVersion_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String stkSignal_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String intSignal_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String midSignal_ = "D";
    private String cerSignal_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String vnmSignal_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private long tcpSignal_ = -1;
    private long tcdSignal_ = -1;
    private long tcuSignal_ = -1;
    private long tcmSignal_ = -1;
    private long tcdnSignal_ = -1;
    private long tccSignal_ = -1;
    private long cpuSignal_ = -1;
    private long stkDepthSignal_ = -1;
    private String appIdSignal_ = "D";
    private String installerSignal_ = "D";
    private long timeSinceInstallMinutes_ = -1;
    private int usbConnectedSignal_ = 1000;
    private int adbEnabledSignal_ = 1000;
    private long deviceElapsedRealTimeSignal_ = -1;
    private long deviceUptimeSignal_ = -1;
    private long timeOnScreenMs_ = -1;
    private long percentAdOnScreen_ = -1;
    private long percentScreenCoveredByAd_ = -1;
    private int isNativeViewPerformclickMissing_ = 1000;
    private yh1.f previousTouches_ = vz0.k();
    private long gmscoreVersionSignal_ = -1;
    private long batteryTemperatureSignal_ = -1;
    private long processImportanceSignal_ = -1;
    private long screenStateSignal_ = -1;
    private long recentForegroundTimeSignal_ = -1;
    private long totalForegroundTimeSignal_ = -1;
    private long activityIntentSignal_ = -1;
    private long activityStackSizeSignal_ = -1;
    private String activityNameSignal_ = "D";
    private long pkgNameDetailSignal_ = -1;
    private long attitudeSignal_ = -1;
    private int proxyDetectedSignal_ = 1000;
    private int launcherActivityEnabled_ = 1000;
    private String sftnIdSignal_ = "D";
    private yh1.f resetCounters_ = vz0.k();
    private int vpnSignal_ = 1000;
    private yh1.f functionDenylistSignal_ = vz0.k();
    private String deviceModelSignal_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private long timeSinceVpnOnMs_ = -1;
    private long adeventToVpnOffMs_ = -1;
    private long impressionDurationMs_ = -1;
    private long impressionDurationHighAttentionMs_ = -1;
    private long virtualIntegrityType_ = -1;
    private String adshieldVersion_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private long lastKnownTrustDecisionLabel_ = -1;
    private long bootCountSignal_ = -1;
    private String lccSignal_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String llcSignal_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private long ratSignal_ = -1;
    private long pmSignal_ = -1;
    private String didSignal_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private int didSignalType_ = 2;
    private String didSignalAndroidAdId_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private long experimentalInt64Signal_ = -1;
    private String experimentalStringSignal_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private yh1.c activeExperimentIds_ = vz0.i();
    private long clsSignal_ = -1;
    private int isLauncherSignal_ = 1000;
    private int iosomSignal_ = 1000;
    private String sccSignal_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        fh fhVar = new fh();
        DEFAULT_INSTANCE = fhVar;
        vz0.a((Class<fh>) fh.class, fhVar);
    }

    public static zs D() {
        return (zs) DEFAULT_INSTANCE.h();
    }

    public final boolean A() {
        return (this.bitField1_ & 1048576) != 0;
    }

    public final boolean B() {
        return (this.bitField0_ & 524288) != 0;
    }

    public final boolean C() {
        return (this.bitField3_ & 64) != 0;
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i2 = iq.a[dVar.ordinal()];
        if (i2 == 1) {
            return new fh();
        }
        if (i2 == 2) {
            return new zs();
        }
        if (i2 == 3) {
            cg cgVar = cg.a;
            qh qhVar = qh.a;
            return vz0.a(DEFAULT_INSTANCE, "\u0001r\u0000\u0004\u0001\u012er\u0000\u0004\u0000\u0001\u1008\u0000\u0002\u1008\u0001\u0003\u1002\u0002\u0004\u1002\u0003\u0005\u1002\u0004\u0006\u1002\u0005\u0007\u1002\u0006\b\u1002\u0007\t\u1002\b\n\u1002\t\u000b\u1002\n\f\u1002\u000b\r\u1008\f\u000e\u1002\r\u000f\u1002\u000e\u0010\u1002\u000f\u0011\u1002\u0010\u0012\u1002\u0011\u0013\u1002\u0012\u0014\u1002\u0013\u0015\u1002`\u0016\u1002\u0014\u0017\u1002\u0015\u0018\u1008a\u0019\u1002e\u001a\u180cb\u001b\u1008\u0016\u001c\u1007c\u001d\u1008\u0018\u001e\u1008d\u001f\u1002\u0019 \u1002\u001a!\u1002\u001b\"\u1008\u001c#\u1002\u001d$\u1002\u001e%\u1002\u001f&\u1009 '\u1002!(\u1002\")\u1002#*\u1002$+\u001b,\u1002%-\u1002&.\u1008'/\u1008(0\u180c*1\u180c+2\u100923\u1002,4\u1002-5\u1002.6\u1002/7\u100208\u180c19\u10093:\u10024;\u10025<\u10026=\u10027>\u1002:?\u1002;@\u1002=A\u180c>B\u180c?C\u1008<D\u180cAE\u1009BF\u1002CG\u10028H\u10029I\u180cDJ\u1002)K\u1008\u0017L\u180cEM\u1008FN\u001bO\u180cGP\u001bQ\u1009HR\u1008JS\u1002KT\u1002LU\u1002MV\u1002NW\u1002OX\u1002QY\u1008RZ\u1009T[\u1009U\\\u1002V]\u1002W^\u180cX_\u180c@`\u1009Ia\u1002Pb\u1008Yc\u1008Zd\u1002[e\u1002\\f\u180c]g\u1002Sh\u1009^i\u1007_j'k\u1002il\u180cjm\u180ckn\u180clo\u1008m\u00c9\u1009f\u012d\u1002g\u012e\u1008h", new Object[]{"bitField0_", "bitField1_", "bitField2_", "bitField3_", "osVersion_", "afmaVersion_", "atvSignal_", "attSignal_", "btsSignal_", "btlSignal_", "acxSignal_", "acySignal_", "aczSignal_", "actSignal_", "netSignal_", "ornSignal_", "stkSignal_", "tcxSignal_", "tcySignal_", "tctSignal_", "uptSignal_", "visSignal_", "swzSignal_", "psnSignal_", "reqType_", "jbkSignal_", "usgSignal_", "didSignal_", "evtTime_", "didSignalType_", cgVar, "intSignal_", "didOptOut_", "cerSignal_", "didSignalAndroidAdId_", "uwSignal_", "uhSignal_", "utzSignal_", "vnmSignal_", "vcdSignal_", "tcpSignal_", "tcdSignal_", "adAttestationSignal_", "tcuSignal_", "tcmSignal_", "tcdnSignal_", "tccSignal_", "previousTouches_", ch.class, "cpuSignal_", "stkDepthSignal_", "appIdSignal_", "installerSignal_", "usbConnectedSignal_", qhVar, "adbEnabledSignal_", qhVar, "touch_", "deviceElapsedRealTimeSignal_", "deviceUptimeSignal_", "timeOnScreenMs_", "percentAdOnScreen_", "percentScreenCoveredByAd_", "isNativeViewPerformclickMissing_", qhVar, "visibilitySignal_", "gmscoreVersionSignal_", "batteryTemperatureSignal_", "processImportanceSignal_", "screenStateSignal_", "activityIntentSignal_", "activityStackSizeSignal_", "pkgNameDetailSignal_", "encryptionMethod_", oh.a, "protoName_", uh.a, "activityNameSignal_", "debuggerStateSignal_", yf.a, "requestData_", "attitudeSignal_", "recentForegroundTimeSignal_", "totalForegroundTimeSignal_", "proxyDetectedSignal_", qhVar, "timeSinceInstallMinutes_", "midSignal_", "launcherActivityEnabled_", qhVar, "sftnIdSignal_", "resetCounters_", wg.class, "vpnSignal_", qhVar, "functionDenylistSignal_", bg.class, "soundInfoSignal_", "deviceModelSignal_", "timeSinceVpnOnMs_", "adeventToVpnOffMs_", "impressionDurationMs_", "impressionDurationHighAttentionMs_", "lastKnownDeviceTrustworthiness_", "virtualIntegrityType_", "adshieldVersion_", "inputEvent_", "keyEvent_", "lastKnownTrustDecisionLabel_", "bootCountSignal_", "navigationTriggerType_", qg.a, "fallbackSignalsType_", eg.a, "screenInfo_", "lastKnownHumannessScore_", "lccSignal_", "llcSignal_", "ratSignal_", "pmSignal_", "niSignal_", sg.a, "keyId_", "hwInfo_", "iomSignal_", "activeExperimentIds_", "clsSignal_", "isLauncherSignal_", qhVar, "iosomSignal_", qhVar, "mpSignal_", og.a, "sccSignal_", "rawAdAttestationSignal_", "experimentalInt64Signal_", "experimentalStringSignal_"});
        }
        if (i2 == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i2 != 5) {
            return null;
        }
        return vz0.b(fh.class);
    }

    public final void b(String str) {
        Objects.requireNonNull(str);
        this.bitField1_ |= 268435456;
        this.activityNameSignal_ = str;
    }

    public final void c(String str) {
        Objects.requireNonNull(str);
        this.bitField2_ |= 262144;
        this.adshieldVersion_ = str;
    }

    public final void d(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 2;
        this.afmaVersion_ = str;
    }

    public final void e(String str) {
        Objects.requireNonNull(str);
        this.bitField1_ |= 128;
        this.appIdSignal_ = str;
    }

    public final void f(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 16777216;
        this.cerSignal_ = str;
    }

    public final void g(String str) {
        Objects.requireNonNull(str);
        this.bitField2_ |= 1024;
        this.deviceModelSignal_ = str;
    }

    public final void h(String str) {
        Objects.requireNonNull(str);
        this.bitField1_ |= 256;
        this.installerSignal_ = str;
    }

    public final void i(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 4194304;
        this.intSignal_ = str;
    }

    public final void j(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 1;
        this.osVersion_ = str;
    }

    public final void k(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 268435456;
        this.vnmSignal_ = str;
    }

    public final xh y() {
        xh xhVar = this.rawAdAttestationSignal_;
        return xhVar == null ? xh.DEFAULT_INSTANCE : xhVar;
    }

    public final long v() {
        return this.gmscoreVersionSignal_;
    }

    public final String w() {
        return this.intSignal_;
    }

    public final long x() {
        return this.psnSignal_;
    }

    public final long z() {
        return this.recentForegroundTimeSignal_;
    }

    public final void b(ch chVar) {
        Objects.requireNonNull(chVar);
        this.touch_ = chVar;
        this.bitField1_ |= 262144;
    }

    public final void a(lg lgVar) {
        Objects.requireNonNull(lgVar);
        this.inputEvent_ = lgVar;
        this.bitField2_ |= 1048576;
    }

    public final void a(xh xhVar) {
        Objects.requireNonNull(xhVar);
        this.rawAdAttestationSignal_ = xhVar;
        this.bitField3_ |= 64;
    }

    public final void a(eh ehVar) {
        Objects.requireNonNull(ehVar);
        this.visibilitySignal_ = ehVar;
        this.bitField1_ |= 524288;
    }

    public static fh a(byte[] bArr, er0 er0Var) {
        return (fh) vz0.a(DEFAULT_INSTANCE, bArr, er0Var);
    }

    public final void a(ch chVar) {
        Objects.requireNonNull(chVar);
        yh1.f fVar = this.previousTouches_;
        if (!fVar.b()) {
            this.previousTouches_ = vz0.a(fVar);
        }
        this.previousTouches_.add(chVar);
    }
}
