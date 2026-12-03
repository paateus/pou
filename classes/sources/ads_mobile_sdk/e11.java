package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e11 extends vz0 implements ea4 {
    public static final int A = 16;
    public static final int B = 17;
    public static final int C = 18;
    public static final int D = 19;
    private static final e11 DEFAULT_INSTANCE;
    public static final int E = 20;
    public static final int F = 21;
    public static final int G = 22;
    public static final int H = 23;
    public static final int I = 24;
    public static final int J = 25;
    public static final int K = 26;
    public static final int L = 27;
    public static final int M = 28;
    public static final int N = 29;
    public static final int O = 30;
    public static final int P = 31;
    public static final int Q = 40;
    public static final int R = 42;
    public static final int S = 43;
    public static final int T = 44;
    public static final int U = 45;
    public static final int V = 46;
    public static final int W = 47;
    public static final int X = 48;
    public static final int Y = 49;
    public static final int Z = 50;
    public static final int a0 = 51;
    private static final yh1.d.a activeCuiStack_converter_ = new rs();
    public static final int b0 = 52;
    public static final int c = 1;
    public static final int c0 = 53;
    public static final int d = 2;
    public static final int d0 = 54;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    public static final int i = 7;
    public static final int j = 8;
    public static final int k = 9;
    public static final int l = 41;
    public static final int m = 10;
    public static final int n = 32;
    public static final int o = 11;
    public static final int p = 12;
    public static final int q = 13;
    public static final int r = 14;
    public static final int s = 33;
    public static final int t = 34;
    public static final int u = 35;
    public static final int v = 36;
    public static final int w = 37;
    public static final int x = 38;
    public static final int y = 39;
    public static final int z = 15;
    private int activeCuiStackMemoizedSerializedSize;
    private int activeCui_;
    private long availableMemoryBytes_;
    private int bitField0_;
    private lv chromeVariations_;
    private d11 deobfuscatedStacktrace_;
    private int deviceAdvertisedMemTier_;
    private long deviceAdvertisedMemorySize_;
    private int deviceAvailableMemoryTier_;
    private int deviceAvailableProcessorTier_;
    private int displayHeight_;
    private int displayWidth_;
    private int format_;
    private long gmsCoreVersion_;
    private int liveWebviewCount_;
    private boolean lowMemory_;
    private int mediationChainLength_;
    private int networkType_;
    private int orientation_;
    private int os_;
    private long samplingDenominator_;
    private int targetVersion_;
    private long thresholdMemoryBytes_;
    private long timeMsec_;
    private int totalCpu_;
    private long totalMemoryBytes_;
    private boolean trapped_;
    private int experimentIdMemoizedSerializedSize = -1;
    private String name_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String exceptionClass_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String topException_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String stacktrace_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String sdkVersion_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String afmaVersion_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String webViewVersion_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String appName_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String appVersionName_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String appId_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String osVersion_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String deviceModel_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String country_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private yh1.e experimentId_ = vz0.j();
    private String sessionId_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String requestId_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String adId_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String backendQueryId_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String gwsQueryId_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String mediationAdapter_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String mediationAdapterVersion_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String plugin_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String stackTraceHash_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String requestAgent_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String unityEditorVersion_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private yh1.f loadedAdsStats_ = vz0.k();
    private yh1.f showingAdsStats_ = vz0.k();
    private yh1.c activeCuiStack_ = vz0.i();
    private String adUnitId_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        e11 e11Var = new e11();
        DEFAULT_INSTANCE = e11Var;
        vz0.a((Class<e11>) e11.class, e11Var);
    }

    public static k1 w() {
        return (k1) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i2 = kt.a[dVar.ordinal()];
        if (i2 == 1) {
            return new e11();
        }
        if (i2 == 2) {
            return new k1();
        }
        if (i2 == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u00046\u0000\u0001\u000166\u0000\u0004\u0000\u0001\u0002\u0002\u0007\u0003\u0208\u0004\u0208\u0005\u0208\u0006\u0208\u0007\f\b\u0208\t\u0208\n\u0208\u000b\u0208\f\u0208\r\u0004\u000e\u0208\u000f\u0208\u0010%\u0011\f\u0012\u0004\u0013\u0002\u0014\f\u0015\u0208\u0016\u0208\u0017\u0208\u0018\u0208\u0019\u0208\u001a\u0208\u001b\u0208\u001c\u0208\u001d\u0002\u001e\u0208\u001f\u1009\u0000 \u0208!\u0004\"\u0004#\u0004$\u0002%\u0002&\u0002'\u0007(\u1009\u0001)\u0208*\u0208+\u0208,\u0004-\u001b.\u001b/\f0\f1\f2,3\u00044\u02085\f6\u0002", new Object[]{"bitField0_", "timeMsec_", "trapped_", "name_", "exceptionClass_", "topException_", "stacktrace_", "os_", "sdkVersion_", "afmaVersion_", "appName_", "appId_", "osVersion_", "targetVersion_", "deviceModel_", "country_", "experimentId_", "orientation_", "networkType_", "gmsCoreVersion_", "format_", "sessionId_", "requestId_", "adId_", "backendQueryId_", "gwsQueryId_", "mediationAdapter_", "mediationAdapterVersion_", "plugin_", "samplingDenominator_", "stackTraceHash_", "deobfuscatedStacktrace_", "appVersionName_", "displayWidth_", "displayHeight_", "totalCpu_", "totalMemoryBytes_", "availableMemoryBytes_", "thresholdMemoryBytes_", "lowMemory_", "chromeVariations_", "webViewVersion_", "requestAgent_", "unityEditorVersion_", "liveWebviewCount_", "loadedAdsStats_", a11.class, "showingAdsStats_", a11.class, "deviceAdvertisedMemTier_", "deviceAvailableProcessorTier_", "activeCui_", "activeCuiStack_", "mediationChainLength_", "adUnitId_", "deviceAvailableMemoryTier_", "deviceAdvertisedMemorySize_"});
        }
        if (i2 == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i2 != 5) {
            return null;
        }
        return vz0.b(e11.class);
    }

    public final void b(a11 a11Var) {
        Objects.requireNonNull(a11Var);
        yh1.f fVar = this.showingAdsStats_;
        if (!fVar.b()) {
            this.showingAdsStats_ = vz0.a(fVar);
        }
        this.showingAdsStats_.add(a11Var);
    }

    public final void c(String str) {
        Objects.requireNonNull(str);
        this.adUnitId_ = str;
    }

    public final void d(String str) {
        Objects.requireNonNull(str);
        this.afmaVersion_ = str;
    }

    public final void e(String str) {
        this.appId_ = str;
    }

    public final void f(String str) {
        Objects.requireNonNull(str);
        this.appName_ = str;
    }

    public final void g(String str) {
        this.appVersionName_ = str;
    }

    public final void h(String str) {
        Objects.requireNonNull(str);
        this.backendQueryId_ = str;
    }

    public final void i(String str) {
        Objects.requireNonNull(str);
        this.country_ = str;
    }

    public final void j(String str) {
        Objects.requireNonNull(str);
        this.deviceModel_ = str;
    }

    public final void k(String str) {
        this.exceptionClass_ = str;
    }

    public final void l(String str) {
        Objects.requireNonNull(str);
        this.gwsQueryId_ = str;
    }

    public final void m(String str) {
        Objects.requireNonNull(str);
        this.mediationAdapter_ = str;
    }

    public final void n(String str) {
        Objects.requireNonNull(str);
        this.mediationAdapterVersion_ = str;
    }

    public final void o(String str) {
        Objects.requireNonNull(str);
        this.name_ = str;
    }

    public final void p(String str) {
        Objects.requireNonNull(str);
        this.osVersion_ = str;
    }

    public final void q(String str) {
        this.plugin_ = str;
    }

    public final void r(String str) {
        Objects.requireNonNull(str);
        this.requestAgent_ = str;
    }

    public final void s(String str) {
        Objects.requireNonNull(str);
        this.requestId_ = str;
    }

    public final void t(String str) {
        Objects.requireNonNull(str);
        this.sdkVersion_ = str;
    }

    public final void u(String str) {
        this.sessionId_ = str;
    }

    public final void v(String str) {
        Objects.requireNonNull(str);
        this.stackTraceHash_ = str;
    }

    public final void x(String str) {
        Objects.requireNonNull(str);
        this.topException_ = str;
    }

    public final void y(String str) {
        this.unityEditorVersion_ = str;
    }

    public final void z(String str) {
        this.webViewVersion_ = str;
    }

    public static e11 v() {
        return DEFAULT_INSTANCE;
    }

    public final void w(String str) {
        Objects.requireNonNull(str);
        this.stacktrace_ = str;
    }

    public final void b(String str) {
        Objects.requireNonNull(str);
        this.adId_ = str;
    }

    public final void a(lv lvVar) {
        Objects.requireNonNull(lvVar);
        this.chromeVariations_ = lvVar;
        this.bitField0_ |= 2;
    }

    public final void a(a11 a11Var) {
        Objects.requireNonNull(a11Var);
        yh1.f fVar = this.loadedAdsStats_;
        if (!fVar.b()) {
            this.loadedAdsStats_ = vz0.a(fVar);
        }
        this.loadedAdsStats_.add(a11Var);
    }
}
