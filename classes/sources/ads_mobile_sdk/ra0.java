package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ra0 extends vz0 implements ea4 {
    public static final int A = 25;
    public static final int B = 26;
    public static final int C = 27;
    public static final int D = 29;
    private static final ra0 DEFAULT_INSTANCE;
    public static final int E = 30;
    public static final int F = 31;
    public static final int G = 32;
    public static final int H = 33;
    public static final int I = 34;
    public static final int J = 35;
    public static final int K = 36;
    public static final int L = 37;
    public static final int c = 10;
    public static final int d = 11;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 3;
    public static final int h = 12;
    public static final int i = 4;
    public static final int j = 16;
    public static final int k = 13;
    public static final int l = 14;
    public static final int m = 5;
    public static final int n = 6;
    public static final int o = 7;
    public static final int p = 8;
    public static final int q = 9;
    public static final int r = 15;
    public static final int s = 17;
    public static final int t = 18;
    public static final int u = 19;
    public static final int v = 20;
    public static final int w = 21;
    public static final int x = 22;
    public static final int y = 23;
    public static final int z = 24;
    private int bitField0_;
    private aa0 clientProperties_;
    private boolean complete_;
    private k80 creativeProperties_;
    private boolean didProceed_;
    private o80 downloadItemInfo_;
    private int downloadVerdict_;
    private k90 permissionPromptInfo_;
    private f80 population_;
    private s90 renderedAd_;
    private boolean repeatVisit_;
    private boolean showDownloadInFolder_;
    private int type_;
    private ia0 urlRealTimeAndHashRealTimeDiscrepancyInfo_;
    private int urlRequestDestination_;
    private ma0 userInfo_;
    private qa0 warningShownInfo_;
    private long warningShownTimestampMsec_;
    private byte memoizedIsInitialized = 2;
    private String url_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String pageUrl_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String referrerUrl_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private yh1.f resources_ = vz0.k();
    private yh1.f dom_ = vz0.k();
    private String clickUrl_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private yh1.f clientAsn_ = vz0.k();
    private String clientCountry_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private du token_ = du.b;
    private String userAgent_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private yh1.f disallowedPermissions_ = vz0.k();
    private yh1.f rejectedPermissions_ = vz0.k();
    private yh1.f referrerChain_ = vz0.k();
    private String safetyNetId_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private yh1.f downloadWarningActions_ = vz0.k();
    private yh1.f interstitialInteractions_ = vz0.k();
    private yh1.f phishySiteInteractions_ = vz0.k();
    private String locale_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private yh1.f serviceWorkerBehaviors_ = vz0.k();

    static {
        ra0 ra0Var = new ra0();
        DEFAULT_INSTANCE = ra0Var;
        vz0.a((Class<ra0>) ra0.class, ra0Var);
    }

    public static v9 v() {
        return (v9) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        switch (bk.a[dVar.ordinal()]) {
            case 3:
                break;
            case 7:
                this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                break;
        }
        return null;
    }

    public final void b(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 64;
        this.clickUrl_ = str;
    }

    public final void c(String str) {
        this.bitField0_ |= 8;
        this.pageUrl_ = str;
    }

    public final void d(String str) {
        this.bitField0_ |= 4;
        this.url_ = str;
    }

    public final void a(aa0 aa0Var) {
        Objects.requireNonNull(aa0Var);
        this.clientProperties_ = aa0Var;
        this.bitField0_ |= 8192;
    }

    public final void a(y90 y90Var) {
        Objects.requireNonNull(y90Var);
        yh1.f fVar = this.resources_;
        if (!fVar.b()) {
            this.resources_ = vz0.a(fVar);
        }
        this.resources_.add(y90Var);
    }

    public final void a(k80 k80Var) {
        Objects.requireNonNull(k80Var);
        this.creativeProperties_ = k80Var;
        this.bitField0_ |= 32;
    }
}
