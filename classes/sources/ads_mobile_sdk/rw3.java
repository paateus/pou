package ads_mobile_sdk;

import ads_mobile_sdk.iv2;
import ads_mobile_sdk.pr0;
import ads_mobile_sdk.qw3;
import ads_mobile_sdk.rw3;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Function;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.FluentFuture;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import defpackage.fc4;
import defpackage.ib4;
import defpackage.ld4;
import defpackage.y34;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rw3 {
    public final ib4 a;
    public final ld4 b;
    public final fc4 c;
    public final ts3 d;
    public final defpackage.zt3 e;
    public final boolean f;
    public final long g;
    public final long h;

    public rw3(ib4 ib4Var, ld4 ld4Var, fc4 fc4Var, ts3 ts3Var, defpackage.zt3 zt3Var, boolean z, long j, long j2) {
        this.a = ib4Var;
        this.b = ld4Var;
        this.c = fc4Var;
        this.d = ts3Var;
        this.e = zt3Var;
        this.f = z;
        this.g = j;
        this.h = j2;
    }

    public final pr0 a(pr0 pr0Var) {
        switch (pr0Var.x()) {
            case STATUS_UNKNOWN:
            case STATUS_FAILURE_ARCHITECTURE_NOT_SUPPORTED:
            case STATUS_FAILURE_INVALID_RESPONSE_DECODE_FAILURE:
            case STATUS_FAILURE_INVALID_RESPONSE_HTTP_ERROR:
            case STATUS_FAILURE_INVALID_RESPONSE_EMPTY_BYTECODE:
            case STATUS_FAILURE_INVALID_RESPONSE_PROTO_ERROR:
            case STATUS_FAILURE_INVALID_RESPONSE_PROTO_ERROR_NPE:
            case STATUS_FAILURE_INVALID_RESPONSE_PROGRAM_VALIDATION_FAILED:
            case STATUS_FAILURE_INVALID_RESPONSE_SIGNATURE_VALIDATION_FAILED:
                ts3 ts3Var = this.d;
                lq0 lq0Var = lq0.EVENT_ID_UNSPECIFIED;
                ((st1) ts3Var.a).a(1004, -1L, null, pr0Var.x().a + RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                throw new defpackage.t24(pr0Var.x().a);
            case STATUS_UPDATE_PROGRAM_BYTECODE:
            case STATUS_UPDATE_VM_AND_PROGRAM_BYTECODE:
                return pr0Var;
            case STATUS_NO_UPDATE:
                ts3 ts3Var2 = this.d;
                lq0 lq0Var2 = lq0.EVENT_ID_UNSPECIFIED;
                ((st1) ts3Var2.a).a(1003, -1L, null, pr0Var.x().a + RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                throw new y34(pr0Var.x().a);
            case STATUS_FAILURE_INVALID_RESPONSE_HTTP_RUNTIME_EXCEPTION:
                ts3 ts3Var3 = this.d;
                lq0 lq0Var3 = lq0.EVENT_ID_UNSPECIFIED;
                ((st1) ts3Var3.a).a(1004, -1L, null, pr0Var.x().a + RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                throw new defpackage.c14(pr0Var.x().a);
            default:
                throw new IncompatibleClassChangeError();
        }
    }

    public final ListenableFuture b(pr0 pr0Var) {
        if (pr0Var.x() == ul3.STATUS_UPDATE_PROGRAM_BYTECODE) {
            return this.c.a(pr0Var.w(), pr0Var.v().i());
        }
        if (pr0Var.x() == ul3.STATUS_UPDATE_VM_AND_PROGRAM_BYTECODE) {
            return this.c.a(pr0Var.w(), pr0Var.y().i(), pr0Var.v().i());
        }
        mn.a("Unreachable");
        return null;
    }

    public final ListenableFuture c(final int i) {
        return this.d.a(lq0.EVENT_ID_PRIMARY_UPDATE_PROGRAM, (ListenableFuture) FluentFuture.H(this.b.a()).I(new Function() { // from class: u64
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return this.a.a((pr0) obj);
            }
        }, MoreExecutors.a()).J(new AsyncFunction() { // from class: v64
            public final ListenableFuture apply(Object obj) {
                return this.a.b((pr0) obj);
            }
        }, MoreExecutors.a()).I(new Function() { // from class: w64
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return qw3.RESULT_UPDATED;
            }
        }, MoreExecutors.a()).F(defpackage.t24.class, new Function() { // from class: x64
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return qw3.RESULT_FAILURE_INVALID_RESPONSE;
            }
        }, MoreExecutors.a()).F(y34.class, new Function() { // from class: y64
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return qw3.RESULT_NOOP_NO_NEW_PROGRAM;
            }
        }, MoreExecutors.a()).F(defpackage.c14.class, new Function() { // from class: z64
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return this.a.a(i, (c14) obj);
            }
        }, MoreExecutors.a()));
    }

    public final void b(final int i) {
        if (!this.f || i >= this.g) {
            return;
        }
        this.e.a(new Runnable() { // from class: q64
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(i);
            }
        }, this.h * ((long) Math.pow(2.0d, i)));
    }

    public static /* synthetic */ iv2 a(Throwable th) {
        return null;
    }

    public final /* synthetic */ void a(int i) {
        c(i + 1);
    }

    public final ListenableFuture a(Boolean bool) {
        if (!bool.booleanValue()) {
            this.d.b(lq0.EVENT_ID_PRIMARY_UPDATE_PROGRAM_NOOP_LOCAL_PROGRAM_STILL_VALID);
            return Futures.i(qw3.RESULT_NOOP_LOCAL_PROGRAM_STILL_VALID);
        }
        return c(0);
    }

    public final /* synthetic */ qw3 a(int i, defpackage.c14 c14Var) {
        b(i);
        return qw3.RESULT_FAILURE_FETCHER_HTTP_RUNTIME_EXCEPTION;
    }

    public final ListenableFuture a() {
        FluentFuture fluentFutureF = FluentFuture.H(this.c.a()).F(Throwable.class, new Function() { // from class: r64
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return rw3.a((Throwable) obj);
            }
        }, MoreExecutors.a());
        final ib4 ib4Var = this.a;
        Objects.requireNonNull(ib4Var);
        return fluentFutureF.I(new Function() { // from class: s64
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(ib4Var.a((iv2) obj));
            }
        }, MoreExecutors.a()).J(new AsyncFunction() { // from class: t64
            public final ListenableFuture apply(Object obj) {
                return this.a.a((Boolean) obj);
            }
        }, MoreExecutors.a());
    }

    public final void a(long j) {
        if (j > 0) {
            this.e.a(new Runnable() { // from class: p64
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a();
                }
            }, j);
        } else {
            a();
        }
    }
}
