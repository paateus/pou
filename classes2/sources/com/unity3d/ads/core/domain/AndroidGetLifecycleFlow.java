package com.unity3d.ads.core.domain;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.unity3d.ads.core.domain.AndroidGetLifecycleFlow;
import com.unity3d.ads.core.domain.LifecycleEvent;
import com.unity3d.ads.core.log.Logger;
import defpackage.bn0;
import defpackage.j03;
import defpackage.lm0;
import defpackage.lt2;
import defpackage.mh0;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.rx1;
import defpackage.tx1;
import defpackage.vh0;
import defpackage.xz0;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidGetLifecycleFlow {
    private final Context applicationContext;
    private final Logger logger;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidGetLifecycleFlow$invoke$2", f = "AndroidGetLifecycleFlow.kt", l = {77}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidGetLifecycleFlow$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(r10 r10Var) {
            super(2, r10Var);
        }

        public static j03 f(AndroidGetLifecycleFlow androidGetLifecycleFlow, AndroidGetLifecycleFlow$invoke$2$listener$1 androidGetLifecycleFlow$invoke$2$listener$1) {
            ((Application) androidGetLifecycleFlow.applicationContext).unregisterActivityLifecycleCallbacks(androidGetLifecycleFlow$invoke$2$listener$1);
            return j03.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$emit(tx1 tx1Var, AndroidGetLifecycleFlow androidGetLifecycleFlow, LifecycleEvent lifecycleEvent) {
            try {
                tx1Var.u(lifecycleEvent);
            } catch (Throwable th) {
                Logger.DefaultImpls.error$default(androidGetLifecycleFlow.logger, "Unity Ads failed to observe the activity lifecycle: ".concat(th.getClass().getName()), null, 2, null);
            }
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass2 anonymousClass2 = AndroidGetLifecycleFlow.this.new AnonymousClass2(r10Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.bn0
        public final Object invoke(tx1 tx1Var, r10 r10Var) {
            return ((AnonymousClass2) create(tx1Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [android.app.Application$ActivityLifecycleCallbacks, com.unity3d.ads.core.domain.AndroidGetLifecycleFlow$invoke$2$listener$1] */
        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                final tx1 tx1Var = (tx1) this.L$0;
                final AndroidGetLifecycleFlow androidGetLifecycleFlow = AndroidGetLifecycleFlow.this;
                final ?? r1 = new Application.ActivityLifecycleCallbacks() { // from class: com.unity3d.ads.core.domain.AndroidGetLifecycleFlow$invoke$2$listener$1
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityCreated(Activity activity, Bundle bundle) {
                        activity.getClass();
                        AndroidGetLifecycleFlow.AnonymousClass2.invokeSuspend$emit(tx1Var, androidGetLifecycleFlow, new LifecycleEvent.Created(new WeakReference(activity), bundle));
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityDestroyed(Activity activity) {
                        activity.getClass();
                        AndroidGetLifecycleFlow.AnonymousClass2.invokeSuspend$emit(tx1Var, androidGetLifecycleFlow, new LifecycleEvent.Destroyed(new WeakReference(activity)));
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityPaused(Activity activity) {
                        activity.getClass();
                        AndroidGetLifecycleFlow.AnonymousClass2.invokeSuspend$emit(tx1Var, androidGetLifecycleFlow, new LifecycleEvent.Paused(new WeakReference(activity)));
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityResumed(Activity activity) {
                        activity.getClass();
                        AndroidGetLifecycleFlow.AnonymousClass2.invokeSuspend$emit(tx1Var, androidGetLifecycleFlow, new LifecycleEvent.Resumed(new WeakReference(activity)));
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                        activity.getClass();
                        bundle.getClass();
                        AndroidGetLifecycleFlow.AnonymousClass2.invokeSuspend$emit(tx1Var, androidGetLifecycleFlow, new LifecycleEvent.SaveInstanceState(new WeakReference(activity), bundle));
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStarted(Activity activity) {
                        activity.getClass();
                        AndroidGetLifecycleFlow.AnonymousClass2.invokeSuspend$emit(tx1Var, androidGetLifecycleFlow, new LifecycleEvent.Started(new WeakReference(activity)));
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStopped(Activity activity) {
                        activity.getClass();
                        AndroidGetLifecycleFlow.AnonymousClass2.invokeSuspend$emit(tx1Var, androidGetLifecycleFlow, new LifecycleEvent.Stopped(new WeakReference(activity)));
                    }
                };
                ((Application) AndroidGetLifecycleFlow.this.applicationContext).registerActivityLifecycleCallbacks(r1);
                final AndroidGetLifecycleFlow androidGetLifecycleFlow2 = AndroidGetLifecycleFlow.this;
                lm0 lm0Var = new lm0() { // from class: com.unity3d.ads.core.domain.a
                    @Override // defpackage.lm0
                    public final Object invoke() {
                        return AndroidGetLifecycleFlow.AnonymousClass2.f(androidGetLifecycleFlow2, r1);
                    }
                };
                this.label = 1;
                if (rx1.a(tx1Var, lm0Var, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            return j03.a;
        }
    }

    public AndroidGetLifecycleFlow(Context context, Logger logger) {
        context.getClass();
        logger.getClass();
        this.applicationContext = context;
        this.logger = logger;
    }

    public final mh0 invoke() {
        if (this.applicationContext instanceof Application) {
            return vh0.b(rh0.h(new AnonymousClass2(null)), Integer.MAX_VALUE, null, 2, null);
        }
        kn.a("Application context is required");
        return null;
    }
}
