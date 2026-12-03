package com.vungle.ads.internal.omsdk;

import android.util.Base64;
import android.view.View;
import com.iab.omid.library.vungle.adsession.AdEvents;
import com.iab.omid.library.vungle.adsession.AdSession;
import com.iab.omid.library.vungle.adsession.AdSessionConfiguration;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.CreativeType;
import com.iab.omid.library.vungle.adsession.ImpressionType;
import com.iab.omid.library.vungle.adsession.Owner;
import com.iab.omid.library.vungle.adsession.Partner;
import com.iab.omid.library.vungle.adsession.VerificationScriptResource;
import com.iab.omid.library.vungle.adsession.media.InteractionType;
import com.iab.omid.library.vungle.adsession.media.MediaEvents;
import com.iab.omid.library.vungle.adsession.media.Position;
import com.iab.omid.library.vungle.adsession.media.VastProperties;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.BuildConfig;
import com.vungle.ads.internal.model.g3;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.g12;
import defpackage.j03;
import defpackage.l32;
import defpackage.n32;
import defpackage.s92;
import defpackage.sv;
import defpackage.u31;
import defpackage.v21;
import defpackage.y61;
import java.net.URL;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class b {
    public final boolean a;
    public AdSession b;
    public AdEvents c;
    public MediaEvents d;

    public b(String str, String str2, boolean z) {
        Object objB;
        g3 g3Var;
        str.getClass();
        str2.getClass();
        this.a = z;
        v21 v21VarB = u31.b(null, a.a, 1, null);
        try {
            l32.a aVar = l32.b;
            AdSessionConfiguration adSessionConfigurationA = z ? a(CreativeType.VIDEO) : a(CreativeType.NATIVE_DISPLAY);
            Partner partnerCreatePartner = Partner.createPartner(BuildConfig.OMSDK_PARTNER_NAME, BuildConfig.VERSION_NAME);
            byte[] bArrDecode = Base64.decode(str, 0);
            if (bArrDecode != null) {
                String str3 = new String(bArrDecode, zs.b);
                y61 y61VarB = s92.b(v21VarB.a(), g12.k(g3.class));
                y61VarB.getClass();
                g3Var = (g3) v21VarB.c(y61VarB, str3);
            } else {
                g3Var = null;
            }
            if ((g3Var != null ? g3Var.c() : null) == null) {
                boolean z2 = u.a;
                t.b("NativeAd-OMTracker", "Invalid OMSDK data: missing vendorURL");
            } else {
                VerificationScriptResource verificationScriptResourceCreateVerificationScriptResourceWithParameters = VerificationScriptResource.createVerificationScriptResourceWithParameters(g3Var.b(), new URL(g3Var.c()), g3Var.a());
                verificationScriptResourceCreateVerificationScriptResourceWithParameters.getClass();
                this.b = AdSession.createAdSession(adSessionConfigurationA, AdSessionContext.createNativeAdSessionContext(partnerCreatePartner, str2, sv.e(verificationScriptResourceCreateVerificationScriptResourceWithParameters), null, null));
            }
            objB = l32.b(j03.a);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Throwable thE = l32.e(objB);
        if (thE != null) {
            boolean z3 = u.a;
            t.a("NativeAd-OMTracker", "error occured when create omsdk adSession:", thE);
        }
    }

    public final void a(View view) {
        Object objB;
        Integer numValueOf;
        view.getClass();
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "start OM tracker");
        try {
            l32.a aVar = l32.b;
            AdSession adSession = this.b;
            if (adSession != null) {
                this.c = AdEvents.createAdEvents(adSession);
                if (this.a) {
                    this.d = MediaEvents.createMediaEvents(adSession);
                }
                adSession.registerAdView(view);
                adSession.start();
                if (this.a) {
                    VastProperties vastPropertiesCreateVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForNonSkippableMedia(false, Position.STANDALONE);
                    AdEvents adEvents = this.c;
                    if (adEvents != null) {
                        adEvents.loaded(vastPropertiesCreateVastPropertiesForNonSkippableMedia);
                    }
                } else {
                    AdEvents adEvents2 = this.c;
                    if (adEvents2 != null) {
                        adEvents2.loaded();
                    }
                }
                numValueOf = Integer.valueOf(t.a("NativeAd-OMTracker", "track event: loaded"));
            } else {
                numValueOf = null;
            }
            objB = l32.b(numValueOf);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Throwable thE = l32.e(objB);
        if (thE != null) {
            boolean z2 = u.a;
            t.a("NativeAd-OMTracker", "error occured when start omsdk adSession:", thE);
        }
    }

    public final void b() {
        j03 j03Var;
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: onStateCompleted");
        try {
            l32.a aVar = l32.b;
            MediaEvents mediaEvents = this.d;
            if (mediaEvents != null) {
                mediaEvents.complete();
                j03Var = j03.a;
            } else {
                j03Var = null;
            }
            l32.b(j03Var);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            l32.b(n32.a(th));
        }
    }

    public final void c() {
        j03 j03Var;
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: onStatePaused");
        try {
            l32.a aVar = l32.b;
            MediaEvents mediaEvents = this.d;
            if (mediaEvents != null) {
                mediaEvents.pause();
                j03Var = j03.a;
            } else {
                j03Var = null;
            }
            l32.b(j03Var);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            l32.b(n32.a(th));
        }
    }

    public final void d() {
        j03 j03Var;
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: onStatePlay");
        try {
            l32.a aVar = l32.b;
            MediaEvents mediaEvents = this.d;
            if (mediaEvents != null) {
                mediaEvents.resume();
                j03Var = j03.a;
            } else {
                j03Var = null;
            }
            l32.b(j03Var);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            l32.b(n32.a(th));
        }
    }

    public final void e() {
        j03 j03Var;
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: onUserInteraction");
        try {
            l32.a aVar = l32.b;
            MediaEvents mediaEvents = this.d;
            if (mediaEvents != null) {
                mediaEvents.adUserInteraction(InteractionType.CLICK);
                j03Var = j03.a;
            } else {
                j03Var = null;
            }
            l32.b(j03Var);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            l32.b(n32.a(th));
        }
    }

    public final void a(float f, float f2) {
        j03 j03Var;
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: onQuartileStart duration=" + f + " volume=" + f2);
        try {
            l32.a aVar = l32.b;
            MediaEvents mediaEvents = this.d;
            if (mediaEvents != null) {
                mediaEvents.start(f, f2);
                j03Var = j03.a;
            } else {
                j03Var = null;
            }
            l32.b(j03Var);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            l32.b(n32.a(th));
        }
    }

    public final void a(int i) {
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: onQuartileChanged quartile=" + i);
        j03 j03Var = null;
        if (i == 5) {
            try {
                l32.a aVar = l32.b;
                MediaEvents mediaEvents = this.d;
                if (mediaEvents != null) {
                    mediaEvents.firstQuartile();
                    j03Var = j03.a;
                }
                l32.b(j03Var);
                return;
            } catch (Throwable th) {
                l32.a aVar2 = l32.b;
                l32.b(n32.a(th));
                return;
            }
        }
        if (i == 6) {
            try {
                l32.a aVar3 = l32.b;
                MediaEvents mediaEvents2 = this.d;
                if (mediaEvents2 != null) {
                    mediaEvents2.midpoint();
                    j03Var = j03.a;
                }
                l32.b(j03Var);
                return;
            } catch (Throwable th2) {
                l32.a aVar4 = l32.b;
                l32.b(n32.a(th2));
                return;
            }
        }
        if (i != 7) {
            return;
        }
        try {
            l32.a aVar5 = l32.b;
            MediaEvents mediaEvents3 = this.d;
            if (mediaEvents3 != null) {
                mediaEvents3.thirdQuartile();
                j03Var = j03.a;
            }
            l32.b(j03Var);
        } catch (Throwable th3) {
            l32.a aVar6 = l32.b;
            l32.b(n32.a(th3));
        }
    }

    public final void a(boolean z) {
        boolean z2 = u.a;
        t.a("NativeAd-OMTracker", "track event: onMuteChanged muted=" + z);
        j03 j03Var = null;
        if (z) {
            try {
                l32.a aVar = l32.b;
                MediaEvents mediaEvents = this.d;
                if (mediaEvents != null) {
                    mediaEvents.volumeChange(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    j03Var = j03.a;
                }
                l32.b(j03Var);
                return;
            } catch (Throwable th) {
                l32.a aVar2 = l32.b;
                l32.b(n32.a(th));
                return;
            }
        }
        try {
            l32.a aVar3 = l32.b;
            MediaEvents mediaEvents2 = this.d;
            if (mediaEvents2 != null) {
                mediaEvents2.volumeChange(1.0f);
                j03Var = j03.a;
            }
            l32.b(j03Var);
        } catch (Throwable th2) {
            l32.a aVar4 = l32.b;
            l32.b(n32.a(th2));
        }
    }

    public final void a() {
        j03 j03Var;
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: impressionOccurred");
        try {
            l32.a aVar = l32.b;
            AdEvents adEvents = this.c;
            if (adEvents != null) {
                adEvents.impressionOccurred();
                j03Var = j03.a;
            } else {
                j03Var = null;
            }
            l32.b(j03Var);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            l32.b(n32.a(th));
        }
    }

    public static AdSessionConfiguration a(CreativeType creativeType) {
        ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
        Owner owner = Owner.NATIVE;
        AdSessionConfiguration adSessionConfigurationCreateAdSessionConfiguration = AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, creativeType == CreativeType.NATIVE_DISPLAY ? Owner.NONE : owner, false);
        adSessionConfigurationCreateAdSessionConfiguration.getClass();
        return adSessionConfigurationCreateAdSessionConfiguration;
    }
}
