package ads_mobile_sdk;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import android.view.View;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.d94;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qy3 implements defpackage.ah3, defpackage.k34 {
    public static final String[] h = {"android:establish_vpn_service", "android:establish_vpn_manager"};
    public final d94 a;
    public final Context b;
    public final ExecutorService c;
    public long d = 0;
    public long e = 0;
    public long f = -1;
    public boolean g = false;

    public qy3(Context context, d94 d94Var, ExecutorService executorService, String[] strArr) {
        this.a = d94Var;
        this.b = context;
        this.c = executorService;
    }

    @Override // defpackage.ah3
    public final void a(HashMap map) {
        long j;
        c();
        synchronized (this) {
            try {
                j = this.g ? this.e - this.d : -1L;
            } finally {
            }
        }
        map.put("vs", Long.valueOf(j));
        map.put("vf", Long.valueOf(b()));
    }

    public final long b() {
        long j;
        synchronized (this) {
            j = this.f;
            this.f = -1L;
        }
        return j;
    }

    public final void c() {
        synchronized (this) {
            try {
                if (this.g) {
                    this.a.getClass();
                    this.e = System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        try {
            ((AppOpsManager) Preconditions.r(this.b.getSystemService("appops"))).startWatchingActive(h, this.c, new py3(this));
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.ah3
    public final void b(HashMap map) {
        c();
    }

    @Override // defpackage.ah3
    public final void a(HashMap map, Context context, View view) {
        c();
    }

    @Override // defpackage.k34
    public final ListenableFuture a() {
        if (Build.VERSION.SDK_INT < 30) {
            return Futures.j();
        }
        return Futures.l(new Runnable() { // from class: d54
            @Override // java.lang.Runnable
            public final void run() {
                this.a.d();
            }
        }, this.c);
    }
}
