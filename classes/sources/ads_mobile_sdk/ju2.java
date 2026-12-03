package ads_mobile_sdk;

import ads_mobile_sdk.qw3;
import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import com.google.common.base.Function;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.FluentFuture;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import defpackage.aw3;
import defpackage.fc4;
import defpackage.o44;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ju2 implements o44 {
    public final aw3 a;
    public final aw3 b;
    public final aw3 c;
    public final boolean d;
    public final long e;
    public final boolean f;
    public final boolean g;

    public ju2(aw3 aw3Var, aw3 aw3Var2, aw3 aw3Var3, boolean z, long j, boolean z2, boolean z3) {
        this.a = aw3Var;
        this.b = aw3Var2;
        this.c = aw3Var3;
        this.d = z;
        this.e = j;
        this.f = z2;
        this.g = z3;
    }

    @Override // defpackage.o44
    public final ListenableFuture a() {
        if (((defpackage.jq3) this.b.get()).c() == kb.ADSHIELD_VERSION_3 && this.f && this.g) {
            return FluentFuture.H(((fc4) this.c.get()).c()).F(Throwable.class, new Function() { // from class: su3
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return Boolean.FALSE;
                }
            }, MoreExecutors.a()).J(new AsyncFunction() { // from class: tu3
                public final ListenableFuture apply(Object obj) {
                    return this.a.a((Boolean) obj);
                }
            }, MoreExecutors.a());
        }
        if (this.d) {
            return FluentFuture.H(((rw3) this.a.get()).a()).F(Throwable.class, new Function() { // from class: uu3
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return qw3.RESULT_UNKNOWN;
                }
            }, MoreExecutors.a()).J(new AsyncFunction() { // from class: vu3
                public final ListenableFuture apply(Object obj) {
                    return this.a.a((qw3) obj);
                }
            }, MoreExecutors.a()).J(new AsyncFunction() { // from class: wu3
                public final ListenableFuture apply(Object obj) {
                    return this.a.b((Boolean) obj);
                }
            }, MoreExecutors.a());
        }
        FluentFuture fluentFutureJ = FluentFuture.H(((fc4) this.c.get()).c()).F(Throwable.class, new Function() { // from class: xu3
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return Boolean.FALSE;
            }
        }, MoreExecutors.a()).J(new AsyncFunction() { // from class: yu3
            public final ListenableFuture apply(Object obj) {
                return this.a.c((Boolean) obj);
            }
        }, MoreExecutors.a());
        fluentFutureJ.W(new Runnable() { // from class: zu3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c();
            }
        }, MoreExecutors.a());
        return fluentFutureJ;
    }

    @Override // defpackage.o44
    public final ListenableFuture b(Context context, String str, View view, Activity activity) {
        return ((defpackage.jq3) this.b.get()).b(context, str, view, activity);
    }

    public final /* synthetic */ void c() {
        ((rw3) this.a.get()).a(this.e);
    }

    @Override // defpackage.o44
    public final String b() {
        return ((defpackage.jq3) this.b.get()).b();
    }

    public final /* synthetic */ ListenableFuture b(Boolean bool) {
        return ((defpackage.jq3) this.b.get()).a();
    }

    public final /* synthetic */ ListenableFuture c(Boolean bool) {
        return ((defpackage.jq3) this.b.get()).a();
    }

    @Override // defpackage.o44
    public final ListenableFuture a(Context context) {
        return ((defpackage.jq3) this.b.get()).a(context);
    }

    @Override // defpackage.o44
    public final ListenableFuture a(Context context, String str, View view, Activity activity) {
        return ((defpackage.jq3) this.b.get()).a(context, str, view, activity);
    }

    @Override // defpackage.o44
    public final void a(InputEvent inputEvent) {
        ((defpackage.jq3) this.b.get()).a(inputEvent);
    }

    public final /* synthetic */ ListenableFuture a(Boolean bool) {
        return ((defpackage.jq3) this.b.get()).a();
    }

    public final /* synthetic */ ListenableFuture a(qw3 qw3Var) {
        return ((fc4) this.c.get()).c();
    }
}
