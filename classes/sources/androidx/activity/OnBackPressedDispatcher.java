package androidx.activity;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.d;
import defpackage.e91;
import defpackage.hm1;
import defpackage.k00;
import defpackage.wp;
import defpackage.zj;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class OnBackPressedDispatcher {
    public final Runnable a;
    public final k00 b;
    public final aj c;
    public hm1 d;
    public OnBackInvokedCallback e;
    public OnBackInvokedDispatcher f;
    public boolean g;
    public boolean h;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class LifecycleOnBackPressedCancellable implements androidx.lifecycle.f, wp {
        public final androidx.lifecycle.d a;
        public final hm1 b;
        public wp c;
        public final /* synthetic */ OnBackPressedDispatcher d;

        public LifecycleOnBackPressedCancellable(OnBackPressedDispatcher onBackPressedDispatcher, androidx.lifecycle.d dVar, hm1 hm1Var) {
            dVar.getClass();
            hm1Var.getClass();
            this.d = onBackPressedDispatcher;
            this.a = dVar;
            this.b = hm1Var;
            dVar.a(this);
        }

        @Override // defpackage.wp
        public void cancel() {
            this.a.d(this);
            this.b.removeCancellable(this);
            wp wpVar = this.c;
            if (wpVar != null) {
                wpVar.cancel();
            }
            this.c = null;
        }

        @Override // androidx.lifecycle.f
        public void onStateChanged(e91 e91Var, d.a aVar) {
            e91Var.getClass();
            aVar.getClass();
            if (aVar == d.a.ON_START) {
                this.c = this.d.j(this.b);
                return;
            }
            if (aVar != d.a.ON_STOP) {
                if (aVar == d.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                wp wpVar = this.c;
                if (wpVar != null) {
                    wpVar.cancel();
                }
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements nm0 {
        public a() {
            super(1);
        }

        public final void a(zj zjVar) {
            zjVar.getClass();
            OnBackPressedDispatcher.this.n(zjVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((zj) obj);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends t71 implements nm0 {
        public b() {
            super(1);
        }

        public final void a(zj zjVar) {
            zjVar.getClass();
            OnBackPressedDispatcher.this.m(zjVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((zj) obj);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class f {
        public static final f a = new f();

        public static void a(lm0 lm0Var) {
            lm0Var.getClass();
            lm0Var.invoke();
        }

        public final OnBackInvokedCallback b(final lm0 lm0Var) {
            lm0Var.getClass();
            return new OnBackInvokedCallback() { // from class: im1
                public final void onBackInvoked() {
                    OnBackPressedDispatcher.f.a(lm0Var);
                }
            };
        }

        public final void c(Object obj, int i, Object obj2) {
            obj.getClass();
            obj2.getClass();
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
        }

        public final void d(Object obj, Object obj2) {
            obj.getClass();
            obj2.getClass();
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class g {
        public static final g a = new g();

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a implements OnBackAnimationCallback {
            public final /* synthetic */ nm0 a;
            public final /* synthetic */ nm0 b;
            public final /* synthetic */ lm0 c;
            public final /* synthetic */ lm0 d;

            public a(nm0 nm0Var, nm0 nm0Var2, lm0 lm0Var, lm0 lm0Var2) {
                this.a = nm0Var;
                this.b = nm0Var2;
                this.c = lm0Var;
                this.d = lm0Var2;
            }

            public void onBackCancelled() {
                this.d.invoke();
            }

            public void onBackInvoked() {
                this.c.invoke();
            }

            public void onBackProgressed(BackEvent backEvent) {
                backEvent.getClass();
                this.b.invoke(new zj(backEvent));
            }

            public void onBackStarted(BackEvent backEvent) {
                backEvent.getClass();
                this.a.invoke(new zj(backEvent));
            }
        }

        public final OnBackInvokedCallback a(nm0 nm0Var, nm0 nm0Var2, lm0 lm0Var, lm0 lm0Var2) {
            nm0Var.getClass();
            nm0Var2.getClass();
            lm0Var.getClass();
            lm0Var2.getClass();
            return new a(nm0Var, nm0Var2, lm0Var, lm0Var2);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class h implements wp {
        public final hm1 a;
        public final /* synthetic */ OnBackPressedDispatcher b;

        public h(OnBackPressedDispatcher onBackPressedDispatcher, hm1 hm1Var) {
            hm1Var.getClass();
            this.b = onBackPressedDispatcher;
            this.a = hm1Var;
        }

        @Override // defpackage.wp
        public void cancel() {
            this.b.c.remove(this.a);
            if (vz0.a(this.b.d, this.a)) {
                this.a.handleOnBackCancelled();
                this.b.d = null;
            }
            this.a.removeCancellable(this);
            lm0 enabledChangedCallback$activity_release = this.a.getEnabledChangedCallback$activity_release();
            if (enabledChangedCallback$activity_release != null) {
                enabledChangedCallback$activity_release.invoke();
            }
            this.a.setEnabledChangedCallback$activity_release(null);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class i extends nn0 implements lm0 {
        public i(Object obj) {
            super(0, obj, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        public final void f() {
            ((OnBackPressedDispatcher) ((ip) this).receiver).q();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            f();
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class j extends nn0 implements lm0 {
        public j(Object obj) {
            super(0, obj, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        public final void f() {
            ((OnBackPressedDispatcher) ((ip) this).receiver).q();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            f();
            return j03.a;
        }
    }

    public OnBackPressedDispatcher(Runnable runnable, k00 k00Var) {
        this.a = runnable;
        this.b = k00Var;
        this.c = new aj();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            this.e = i2 >= 34 ? g.a.a(new a(), new b(), new c(), new d()) : f.a.b(new e());
        }
    }

    public final void h(e91 e91Var, hm1 hm1Var) {
        e91Var.getClass();
        hm1Var.getClass();
        androidx.lifecycle.d lifecycle = e91Var.getLifecycle();
        if (lifecycle.b() == d.b.DESTROYED) {
            return;
        }
        hm1Var.addCancellable(new LifecycleOnBackPressedCancellable(this, lifecycle, hm1Var));
        q();
        hm1Var.setEnabledChangedCallback$activity_release(new i(this));
    }

    public final void i(hm1 hm1Var) {
        hm1Var.getClass();
        j(hm1Var);
    }

    public final wp j(hm1 hm1Var) {
        hm1Var.getClass();
        this.c.add(hm1Var);
        h hVar = new h(this, hm1Var);
        hm1Var.addCancellable(hVar);
        q();
        hm1Var.setEnabledChangedCallback$activity_release(new j(this));
        return hVar;
    }

    public final void k() {
        Object objPrevious;
        aj ajVar = this.c;
        ListIterator listIterator = ajVar.listIterator(ajVar.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            } else {
                objPrevious = listIterator.previous();
                if (((hm1) objPrevious).isEnabled()) {
                    break;
                }
            }
        }
        hm1 hm1Var = (hm1) objPrevious;
        this.d = null;
        if (hm1Var != null) {
            hm1Var.handleOnBackCancelled();
        }
    }

    public final void l() {
        Object objPrevious;
        aj ajVar = this.c;
        ListIterator listIterator = ajVar.listIterator(ajVar.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            } else {
                objPrevious = listIterator.previous();
                if (((hm1) objPrevious).isEnabled()) {
                    break;
                }
            }
        }
        hm1 hm1Var = (hm1) objPrevious;
        this.d = null;
        if (hm1Var != null) {
            hm1Var.handleOnBackPressed();
            return;
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void m(zj zjVar) {
        Object objPrevious;
        aj ajVar = this.c;
        ListIterator listIterator = ajVar.listIterator(ajVar.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            } else {
                objPrevious = listIterator.previous();
                if (((hm1) objPrevious).isEnabled()) {
                    break;
                }
            }
        }
        hm1 hm1Var = (hm1) objPrevious;
        if (hm1Var != null) {
            hm1Var.handleOnBackProgressed(zjVar);
        }
    }

    public final void n(zj zjVar) {
        Object objPrevious;
        aj ajVar = this.c;
        ListIterator listIterator = ajVar.listIterator(ajVar.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            } else {
                objPrevious = listIterator.previous();
                if (((hm1) objPrevious).isEnabled()) {
                    break;
                }
            }
        }
        hm1 hm1Var = (hm1) objPrevious;
        this.d = hm1Var;
        if (hm1Var != null) {
            hm1Var.handleOnBackStarted(zjVar);
        }
    }

    public final void o(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        onBackInvokedDispatcher.getClass();
        this.f = onBackInvokedDispatcher;
        p(this.h);
    }

    public final void p(boolean z) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f;
        OnBackInvokedCallback onBackInvokedCallback = this.e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z && !this.g) {
            f.a.c(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.g = true;
        } else {
            if (z || !this.g) {
                return;
            }
            f.a.d(onBackInvokedDispatcher, onBackInvokedCallback);
            this.g = false;
        }
    }

    public final void q() {
        boolean z = this.h;
        aj ajVar = this.c;
        boolean z2 = false;
        if (ajVar == null || !ajVar.isEmpty()) {
            Iterator it = ajVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((hm1) it.next()).isEnabled()) {
                    z2 = true;
                    break;
                }
            }
        }
        this.h = z2;
        if (z2 != z) {
            k00 k00Var = this.b;
            if (k00Var != null) {
                k00Var.accept(Boolean.valueOf(z2));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                p(z2);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c extends t71 implements lm0 {
        public c() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m2invoke();
            return j03.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m2invoke() {
            OnBackPressedDispatcher.this.l();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class d extends t71 implements lm0 {
        public d() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m3invoke();
            return j03.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m3invoke() {
            OnBackPressedDispatcher.this.k();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class e extends t71 implements lm0 {
        public e() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m4invoke();
            return j03.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m4invoke() {
            OnBackPressedDispatcher.this.l();
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this(runnable, null);
    }
}
