package ads_mobile_sdk;

import ads_mobile_sdk.iv2;
import ads_mobile_sdk.mf3;
import ads_mobile_sdk.yh1;
import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Function;
import com.google.common.base.Strings;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.FluentFuture;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import defpackage.a64;
import defpackage.ib4;
import defpackage.jx3;
import defpackage.rz3;
import defpackage.xw3;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mf3 implements defpackage.jq3 {
    public final a64 a;
    public final defpackage.kj3 b;
    public final ib4 c;
    public final xw3 d;
    public final ExecutorService e;
    public final Executor f;
    public final hl3 g;
    public final ts3 h;
    public final Object i = new Object();
    public final String j;
    public final long k;
    public final long l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public lf3 p;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.concurrent.Executor] */
    public mf3(a64 a64Var, defpackage.vl3 vl3Var, ib4 ib4Var, xw3 xw3Var, hl3 hl3Var, ts3 ts3Var, na naVar, ExecutorService executorService) {
        this.a = a64Var;
        this.b = vl3Var;
        this.c = ib4Var;
        this.d = xw3Var;
        this.e = executorService;
        this.g = hl3Var;
        this.h = ts3Var;
        this.j = naVar.M();
        this.k = naVar.O();
        this.l = naVar.K();
        this.m = naVar.w();
        this.n = naVar.J();
        boolean zC = naVar.C();
        this.o = zC;
        this.f = zC ? MoreExecutors.d(executorService) : executorService;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0115 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Map map) {
        String strW;
        String strW2;
        Long lValueOf;
        qr3 qr3Var;
        String str;
        Throwable cause;
        map.put("v", this.j);
        ListenableFuture listenableFuture = (ListenableFuture) map.get("gs");
        ListenableFuture listenableFuture2 = (ListenableFuture) map.get("ai");
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long jV = -1;
        if (listenableFuture != null) {
            ts3 ts3Var = this.h;
            qr3Var = new qr3(lq0.EVENT_ID_ORCAS_ENGINE_COMPOSE_GASS_SIGNAL_STATE, ts3Var.b, ts3Var.a);
            try {
                try {
                    qr3Var.b();
                    fh fhVar = (fh) listenableFuture.get(this.l, timeUnit);
                    if (fhVar != null) {
                        if (fhVar.C()) {
                            xh xhVarY = fhVar.y();
                            String strA = xhVarY.y() ? xhVarY.v().a(StandardCharsets.ISO_8859_1) : null;
                            try {
                                lValueOf = xhVarY.A() ? Long.valueOf(xhVarY.x()) : null;
                                try {
                                    strW2 = xhVarY.z() ? xhVarY.w() : null;
                                    str = strA;
                                } catch (ClassCastException e) {
                                    e = e;
                                    strW2 = null;
                                    str = strA;
                                    strW = "E";
                                    qr3Var.a(e);
                                    qr3Var.a();
                                    if (strW.equals("E")) {
                                    }
                                    map.put("int", strW);
                                    if (str != null) {
                                    }
                                    if (lValueOf != null) {
                                    }
                                    if (strW2 != null) {
                                    }
                                    map.put("gv", Long.valueOf(jV));
                                } catch (InterruptedException unused) {
                                    strW2 = null;
                                    str = strA;
                                    strW = "E";
                                    Thread.currentThread().interrupt();
                                    qr3Var.a();
                                    if (strW.equals("E")) {
                                    }
                                    map.put("int", strW);
                                    if (str != null) {
                                    }
                                    if (lValueOf != null) {
                                    }
                                    if (strW2 != null) {
                                    }
                                    map.put("gv", Long.valueOf(jV));
                                } catch (ExecutionException e2) {
                                    e = e2;
                                    strW2 = null;
                                    str = strA;
                                    strW = "E";
                                    cause = e.getCause();
                                    if (cause != null) {
                                    }
                                    qr3Var.a(e);
                                    qr3Var.a();
                                    if (strW.equals("E")) {
                                    }
                                    map.put("int", strW);
                                    if (str != null) {
                                    }
                                    if (lValueOf != null) {
                                    }
                                    if (strW2 != null) {
                                    }
                                    map.put("gv", Long.valueOf(jV));
                                } catch (TimeoutException unused2) {
                                    strW2 = null;
                                    str = strA;
                                    strW = "E";
                                    this.h.b(lq0.EVENT_ID_ORCAS_ENGINE_COMPOSE_GASS_SIGNAL_TIMEOUT);
                                    qr3Var.a();
                                    if (strW.equals("E")) {
                                    }
                                    map.put("int", strW);
                                    if (str != null) {
                                    }
                                    if (lValueOf != null) {
                                    }
                                    if (strW2 != null) {
                                    }
                                    map.put("gv", Long.valueOf(jV));
                                }
                            } catch (ClassCastException e3) {
                                e = e3;
                                strW2 = null;
                                lValueOf = null;
                            } catch (InterruptedException unused3) {
                                strW2 = null;
                                lValueOf = null;
                            } catch (ExecutionException e4) {
                                e = e4;
                                strW2 = null;
                                lValueOf = null;
                            } catch (TimeoutException unused4) {
                                strW2 = null;
                                lValueOf = null;
                            }
                        } else {
                            strW2 = null;
                            lValueOf = null;
                        }
                        try {
                            strW = (fhVar.w().length() <= 1 || fhVar.w().equals("0000000000000000000000000000000000000000000000000000000000000000")) ? "E" : fhVar.w();
                        } catch (ClassCastException e5) {
                            e = e5;
                            strW = "E";
                            qr3Var.a(e);
                            qr3Var.a();
                            if (strW.equals("E")) {
                                ts3 ts3Var2 = this.h;
                                qr3Var = new qr3(lq0.EVENT_ID_ORCAS_ENGINE_COMPOSE_LOCAL_INT_SIGNAL_STATE, ts3Var2.b, ts3Var2.a);
                                try {
                                    try {
                                        try {
                                            try {
                                                qr3Var.b();
                                                str = (String) listenableFuture2.get(this.k, timeUnit);
                                                if (!Strings.b(str)) {
                                                }
                                            } catch (InterruptedException unused5) {
                                                Thread.currentThread().interrupt();
                                                qr3Var.a();
                                                map.put("int", strW);
                                                if (str != null) {
                                                }
                                                if (lValueOf != null) {
                                                }
                                                if (strW2 != null) {
                                                }
                                                map.put("gv", Long.valueOf(jV));
                                            }
                                        } catch (ExecutionException e6) {
                                            e = e6;
                                            Throwable cause2 = e.getCause();
                                            if (cause2 != null) {
                                                e = cause2;
                                            }
                                            qr3Var.a(e);
                                            qr3Var.a();
                                            map.put("int", strW);
                                            if (str != null) {
                                            }
                                            if (lValueOf != null) {
                                            }
                                            if (strW2 != null) {
                                            }
                                            map.put("gv", Long.valueOf(jV));
                                        }
                                    } catch (ClassCastException e7) {
                                        qr3Var.a(e7);
                                        qr3Var.a();
                                        map.put("int", strW);
                                        if (str != null) {
                                        }
                                        if (lValueOf != null) {
                                        }
                                        if (strW2 != null) {
                                        }
                                        map.put("gv", Long.valueOf(jV));
                                    } catch (TimeoutException unused6) {
                                        this.h.b(lq0.EVENT_ID_ORCAS_ENGINE_COMPOSE_LOCAL_INT_SIGNAL_TIMEOUT);
                                        qr3Var.a();
                                        map.put("int", strW);
                                        if (str != null) {
                                        }
                                        if (lValueOf != null) {
                                        }
                                        if (strW2 != null) {
                                        }
                                        map.put("gv", Long.valueOf(jV));
                                    }
                                } finally {
                                }
                            }
                            map.put("int", strW);
                            if (str != null) {
                            }
                            if (lValueOf != null) {
                            }
                            if (strW2 != null) {
                            }
                            map.put("gv", Long.valueOf(jV));
                        } catch (InterruptedException unused7) {
                            strW = "E";
                            Thread.currentThread().interrupt();
                            qr3Var.a();
                            if (strW.equals("E")) {
                            }
                            map.put("int", strW);
                            if (str != null) {
                            }
                            if (lValueOf != null) {
                            }
                            if (strW2 != null) {
                            }
                            map.put("gv", Long.valueOf(jV));
                        } catch (ExecutionException e8) {
                            e = e8;
                            strW = "E";
                            cause = e.getCause();
                            if (cause != null) {
                                e = cause;
                            }
                            qr3Var.a(e);
                            qr3Var.a();
                            if (strW.equals("E")) {
                            }
                            map.put("int", strW);
                            if (str != null) {
                            }
                            if (lValueOf != null) {
                            }
                            if (strW2 != null) {
                            }
                            map.put("gv", Long.valueOf(jV));
                        } catch (TimeoutException unused8) {
                            strW = "E";
                            this.h.b(lq0.EVENT_ID_ORCAS_ENGINE_COMPOSE_GASS_SIGNAL_TIMEOUT);
                            qr3Var.a();
                            if (strW.equals("E")) {
                            }
                            map.put("int", strW);
                            if (str != null) {
                            }
                            if (lValueOf != null) {
                            }
                            if (strW2 != null) {
                            }
                            map.put("gv", Long.valueOf(jV));
                        }
                        try {
                            if (fhVar.A()) {
                                jV = fhVar.v();
                            }
                        } catch (ClassCastException e9) {
                            e = e9;
                            qr3Var.a(e);
                            qr3Var.a();
                            if (strW.equals("E")) {
                            }
                            map.put("int", strW);
                            if (str != null) {
                            }
                            if (lValueOf != null) {
                            }
                            if (strW2 != null) {
                            }
                            map.put("gv", Long.valueOf(jV));
                        } catch (InterruptedException unused9) {
                            Thread.currentThread().interrupt();
                            qr3Var.a();
                            if (strW.equals("E")) {
                            }
                            map.put("int", strW);
                            if (str != null) {
                            }
                            if (lValueOf != null) {
                            }
                            if (strW2 != null) {
                            }
                            map.put("gv", Long.valueOf(jV));
                        } catch (ExecutionException e10) {
                            e = e10;
                            cause = e.getCause();
                            if (cause != null) {
                            }
                            qr3Var.a(e);
                            qr3Var.a();
                            if (strW.equals("E")) {
                            }
                            map.put("int", strW);
                            if (str != null) {
                            }
                            if (lValueOf != null) {
                            }
                            if (strW2 != null) {
                            }
                            map.put("gv", Long.valueOf(jV));
                        } catch (TimeoutException unused10) {
                            this.h.b(lq0.EVENT_ID_ORCAS_ENGINE_COMPOSE_GASS_SIGNAL_TIMEOUT);
                            qr3Var.a();
                            if (strW.equals("E")) {
                            }
                            map.put("int", strW);
                            if (str != null) {
                            }
                            if (lValueOf != null) {
                            }
                            if (strW2 != null) {
                            }
                            map.put("gv", Long.valueOf(jV));
                        }
                    } else {
                        strW = "E";
                        strW2 = null;
                        lValueOf = null;
                    }
                    qr3Var.a();
                } finally {
                }
            } catch (ClassCastException e11) {
                e = e11;
                strW = "E";
                strW2 = null;
                lValueOf = null;
            } catch (InterruptedException unused11) {
                strW = "E";
                strW2 = null;
                lValueOf = null;
            } catch (ExecutionException e12) {
                e = e12;
                strW = "E";
                strW2 = null;
                lValueOf = null;
            } catch (TimeoutException unused12) {
                strW = "E";
                strW2 = null;
                lValueOf = null;
            }
        } else {
            strW = "E";
            strW2 = null;
            lValueOf = null;
        }
        if (strW.equals("E") && listenableFuture2 != null) {
            ts3 ts3Var22 = this.h;
            qr3Var = new qr3(lq0.EVENT_ID_ORCAS_ENGINE_COMPOSE_LOCAL_INT_SIGNAL_STATE, ts3Var22.b, ts3Var22.a);
            qr3Var.b();
            str = (String) listenableFuture2.get(this.k, timeUnit);
            if (!Strings.b(str)) {
                strW = str;
            }
        }
        map.put("int", strW);
        if (str != null) {
            map.put("att", str);
        }
        if (lValueOf != null) {
            map.put("attts", lValueOf);
        }
        if (strW2 != null) {
            map.put("attkid", strW2);
        }
        map.put("gv", Long.valueOf(jV));
    }

    public final void b(Map map, Context context, View view, Activity activity, String str) {
        hl3 hl3Var = this.g;
        hl3Var.getClass();
        HashMap map2 = new HashMap();
        Iterator it = hl3Var.a.iterator();
        while (it.hasNext()) {
            ((defpackage.ah3) it.next()).a(map2, context, view);
        }
        map.putAll(map2);
        a(map);
        map.put("f", "v");
        map.put("ctx", context);
        map.put("view", view);
        map.put("act", activity);
        map.put("bds", str);
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String e(final Context context, final String str, final View view, final Activity activity) {
        final HashMap map = new HashMap();
        this.h.a(lq0.EVENT_ID_ORCAS_ENGINE_COMPOSE_STATE, new Runnable() { // from class: ty3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(map, context, view, activity, str);
            }
        });
        String strA = a(map);
        map.clear();
        return strA;
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final String f(final Context context, final String str, final View view, final Activity activity) {
        final HashMap map = new HashMap();
        this.h.a(lq0.EVENT_ID_ORCAS_ENGINE_COMPOSE_STATE, new Runnable() { // from class: sy3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(map, context, view, activity, str);
            }
        });
        String strA = a(map);
        map.clear();
        return strA;
    }

    public final /* synthetic */ void c(InputEvent inputEvent) {
        try {
            b(inputEvent);
        } finally {
            if (inputEvent instanceof MotionEvent) {
                ((MotionEvent) inputEvent).recycle();
            }
        }
    }

    public final ListenableFuture d() {
        return Futures.n(this.d.d(), new Function() { // from class: ny3
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return this.a.a((byte[]) obj);
            }
        }, MoreExecutors.a());
    }

    @Override // defpackage.jq3
    public final kb c() {
        return kb.ADSHIELD_VERSION_3;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String c(final Context context) {
        final HashMap map = new HashMap();
        this.h.a(lq0.EVENT_ID_ORCAS_ENGINE_COMPOSE_STATE, new Runnable() { // from class: uy3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(map, context);
            }
        });
        String strA = a(map);
        map.clear();
        return strA;
    }

    @Override // defpackage.jq3
    public final String b() {
        synchronized (this.i) {
            try {
                lf3 lf3Var = this.p;
                if (lf3Var != null) {
                    return lf3Var.d;
                }
                return "3.975916745.-1";
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(InputEvent inputEvent) {
        try {
            synchronized (this.i) {
                try {
                    lf3 lf3Var = this.p;
                    if (lf3Var != null) {
                        HashMap map = new HashMap();
                        map.put("evt", inputEvent);
                        lf3Var.b(map);
                    } else {
                        this.h.b(lq0.EVENT_ID_ORCAS_ENGINE_REPORT_TOUCH_EVENT_NULL_HOLDER);
                    }
                } finally {
                }
            }
        } catch (jx3 | rz3 e) {
            ts3 ts3Var = this.h;
            lq0 lq0Var = lq0.EVENT_ID_UNSPECIFIED;
            ((st1) ts3Var.a).a(20103, -1L, e, null);
        }
    }

    @Override // defpackage.jq3
    public final ListenableFuture b(final Context context, final String str, final View view, final Activity activity) {
        return Futures.m(new Callable() { // from class: ry3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.e(context, str, view, activity);
            }
        }, this.f);
    }

    public final ListenableFuture b(Throwable th) {
        if (this.m) {
            return d();
        }
        return Futures.h(th);
    }

    public final /* synthetic */ Void b(byte[] bArr) {
        a((defpackage.ft3) this.b.get(), bArr, false);
        return null;
    }

    public static /* synthetic */ iv2 a(Throwable th) {
        return null;
    }

    @Override // defpackage.jq3
    public final void a(final InputEvent inputEvent) {
        if (this.o) {
            if (inputEvent instanceof MotionEvent) {
                inputEvent = MotionEvent.obtain((MotionEvent) inputEvent);
            }
            this.f.execute(new Runnable() { // from class: my3
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c(inputEvent);
                }
            });
            return;
        }
        b(inputEvent);
    }

    public final String a(HashMap map) {
        ts3 ts3Var = this.h;
        try {
            new qr3(lq0.EVENT_ID_ORCAS_ENGINE_COLLECT_SIGNAL_VM_INVOCATION, ts3Var.b, ts3Var.a).b();
            synchronized (this.i) {
                lf3 lf3Var = this.p;
                if (lf3Var == null) {
                    this.h.b(lq0.EVENT_ID_ORCAS_ENGINE_COLLECT_SIGNAL_NULL_HOLDER);
                    return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                }
                return lf3Var.a(map);
            }
        } finally {
        }
    }

    @Override // defpackage.jq3
    public final ListenableFuture a(final Context context) {
        return Futures.m(new Callable() { // from class: qy3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.c(context);
            }
        }, this.e);
    }

    @Override // defpackage.jq3
    public final ListenableFuture a(final Context context, final String str, final View view, final Activity activity) {
        return Futures.m(new Callable() { // from class: py3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.f(context, str, view, activity);
            }
        }, this.e);
    }

    @Override // defpackage.jq3
    public final ListenableFuture a() {
        if (this.n) {
            return d();
        }
        return FluentFuture.H(this.d.a()).F(Throwable.class, new Function() { // from class: vy3
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return mf3.a((Throwable) obj);
            }
        }, this.e).J(new AsyncFunction() { // from class: wy3
            public final ListenableFuture apply(Object obj) {
                return this.a.a((iv2) obj);
            }
        }, this.e).G(Throwable.class, new AsyncFunction() { // from class: xy3
            public final ListenableFuture apply(Object obj) {
                return this.a.b((Throwable) obj);
            }
        }, MoreExecutors.a());
    }

    public final void a(defpackage.ft3 ft3Var, byte[] bArr, boolean z) {
        ts3 ts3Var = this.h;
        qr3 qr3Var = new qr3(lq0.EVENT_ID_ORCAS_ENGINE_INIT_VM_LOAD, ts3Var.b, ts3Var.a);
        try {
            try {
                qr3Var.b();
                synchronized (this.i) {
                    this.p = lf3.a(ft3Var, bArr, z);
                }
                qr3Var.a();
            } catch (jx3 e) {
                e = e;
                qr3Var.a(e);
                throw new defpackage.ov3(e);
            } catch (rz3 e2) {
                e = e2;
                qr3Var.a(e);
                throw new defpackage.ov3(e);
            } catch (Throwable th) {
                qr3Var.a(th);
                throw th;
            }
        } catch (Throwable th2) {
            qr3Var.a();
            throw th2;
        }
    }

    public final void a(Map map, Context context, View view, Activity activity, String str) {
        hl3 hl3Var = this.g;
        hl3Var.getClass();
        HashMap map2 = new HashMap();
        Iterator it = hl3Var.a.iterator();
        while (it.hasNext()) {
            ((defpackage.ah3) it.next()).b(map2);
        }
        map.putAll(map2);
        a(map);
        map.put("f", "c");
        map.put("ctx", context);
        map.put("view", view);
        map.put("act", activity);
        map.put("bds", str);
    }

    public final void a(Map map, Context context) {
        hl3 hl3Var = this.g;
        hl3Var.getClass();
        HashMap map2 = new HashMap();
        Iterator it = hl3Var.a.iterator();
        while (it.hasNext()) {
            ((defpackage.ah3) it.next()).a(map2);
        }
        map.putAll(map2);
        a(map);
        map.put("f", "q");
        map.put("ctx", context);
    }

    public final /* synthetic */ Void a(byte[] bArr) {
        a((defpackage.ft3) this.b.get(), bArr, true);
        return null;
    }

    public final ListenableFuture a(iv2 iv2Var) {
        if (iv2Var != null) {
            a64 a64Var = this.a;
            yh1.c cVarV = iv2Var.v();
            st1 st1Var = (st1) a64Var;
            synchronized (st1Var.n) {
                st1Var.q.m(cVarV);
            }
        }
        if (this.c.b(iv2Var)) {
            return Futures.n(this.d.b(), new Function() { // from class: oy3
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return this.a.b((byte[]) obj);
                }
            }, MoreExecutors.a());
        }
        this.h.b(lq0.EVENT_ID_ORCAS_ENGINE_INIT_SKIP_INVALID_METADATA);
        throw new defpackage.ov3(1);
    }
}
