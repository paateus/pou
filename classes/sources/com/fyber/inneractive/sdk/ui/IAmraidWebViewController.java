package com.fyber.inneractive.sdk.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.webkit.WebView;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.flow.z;
import com.fyber.inneractive.sdk.flow.z0;
import com.fyber.inneractive.sdk.mraid.f0;
import com.fyber.inneractive.sdk.mraid.j;
import com.fyber.inneractive.sdk.mraid.k;
import com.fyber.inneractive.sdk.mraid.l;
import com.fyber.inneractive.sdk.mraid.n;
import com.fyber.inneractive.sdk.mraid.o;
import com.fyber.inneractive.sdk.mraid.p;
import com.fyber.inneractive.sdk.mraid.q;
import com.fyber.inneractive.sdk.mraid.s;
import com.fyber.inneractive.sdk.mraid.t;
import com.fyber.inneractive.sdk.mraid.u;
import com.fyber.inneractive.sdk.mraid.v;
import com.fyber.inneractive.sdk.mraid.w;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import com.fyber.inneractive.sdk.web.a0;
import com.fyber.inneractive.sdk.web.b0;
import com.fyber.inneractive.sdk.web.c0;
import com.fyber.inneractive.sdk.web.e0;
import com.fyber.inneractive.sdk.web.h0;
import com.fyber.inneractive.sdk.web.m;
import com.fyber.inneractive.sdk.web.w0;
import com.fyber.inneractive.sdk.web.y;
import com.google.android.gms.ads.RequestConfiguration;
import java.net.URI;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.json.JSONArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class IAmraidWebViewController extends h0 {
    public boolean t0;
    public final e u0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class MraidVideoFailedToDisplayError extends InneractiveUnitController.AdDisplayError {
        public MraidVideoFailedToDisplayError() {
            super("an MRAID video has not started playing in a timely fashion");
        }
    }

    public IAmraidWebViewController(boolean z, b0 b0Var, y yVar, c0 c0Var, boolean z2, com.fyber.inneractive.sdk.measurement.e eVar, r rVar) {
        super(z, b0Var, yVar, c0Var, eVar, rVar);
        this.t0 = false;
        this.u0 = new e(this);
        this.F = z2;
        this.b.setId(R.id.ia_inneractive_webview_mraid);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0130  */
    @Override // com.fyber.inneractive.sdk.web.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(String str, h1 h1Var) {
        com.fyber.inneractive.sdk.mraid.f gVar;
        com.fyber.inneractive.sdk.mraid.f fVar;
        z0 z0Var;
        m mVar;
        Uri uri = Uri.parse(str);
        String string = uri.toString();
        uri.getScheme();
        if (string.startsWith("iaadfinishedloading")) {
            if (string.endsWith("success")) {
                IAlog.e("received iaadfinishedloading success", new Object[0]);
                if (!this.a && this.f != null && (mVar = this.b) != null) {
                    mVar.a();
                    this.a = true;
                    q();
                }
            }
            return true;
        }
        String scheme = Uri.parse(str).getScheme();
        m mVar2 = this.b;
        if (mVar2 != null && mVar2.isShown() && this.N != f0.HIDDEN) {
            if (!"mraid".equals(scheme)) {
                return false;
            }
            URI uriCreate = URI.create(str);
            String host = uriCreate.getHost();
            try {
                LinkedHashMap linkedHashMapA = h0.a(uriCreate);
                switch (j.a[k.a(host).ordinal()]) {
                    case 1:
                        gVar = new com.fyber.inneractive.sdk.mraid.g(linkedHashMapA, this, h1Var);
                        fVar = gVar;
                        break;
                    case 2:
                        gVar = new com.fyber.inneractive.sdk.mraid.i(linkedHashMapA, this, h1Var);
                        fVar = gVar;
                        break;
                    case 3:
                        gVar = new w(linkedHashMapA, this, h1Var);
                        fVar = gVar;
                        break;
                    case 4:
                        gVar = new q(linkedHashMapA, this, h1Var);
                        fVar = gVar;
                        break;
                    case 5:
                        gVar = new s(linkedHashMapA, this, h1Var);
                        fVar = gVar;
                        break;
                    case 6:
                        gVar = new o(linkedHashMapA, this, h1Var);
                        fVar = gVar;
                        break;
                    case 7:
                        gVar = new u(linkedHashMapA, this, h1Var);
                        fVar = gVar;
                        break;
                    case 8:
                        gVar = new t(linkedHashMapA, this, h1Var);
                        fVar = gVar;
                        break;
                    case 9:
                        gVar = new com.fyber.inneractive.sdk.mraid.r(linkedHashMapA, this, h1Var);
                        fVar = gVar;
                        break;
                    case 10:
                        gVar = new v(linkedHashMapA, this, h1Var);
                        fVar = gVar;
                        break;
                    case 11:
                        gVar = new l(linkedHashMapA, this, h1Var);
                        fVar = gVar;
                        break;
                    case 12:
                        gVar = new com.fyber.inneractive.sdk.mraid.m(linkedHashMapA, this, h1Var);
                        fVar = gVar;
                        break;
                    case 13:
                        gVar = new n(linkedHashMapA, this, h1Var);
                        fVar = gVar;
                        break;
                    case 14:
                        gVar = new p(linkedHashMapA, this, h1Var);
                        fVar = gVar;
                        break;
                    case 15:
                        gVar = new com.fyber.inneractive.sdk.mraid.h(linkedHashMapA, this, h1Var);
                        fVar = gVar;
                        break;
                    default:
                        fVar = null;
                        break;
                }
                if (fVar == null || ((fVar instanceof com.fyber.inneractive.sdk.mraid.i) && this.Q == b0.INTERSTITIAL)) {
                    IAlog.a("%s : onInternalMraidCommand: ignore command: %s", IAlog.a(this), fVar);
                    m mVar3 = this.b;
                    if (mVar3 != null) {
                        mVar3.a("window.mraidbridge.nativeCallComplete('" + host + "');");
                    }
                } else {
                    if (fVar instanceof w) {
                        synchronized (h0.s0) {
                            z0Var = this.q0;
                        }
                        if (z0Var.a >= 0) {
                        }
                    }
                    fVar.a = host;
                    IAlog.e("Processing MRaid command: %s", host);
                    if (fVar instanceof com.fyber.inneractive.sdk.mraid.e) {
                        a(new e0(this, (com.fyber.inneractive.sdk.mraid.e) fVar));
                    } else {
                        if (fVar.b()) {
                            i();
                        }
                        fVar.a();
                    }
                    m mVar4 = this.b;
                    if (mVar4 != null) {
                        mVar4.a("window.mraidbridge.nativeCallComplete('" + host + "');");
                    }
                }
            } catch (Exception unused) {
            }
        }
        return true;
    }

    @Override // com.fyber.inneractive.sdk.web.i
    public final void e() {
        b(false);
        Handler handler = com.fyber.inneractive.sdk.util.r.b;
        handler.removeCallbacks(this.u0);
        handler.removeCallbacks(this.J);
    }

    @Override // com.fyber.inneractive.sdk.web.i
    public final com.fyber.inneractive.sdk.measurement.tracker.e f() {
        return this.I;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    @Override // com.fyber.inneractive.sdk.web.h0, com.fyber.inneractive.sdk.web.v0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k() {
        boolean z;
        String externalStorageState;
        int size;
        super.k();
        m mVar = this.b;
        if (mVar == null || mVar.getContext() == null) {
            z = false;
        } else {
            try {
                size = com.fyber.inneractive.sdk.util.o.a.getPackageManager().queryIntentActivities(new Intent(this.b.getContext(), (Class<?>) InneractiveRichMediaVideoPlayerActivityCore.class), 0).size();
            } catch (Throwable unused) {
                size = 0;
            }
            if (size > 0) {
                z = true;
            }
        }
        com.fyber.inneractive.sdk.mraid.e0 e0Var = new com.fyber.inneractive.sdk.mraid.e0();
        e0Var.b = com.fyber.inneractive.sdk.util.k.k();
        e0Var.a = com.fyber.inneractive.sdk.util.k.k();
        e0Var.c = true;
        e0Var.e = z;
        try {
            externalStorageState = Environment.getExternalStorageState();
        } catch (Throwable unused2) {
            externalStorageState = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        e0Var.d = "mounted".equals(externalStorageState) && com.fyber.inneractive.sdk.util.o.a.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        a(e0Var);
    }

    @Override // com.fyber.inneractive.sdk.web.v0
    public final void n() {
        m mVar;
        if (!this.t0 && this.C && this.D && this.A && (mVar = this.b) != null) {
            mVar.a("FyberMraidVideoController.play()");
            e eVar = this.u0;
            if (eVar != null) {
                com.fyber.inneractive.sdk.util.r.b.postDelayed(eVar, 5000L);
            }
            if (this.E) {
                this.b.a("FyberMraidVideoController.mute(true)");
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.web.i
    public void setAdContent(z zVar) {
        this.s = zVar;
        if (zVar != null) {
            com.fyber.inneractive.sdk.response.e eVar = zVar.b;
            synchronized (h0.s0) {
                this.q0 = new z0(eVar);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.web.h0, com.fyber.inneractive.sdk.web.i, com.fyber.inneractive.sdk.web.j
    public final boolean a(WebView webView, String str) {
        r rVar;
        IAlog.a("IAmraidWebViewController: handleUrl = %s", str);
        if (this.b == null) {
            IAlog.a("handleUrl: web view already destroyed. Cannot handle url", new Object[0]);
            return false;
        }
        String lowerCase = str != null ? str.toLowerCase(Locale.US) : null;
        if (lowerCase != null) {
            Locale locale = Locale.US;
            if (lowerCase.startsWith("FyMraidVideo".toLowerCase(locale))) {
                if (lowerCase.endsWith("fyMraidVideoAd".toLowerCase(locale))) {
                    com.fyber.inneractive.sdk.config.v vVar = IAConfigManager.Q.u;
                    com.fyber.inneractive.sdk.config.r rVar2 = vVar != null ? vVar.b : null;
                    if (!(rVar2 == null ? false : rVar2.a(false, "e_61"))) {
                        IAlog.a("%sEvent 61 is disabled", IAlog.a(this));
                    } else {
                        IAlog.e("Dispatching MRAID Video detection event", new Object[0]);
                        com.fyber.inneractive.sdk.response.e eVar = this.t;
                        if (eVar == null) {
                            z zVar = this.s;
                            eVar = zVar == null ? null : zVar.b;
                        }
                        com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.MRAID_VIDEO_DETECTED;
                        InneractiveAdRequest inneractiveAdRequest = this.r;
                        z zVar2 = this.s;
                        JSONArray jSONArrayB = (zVar2 == null || (rVar = zVar2.c) == null) ? null : rVar.b();
                        com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVar);
                        wVar.c = uVar;
                        wVar.a = inneractiveAdRequest;
                        wVar.d = jSONArrayB;
                        wVar.a((String) null);
                    }
                    this.D = true;
                    n();
                } else if (lowerCase.endsWith("fyMraidVideoAdPlaybackFailure".toLowerCase(locale))) {
                    IAlog.b("MRAID Video has not started in a timely fashion, showing close button", new Object[0]);
                    w0 w0Var = this.g;
                    if (w0Var != null) {
                        this.X = false;
                        ((a0) w0Var).b(false);
                        com.fyber.inneractive.sdk.network.t tVar = com.fyber.inneractive.sdk.network.t.MRAID_VIDEO_HAS_NOT_STARTED_PLAYING_IN_A_TIMELY_FASHION;
                        InneractiveAdRequest inneractiveAdRequest2 = this.r;
                        z zVar3 = this.s;
                        com.fyber.inneractive.sdk.response.e eVar2 = zVar3 == null ? null : zVar3.b;
                        JSONArray jSONArrayB2 = zVar3 == null ? null : zVar3.c.b();
                        com.fyber.inneractive.sdk.network.w wVar2 = new com.fyber.inneractive.sdk.network.w(eVar2);
                        wVar2.b = tVar;
                        wVar2.a = inneractiveAdRequest2;
                        wVar2.d = jSONArrayB2;
                        wVar2.a("video_timeout_in_msecs", String.valueOf(5000)).a((String) null);
                    }
                    w0 w0Var2 = this.g;
                    if (w0Var2 != null) {
                        ((a0) w0Var2).a(new MraidVideoFailedToDisplayError());
                    }
                } else if (str.toLowerCase(locale).endsWith("fyMraidVideoAdCompleted".toLowerCase(locale))) {
                    w0 w0Var3 = this.g;
                    if (w0Var3 instanceof com.fyber.inneractive.sdk.web.f0) {
                        ((com.fyber.inneractive.sdk.web.f0) w0Var3).b();
                    }
                }
                return true;
            }
        }
        return super.a(webView, str);
    }

    @Override // com.fyber.inneractive.sdk.web.h0, com.fyber.inneractive.sdk.web.i, com.fyber.inneractive.sdk.web.l
    public final void a(boolean z) {
        m mVar;
        super.a(z && !this.t0);
        if (this.D && this.C && this.A && (mVar = this.b) != null && (!z || !this.t0)) {
            StringBuilder sb = new StringBuilder("FyberMraidVideoController.");
            sb.append(z ? "play" : "pause");
            sb.append("();");
            mVar.a(sb.toString());
        }
        if (this.b == null || !z) {
            return;
        }
        Handler handler = com.fyber.inneractive.sdk.util.r.b;
        handler.postDelayed(new f(this), 1L);
        handler.postDelayed(new f(this), 100L);
        handler.postDelayed(new f(this), 250L);
        handler.postDelayed(new f(this), 1000L);
    }
}
