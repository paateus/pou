package com.fyber.inneractive.sdk.flow;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ImageView;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdSpotManager;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.InneractiveMediationName;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j0 implements k0, t0 {
    public final String a;
    public InneractiveAdSpot.RequestListener b;
    public InneractiveAdRequest c;
    public g0 d;
    public z e;
    public u0 f;
    public final HashSet g;
    public o h;
    public i0 i;
    public r l;
    public com.fyber.inneractive.sdk.rtb.watermark.b m;
    public boolean j = true;
    public boolean k = false;
    public final AtomicBoolean n = new AtomicBoolean(false);
    public final Object o = new Object();

    public j0() {
        String string = UUID.randomUUID().toString();
        this.a = string;
        this.g = new HashSet();
        IAlog.a("%sInneractiveAdSpotImpl created with UID: %s", IAlog.a(this), string);
    }

    @Override // com.fyber.inneractive.sdk.flow.k0
    public final void a() throws JSONException {
        z zVar;
        com.fyber.inneractive.sdk.config.global.r rVar;
        z zVar2 = this.e;
        if (zVar2 != null) {
            if (zVar2.b() && (zVar = this.e) != null && !zVar.e) {
                String string = Arrays.toString(Thread.currentThread().getStackTrace());
                IAlog.a("Firing Event 803 - Stack trace - %s", string);
                com.fyber.inneractive.sdk.network.t tVar = com.fyber.inneractive.sdk.network.t.IA_AD_DESTROYED_WITHOUT_SHOW;
                z zVar3 = this.e;
                InneractiveAdRequest inneractiveAdRequest = zVar3.a;
                com.fyber.inneractive.sdk.response.e eVar = zVar3.b;
                o oVar = this.h;
                r rVar2 = this.l;
                com.fyber.inneractive.sdk.config.global.r rVar3 = rVar2 != null ? rVar2.c : null;
                JSONArray jSONArrayB = (oVar == null || (rVar = oVar.c) == null) ? rVar3 != null ? rVar3.b() : null : rVar.b();
                com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVar);
                wVar.b = tVar;
                wVar.a = inneractiveAdRequest;
                wVar.d = jSONArrayB;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("stack_trace", string);
                } catch (Exception unused) {
                    IAlog.f("Got exception adding param to json object: %s, %s", "stack_trace", string);
                }
                wVar.f.put(jSONObject);
                wVar.a((String) null);
            }
            this.e.destroy();
            this.e = null;
        }
        this.f = null;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void addUnitController(InneractiveUnitController inneractiveUnitController) {
        if (inneractiveUnitController != null) {
            u0 u0Var = (u0) inneractiveUnitController;
            u0Var.setAdSpot(this);
            if (this.g.size() > 0) {
                Iterator it = new HashSet(this.g).iterator();
                while (it.hasNext()) {
                    InneractiveUnitController inneractiveUnitController2 = (InneractiveUnitController) it.next();
                    if (inneractiveUnitController2.getClass().equals(inneractiveUnitController.getClass())) {
                        removeUnitController(inneractiveUnitController2);
                    }
                }
            }
            this.g.add(u0Var);
            if (this.e != null) {
                Iterator it2 = this.g.iterator();
                while (it2.hasNext()) {
                    u0 u0Var2 = (u0) it2.next();
                    if (u0Var2.supports(this)) {
                        this.f = u0Var2;
                        return;
                    }
                }
            }
        }
    }

    public final void b() throws JSONException {
        Bitmap bitmap;
        this.n.set(true);
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            ((InneractiveUnitController) it.next()).destroy();
        }
        this.g.clear();
        a((z) null);
        this.b = null;
        com.fyber.inneractive.sdk.rtb.watermark.b bVar = this.m;
        if (bVar != null) {
            IAlog.a("%s destroy called", "InneractiveWatermark");
            ImageView imageView = bVar.a;
            if (imageView != null) {
                Drawable background = imageView.getBackground();
                if ((background instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) background).getBitmap()) != null) {
                    try {
                        bitmap.recycle();
                    } catch (Throwable unused) {
                    }
                }
            }
            com.fyber.inneractive.sdk.util.v.a(bVar.a);
            bVar.a = null;
            this.m = null;
        }
        a();
        InneractiveAdSpotManager.get().removeSpot(this);
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void destroy() throws JSONException {
        IAlog.a("%sInneractiveAdSpotImpl spot destroy: %s", IAlog.a(this), this.a);
        if (Looper.myLooper() == null || Looper.getMainLooper() != Looper.myLooper()) {
            com.fyber.inneractive.sdk.util.r.b.post(new f0(this));
        } else {
            b();
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final z getAdContent() {
        return this.e;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final InneractiveAdRequest getCurrentProcessedRequest() {
        return this.c;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final String getLocalUniqueId() {
        return this.a;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final InneractiveMediationName getMediationName() {
        return IAConfigManager.Q.n;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final String getMediationNameString() {
        return IAConfigManager.Q.m;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final String getMediationVersion() {
        return IAConfigManager.Q.o;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final String getRequestedSpotId() {
        InneractiveAdRequest inneractiveAdRequest = this.c;
        return inneractiveAdRequest != null ? inneractiveAdRequest.getSpotId() : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final InneractiveUnitController getSelectedUnitController() {
        return this.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isReady() throws JSONException {
        boolean z;
        z zVar;
        z zVar2 = this.e;
        if (zVar2 == null) {
            return false;
        }
        com.fyber.inneractive.sdk.response.e eVar = zVar2.b;
        if (eVar != null) {
            z = eVar.a < System.currentTimeMillis();
        }
        if (z && (zVar = this.e) != null) {
            com.fyber.inneractive.sdk.response.e eVar2 = zVar.b;
            if (!this.k && eVar2 != null) {
                long jCurrentTimeMillis = (System.currentTimeMillis() - eVar2.c) / 60000;
                long j = eVar2.b;
                long j2 = jCurrentTimeMillis - j;
                IAlog.a("Firing Event 802 - AdExpired - time passed- " + j2 + ", sessionTimeOut - " + j, new Object[0]);
                com.fyber.inneractive.sdk.network.t tVar = com.fyber.inneractive.sdk.network.t.IA_AD_EXPIRED;
                InneractiveAdRequest inneractiveAdRequest = zVar.a;
                JSONArray jSONArrayB = zVar.c.b();
                com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVar2);
                wVar.b = tVar;
                wVar.a = inneractiveAdRequest;
                wVar.d = jSONArrayB;
                JSONObject jSONObject = new JSONObject();
                Long lValueOf = Long.valueOf(j2);
                try {
                    jSONObject.put("time_passed", lValueOf);
                } catch (Exception unused) {
                    IAlog.f("Got exception adding param to json object: %s, %s", "time_passed", lValueOf);
                }
                Long lValueOf2 = Long.valueOf(j);
                try {
                    jSONObject.put("timeout", lValueOf2);
                } catch (Exception unused2) {
                    IAlog.f("Got exception adding param to json object: %s, %s", "timeout", lValueOf2);
                }
                wVar.f.put(jSONObject);
                wVar.a((String) null);
                this.k = true;
            }
        }
        return !z && this.e.c();
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void loadAd(String str) {
        if (this.n.get()) {
            IAlog.a("%s : loadAd: spot is already destroyed", IAlog.a(this));
            a(this.e);
            return;
        }
        IAlog.a("%s : InneractiveAdSpotImpl Start load ad process", IAlog.a(this));
        if (IAConfigManager.c()) {
            IAConfigManager.e();
            IAlog.a("%sIAB TCF purpose 1 disabled, dropping request", IAlog.a(this));
            InneractiveAdSpot.RequestListener requestListener = this.b;
            if (requestListener != null) {
                requestListener.onInneractiveFailedAdRequest(this, InneractiveErrorCode.IAB_TCF_PURPOSE_1_DISABLED);
                return;
            }
            return;
        }
        IAConfigManager iAConfigManager = IAConfigManager.Q;
        iAConfigManager.K.set(true);
        if (str == null || TextUtils.isEmpty(str)) {
            InneractiveAdSpot.RequestListener requestListener2 = this.b;
            if (requestListener2 != null) {
                requestListener2.onInneractiveFailedAdRequest(this, InneractiveErrorCode.INVALID_INPUT);
                return;
            }
            return;
        }
        if (!InneractiveAdManager.wasInitialized()) {
            InneractiveAdSpot.RequestListener requestListener3 = this.b;
            if (requestListener3 != null) {
                requestListener3.onInneractiveFailedAdRequest(this, InneractiveErrorCode.SDK_NOT_INITIALIZED);
                return;
            }
            return;
        }
        com.fyber.inneractive.sdk.metrics.d.d.a(this.a).c();
        String str2 = this.a;
        this.l = new r(str2);
        if (this.d == null) {
            this.d = new g0(this);
        }
        com.fyber.inneractive.sdk.bidder.adm.y yVar = new com.fyber.inneractive.sdk.bidder.adm.y(str, str2);
        com.fyber.inneractive.sdk.config.global.r rVarA = com.fyber.inneractive.sdk.config.global.r.a();
        e0 e0Var = new e0(this, yVar, rVarA, str);
        IAlog.a("%s initOmidSdkIfNeeded", IAlog.a(this));
        if (IAConfigManager.g()) {
            Application application = com.fyber.inneractive.sdk.util.o.a;
            IAlog.c("initOmidSdk", new Object[0]);
            com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.config.e0(iAConfigManager, application));
        }
        iAConfigManager.G.a();
        com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.bidder.adm.t(yVar, e0Var, rVarA));
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void removeUnitController(InneractiveUnitController inneractiveUnitController) {
        if (inneractiveUnitController != null) {
            u0 u0Var = this.f;
            if (u0Var != null && u0Var.equals(inneractiveUnitController)) {
                this.f.destroy();
                this.f = null;
            }
            this.g.remove(inneractiveUnitController);
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void requestAd(InneractiveAdRequest inneractiveAdRequest) {
        if (IAConfigManager.c()) {
            IAConfigManager.e();
            IAlog.a("%sIAB TCF purpose 1 disabled, dropping request", IAlog.a(this));
            InneractiveAdSpot.RequestListener requestListener = this.b;
            if (requestListener != null) {
                requestListener.onInneractiveFailedAdRequest(this, InneractiveErrorCode.IAB_TCF_PURPOSE_1_DISABLED);
                return;
            }
            return;
        }
        IAConfigManager.Q.K.set(true);
        IAlog.a("%srequestAd called with request: %s", IAlog.a(this), inneractiveAdRequest);
        if (inneractiveAdRequest == null && this.c == null) {
            IAlog.b("%srequestAd called with a null request, but no previous request is available! Cannot continue", IAlog.a(this));
            InneractiveAdSpot.RequestListener requestListener2 = this.b;
            if (requestListener2 != null) {
                requestListener2.onInneractiveFailedAdRequest(this, InneractiveErrorCode.INVALID_INPUT);
                return;
            }
            return;
        }
        if (!InneractiveAdManager.wasInitialized()) {
            InneractiveAdSpot.RequestListener requestListener3 = this.b;
            if (requestListener3 != null) {
                requestListener3.onInneractiveFailedAdRequest(this, InneractiveErrorCode.SDK_NOT_INITIALIZED);
                return;
            }
            return;
        }
        InneractiveAdRequest inneractiveAdRequest2 = inneractiveAdRequest != null ? inneractiveAdRequest : this.c;
        String str = this.a;
        inneractiveAdRequest2.b = str;
        com.fyber.inneractive.sdk.metrics.d.d.a(str).c();
        if (this.g.isEmpty()) {
            IAlog.b("%srequestAd called but no AdUnitControllers exist! Cannot continue", IAlog.a(this));
            if (this.b != null) {
                if (inneractiveAdRequest == null) {
                    inneractiveAdRequest = this.c;
                }
                a(inneractiveAdRequest, null);
                this.b.onInneractiveFailedAdRequest(this, InneractiveErrorCode.INVALID_INPUT);
                return;
            }
            return;
        }
        o oVar = this.h;
        if (oVar != null) {
            boolean z = inneractiveAdRequest != null || this.c == null;
            n nVar = oVar.g;
            if (nVar != null) {
                IAConfigManager.removeListener(nVar);
            }
            com.fyber.inneractive.sdk.network.m mVar = oVar.d;
            if (mVar != null) {
                mVar.a();
                oVar.d = null;
            }
            oVar.a(z);
            oVar.b = null;
        }
        if (inneractiveAdRequest != null) {
            InneractiveAdRequest inneractiveAdRequest3 = this.c;
            if (inneractiveAdRequest3 != null) {
                inneractiveAdRequest.setSelectedUnitConfig(inneractiveAdRequest3.getSelectedUnitConfig());
            }
            this.c = inneractiveAdRequest;
            z zVar = this.e;
            if (zVar != null) {
                zVar.destroy();
                this.j = true;
            }
            Iterator it = this.g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    this.c.a = false;
                    break;
                } else if (((u0) it.next()) instanceof InneractiveFullscreenUnitController) {
                    break;
                }
            }
        }
        this.h = new o(this.a);
        if (this.d == null) {
            this.d = new g0(this);
        }
        IAlog.a("%sFound ad source for request! %s", IAlog.a(this), this.h);
        IAlog.a("%s initOmidSdkIfNeeded", IAlog.a(this));
        if (IAConfigManager.g()) {
            Application application = com.fyber.inneractive.sdk.util.o.a;
            IAlog.c("initOmidSdk", new Object[0]);
            com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.config.e0(IAConfigManager.Q, application));
        }
        IAConfigManager.Q.G.a();
        o oVar2 = this.h;
        if (oVar2 != null) {
            InneractiveAdRequest inneractiveAdRequest4 = this.c;
            oVar2.b = this.d;
            if (IAConfigManager.d()) {
                oVar2.c(inneractiveAdRequest4);
                return;
            }
            n nVar2 = new n(oVar2, inneractiveAdRequest4);
            oVar2.g = nVar2;
            IAConfigManager.addListener(nVar2);
            IAConfigManager.a();
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void setMediationName(InneractiveMediationName inneractiveMediationName) {
        InneractiveAdManager.setMediationName(inneractiveMediationName);
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void setMediationVersion(String str) {
        InneractiveAdManager.setMediationVersion(str);
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void setRequestListener(InneractiveAdSpot.RequestListener requestListener) {
        IAlog.a("%ssetRequestListener called with: %s", IAlog.a(this), requestListener);
        this.b = requestListener;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void setMediationName(String str) {
        InneractiveAdManager.setMediationName(str);
    }

    @Override // com.fyber.inneractive.sdk.flow.t0
    public final void a(i0 i0Var) {
        this.i = i0Var;
        requestAd(null);
    }

    public static String a(j0 j0Var) {
        j0Var.getClass();
        return IAlog.a(j0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.e eVar) {
        UnitDisplayType unitDisplayType;
        com.fyber.inneractive.sdk.response.e eVar2;
        if (inneractiveAdRequest == null || inneractiveAdRequest.getSelectedUnitConfig() == null) {
            unitDisplayType = null;
        } else if (((com.fyber.inneractive.sdk.config.w0) inneractiveAdRequest.getSelectedUnitConfig()).c != null) {
            unitDisplayType = ((com.fyber.inneractive.sdk.config.w0) inneractiveAdRequest.getSelectedUnitConfig()).c.b;
        } else if (((com.fyber.inneractive.sdk.config.w0) inneractiveAdRequest.getSelectedUnitConfig()).f != null) {
            unitDisplayType = ((com.fyber.inneractive.sdk.config.w0) inneractiveAdRequest.getSelectedUnitConfig()).f.j;
        }
        z zVar = this.e;
        com.fyber.inneractive.sdk.response.e eVar3 = (zVar == null || (eVar2 = zVar.b) == null) ? eVar : eVar2;
        String str = this.a;
        if (unitDisplayType == null && eVar3 != null) {
            unitDisplayType = eVar3.n;
        }
        UnitDisplayType unitDisplayType2 = unitDisplayType;
        z zVar2 = this.e;
        new com.fyber.inneractive.sdk.metrics.c(eVar3, inneractiveAdRequest, str, unitDisplayType2, zVar2 != null ? zVar2.c.b() : null).a();
    }

    public final void a(z zVar) {
        synchronized (this.o) {
            try {
                r rVar = this.l;
                if (rVar != null) {
                    rVar.a(true);
                    rVar.b = null;
                    this.l = null;
                }
                o oVar = this.h;
                if (oVar != null) {
                    n nVar = oVar.g;
                    if (nVar != null) {
                        IAConfigManager.removeListener(nVar);
                    }
                    com.fyber.inneractive.sdk.network.m mVar = oVar.d;
                    if (mVar != null) {
                        mVar.a();
                        oVar.d = null;
                    }
                    oVar.a(true);
                    oVar.b = null;
                    this.h = null;
                }
                if (zVar != null) {
                    zVar.destroy();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot
    public final void loadAd(String str, String str2) {
        IAConfigManager iAConfigManager = IAConfigManager.Q;
        com.fyber.inneractive.sdk.config.j jVar = iAConfigManager.v;
        com.fyber.inneractive.sdk.config.v vVar = iAConfigManager.u;
        if (vVar != null && vVar.b.a(true, "ext_wm") && jVar != null && !TextUtils.isEmpty(str2)) {
            this.m = new com.fyber.inneractive.sdk.rtb.watermark.b(jVar.a(), str2);
        }
        loadAd(str);
    }
}
