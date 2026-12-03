package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.aw3;
import defpackage.dz3;
import defpackage.o44;
import defpackage.re4;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kr0 implements o44 {
    public final ExecutorService a;
    public final aw3 b;
    public final aw3 c;
    public final hl3 d;
    public final aw3 e;
    public final defpackage.kj3 f;
    public final na g;

    public kr0(ExecutorService executorService, aw3 aw3Var, aw3 aw3Var2, hl3 hl3Var, aw3 aw3Var3, defpackage.vl3 vl3Var, na naVar) {
        this.a = executorService;
        this.b = aw3Var;
        this.c = aw3Var2;
        this.d = hl3Var;
        this.e = aw3Var3;
        this.f = vl3Var;
        this.g = naVar;
    }

    @Override // defpackage.o44
    public final ListenableFuture a(Context context, String str, View view, Activity activity) {
        sd0 sd0Var = (sd0) ((defpackage.k04) this.f.get());
        sd0Var.getClass();
        context.getClass();
        sd0Var.c = context;
        sd0Var.d = view;
        sd0Var.e = activity;
        if (!this.g.H()) {
            str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        sd0Var.f = str;
        hl3 hl3Var = this.d;
        hl3Var.getClass();
        HashMap map = new HashMap();
        Iterator it = hl3Var.a.iterator();
        while (it.hasNext()) {
            ((defpackage.ah3) it.next()).a(map, context, view);
        }
        sd0Var.g = map;
        zs zsVarD = fh.D();
        zsVarD.getClass();
        sd0Var.h = zsVarD;
        sd0Var.i = fl3.VIEW;
        return ((lh3) sd0Var.a().B.get()).b();
    }

    @Override // defpackage.o44
    public final ListenableFuture b(Context context, String str, View view, Activity activity) {
        hl3 hl3Var = this.d;
        hl3Var.getClass();
        HashMap map = new HashMap();
        Iterator it = hl3Var.a.iterator();
        while (it.hasNext()) {
            ((defpackage.ah3) it.next()).b(map);
        }
        ((bd1) this.e.get()).a(map);
        sd0 sd0Var = (sd0) ((defpackage.k04) this.f.get());
        sd0Var.getClass();
        context.getClass();
        sd0Var.c = context;
        sd0Var.d = view;
        sd0Var.e = activity;
        sd0Var.f = str;
        sd0Var.g = map;
        sd0Var.i = fl3.CLICK;
        zs zsVarD = fh.D();
        zsVarD.getClass();
        sd0Var.h = zsVarD;
        return ((lh3) sd0Var.a().B.get()).b();
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0048: INVOKE (r2 I:ads_mobile_sdk.qr3) VIRTUAL call: ads_mobile_sdk.qr3.a():void A[Catch: all -> 0x0046, MD:():void (m), TRY_ENTER] (LINE:73), block:B:22:0x0048 */
    public final Void c() {
        qr3 qr3VarA;
        ((a) this.c.get()).a();
        zw1 zw1Var = (zw1) ((re4) this.b.get());
        synchronized (zw1Var) {
            try {
                ts3 ts3Var = zw1Var.e;
                qr3 qr3Var = new qr3(lq0.EVENT_ID_FALLBACK_INIT_METHOD_PROVIDER, ts3Var.b, ts3Var.a);
                try {
                    qr3Var.b();
                    zw1Var.a();
                    zw1Var.c();
                    zw1Var.d();
                    zw1Var.j = true;
                } catch (dz3 e) {
                    qr3Var.a(e);
                } catch (Throwable th) {
                    qr3Var.a(th);
                    throw th;
                }
                qr3Var.a();
            } catch (Throwable th2) {
                qr3VarA.a();
                throw th2;
            }
        }
        return null;
    }

    @Override // defpackage.o44
    public final ListenableFuture a(Context context) {
        sd0 sd0Var = (sd0) ((defpackage.k04) this.f.get());
        sd0Var.getClass();
        context.getClass();
        sd0Var.c = context;
        hl3 hl3Var = this.d;
        hl3Var.getClass();
        HashMap map = new HashMap();
        Iterator it = hl3Var.a.iterator();
        while (it.hasNext()) {
            ((defpackage.ah3) it.next()).a(map);
        }
        sd0Var.g = map;
        zs zsVarD = fh.D();
        zsVarD.getClass();
        sd0Var.h = zsVarD;
        sd0Var.i = fl3.QUERY;
        return ((lh3) sd0Var.a().B.get()).b();
    }

    @Override // defpackage.o44
    public final String b() {
        return "1.975916745";
    }

    @Override // defpackage.o44
    public final void a(InputEvent inputEvent) {
        ((bd1) this.e.get()).a(inputEvent);
    }

    @Override // defpackage.o44
    public final ListenableFuture a() {
        return Futures.m(new Callable() { // from class: zv3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.c();
            }
        }, this.a);
    }
}
