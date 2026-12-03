package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import defpackage.aw3;
import defpackage.o44;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ia {
    public final qc1 a;
    public final wj3 b;
    public final hl3 c;
    public final ts3 d;
    public final defpackage.zt3 e;
    public final long f;
    public final aw3 g;
    public final long h;
    public final long i = System.currentTimeMillis();
    public final boolean j;
    public final long k;
    public final boolean l;

    public ia(qc1 qc1Var, wj3 wj3Var, hl3 hl3Var, ts3 ts3Var, defpackage.zt3 zt3Var, aw3 aw3Var, na naVar) {
        this.a = qc1Var;
        this.b = wj3Var;
        this.c = hl3Var;
        this.d = ts3Var;
        this.e = zt3Var;
        this.f = naVar.U();
        this.g = aw3Var;
        this.h = naVar.x();
        this.j = naVar.F();
        this.k = naVar.y();
        this.l = naVar.z();
    }

    public final String a(final Context context) {
        ListenableFuture listenableFutureA;
        ListenableFuture listenableFuture;
        boolean z = this.j && System.currentTimeMillis() - this.i <= this.k;
        ts3 ts3Var = this.d;
        qr3 qr3Var = new qr3(lq0.EVENT_ID_SIGNAL_QUERY, ts3Var.b, ts3Var.a);
        boolean z2 = this.l;
        qc1 qc1Var = this.a;
        if (z2) {
            synchronized (qc1Var) {
                listenableFuture = (ListenableFuture) Preconditions.r(qc1Var.e);
            }
            listenableFutureA = Futures.k(listenableFuture);
        } else {
            listenableFutureA = qc1Var.a();
        }
        ListenableFuture listenableFutureO = Futures.o(listenableFutureA, new AsyncFunction() { // from class: es3
            public final ListenableFuture apply(Object obj) {
                return this.a.a(context, (Void) obj);
            }
        }, MoreExecutors.a());
        try {
            try {
                try {
                    try {
                        try {
                            qr3Var.b();
                            String str = (String) listenableFutureO.get(z ? this.h : this.f, TimeUnit.MILLISECONDS);
                            qr3Var.a();
                            this.e.a();
                            return str;
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            qr3Var.a(e);
                            qr3Var.a();
                            this.e.a();
                            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                        }
                    } catch (ExecutionException e2) {
                        e = e2;
                        Throwable cause = e.getCause();
                        if (cause != null) {
                            e = cause;
                        }
                        qr3Var.a(e);
                        String string = Integer.toString(3);
                        qr3Var.a();
                        this.e.a();
                        return string;
                    }
                } catch (Throwable th) {
                    qr3Var.a(th);
                    throw th;
                }
            } catch (TimeoutException unused) {
                if (this.l) {
                    listenableFutureO.cancel(false);
                }
                String strA = a(z);
                qr3Var.a();
                this.e.a();
                return strA;
            }
        } catch (Throwable th2) {
            qr3Var.a();
            this.e.a();
            throw th2;
        }
    }

    public final String b(final Context context, final String str, final View view, final Activity activity) {
        ListenableFuture listenableFutureA;
        ListenableFuture listenableFuture;
        ts3 ts3Var = this.d;
        qr3 qr3Var = new qr3(lq0.EVENT_ID_SIGNAL_VIEW, ts3Var.b, ts3Var.a);
        boolean z = this.l;
        qc1 qc1Var = this.a;
        if (z) {
            synchronized (qc1Var) {
                listenableFuture = (ListenableFuture) Preconditions.r(qc1Var.e);
            }
            listenableFutureA = Futures.k(listenableFuture);
        } else {
            listenableFutureA = qc1Var.a();
        }
        ListenableFuture listenableFutureO = Futures.o(listenableFutureA, new AsyncFunction() { // from class: ds3
            public final ListenableFuture apply(Object obj) {
                return this.a.b(context, str, view, activity, (Void) obj);
            }
        }, MoreExecutors.a());
        try {
            try {
                try {
                    qr3Var.b();
                    String str2 = (String) listenableFutureO.get(this.f, TimeUnit.MILLISECONDS);
                    qr3Var.a();
                    this.e.a();
                    return str2;
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    qr3Var.a(e);
                    qr3Var.a();
                    this.e.a();
                    return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                } catch (Throwable th) {
                    qr3Var.a(th);
                    throw th;
                }
            } catch (ExecutionException e2) {
                Throwable th2 = e2;
                Throwable cause = th2.getCause();
                if (cause != null) {
                    th2 = cause;
                }
                qr3Var.a(th2);
                String string = Integer.toString(3);
                qr3Var.a();
                this.e.a();
                return string;
            } catch (TimeoutException unused) {
                if (this.l) {
                    listenableFutureO.cancel(false);
                }
                this.d.b(lq0.EVENT_ID_VIEW_SIGNAL_TIMEOUT);
                String string2 = Integer.toString(17);
                qr3Var.a();
                this.e.a();
                return string2;
            }
        } catch (Throwable th3) {
            qr3Var.a();
            this.e.a();
            throw th3;
        }
    }

    public final ListenableFuture b(Context context, String str, View view, Activity activity, Void r5) {
        return ((o44) this.b.f.get()).a(context, str, view, activity);
    }

    public final String a(final Context context, final String str, final View view, final Activity activity) {
        ListenableFuture listenableFutureA;
        ListenableFuture listenableFuture;
        ts3 ts3Var = this.d;
        qr3 qr3Var = new qr3(lq0.EVENT_ID_SIGNAL_CLICK, ts3Var.b, ts3Var.a);
        boolean z = this.l;
        qc1 qc1Var = this.a;
        if (z) {
            synchronized (qc1Var) {
                listenableFuture = (ListenableFuture) Preconditions.r(qc1Var.e);
            }
            listenableFutureA = Futures.k(listenableFuture);
        } else {
            listenableFutureA = qc1Var.a();
        }
        ListenableFuture listenableFutureO = Futures.o(listenableFutureA, new AsyncFunction() { // from class: cs3
            public final ListenableFuture apply(Object obj) {
                return this.a.a(context, str, view, activity, (Void) obj);
            }
        }, MoreExecutors.a());
        try {
            try {
                try {
                    qr3Var.b();
                    String str2 = (String) listenableFutureO.get(this.f, TimeUnit.MILLISECONDS);
                    qr3Var.a();
                    this.e.a();
                    return str2;
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    qr3Var.a(e);
                    qr3Var.a();
                    this.e.a();
                    return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                } catch (Throwable th) {
                    qr3Var.a(th);
                    throw th;
                }
            } catch (ExecutionException e2) {
                Throwable th2 = e2;
                Throwable cause = th2.getCause();
                if (cause != null) {
                    th2 = cause;
                }
                qr3Var.a(th2);
                String string = Integer.toString(3);
                qr3Var.a();
                this.e.a();
                return string;
            } catch (TimeoutException unused) {
                if (this.l) {
                    listenableFutureO.cancel(false);
                }
                this.d.b(lq0.EVENT_ID_CLICK_SIGNAL_TIMEOUT);
                String string2 = Integer.toString(17);
                qr3Var.a();
                this.e.a();
                return string2;
            }
        } catch (Throwable th3) {
            qr3Var.a();
            this.e.a();
            throw th3;
        }
    }

    public final String a(boolean z) {
        if (z) {
            defpackage.gh3 gh3Var = (defpackage.gh3) this.g.get();
            long j = this.i;
            cx1 cx1Var = (cx1) gh3Var;
            ts3 ts3Var = cx1Var.b;
            try {
                new qr3(lq0.EVENT_ID_MINIMAL_SIGNAL_QUERY, ts3Var.b, ts3Var.a).b();
                return cx1Var.a(j);
            } finally {
            }
        } else {
            this.d.b(lq0.EVENT_ID_QUERY_SIGNAL_TIMEOUT);
            return Integer.toString(17);
        }
    }

    public final ListenableFuture a(Context context, String str, View view, Activity activity, Void r5) {
        return ((o44) this.b.f.get()).b(context, str, view, activity);
    }

    public final ListenableFuture a(Context context, Void r2) {
        return ((o44) this.b.f.get()).a(context);
    }
}
