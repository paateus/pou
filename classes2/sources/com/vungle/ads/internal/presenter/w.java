package com.vungle.ads.internal.presenter;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.PrivacyUrlError;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.i2;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.n1;
import com.vungle.ads.internal.o0;
import com.vungle.ads.internal.presenter.w;
import com.vungle.ads.internal.privacy.PrivacyConsent;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.dc1;
import defpackage.i81;
import defpackage.k81;
import defpackage.sv;
import defpackage.vz0;
import defpackage.xx2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class w {
    public final Context a;
    public final x b;
    public final i0 c;
    public final com.vungle.ads.internal.platform.f d;
    public Long e;
    public a f;
    public final g81 g;
    public AlertDialog h;
    public final g81 i;
    public final LinkedHashMap j;
    public final Map k;
    public final LinkedHashMap l;
    public final Map m;
    public com.vungle.ads.internal.omsdk.b n;
    public o0 o;

    public w(Context context, n1 n1Var, i0 i0Var, com.vungle.ads.internal.platform.f fVar) {
        context.getClass();
        n1Var.getClass();
        i0Var.getClass();
        fVar.getClass();
        this.a = context;
        this.b = n1Var;
        this.c = i0Var;
        this.d = fVar;
        this.g = i81.b(k81.a, new v(context));
        this.i = i81.a(new t(this));
        this.j = new LinkedHashMap();
        Boolean bool = Boolean.TRUE;
        this.k = dc1.l(xx2.a("video.mute", bool), xx2.a("video.unmute", bool));
        this.l = new LinkedHashMap();
        this.m = dc1.l(xx2.a(8, bool), xx2.a(9, bool), xx2.a(10, bool));
        this.o = new o0(context, i0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, String str2, String str3) {
        List listB;
        a aVar;
        str.getClass();
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("NativeAdPresenter", "processCommand: action=" + str + " event=" + str2 + " value=" + str3);
        int iHashCode = str.hashCode();
        if (iHashCode != -511324706) {
            if (iHashCode != 3566511) {
                if (iHashCode == 1427818632 && str.equals("download")) {
                    a("tpat", "clickUrl", (String) null);
                    a("tpat", "cta_url", str3);
                    com.vungle.ads.internal.model.i iVarK = this.c.k();
                    String str4 = iVarK != null ? iVarK.f : null;
                    boolean zA = com.vungle.ads.internal.util.l.a(str4, str3, this.a, a(), new u(str4, this));
                    a aVar2 = this.f;
                    if (aVar2 != null) {
                        aVar2.a("open", "adClick", ((n1) this.b).p());
                    }
                    if (!zA || (aVar = this.f) == null) {
                        return;
                    }
                    aVar.a("open", "adLeftApplication", ((n1) this.b).p());
                    return;
                }
            } else if (str.equals("tpat")) {
                if (str2 == null || str2.length() == 0) {
                    new TpatError(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR, "Empty tpat key").setLogEntry$vungle_ads_release(a()).logErrorNoReturnValue$vungle_ads_release();
                    return;
                }
                Object obj = this.k.get(str2);
                Boolean bool = Boolean.TRUE;
                if (!vz0.a(obj, bool) && vz0.a(this.j.get(str2), bool)) {
                    com.vungle.ads.internal.util.t.a("NativeAdPresenter", "Ignore this already fired TPAT: " + str2);
                    return;
                }
                this.j.put(str2, bool);
                int iHashCode2 = str2.hashCode();
                if (iHashCode2 != -2125915830) {
                    if (iHashCode2 != -747709511) {
                        listB = (iHashCode2 == 1082060480 && str2.equals("cta_url")) ? str3 != null ? sv.e(str3) : null : i0.a(this.c, str2, (String) null, 6);
                    } else if (str2.equals("video.length")) {
                        listB = i0.a(this.c, str2, str3, 4);
                    }
                } else if (str2.equals("checkpoint.0")) {
                    listB = this.c.b(str2, ((com.vungle.ads.internal.platform.c) this.d).e(), String.valueOf(((com.vungle.ads.internal.platform.c) this.d).k()));
                }
                if (listB == null || listB.isEmpty()) {
                    new TpatError(Sdk.SDKError.Reason.INVALID_TPAT_KEY, "Empty urls for tpat: " + str2 + " value=" + str3).setLogEntry$vungle_ads_release(a()).logErrorNoReturnValue$vungle_ads_release();
                } else {
                    Iterator it = listB.iterator();
                    while (it.hasNext()) {
                        b().a(new com.vungle.ads.internal.network.p((String) it.next()).b(str2).a(a()).a(), false);
                    }
                }
                if (vz0.a(str2, "checkpoint.0")) {
                    AnalyticsClient.a(AnalyticsClient.INSTANCE, new i2(Sdk.SDKMetric.SDKMetricType.AD_START_EVENT), a(), 4);
                    a aVar3 = this.f;
                    if (aVar3 != null) {
                        aVar3.a("adViewed", null, ((n1) this.b).p());
                        return;
                    }
                    return;
                }
                return;
            }
        } else if (str.equals("openPrivacy")) {
            AnalyticsClient.a(AnalyticsClient.INSTANCE, new i2(Sdk.SDKMetric.SDKMetricType.PRIVACY_URL_OPENED), a(), 4);
            if (str3 != null) {
                if (!com.vungle.ads.internal.util.n.a(str3)) {
                    new PrivacyUrlError(str3).setLogEntry$vungle_ads_release(a()).logErrorNoReturnValue$vungle_ads_release();
                    return;
                }
                if (!com.vungle.ads.internal.util.l.a(null, str3, this.a, a(), null)) {
                    new PrivacyUrlError(str3).setLogEntry$vungle_ads_release(a()).logErrorNoReturnValue$vungle_ads_release();
                    return;
                }
                a aVar4 = this.f;
                if (aVar4 != null) {
                    aVar4.a("open", "adLeftApplication", ((n1) this.b).p());
                    return;
                }
                return;
            }
            return;
        }
        com.vungle.ads.internal.util.t.c("NativeAdPresenter", "Unknown native ad action: ".concat(str));
    }

    public final com.vungle.ads.internal.network.r b() {
        return (com.vungle.ads.internal.network.r) this.g.getValue();
    }

    public final void c() {
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.m()) {
            PrivacyManager.INSTANCE.getClass();
            if (vz0.a("unknown", PrivacyManager.b())) {
                d();
            }
        }
        a aVar = this.f;
        if (aVar != null) {
            aVar.a("start", null, ((n1) this.b).p());
        }
        this.e = Long.valueOf(System.currentTimeMillis());
    }

    public final void d() {
        PrivacyManager.INSTANCE.getClass();
        PrivacyManager.a("opted_out_by_timeout", "vungle_modal", null);
        if (!(this.a instanceof Activity)) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.c("NativeAdPresenter", "We can not show GDPR dialog with application context.");
            return;
        }
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: pb4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                w.a(this.a, dialogInterface, i);
            }
        };
        ConfigManager.INSTANCE.getClass();
        String strL = ConfigManager.l();
        String strK = ConfigManager.k();
        String strI = ConfigManager.i();
        String strJ = ConfigManager.j();
        Context context = this.a;
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(context, ((Activity) context).getApplicationInfo().theme));
        if (strL != null && strL.length() != 0) {
            builder.setTitle(strL);
        }
        if (strK != null && strK.length() != 0) {
            builder.setMessage(strK);
        }
        builder.setPositiveButton(strI, onClickListener);
        builder.setNegativeButton(strJ, onClickListener);
        builder.setCancelable(false);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: qb4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                w.a(this.a, dialogInterface);
            }
        });
        this.h = alertDialogCreate;
        alertDialogCreate.show();
    }

    public final void a(a aVar) {
        this.f = aVar;
    }

    public final com.vungle.ads.internal.util.s a() {
        return (com.vungle.ads.internal.util.s) this.i.getValue();
    }

    public final void a(MotionEvent motionEvent) {
        if (motionEvent != null) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("NativeAdPresenter", "user interaction on Native ad");
            this.o.a(motionEvent);
        }
    }

    public static final void a(w wVar, DialogInterface dialogInterface, int i) {
        String value;
        wVar.getClass();
        if (i == -2) {
            value = PrivacyConsent.OPT_OUT.getValue();
        } else if (i != -1) {
            value = "opted_out_by_timeout";
        } else {
            value = PrivacyConsent.OPT_IN.getValue();
        }
        PrivacyManager.INSTANCE.getClass();
        PrivacyManager.a(value, "vungle_modal", null);
        wVar.getClass();
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.m() && vz0.a("unknown", PrivacyManager.b())) {
            wVar.d();
        }
    }

    public static final void a(w wVar, DialogInterface dialogInterface) {
        wVar.getClass();
        wVar.h = null;
    }

    public final void a(View view, String str) {
        view.getClass();
        str.getClass();
        boolean z = this.c.z();
        if (str.length() <= 0 || !z) {
            return;
        }
        String strA = ((com.vungle.ads.internal.omsdk.c) i81.b(k81.a, new s(this.a)).getValue()).a();
        if (strA != null) {
            com.vungle.ads.internal.omsdk.b bVar = new com.vungle.ads.internal.omsdk.b(str, strA, ((n1) this.b).s());
            bVar.a(view);
            this.n = bVar;
        }
    }

    public final void a(int i, Map map) {
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("NativeAdPresenter", "onOMEvent: event=" + i + " value=" + map);
        Object obj = this.m.get(Integer.valueOf(i));
        Boolean bool = Boolean.TRUE;
        if (!vz0.a(obj, bool) && vz0.a(this.l.get(Integer.valueOf(i)), bool)) {
            com.vungle.ads.internal.util.t.a("NativeAdPresenter", "Ignore this already fired om event: " + i);
        }
        this.l.put(Integer.valueOf(i), bool);
        switch (i) {
            case 1:
                com.vungle.ads.internal.omsdk.b bVar = this.n;
                if (bVar != null) {
                    bVar.d();
                    break;
                }
                break;
            case 2:
                com.vungle.ads.internal.omsdk.b bVar2 = this.n;
                if (bVar2 != null) {
                    bVar2.c();
                    break;
                }
                break;
            case 3:
                com.vungle.ads.internal.omsdk.b bVar3 = this.n;
                if (bVar3 != null) {
                    bVar3.b();
                    break;
                }
                break;
            case 4:
                Object obj2 = map != null ? map.get("OM_KEY_DURATION") : null;
                Number number = obj2 instanceof Number ? (Number) obj2 : null;
                float fFloatValue = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                float fFloatValue2 = number != null ? number.floatValue() : 0.0f;
                Object obj3 = map != null ? map.get("OM_KEY_VOLUME") : null;
                Number number2 = obj3 instanceof Number ? (Number) obj3 : null;
                if (number2 != null) {
                    fFloatValue = number2.floatValue();
                }
                com.vungle.ads.internal.omsdk.b bVar4 = this.n;
                if (bVar4 != null) {
                    bVar4.a(fFloatValue2, fFloatValue);
                    break;
                }
                break;
            case 5:
            case 6:
            case 7:
                com.vungle.ads.internal.omsdk.b bVar5 = this.n;
                if (bVar5 != null) {
                    bVar5.a(i);
                    break;
                }
                break;
            case 8:
                com.vungle.ads.internal.omsdk.b bVar6 = this.n;
                if (bVar6 != null) {
                    bVar6.e();
                    break;
                }
                break;
            case 9:
                com.vungle.ads.internal.omsdk.b bVar7 = this.n;
                if (bVar7 != null) {
                    bVar7.a(true);
                    break;
                }
                break;
            case 10:
                com.vungle.ads.internal.omsdk.b bVar8 = this.n;
                if (bVar8 != null) {
                    bVar8.a(false);
                    break;
                }
                break;
            case 11:
                com.vungle.ads.internal.omsdk.b bVar9 = this.n;
                if (bVar9 != null) {
                    bVar9.a();
                    break;
                }
                break;
        }
    }
}
