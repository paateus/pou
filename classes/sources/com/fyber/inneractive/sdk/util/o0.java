package com.fyber.inneractive.sdk.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.Pair;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o0 {
    public final WeakHashMap b = new WeakHashMap();
    public final WeakHashMap a = new WeakHashMap();
    public final j c = new j(16, new j0());
    public final j d = new j(16, new k0());

    public final void a(View view) {
        IAlog.a("%sunTrackView called with view", "IAVisibilityTracker: ");
        if (view == null) {
            IAlog.a("%sunTrackView called with a null view!", "IAVisibilityTracker: ");
            return;
        }
        Context context = view.getContext();
        if (context == null) {
            IAlog.a("%sview.getContext() returned null!", "IAVisibilityTracker: ");
            return;
        }
        Map map = (Map) this.b.get(context);
        if (map == null) {
            Iterator it = new HashSet(this.b.keySet()).iterator();
            while (it.hasNext()) {
                Context context2 = (Context) it.next();
                WeakHashMap weakHashMap = (WeakHashMap) this.b.get(context2);
                if (weakHashMap != null && weakHashMap.remove(view) != null) {
                    if (IAlog.a <= 2) {
                        IAlog.e("removeViewFromContext found view for removal!", new Object[0]);
                    }
                    if (weakHashMap.isEmpty()) {
                        this.b.remove(context2);
                        a(context2);
                    }
                }
            }
        } else if (map.remove(view) != null) {
            if (IAlog.a <= 2) {
                IAlog.e("removeViewFromContext found view for removal!", new Object[0]);
            }
            if (map.isEmpty()) {
                this.b.remove(context);
                a(context);
            }
        }
        b();
    }

    public final void b(Context context) {
        WeakHashMap weakHashMap;
        if (context == null || (weakHashMap = (WeakHashMap) this.b.get(context)) == null) {
            return;
        }
        j jVar = this.d;
        Object objPoll = jVar.a.poll();
        if (objPoll == null) {
            objPoll = jVar.b.a();
        }
        HashSet hashSet = (HashSet) objPoll;
        hashSet.addAll(weakHashMap.keySet());
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            n0 n0Var = (n0) weakHashMap.get(view);
            if (n0Var != null) {
                j jVar2 = this.c;
                Object objPoll2 = jVar2.a.poll();
                if (objPoll2 == null) {
                    objPoll2 = jVar2.b.a();
                }
                Rect rect = (Rect) objPoll2;
                n0Var.a((view == null || view.getParent() == null || !view.isShown() || !view.getGlobalVisibleRect(rect)) ? 0.0f : (rect.width() * rect.height()) / (view.getWidth() * view.getHeight()), rect);
                this.c.a.offer(rect);
            }
        }
        hashSet.clear();
        this.d.a.offer(hashSet);
    }

    public final void b() {
        for (Context context : this.b.keySet()) {
            IAlog.a("%stracking context: %s", "IAVisibilityTracker: ", context);
            WeakHashMap weakHashMap = (WeakHashMap) this.b.get(context);
            if (weakHashMap != null) {
                Iterator it = weakHashMap.keySet().iterator();
                while (it.hasNext()) {
                    IAlog.a("%stracking view: %s", "IAVisibilityTracker: ", (View) it.next());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Context context, View view, n0 n0Var) {
        View rootView;
        IAlog.a("%strackView called with context: %s view: %s", "IAVisibilityTracker: ", context, view);
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            WeakHashMap weakHashMap = (WeakHashMap) this.b.get(applicationContext);
            if (weakHashMap == null) {
                weakHashMap = new WeakHashMap();
                this.b.put(applicationContext, weakHashMap);
                if (context instanceof Activity) {
                    Activity activity = (Activity) context;
                    if (activity.getWindow() != null) {
                        rootView = activity.getWindow().getDecorView();
                    } else {
                        rootView = view.getRootView();
                    }
                    ViewTreeObserver viewTreeObserver = rootView.getViewTreeObserver();
                    if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                        l0 l0Var = new l0(this, applicationContext);
                        viewTreeObserver.addOnPreDrawListener(l0Var);
                        this.a.put(applicationContext, new Pair(viewTreeObserver, l0Var));
                    }
                }
            }
            weakHashMap.put(view, n0Var);
            b();
            return;
        }
        t72.a("View must be attached to an Activity context");
    }

    public final void a() {
        this.b.clear();
        Iterator it = this.a.keySet().iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) this.a.get((Context) it.next());
            if (pair != null && ((ViewTreeObserver) pair.first).isAlive()) {
                ((ViewTreeObserver) pair.first).removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) pair.second);
            }
        }
        this.a.clear();
    }

    public final void a(Context context) {
        Pair pair = (Pair) this.a.get(context);
        if (pair != null) {
            if (((ViewTreeObserver) pair.first).isAlive()) {
                ((ViewTreeObserver) pair.first).removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) pair.second);
            }
            this.a.remove(context);
        }
    }
}
