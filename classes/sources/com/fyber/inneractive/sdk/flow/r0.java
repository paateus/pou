package com.fyber.inneractive.sdk.flow;

import android.app.Activity;
import android.os.SystemClock;
import android.view.View;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.x1;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class r0 extends d0 implements com.fyber.inneractive.sdk.interfaces.f {
    public com.fyber.inneractive.sdk.interfaces.e k;
    public Runnable l;
    public x1 m;
    public Runnable n;
    public x1 o;
    public long r;
    public o0 w;
    public boolean p = false;
    public boolean q = false;
    public boolean s = false;
    public boolean t = false;
    public final com.fyber.inneractive.sdk.util.a u = new com.fyber.inneractive.sdk.util.a();
    public final com.fyber.inneractive.sdk.util.a v = new com.fyber.inneractive.sdk.util.a();
    public boolean x = false;
    public boolean y = false;

    public abstract boolean I();

    public final void J() {
        if (this.l == null) {
            long jM = M();
            this.r = jM;
            this.l = new n0(this, jM);
            IAlog.a("%senabling close with delay %d", IAlog.a(this), Long.valueOf(this.r));
            z zVar = this.b;
            boolean zB = zVar != null ? b(zVar) : false;
            if (!zB || I()) {
                if (this.q) {
                    return;
                }
                this.q = true;
                x1 x1Var = new x1(TimeUnit.MILLISECONDS, this.r);
                this.m = x1Var;
                x1Var.e = new p0(this);
                x1Var.d = false;
                x1Var.c.sendEmptyMessage(1932593528);
                return;
            }
            if (zB) {
                com.fyber.inneractive.sdk.interfaces.e eVar = this.k;
                if (eVar != null) {
                    eVar.showCloseCountdown();
                }
                o0 o0Var = new o0(this, this.r + 100);
                this.w = o0Var;
                o0Var.start();
            }
        }
    }

    public abstract int K();

    public abstract int L();

    public abstract long M();

    public abstract boolean N();

    public final void O() {
        if (this.x) {
            this.x = false;
            IAlog.a("%sresuming close flow - overlay dismissed", IAlog.a(this));
            x1 x1Var = this.m;
            if (x1Var != null) {
                x1Var.d = false;
                x1Var.a(SystemClock.uptimeMillis());
            }
            x1 x1Var2 = this.o;
            if (x1Var2 != null) {
                x1Var2.d = false;
                x1Var2.a(SystemClock.uptimeMillis());
            }
            if (this.y) {
                this.y = false;
                Runnable runnable = this.l;
                if (runnable == null) {
                    runnable = this.n;
                }
                if (runnable != null) {
                    com.fyber.inneractive.sdk.util.r.b.post(runnable);
                }
            }
        }
    }

    public abstract long a(long j);

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public void a(com.fyber.inneractive.sdk.interfaces.e eVar, Activity activity) throws InneractiveUnitController.AdDisplayError {
        if (this.a == null) {
            IAlog.f("%sYou must set the spot to render before calling renderAd", IAlog.a(this));
            throw new InneractiveUnitController.AdDisplayError("No spot ad to render");
        }
        if (eVar != null) {
            this.k = eVar;
        } else {
            IAlog.f("%srenderAd called with a null activity!", IAlog.a(this));
            throw new InneractiveUnitController.AdDisplayError("Activity is null");
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public void b(com.fyber.inneractive.sdk.flow.promo.observer.a aVar) {
        IAlog.f("InneractiveFullscreenAdRendererImpl : registerObserver: %s doesnt support Store Promo", getClass().getName());
    }

    public abstract boolean b(z zVar);

    public final void d(boolean z) throws JSONException {
        com.fyber.inneractive.sdk.network.w wVar;
        if (this.b == null) {
            com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.MRAID_CUSTOM_CLOSE_DETECTED;
            wVar = new com.fyber.inneractive.sdk.network.w((com.fyber.inneractive.sdk.response.e) null);
            wVar.c = uVar;
            wVar.a = null;
            wVar.d = null;
        } else {
            com.fyber.inneractive.sdk.network.u uVar2 = com.fyber.inneractive.sdk.network.u.MRAID_CUSTOM_CLOSE_DETECTED;
            z zVar = this.b;
            InneractiveAdRequest inneractiveAdRequest = zVar.a;
            com.fyber.inneractive.sdk.response.e eVar = zVar.b;
            JSONArray jSONArrayB = zVar.c.b();
            com.fyber.inneractive.sdk.network.w wVar2 = new com.fyber.inneractive.sdk.network.w(eVar);
            wVar2.c = uVar2;
            wVar2.a = inneractiveAdRequest;
            wVar2.d = jSONArrayB;
            wVar = wVar2;
        }
        JSONObject jSONObject = new JSONObject();
        Boolean boolValueOf = Boolean.valueOf(z);
        try {
            jSONObject.put("fyber_close_enabled", boolValueOf);
        } catch (Exception unused) {
            IAlog.f("Got exception adding param to json object: %s, %s", "fyber_close_enabled", boolValueOf);
        }
        wVar.f.put(jSONObject);
        wVar.a((String) null);
    }

    @Override // com.fyber.inneractive.sdk.flow.d0, com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public void destroy() {
        this.x = false;
        this.y = false;
        Runnable runnable = this.l;
        if (runnable != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnable);
            this.l = null;
        }
        Runnable runnable2 = this.n;
        if (runnable2 != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnable2);
            this.n = null;
        }
        com.fyber.inneractive.sdk.interfaces.e eVar = this.k;
        if (eVar != null) {
            eVar.destroy();
        }
        this.k = null;
        o0 o0Var = this.w;
        if (o0Var != null) {
            o0Var.cancel();
            this.w = null;
        }
        x1 x1Var = this.o;
        if (x1Var != null) {
            x1Var.e = null;
            this.o = null;
        }
        x1 x1Var2 = this.m;
        if (x1Var2 != null) {
            x1Var2.e = null;
            this.m = null;
        }
        super.destroy();
    }

    public final void e(boolean z) {
        com.fyber.inneractive.sdk.network.w wVar;
        this.p = true;
        if (z) {
            if (this.b == null) {
                com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.FAIL_SAFE_ACTIVATED;
                wVar = new com.fyber.inneractive.sdk.network.w((com.fyber.inneractive.sdk.response.e) null);
                wVar.c = uVar;
                wVar.a = null;
                wVar.d = null;
            } else {
                com.fyber.inneractive.sdk.network.u uVar2 = com.fyber.inneractive.sdk.network.u.FAIL_SAFE_ACTIVATED;
                z zVar = this.b;
                InneractiveAdRequest inneractiveAdRequest = zVar.a;
                com.fyber.inneractive.sdk.response.e eVar = zVar.b;
                JSONArray jSONArrayB = zVar.c.b();
                wVar = new com.fyber.inneractive.sdk.network.w(eVar);
                wVar.c = uVar2;
                wVar.a = inneractiveAdRequest;
                wVar.d = jSONArrayB;
            }
            JSONObject jSONObject = new JSONObject();
            Boolean boolValueOf = Boolean.valueOf(N());
            try {
                jSONObject.put("is_endcard", boolValueOf);
            } catch (Exception unused) {
                IAlog.f("Got exception adding param to json object: %s, %s", "is_endcard", boolValueOf);
            }
            wVar.f.put(jSONObject);
            wVar.a((String) null);
        }
        com.fyber.inneractive.sdk.interfaces.e eVar2 = this.k;
        if (eVar2 != null) {
            eVar2.showCloseButton(z, L(), K());
            if (z) {
                return;
            }
            com.fyber.inneractive.sdk.util.a aVar = this.v;
            aVar.d = 0L;
            aVar.e = 0L;
            aVar.f = 0L;
            aVar.b = false;
            aVar.a(false);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.d0, com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public final void initialize(InneractiveAdSpot inneractiveAdSpot) {
        super.initialize(inneractiveAdSpot);
        this.v.a = inneractiveAdSpot;
        this.u.a = inneractiveAdSpot;
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final View x() {
        com.fyber.inneractive.sdk.interfaces.e eVar = this.k;
        if (eVar != null) {
            return eVar.getLayout();
        }
        return null;
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final int y() {
        com.fyber.inneractive.sdk.interfaces.e eVar = this.k;
        if (eVar == null || eVar.getLayout() == null) {
            return 1;
        }
        return this.k.getLayout().getHeight();
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final int z() {
        com.fyber.inneractive.sdk.interfaces.e eVar = this.k;
        if (eVar == null || eVar.getLayout() == null) {
            return 1;
        }
        return this.k.getLayout().getWidth();
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public void b(boolean z) {
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public void a(com.fyber.inneractive.sdk.flow.promo.observer.a aVar) {
        IAlog.f("InneractiveFullscreenAdRendererImpl : unregisterObserver: %s doesnt support Store Promo", getClass().getName());
    }
}
