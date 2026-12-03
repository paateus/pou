package ads_mobile_sdk;

import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import defpackage.re4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lh3 {
    public final ListeningExecutorService a;
    public final a b;
    public final Set c;
    public final String d;
    public final zs e;
    public final re4 f;
    public final ts3 g;

    public lh3(ListeningExecutorService listeningExecutorService, a aVar, re4 re4Var, fl3 fl3Var, String str, zs zsVar, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, ts3 ts3Var) {
        this.a = listeningExecutorService;
        this.b = aVar;
        this.d = str;
        this.f = re4Var;
        this.e = zsVar;
        this.g = ts3Var;
        int iOrdinal = fl3Var.ordinal();
        if (iOrdinal == 0) {
            this.c = (Set) vl3Var.get();
            return;
        }
        if (iOrdinal == 1) {
            this.c = (Set) vl3Var2.get();
        } else if (iOrdinal == 2) {
            this.c = (Set) vl3Var3.get();
        } else {
            defpackage.zr3.a();
            throw null;
        }
    }

    public final String a() {
        ts3 ts3Var = this.g;
        lq0 lq0Var = lq0.EVENT_ID_ENCRYPTION;
        Callable callable = new Callable() { // from class: ax3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.c();
            }
        };
        qr3 qr3Var = new qr3(lq0Var, ts3Var.b, ts3Var.a);
        try {
            qr3Var.b();
            Object objCall = callable.call();
            qr3Var.a();
            return (String) objCall;
        } finally {
        }
    }

    public final ListenableFuture b() {
        boolean z;
        a aVar = this.b;
        synchronized (aVar) {
            z = aVar.d;
        }
        if (!z) {
            return Futures.i(Integer.toString(7));
        }
        if (!((zw1) this.f).b()) {
            return Futures.m(new Callable() { // from class: yw3
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.d();
                }
            }, this.a);
        }
        ArrayList arrayList = new ArrayList(this.c.size());
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            arrayList.add(this.a.submit((defpackage.zi3) it.next()));
        }
        return Futures.p(arrayList).a(new Callable() { // from class: zw3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a();
            }
        }, MoreExecutors.a());
    }

    public final /* synthetic */ String c() {
        return this.b.a((fh) this.e.b(), this.d);
    }

    public final /* synthetic */ String d() {
        return this.b.a(ug.PSN_INITIALIZATION_FAIL, this.d);
    }
}
