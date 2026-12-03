package ads_mobile_sdk;

import ads_mobile_sdk.fh;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.view.View;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.SettableFuture;
import defpackage.nr3;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class iz0 implements defpackage.ah3, defpackage.k34 {
    public final Context a;
    public final ts3 b;
    public final ListeningExecutorService c;
    public final na d;
    public final AtomicBoolean e;
    public final nr3 f;
    public final defpackage.zt3 g;
    public ListenableFuture h;

    public iz0(Context context, ts3 ts3Var, ListeningExecutorService listeningExecutorService, na naVar, nr3 nr3Var, defpackage.zt3 zt3Var) {
        this.e = new AtomicBoolean(false);
        this.h = Futures.i((Object) null);
        this.a = context;
        this.b = ts3Var;
        this.c = listeningExecutorService;
        this.d = naVar;
        this.f = nr3Var;
        this.g = zt3Var;
    }

    @Override // defpackage.k34
    public final ListenableFuture a() {
        if (this.e.getAndSet(true)) {
            return Futures.j();
        }
        if (!this.d.D()) {
            return Futures.j();
        }
        final SettableFuture settableFutureF = SettableFuture.F();
        this.h = settableFutureF;
        this.b.a(lq0.EVENT_ID_INIT_GASS_TRACKER, new Runnable() { // from class: it3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(settableFutureF);
            }
        });
        return Futures.j();
    }

    public final void b(SettableFuture settableFuture, int i, long j) {
        try {
            PackageInfo packageInfo = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0);
            nr3 nr3Var = this.f;
            Context context = this.a;
            fh fhVarA = nr3Var.a(context, context.getPackageName(), Integer.toString(packageInfo.versionCode));
            if (fhVarA != null && (!fhVarA.B() || fhVarA.x() != 32768)) {
                settableFuture.B(fhVarA);
                return;
            }
        } catch (Throwable unused) {
        }
        if (i < 3) {
            a(settableFuture, i + 1, i == 1 ? 100L : j * 2);
        } else {
            settableFuture.B((Object) null);
        }
    }

    public final /* synthetic */ void c(final SettableFuture settableFuture, final int i, final long j) {
        this.c.execute(new Runnable() { // from class: kt3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(settableFuture, i, j);
            }
        });
    }

    public iz0(Context context, ts3 ts3Var, ListeningExecutorService listeningExecutorService, na naVar, defpackage.zt3 zt3Var) {
        this(context, ts3Var, listeningExecutorService, naVar, new nr3() { // from class: ht3
            @Override // defpackage.nr3
            public final fh a(Context context2, String str, String str2) {
                return pp3.a(context2, str, str2);
            }
        }, zt3Var);
    }

    @Override // defpackage.ah3
    public final void a(HashMap map, Context context, View view) {
        map.put("gs", this.h);
    }

    public final void a(final SettableFuture settableFuture, final int i, final long j) {
        Runnable runnable = new Runnable() { // from class: jt3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c(settableFuture, i, j);
            }
        };
        if (j > 0) {
            this.g.a(runnable, j);
        } else {
            runnable.run();
        }
    }

    @Override // defpackage.ah3
    public final void a(HashMap map) {
        map.put("gs", this.h);
    }

    public final /* synthetic */ void a(SettableFuture settableFuture) {
        a(settableFuture, 1, 0L);
    }

    @Override // defpackage.ah3
    public final void b(HashMap map) {
        map.put("gs", this.h);
    }
}
