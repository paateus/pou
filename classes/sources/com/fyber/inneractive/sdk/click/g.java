package com.fyber.inneractive.sdk.click;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.fyber.inneractive.sdk.activities.InneractiveBaseActivity;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.flow.z;
import com.fyber.inneractive.sdk.ignite.s;
import com.fyber.inneractive.sdk.network.u;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.d0;
import com.fyber.inneractive.sdk.util.h1;
import com.fyber.inneractive.sdk.util.v;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g extends a {
    public boolean a;
    public f b;
    public final h1 c;
    public final com.fyber.inneractive.sdk.util.g d;
    public boolean e = false;
    public final com.fyber.inneractive.sdk.flow.promo.ignite.e f;
    public final z g;
    public final WeakReference h;

    public g(z zVar, f fVar, h1 h1Var, com.fyber.inneractive.sdk.util.g gVar, View view) {
        this.b = fVar;
        this.c = h1Var;
        this.d = gVar;
        this.g = zVar;
        this.f = zVar != null ? zVar.a() : null;
        this.h = view != null ? new WeakReference(view) : null;
    }

    @Override // com.fyber.inneractive.sdk.click.a
    public final b a(Context context, Uri uri, List list) throws JSONException {
        ViewGroup viewGroup;
        s sVar;
        com.fyber.inneractive.sdk.flow.promo.b bVar;
        WeakReference weakReference;
        Activity activity;
        Activity activity2 = !(context instanceof Activity) ? null : (Activity) context;
        if (activity2 == null) {
            Context contextA = IAConfigManager.Q.v.a();
            activity2 = !(contextA instanceof Activity) ? null : (Activity) contextA;
        }
        if (activity2 == null || activity2.isDestroyed() || activity2.isFinishing()) {
            IAlog.f("%s : No surface to show on the Ignite Promo", IAlog.a(d0.class));
            viewGroup = null;
        } else {
            viewGroup = (FrameLayout) activity2.findViewById(R.id.content);
        }
        if (viewGroup == null && (weakReference = this.h) != null) {
            View view = (View) weakReference.get();
            if (view != null) {
                View rootView = view.getRootView();
                View viewFindViewById = rootView != null ? rootView.findViewById(R.id.content) : null;
                Context context2 = viewFindViewById != null ? viewFindViewById.getContext() : view.getContext();
                for (int i = 0; (context2 instanceof ContextWrapper) && i < 10; i++) {
                    if (context2 instanceof Activity) {
                        activity = (Activity) context2;
                        break;
                    }
                    context2 = ((ContextWrapper) context2).getBaseContext();
                }
                activity = null;
                if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
                    viewGroup = (ViewGroup) activity.findViewById(R.id.content);
                }
            } else {
                activity = null;
                if (activity != null) {
                    viewGroup = (ViewGroup) activity.findViewById(R.id.content);
                }
            }
        }
        if (viewGroup == null) {
            IAlog.f("%s%s: Unable to resolve parent layout, falling back to URL open", IAlog.a(d0.class), "IgniteGooglePlay");
            IAConfigManager.Q.F.a(com.fyber.inneractive.sdk.ignite.o.NO_PARENT_LAYOUT, (String) null);
            return null;
        }
        com.fyber.inneractive.sdk.flow.promo.ignite.e eVar = this.f;
        if (eVar == null) {
            IAlog.f("%s%s: Ignite promo manager is null, falling back to URL open", IAlog.a(d0.class), "IgniteGooglePlay");
            IAConfigManager.Q.F.a(com.fyber.inneractive.sdk.ignite.o.IGNITE_PROMO_MANAGER_NULL, (String) null);
            return null;
        }
        eVar.l = uri.toString();
        com.fyber.inneractive.sdk.flow.promo.ignite.e eVar2 = this.f;
        boolean z = this.a;
        eVar2.getClass();
        com.fyber.inneractive.sdk.flow.promo.controller.a aVar = eVar2.h;
        if (aVar == null) {
            bVar = new com.fyber.inneractive.sdk.flow.promo.b(false, new IllegalStateException("Ignite promo controller is null"));
        } else if (eVar2.i.b) {
            ((com.fyber.inneractive.sdk.flow.promo.ignite.controller.b) aVar).b.x.set(z);
            com.fyber.inneractive.sdk.flow.promo.ignite.controller.m mVar = ((com.fyber.inneractive.sdk.flow.promo.ignite.controller.b) eVar2.h).b;
            if (mVar.z.c.get()) {
                bVar = new com.fyber.inneractive.sdk.flow.promo.b(false, new IllegalStateException("Ignite promo view is already open"));
            } else {
                mVar.y.set(true);
                com.fyber.inneractive.sdk.ignite.j jVar = mVar.f;
                String str = mVar.e.a;
                if (str != null) {
                    sVar = (s) jVar.h.get(str);
                } else {
                    jVar.getClass();
                    sVar = null;
                }
                if (sVar != null && "invalid_task_id".equals(mVar.m)) {
                    mVar.m = sVar.b;
                    mVar.v.set(true);
                    mVar.A.set(sVar.c ? 2 : 1);
                }
                if (mVar.w.get()) {
                    mVar.d("onInstallationSuccess();");
                } else if (mVar.v.get()) {
                    mVar.d("onInstallStart();");
                    if (mVar.A.get() == 2) {
                        mVar.d("onInstallationProgress();");
                    }
                } else if (mVar.x.get()) {
                    com.fyber.inneractive.sdk.ignite.j jVar2 = mVar.f;
                    com.fyber.inneractive.sdk.flow.promo.ignite.model.a aVar2 = mVar.e;
                    jVar2.a(aVar2.a, new com.fyber.inneractive.sdk.ignite.i(aVar2.b, mVar.k(), mVar.j));
                    mVar.d("onShowInstallStarted();");
                } else {
                    mVar.d("onInstallationFailed();");
                }
                com.fyber.inneractive.sdk.flow.promo.ignite.ui.b bVar2 = mVar.z;
                if (bVar2.d != null) {
                    com.fyber.inneractive.sdk.util.r.b.removeCallbacks(bVar2.d);
                    bVar2.d = null;
                }
                if (bVar2.c.get()) {
                    IAlog.f("IgniteStorePromoView: show: already showing", new Object[0]);
                } else {
                    bVar2.c.compareAndSet(false, true);
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
                    v.a(bVar2.a);
                    viewGroup.addView(bVar2.a, marginLayoutParams);
                    if (!(viewGroup.getContext() instanceof InneractiveBaseActivity)) {
                        bVar2.a.c();
                    }
                    bVar2.b();
                    com.fyber.inneractive.sdk.flow.promo.a aVar3 = bVar2.b;
                    if (aVar3 != null) {
                        aVar3.a(true);
                    }
                }
                com.fyber.inneractive.sdk.flow.promo.c cVar = mVar.a;
                if (cVar != null) {
                    cVar.requestFocus();
                }
                mVar.G.a(mVar.a, new com.fyber.inneractive.sdk.flow.promo.ignite.controller.c(mVar));
                x xVarJ = mVar.j();
                if (xVarJ != null) {
                    xVarJ.a(u.IGNITE_FLOW_STORE_PAGE_OPENED, mVar.k());
                }
                bVar = com.fyber.inneractive.sdk.flow.promo.b.c;
            }
        } else {
            bVar = new com.fyber.inneractive.sdk.flow.promo.b(false, new IllegalStateException("Ignite promo content isn't loaded yet"));
        }
        if (!bVar.a) {
            if (list != null) {
                Throwable th = bVar.b;
                list.add(new j(this.f.c, false, q.OPEN_INTERNAL_STORE, th != null ? th.toString() : "unknown"));
            }
            return r.a(uri.toString(), "IgniteGooglePlay", "mPromoManager.show has failed");
        }
        z zVar = this.g;
        if (zVar != null) {
            zVar.g = true;
        }
        IAConfigManager.Q.s.a(new com.fyber.inneractive.sdk.network.h1(new e(this, list, uri), uri.toString()));
        return new b(uri.toString(), q.OPEN_INTERNAL_STORE, "IgniteGooglePlay", null);
    }

    @Override // com.fyber.inneractive.sdk.click.a
    public final boolean a(Uri uri, r rVar) {
        com.fyber.inneractive.sdk.ignite.r rVar2;
        com.fyber.inneractive.sdk.ignite.r rVar3 = com.fyber.inneractive.sdk.ignite.r.NONE;
        if (rVar != null) {
            rVar2 = rVar.l;
            this.a = rVar.k;
        } else {
            rVar2 = rVar3;
        }
        boolean zO = IAConfigManager.Q.F.o();
        com.fyber.inneractive.sdk.flow.promo.ignite.e eVar = this.f;
        return rVar2 != rVar3 && zO && (eVar != null && eVar.i.b);
    }

    @Override // com.fyber.inneractive.sdk.click.a
    public final void a() {
        this.e = true;
        this.b = null;
    }
}
