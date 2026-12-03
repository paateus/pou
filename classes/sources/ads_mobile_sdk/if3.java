package ads_mobile_sdk;

import ads_mobile_sdk.if3;
import ads_mobile_sdk.iv2;
import ads_mobile_sdk.uu2;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.base.Function;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.FluentFuture;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import defpackage.fb4;
import defpackage.ib4;
import defpackage.r94;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class if3 implements defpackage.jq3 {
    public final ny3 a;
    public final fb4 b;
    public final ib4 c;
    public final ts3 d;
    public final ExecutorService e;
    public final Executor f;
    public final boolean g;
    public final AtomicReference h = new AtomicReference("2.975916745.-1");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.concurrent.Executor] */
    public if3(ny3 ny3Var, fb4 fb4Var, ib4 ib4Var, ts3 ts3Var, ExecutorService executorService, na naVar) {
        this.a = ny3Var;
        this.b = fb4Var;
        this.c = ib4Var;
        this.d = ts3Var;
        this.e = executorService;
        boolean zC = naVar.C();
        this.g = zC;
        this.f = zC ? MoreExecutors.d(executorService) : executorService;
    }

    @Override // defpackage.jq3
    public final ListenableFuture a() {
        return FluentFuture.H(((bm3) this.b).a()).F(Throwable.class, new Function() { // from class: ls3
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return if3.a((Throwable) obj);
            }
        }, MoreExecutors.a()).I(new Function() { // from class: ms3
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(this.a.a((iv2) obj));
            }
        }, MoreExecutors.a()).J(new AsyncFunction() { // from class: ns3
            public final ListenableFuture apply(Object obj) {
                return this.a.a((Boolean) obj);
            }
        }, MoreExecutors.a()).I(new Function() { // from class: os3
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(this.a.a((uu2) obj));
            }
        }, MoreExecutors.a()).I(new Function() { // from class: ps3
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return if3.b((Boolean) obj);
            }
        }, MoreExecutors.a());
    }

    public final String b(Context context) {
        String strA;
        dt1 dt1VarA = this.a.a();
        if (dt1VarA == null) {
            this.d.b(lq0.EVENT_ID_DG_ENGINE_NULL_HANDLE);
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        synchronized (dt1VarA) {
            try {
                tn0 tn0Var = (tn0) dt1VarA.b;
                ts3 ts3Var = tn0Var.c;
                qr3 qr3Var = new qr3(lq0.EVENT_ID_DG_ENGINE_COMPOSE_STATE, ts3Var.b, ts3Var.a);
                try {
                    qr3Var.b();
                    hl3 hl3Var = tn0Var.b;
                    hl3Var.getClass();
                    HashMap map = new HashMap();
                    Iterator it = hl3Var.a.iterator();
                    while (it.hasNext()) {
                        ((defpackage.ah3) it.next()).a(map);
                    }
                    tn0Var.a(map);
                    qr3Var.a();
                    map.put("f", "q");
                    map.put("ctx", context);
                    map.put("aid", null);
                    byte[] bArrA = dt1VarA.a(map);
                    if (dt1VarA.d) {
                        map.clear();
                    }
                    strA = dt1.a(bArrA);
                } catch (Throwable th) {
                    qr3Var.a();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (strA != null) {
            return strA;
        }
        this.d.b(lq0.EVENT_ID_DG_ENGINE_NULL_QUERY_SIGNALS);
        return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    }

    public final String c(Context context, String str, View view, Activity activity) {
        String strA;
        dt1 dt1VarA = this.a.a();
        if (dt1VarA == null) {
            this.d.b(lq0.EVENT_ID_DG_ENGINE_NULL_HANDLE);
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        synchronized (dt1VarA) {
            try {
                tn0 tn0Var = (tn0) dt1VarA.b;
                ts3 ts3Var = tn0Var.c;
                qr3 qr3Var = new qr3(lq0.EVENT_ID_DG_ENGINE_COMPOSE_STATE, ts3Var.b, ts3Var.a);
                try {
                    qr3Var.b();
                    hl3 hl3Var = tn0Var.b;
                    hl3Var.getClass();
                    HashMap map = new HashMap();
                    Iterator it = hl3Var.a.iterator();
                    while (it.hasNext()) {
                        ((defpackage.ah3) it.next()).b(map);
                    }
                    tn0Var.a(map);
                    qr3Var.a();
                    map.put("f", "c");
                    map.put("ctx", context);
                    map.put("cs", str);
                    map.put("aid", null);
                    map.put("view", view);
                    map.put("act", activity);
                    byte[] bArrA = dt1VarA.a(map);
                    if (dt1VarA.d) {
                        map.clear();
                    }
                    strA = dt1.a(bArrA);
                } catch (Throwable th) {
                    qr3Var.a();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (strA != null) {
            return strA;
        }
        this.d.b(lq0.EVENT_ID_DG_ENGINE_NULL_CLICK_SIGNALS);
        return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    }

    public final String d(Context context, String str, View view, Activity activity) {
        String strA;
        dt1 dt1VarA = this.a.a();
        if (dt1VarA == null) {
            this.d.b(lq0.EVENT_ID_DG_ENGINE_NULL_HANDLE);
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        synchronized (dt1VarA) {
            try {
                tn0 tn0Var = (tn0) dt1VarA.b;
                ts3 ts3Var = tn0Var.c;
                qr3 qr3Var = new qr3(lq0.EVENT_ID_DG_ENGINE_COMPOSE_STATE, ts3Var.b, ts3Var.a);
                try {
                    qr3Var.b();
                    hl3 hl3Var = tn0Var.b;
                    Context context2 = tn0Var.a;
                    hl3Var.getClass();
                    HashMap map = new HashMap();
                    Iterator it = hl3Var.a.iterator();
                    while (it.hasNext()) {
                        ((defpackage.ah3) it.next()).a(map, context2, null);
                    }
                    tn0Var.a(map);
                    qr3Var.a();
                    map.put("f", "v");
                    map.put("ctx", context);
                    map.put("aid", null);
                    map.put("view", view);
                    map.put("act", activity);
                    byte[] bArrA = dt1VarA.a(map);
                    if (dt1VarA.d) {
                        map.clear();
                    }
                    strA = dt1.a(bArrA);
                } catch (Throwable th) {
                    qr3Var.a();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (strA != null) {
            return strA;
        }
        this.d.b(lq0.EVENT_ID_DG_ENGINE_NULL_VIEW_SIGNALS);
        return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    }

    @Override // defpackage.jq3
    public final void a(InputEvent inputEvent) {
        final dt1 dt1VarA = this.a.a();
        if (dt1VarA == null) {
            this.d.b(lq0.EVENT_ID_DG_ENGINE_NULL_HANDLE);
            return;
        }
        if (inputEvent instanceof MotionEvent) {
            if (this.g) {
                final MotionEvent motionEventObtain = MotionEvent.obtain((MotionEvent) inputEvent);
                this.f.execute(new Runnable() { // from class: hs3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.a(dt1VarA, motionEventObtain);
                    }
                });
                return;
            }
            try {
                dt1VarA.a((MotionEvent) inputEvent);
            } catch (ly3 e) {
                ts3 ts3Var = this.d;
                lq0 lq0Var = lq0.EVENT_ID_UNSPECIFIED;
                ((st1) ts3Var.a).a(15004, -1L, e, null);
            }
        }
    }

    @Override // defpackage.jq3
    public final ListenableFuture a(final Context context) {
        return Futures.m(new Callable() { // from class: js3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.b(context);
            }
        }, this.e);
    }

    @Override // defpackage.jq3
    public final ListenableFuture a(final Context context, final String str, final View view, final Activity activity) {
        return Futures.m(new Callable() { // from class: is3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.d(context, str, view, activity);
            }
        }, this.e);
    }

    public static /* synthetic */ iv2 a(Throwable th) {
        return null;
    }

    public final boolean a(final uu2 uu2Var) {
        if (uu2Var != null) {
            File file = uu2Var.b;
            if (Build.VERSION.SDK_INT >= 34) {
                file.setReadOnly();
            }
            this.d.a(lq0.EVENT_ID_DG_ENGINE_INIT_VM_LOAD, new Runnable() { // from class: qs3
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(uu2Var);
                }
            });
            return true;
        }
        throw new defpackage.ov3(3);
    }

    public final void a(r94 r94Var, MotionEvent motionEvent) {
        try {
            try {
                ((dt1) r94Var).a(motionEvent);
            } catch (ly3 e) {
                ts3 ts3Var = this.d;
                lq0 lq0Var = lq0.EVENT_ID_UNSPECIFIED;
                ((st1) ts3Var.a).a(15004, -1L, e, null);
            }
            motionEvent.recycle();
        } catch (Throwable th) {
            motionEvent.recycle();
            throw th;
        }
    }

    public final /* synthetic */ ListenableFuture a(Boolean bool) {
        return ((bm3) this.b).e();
    }

    public final boolean a(iv2 iv2Var) {
        if (this.c.b(iv2Var) && iv2Var != null) {
            return true;
        }
        this.d.b(lq0.EVENT_ID_DG_ENGINE_INIT_SKIP_INVALID_METADATA);
        throw new defpackage.ov3(1);
    }

    @Override // defpackage.jq3
    public final ListenableFuture b(final Context context, final String str, final View view, final Activity activity) {
        return Futures.m(new Callable() { // from class: ks3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.c(context, str, view, activity);
            }
        }, this.f);
    }

    @Override // defpackage.jq3
    public final String b() {
        return (String) this.h.get();
    }

    public static /* synthetic */ Void b(Boolean bool) {
        return null;
    }

    public final void b(uu2 uu2Var) {
        ny3 ny3Var = this.a;
        ny3Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ny3Var.a(ny3Var.a(uu2Var));
            ((st1) ((y9) ny3Var.c).a).a(3000, System.currentTimeMillis() - jCurrentTimeMillis, null, null);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            taskCompletionSource.c(Boolean.TRUE);
            taskCompletionSource.a();
            this.h.set("2.975916745." + uu2Var.a.y());
        } catch (ly3 e) {
            ny3Var.c.a(e.a, System.currentTimeMillis() - jCurrentTimeMillis, e);
            throw new defpackage.ov3(2);
        } catch (Exception e2) {
            ny3Var.c.a(4010, System.currentTimeMillis() - jCurrentTimeMillis, e2);
            throw new defpackage.ov3(2);
        }
    }

    @Override // defpackage.jq3
    public final kb c() {
        return kb.ADSHIELD_VERSION_2;
    }
}
