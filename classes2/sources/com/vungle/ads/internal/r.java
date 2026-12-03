package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.AdExpiredError;
import com.vungle.ads.AdExpiredOnPlayError;
import com.vungle.ads.AdMarkupInvalidError;
import com.vungle.ads.AdMarkupJsonError;
import com.vungle.ads.AdNotLoadedCantPlay;
import com.vungle.ads.EmptyBidPayloadError;
import com.vungle.ads.InvalidAdStateError;
import com.vungle.ads.InvalidBannerSizeError;
import com.vungle.ads.InvalidCSBDataError;
import com.vungle.ads.PlacementAdTypeMismatchError;
import com.vungle.ads.PlacementNotFoundError;
import com.vungle.ads.SdkNotInitialized;
import com.vungle.ads.TpatError;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleCSBData;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.PathProvider;
import defpackage.as2;
import defpackage.es2;
import defpackage.g12;
import defpackage.i12;
import defpackage.i81;
import defpackage.k81;
import defpackage.s92;
import defpackage.u31;
import defpackage.v21;
import defpackage.wk1;
import defpackage.y61;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class r implements com.vungle.ads.internal.load.a {
    public static final v21 o = u31.b(null, i.a, 1, null);
    public static final i12 p = new i12("\\$\\{[A-Za-z0-9_:.-]+\\}");
    public final Context a;
    public volatile h b;
    public com.vungle.ads.internal.model.i0 c;
    public j3 d;
    public com.vungle.ads.internal.model.q0 e;
    public com.vungle.ads.internal.load.a f;
    public final g81 g;
    public com.vungle.ads.internal.load.i h;
    public j2 i;
    public j2 j;
    public final o1 k;
    public final o1 l;
    public com.vungle.ads.internal.util.s m;
    public final AtomicBoolean n;

    public r(Context context) {
        context.getClass();
        this.a = context;
        this.b = h.a;
        this.g = i81.b(k81.a, new q(context));
        this.k = new o1(Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS);
        this.l = new o1(Sdk.SDKMetric.SDKMetricType.AD_VALIDATION_TO_PRESENT_DURATION_MS);
        this.n = new AtomicBoolean(false);
    }

    public final void a(String str, String str2, VungleCSBData vungleCSBData, com.vungle.ads.internal.load.a aVar) {
        Sdk.SDKError.Reason reason;
        str.getClass();
        aVar.getClass();
        com.vungle.ads.internal.util.s sVar = this.m;
        if (sVar != null) {
            sVar.a(this.b);
        }
        AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.LOAD_AD_API, 0L, this.m, null, 10);
        j2 j2Var = new j2(Sdk.SDKMetric.SDKMetricType.AD_LOAD_TO_CALLBACK_ADO_DURATION_MS);
        this.j = j2Var;
        j2Var.e();
        this.f = aVar;
        if (!VungleAds.Companion.isInitialized()) {
            aVar.onFailure(new SdkNotInitialized("SDK not initialized").setLogEntry$vungle_ads_release(this.m).logError$vungle_ads_release());
            return;
        }
        ConfigManager.INSTANCE.getClass();
        j3 j3VarA = ConfigManager.a(str);
        if (j3VarA != null) {
            this.d = j3VarA;
            if (!a(j3VarA)) {
                aVar.onFailure(new PlacementAdTypeMismatchError(j3VarA.b()).setLogEntry$vungle_ads_release(this.m).logError$vungle_ads_release());
                return;
            } else if (vungleCSBData == null && j3VarA.a() && (str2 == null || str2.length() == 0)) {
                aVar.onFailure(new EmptyBidPayloadError(str).setLogEntry$vungle_ads_release(this.m).logError$vungle_ads_release());
                return;
            }
        } else if (ConfigManager.b() != -1) {
            aVar.onFailure(new PlacementNotFoundError(str).setLogEntry$vungle_ads_release(this.m).logError$vungle_ads_release());
            return;
        } else {
            j3VarA = new j3(str);
            this.d = j3VarA;
        }
        VungleAdSize vungleAdSizeB = b();
        if (!a(vungleAdSizeB)) {
            aVar.onFailure(new InvalidBannerSizeError(vungleAdSizeB != null ? vungleAdSizeB.toString() : null).setLogEntry$vungle_ads_release(this.m).logError$vungle_ads_release());
            return;
        }
        if (this.b != h.a) {
            switch (this.b.ordinal()) {
                case 0:
                    throw new wk1(null, 1, null);
                case 1:
                    reason = Sdk.SDKError.Reason.AD_IS_LOADING;
                    break;
                case 2:
                    reason = Sdk.SDKError.Reason.AD_ALREADY_LOADED;
                    break;
                case 3:
                    reason = Sdk.SDKError.Reason.AD_IS_PLAYING;
                    break;
                case 4:
                    reason = Sdk.SDKError.Reason.AD_IS_PLAYING;
                    break;
                case 5:
                    reason = Sdk.SDKError.Reason.AD_CONSUMED;
                    break;
                case 6:
                    reason = Sdk.SDKError.Reason.AD_ALREADY_FAILED;
                    break;
                default:
                    iq3.a();
                    return;
            }
            aVar.onFailure(new InvalidAdStateError(reason, this.b + " state is incorrect for load").setLogEntry$vungle_ads_release(this.m).logError$vungle_ads_release());
            return;
        }
        j2 j2Var2 = new j2(Sdk.SDKMetric.SDKMetricType.AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS);
        this.i = j2Var2;
        j2Var2.e();
        if (str2 != null && str2.length() != 0) {
            try {
                v21 v21Var = o;
                y61 y61VarB = s92.b(v21Var.a(), g12.k(com.vungle.ads.internal.model.q0.class));
                y61VarB.getClass();
                this.e = (com.vungle.ads.internal.model.q0) v21Var.c(y61VarB, str2);
            } catch (IllegalArgumentException e) {
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Unable to decode payload into BidPayload object. Error: ");
                sbA.append(e.getLocalizedMessage());
                aVar.onFailure(new AdMarkupInvalidError(sbA.toString()).setLogEntry$vungle_ads_release(this.m).logError$vungle_ads_release());
                return;
            } catch (Throwable th) {
                aVar.onFailure(new AdMarkupJsonError(th.getLocalizedMessage()).setLogEntry$vungle_ads_release(this.m).logError$vungle_ads_release());
                return;
            }
        }
        if (vungleCSBData != null) {
            double bidFloor = vungleCSBData.getBidFloor();
            InvalidCSBDataError invalidCSBDataError = bidFloor < 0.0d ? new InvalidCSBDataError("bidFloor must be >= 0, got: " + bidFloor) : null;
            if (invalidCSBDataError == null) {
                int phase = vungleCSBData.getPhase();
                invalidCSBDataError = (1 > phase || phase >= 3) ? new InvalidCSBDataError("phase must be 1 or 2, got: " + phase) : null;
                if (invalidCSBDataError == null) {
                    invalidCSBDataError = vungleCSBData.getAuctionId().length() > 500 ? new InvalidCSBDataError("auctionId exceeds maximum length of 500") : null;
                    if (invalidCSBDataError == null) {
                        invalidCSBDataError = vungleCSBData.getCreativeId().length() > 500 ? new InvalidCSBDataError("creativeId exceeds maximum length of 500") : null;
                        if (invalidCSBDataError == null) {
                            invalidCSBDataError = vungleCSBData.getAdUnitId().length() > 500 ? new InvalidCSBDataError("adUnitId exceeds maximum length of 500") : null;
                        }
                    }
                    if (invalidCSBDataError == null) {
                        Map<String, String> extras = vungleCSBData.getExtras();
                        if (extras == null) {
                            invalidCSBDataError = null;
                        } else if (extras.size() > 50) {
                            StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("extras map exceeds maximum of 50 entries, got: ");
                            sbA2.append(extras.size());
                            invalidCSBDataError = new InvalidCSBDataError(sbA2.toString());
                        } else {
                            for (Map.Entry<String, String> entry : extras.entrySet()) {
                                String key = entry.getKey();
                                String value = entry.getValue();
                                if (key.length() == 0) {
                                    invalidCSBDataError = new InvalidCSBDataError("extras contains empty key");
                                    break;
                                }
                                if (key.length() <= 100) {
                                    if (value.length() > 500) {
                                        invalidCSBDataError = new InvalidCSBDataError("extras value for key '" + key + "' exceeds maximum length of 500");
                                        break;
                                    }
                                } else {
                                    invalidCSBDataError = new InvalidCSBDataError(com.iab.omid.library.vungle.d.a("extras key exceeds maximum length of 100: ", key));
                                    break;
                                }
                            }
                            invalidCSBDataError = null;
                        }
                    }
                }
            }
            if (invalidCSBDataError != null) {
                aVar.onFailure(invalidCSBDataError.setLogEntry$vungle_ads_release(this.m).logError$vungle_ads_release());
                return;
            }
        }
        a(h.b);
        Context context = this.a;
        k81 k81Var = k81.a;
        g81 g81VarB = i81.b(k81Var, new k(context));
        g81 g81VarB2 = i81.b(k81Var, new l(this.a));
        g81 g81VarB3 = i81.b(k81Var, new m(this.a));
        g81 g81VarB4 = i81.b(k81Var, new n(this.a));
        if (vungleCSBData != null) {
            com.vungle.ads.internal.util.s sVar2 = this.m;
            if (sVar2 != null) {
                sVar2.a(vungleCSBData.getPhase() == 2 ? 4L : 3L);
            }
            this.h = new com.vungle.ads.internal.load.j(this.a, (VungleApiClient) this.g.getValue(), (com.vungle.ads.internal.executor.d) g81VarB2.getValue(), (com.vungle.ads.internal.omsdk.c) g81VarB.getValue(), (com.vungle.ads.internal.downloader.n) g81VarB4.getValue(), (PathProvider) g81VarB3.getValue(), new com.vungle.ads.internal.load.b(j3VarA, null, vungleAdSizeB, vungleCSBData));
        } else if (str2 == null || str2.length() == 0) {
            com.vungle.ads.internal.util.s sVar3 = this.m;
            if (sVar3 != null) {
                sVar3.a((Long) 1L);
            }
            this.h = new com.vungle.ads.internal.load.l(this.a, (VungleApiClient) this.g.getValue(), (com.vungle.ads.internal.executor.d) g81VarB2.getValue(), (com.vungle.ads.internal.omsdk.c) g81VarB.getValue(), (com.vungle.ads.internal.downloader.n) g81VarB4.getValue(), (PathProvider) g81VarB3.getValue(), new com.vungle.ads.internal.load.b(j3VarA, null, vungleAdSizeB, null));
        } else {
            com.vungle.ads.internal.util.s sVar4 = this.m;
            if (sVar4 != null) {
                sVar4.a((Long) 2L);
            }
            this.h = new com.vungle.ads.internal.load.p(this.a, (VungleApiClient) this.g.getValue(), (com.vungle.ads.internal.executor.d) g81VarB2.getValue(), (com.vungle.ads.internal.omsdk.c) g81VarB.getValue(), (com.vungle.ads.internal.downloader.n) g81VarB4.getValue(), (PathProvider) g81VarB3.getValue(), new com.vungle.ads.internal.load.b(j3VarA, this.e, vungleAdSizeB, null));
        }
        com.vungle.ads.internal.load.i iVar = this.h;
        if (iVar != null) {
            iVar.a(this.m);
        }
        com.vungle.ads.internal.load.i iVar2 = this.h;
        if (iVar2 != null) {
            iVar2.a(this);
        }
    }

    public abstract boolean a(VungleAdSize vungleAdSize);

    public abstract boolean a(j3 j3Var);

    public abstract VungleAdSize b();

    public void b(com.vungle.ads.internal.model.i0 i0Var) {
        i0Var.getClass();
    }

    public final com.vungle.ads.internal.model.i0 c() {
        return this.c;
    }

    public final Context d() {
        return this.a;
    }

    public final com.vungle.ads.internal.util.s e() {
        return this.m;
    }

    public final j3 f() {
        return this.d;
    }

    public final o1 g() {
        return this.k;
    }

    public final o1 h() {
        return this.l;
    }

    public final boolean i() {
        return this.b == h.d || this.b == h.e;
    }

    public InvalidAdStateError j() {
        if (this.b == h.d) {
            return new InvalidAdStateError(Sdk.SDKError.Reason.AD_IS_PLAYING, "Current ad is playing");
        }
        if (this.b == h.e) {
            return new InvalidAdStateError(Sdk.SDKError.Reason.AD_IS_PLAYING, "Current ad is playing, impression logged");
        }
        if (this.b == h.c) {
            return null;
        }
        return new InvalidAdStateError(Sdk.SDKError.Reason.AD_NOT_LOADED, this.b + " is not READY");
    }

    @Override // com.vungle.ads.internal.load.a
    public final void onFailure(VungleError vungleError) throws Throwable {
        vungleError.getClass();
        a(h.g);
        j2 j2Var = this.j;
        if (j2Var != null) {
            j2Var.a(Sdk.SDKMetric.SDKMetricType.AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS);
            j2Var.d();
            AnalyticsClient.INSTANCE.a(j2Var, this.m, vungleError.getCode() + '-' + vungleError.getErrorMessage());
        }
        com.vungle.ads.internal.load.a aVar = this.f;
        if (aVar != null) {
            aVar.onFailure(vungleError);
        }
    }

    @Override // com.vungle.ads.internal.load.a
    public final void onSuccess(com.vungle.ads.internal.model.i0 i0Var) throws Throwable {
        i0Var.getClass();
        this.c = i0Var;
        b(i0Var);
        a(h.c);
        a(i0Var);
        com.vungle.ads.internal.load.a aVar = this.f;
        if (aVar != null) {
            aVar.onSuccess(i0Var);
        }
        j2 j2Var = this.j;
        if (j2Var != null) {
            if (!i0Var.b()) {
                j2Var.a(Sdk.SDKMetric.SDKMetricType.AD_LOAD_TO_CALLBACK_DURATION_MS);
            }
            j2Var.d();
            AnalyticsClient.a(AnalyticsClient.INSTANCE, j2Var, this.m, 4);
        }
        j2 j2Var2 = this.i;
        if (j2Var2 != null) {
            if (!i0Var.b()) {
                j2Var2.a(Sdk.SDKMetric.SDKMetricType.AD_REQUEST_TO_CALLBACK_DURATION_MS);
            }
            j2Var2.d();
            AnalyticsClient.a(AnalyticsClient.INSTANCE, j2Var2, this.m, 4);
            g81 g81VarB = i81.b(k81.a, new o(this.a));
            List listA = com.vungle.ads.internal.model.i0.a(i0Var, "ad.loadDuration", String.valueOf(j2Var2.c()), 4);
            if (listA != null) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    ((com.vungle.ads.internal.network.r) g81VarB.getValue()).a(new com.vungle.ads.internal.network.p((String) it.next()).b("ad.loadDuration").a(this.m).a(), false);
                }
            }
        }
    }

    public final void a(h hVar) {
        String strH;
        hVar.getClass();
        if (hVar.a()) {
            com.vungle.ads.internal.load.i iVar = this.h;
            if (iVar != null) {
                iVar.a();
            }
            com.vungle.ads.internal.model.i0 i0Var = this.c;
            if (i0Var != null && (strH = i0Var.h()) != null) {
                ((com.vungle.ads.internal.task.r) ((com.vungle.ads.internal.task.g) i81.b(k81.a, new j(this.a)).getValue())).a(com.vungle.ads.internal.task.a.a(strH, null, 2));
            }
        }
        this.b = this.b.b(hVar);
        com.vungle.ads.internal.util.s sVar = this.m;
        if (sVar == null) {
            return;
        }
        sVar.a(this.b);
    }

    public final VungleError a(boolean z) {
        VungleError adExpiredError;
        com.vungle.ads.internal.model.i iVarK;
        VungleError vungleErrorJ = j();
        com.vungle.ads.internal.model.i0 i0Var = this.c;
        if (i0Var == null) {
            vungleErrorJ = new AdNotLoadedCantPlay("adv is null on onPlay=" + z);
        } else if (vungleErrorJ == null) {
            Integer num = null;
            if (!i0Var.v()) {
                return null;
            }
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Ad expiry: ");
            com.vungle.ads.internal.model.i0 i0Var2 = this.c;
            if (i0Var2 != null && (iVarK = i0Var2.k()) != null) {
                num = iVarK.d;
            }
            sbA.append(num);
            sbA.append(", device: ");
            sbA.append(System.currentTimeMillis());
            String string = sbA.toString();
            if (z) {
                adExpiredError = new AdExpiredOnPlayError(string);
            } else {
                adExpiredError = new AdExpiredError(string);
            }
            vungleErrorJ = adExpiredError;
        }
        if (z) {
            vungleErrorJ.setLogEntry$vungle_ads_release(this.m).logErrorNoReturnValue$vungle_ads_release();
        }
        return vungleErrorJ;
    }

    public void a(com.vungle.ads.internal.model.i0 i0Var) {
        i0Var.getClass();
    }

    public final void a() {
        com.vungle.ads.internal.load.i iVar = this.h;
        if (iVar != null) {
            iVar.a();
        }
    }

    public final boolean a(int i) {
        return this.b == h.c && i == 304;
    }

    public final void a(List list, String str, double d, String str2) {
        if (!this.n.compareAndSet(false, true)) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("AdInternal", "CSB notification (" + str2 + ") skipped: an outcome was already sent for this ad");
            return;
        }
        g81 g81VarB = i81.b(k81.a, new p(this.a));
        String strValueOf = (Double.isInfinite(d) || Double.isNaN(d) || d <= 0.0d) ? "" : String.valueOf(d);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            String strG = p.g(as2.H(str3, str, strValueOf, false, 4, null), "");
            if (!es2.Q(strG, '{', false, 2, null) && !es2.Q(strG, '}', false, 2, null)) {
                if (com.vungle.ads.internal.util.n.a(strG)) {
                    ((com.vungle.ads.internal.network.r) g81VarB.getValue()).a(new com.vungle.ads.internal.network.p(strG).b(str2).a(this.m).d().a(), false);
                } else {
                    String str4 = "tpat key: " + str2 + ", " + com.iab.omid.library.vungle.d.a("Invalid URL skipped: ", strG);
                    boolean z2 = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.c("AdInternal", str4);
                    new TpatError(Sdk.SDKError.Reason.TPAT_ERROR, str4).setLogEntry$vungle_ads_release(this.m).logErrorNoReturnValue$vungle_ads_release();
                }
            } else {
                String str5 = "tpat key: " + str2 + ", " + com.iab.omid.library.vungle.d.a("Malformed macro in URL: ", str3);
                boolean z3 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("AdInternal", str5);
                new TpatError(Sdk.SDKError.Reason.TPAT_ERROR, str5).setLogEntry$vungle_ads_release(this.m).logErrorNoReturnValue$vungle_ads_release();
            }
        }
    }
}
