package com.fyber.inneractive.sdk.flow.promo.ignite.controller;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.flow.y;
import com.fyber.inneractive.sdk.ignite.r;
import com.fyber.inneractive.sdk.network.u;
import com.fyber.inneractive.sdk.network.z;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.o;
import java.lang.ref.WeakReference;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l {
    public final WeakReference a;

    public l(m mVar) {
        this.a = new WeakReference(mVar);
    }

    @JavascriptInterface
    public void onBackButtonPressed() {
        m mVar = (m) this.a.get();
        if (mVar == null) {
            return;
        }
        IAlog.a("%s: onBackButtonPressed() called from HTML", m.I);
        mVar.G.a();
        a aVar = mVar.h;
        if (aVar != null) {
            aVar.a.b.z.a();
            aVar.a.b.y.set(false);
        }
    }

    @JavascriptInterface
    public void onCancelButtonPressed() {
        m mVar = (m) this.a.get();
        if (mVar == null) {
            return;
        }
        mVar.a(true, mVar.m);
        if (mVar.q.compareAndSet(false, true)) {
            u uVar = u.IGNITE_FLOW_CANCEL_INSTALL_CLICKED;
            r rVarK = mVar.k();
            IAlog.a("%s: sendEvent %s", m.I, uVar);
            x xVarJ = mVar.j();
            if (xVarJ != null) {
                xVarJ.a(uVar, rVarK);
            }
        }
    }

    @JavascriptInterface
    public void onCloseButtonPressed() {
        m mVar = (m) this.a.get();
        if (mVar == null) {
            return;
        }
        IAlog.a("%s: onCloseButtonPressed() called from HTML", m.I);
        mVar.G.a();
        a aVar = mVar.h;
        if (aVar != null) {
            aVar.a.b.z.a();
            aVar.a.b.y.set(false);
        }
    }

    @JavascriptInterface
    public void onInstallButtonPressed() throws JSONException {
        m mVar = (m) this.a.get();
        if (mVar == null) {
            return;
        }
        String str = m.I;
        IAlog.a("%s: onInstallButtonPressed() called from HTML", str);
        com.fyber.inneractive.sdk.ignite.j jVar = mVar.f;
        com.fyber.inneractive.sdk.flow.promo.ignite.model.a aVar = mVar.e;
        jVar.a(aVar.a, new com.fyber.inneractive.sdk.ignite.i(aVar.b, mVar.k(), mVar.j));
        if (mVar.r.compareAndSet(false, true)) {
            u uVar = u.IGNITE_FLOW_INSTALL_CLICKED;
            r rVarK = mVar.k();
            IAlog.a("%s: sendEvent %s", str, uVar);
            x xVarJ = mVar.j();
            if (xVarJ != null) {
                xVarJ.a(uVar, rVarK);
            }
        }
        a aVar2 = mVar.h;
        if (aVar2 != null) {
            aVar2.a.a.b();
        }
    }

    @JavascriptInterface
    public void onOpenButtonPressed() throws JSONException {
        Intent launchIntentForPackage;
        m mVar = (m) this.a.get();
        if (mVar == null) {
            return;
        }
        String str = m.I;
        IAlog.a("%s: onOpenButtonPressed() called from HTML", str);
        a aVar = mVar.h;
        if (aVar != null) {
            aVar.a.a.b();
        }
        String str2 = mVar.e.a;
        if (TextUtils.isEmpty(str2)) {
            IAlog.f("%s: Bundle ID is null", str);
            return;
        }
        if (TextUtils.isEmpty(mVar.e.d)) {
            launchIntentForPackage = o.a.getPackageManager().getLaunchIntentForPackage(str2);
        } else {
            launchIntentForPackage = new Intent("android.intent.action.MAIN");
            launchIntentForPackage.setClassName(str2, mVar.e.d);
        }
        if (launchIntentForPackage == null) {
            IAlog.f("%s: no launch intent for %s - leaving promo unchanged", str, str2);
            return;
        }
        launchIntentForPackage.setFlags(268435456);
        try {
            o.a.startActivity(launchIntentForPackage);
            com.fyber.inneractive.sdk.flow.promo.ignite.c cVar = mVar.H;
            if (cVar != null) {
                com.fyber.inneractive.sdk.flow.promo.ignite.e eVar = (com.fyber.inneractive.sdk.flow.promo.ignite.e) cVar;
                eVar.a(new com.fyber.inneractive.sdk.flow.promo.observer.c(eVar.f(), eVar.g, com.fyber.inneractive.sdk.flow.promo.observer.b.IGNITE, 2));
            }
        } catch (ActivityNotFoundException e) {
            IAlog.f("%s: %s launcher activity not found - restarting install", m.I, str2);
            x xVarJ = mVar.j();
            if (xVarJ != null) {
                String simpleName = e.getClass().getSimpleName();
                String message = e.getMessage();
                y yVar = xVarJ.a;
                z.a(simpleName, message, yVar.a, yVar.b);
            }
            mVar.w.set(false);
            mVar.g();
        } catch (Throwable th) {
            IAlog.b("%s: Failed to launch app: %s \u2014 %s", m.I, str2, th.getMessage());
            x xVarJ2 = mVar.j();
            if (xVarJ2 != null) {
                String simpleName2 = th.getClass().getSimpleName();
                String message2 = th.getMessage();
                y yVar2 = xVarJ2.a;
                z.a(simpleName2, message2, yVar2.a, yVar2.b);
            }
        }
    }

    @JavascriptInterface
    public void onNavigatedInsideStorePage() {
    }

    @JavascriptInterface
    public void onNavigatedToMainPage() {
    }

    @JavascriptInterface
    public void onTransitionEnded() {
    }

    @JavascriptInterface
    public void onTransitionStarting() {
    }
}
