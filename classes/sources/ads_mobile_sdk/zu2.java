package ads_mobile_sdk;

import ads_mobile_sdk.iv2;
import ads_mobile_sdk.yn;
import ads_mobile_sdk.zu2;
import android.content.Context;
import android.text.TextUtils;
import com.google.common.base.Function;
import com.google.common.io.Files;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.FluentFuture;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import defpackage.aw3;
import defpackage.dd4;
import defpackage.fc4;
import defpackage.ld4;
import defpackage.oe4;
import java.io.File;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zu2 implements ld4 {
    public final Context a;
    public final aw3 b;
    public final fc4 c;
    public final ts3 d;
    public final ExecutorService e;
    public final ov2 f;
    public final dd4 g;

    public zu2(Context context, aw3 aw3Var, fc4 fc4Var, ts3 ts3Var, ExecutorService executorService, ov2 ov2Var, dd4 dd4Var) {
        this.a = context;
        this.b = aw3Var;
        this.c = fc4Var;
        this.d = ts3Var;
        this.e = executorService;
        this.f = ov2Var;
        this.g = dd4Var;
    }

    /* JADX WARN: Finally extract failed */
    public final pr0 a(iv2 iv2Var) {
        mv2 mv2Var;
        boolean zA;
        String strY = iv2Var.y().y();
        String strV = iv2Var.y().v();
        ts3 ts3Var = this.d;
        qr3 qr3Var = new qr3(lq0.EVENT_ID_DG_FETCHER_GASS_CLIENT_INVOCATION, ts3Var.b, ts3Var.a);
        try {
            qr3Var.b();
            kz0 kz0Var = new kz0(this.a, (yn) this.b.get(), strY, strV, this.g);
            try {
                mv2Var = (mv2) kz0Var.f.poll(50000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                kz0Var.a(2009, kz0Var.i, e);
                mv2Var = null;
            }
            kz0Var.a(3004, kz0Var.i, null);
            if (mv2Var == null) {
                mv2Var = new mv2(null, 1, 1);
            }
            mv2 mv2Var2 = mv2Var;
            qr3Var.a();
            if (mv2Var2.c == 2) {
                this.d.b(lq0.EVENT_ID_DG_FETCHER_PROGRAM_NO_UPDATE);
                return (pr0) pr0.z().j(ul3.STATUS_NO_UPDATE).b();
            }
            byte[] bArr = mv2Var2.b;
            if (bArr == null || bArr.length == 0) {
                this.d.b(lq0.EVENT_ID_GET_EMPTY_PROGRAM_FROM_GASS);
                return (pr0) pr0.z().j(ul3.STATUS_FAILURE_INVALID_RESPONSE_EMPTY_BYTECODE).b();
            }
            try {
                oz0 oz0VarA = oz0.a(bArr, er0.b());
                if (oz0VarA.w().y().isEmpty() || oz0VarA.w().v().isEmpty() || oz0VarA.v().i().length == 0) {
                    this.d.b(lq0.EVENT_ID_DG_FETCHER_PROGRAM_EMPTY_BYTECODE);
                } else {
                    if (iv2Var.equals(iv2.x()) || !TextUtils.equals(iv2Var.y().y(), oz0VarA.w().y()) || !TextUtils.equals(iv2Var.y().v(), oz0VarA.w().v())) {
                        if (mv2Var2.c == 4) {
                            ov2 ov2Var = this.f;
                            byte[] bArrI = oz0VarA.x().i();
                            ov2Var.getClass();
                            try {
                                Files.b(ov2Var.a);
                                Files.c(bArrI, ov2Var.a);
                                jy3 jy3Var = ov2Var.b;
                                File file = ov2Var.a;
                                jy3Var.getClass();
                                zA = jy3.a(file);
                            } catch (IOException | GeneralSecurityException e2) {
                                ts3 ts3Var2 = ov2Var.c;
                                lq0 lq0Var = lq0.EVENT_ID_UNSPECIFIED;
                                ((st1) ts3Var2.a).a(2026, -1L, e2, null);
                                zA = false;
                            }
                            try {
                                ov2Var.a.delete();
                            } catch (SecurityException unused) {
                            }
                            if (!zA) {
                                this.d.b(lq0.EVENT_ID_DG_FETCHER_PROGRAM_SIGNATURE_VERIFICATION_FAILURE);
                                return (pr0) pr0.z().j(ul3.STATUS_FAILURE_INVALID_RESPONSE_SIGNATURE_VALIDATION_FAILED).b();
                            }
                        }
                        zg zgVarZ = pr0.z();
                        int i = mv2Var2.c;
                        return (pr0) zgVarZ.j(i != 2 ? i != 3 ? i != 4 ? i != 6 ? ul3.STATUS_UNKNOWN : ul3.STATUS_FAILURE_ARCHITECTURE_NOT_SUPPORTED : ul3.STATUS_UPDATE_VM_AND_PROGRAM_BYTECODE : ul3.STATUS_UPDATE_PROGRAM_BYTECODE : ul3.STATUS_NO_UPDATE).i((iv2) iv2.A().i(oz0VarA.w()).l((yn) this.b.get()).b()).l(oz0VarA.x()).h(oz0VarA.v()).b();
                    }
                    this.d.b(lq0.EVENT_ID_DG_FETCHER_PROGRAM_SAME_CHECKSUM);
                }
                return (pr0) pr0.z().j(ul3.STATUS_FAILURE_INVALID_RESPONSE_PROGRAM_VALIDATION_FAILED).b();
            } catch (np1 e3) {
                ts3 ts3Var3 = this.d;
                lq0 lq0Var2 = lq0.EVENT_ID_UNSPECIFIED;
                ((st1) ts3Var3.a).a(15204, -1L, e3, null);
                return (pr0) pr0.z().j(ul3.STATUS_FAILURE_INVALID_RESPONSE_PROTO_ERROR).b();
            } catch (NullPointerException unused2) {
                this.d.b(lq0.EVENT_ID_DG_FETCHER_NPE_PARSING_GASS_PROGRAM);
                return (pr0) pr0.z().j(ul3.STATUS_FAILURE_INVALID_RESPONSE_PROTO_ERROR_NPE).b();
            }
        } finally {
        }
    }

    @Override // defpackage.ld4
    public final ListenableFuture a() {
        ts3 ts3Var = this.d;
        lq0 lq0Var = lq0.EVENT_ID_DG_FETCHER_FETCH_PROGRAM;
        final aw3 aw3Var = this.b;
        Objects.requireNonNull(aw3Var);
        return ts3Var.a(lq0Var, (ListenableFuture) FluentFuture.H(Futures.m(new Callable() { // from class: pg4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return (yn) aw3Var.get();
            }
        }, this.e)).I(new Function() { // from class: qg4
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(this.a.a((yn) obj));
            }
        }, MoreExecutors.a()).J(new AsyncFunction() { // from class: rg4
            public final ListenableFuture apply(Object obj) {
                return this.a.a((Integer) obj);
            }
        }, MoreExecutors.a()).I(new Function() { // from class: sg4
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return this.a.a((iv2) obj);
            }
        }, this.e).F(oe4.class, new Function() { // from class: tg4
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return zu2.a((oe4) obj);
            }
        }, MoreExecutors.a()));
    }

    public final /* synthetic */ ListenableFuture a(Integer num) {
        return this.c.a();
    }

    public final int a(yn ynVar) {
        Pattern pattern = zn.c;
        int iOrdinal = ynVar.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5) {
            return 0;
        }
        ts3 ts3Var = this.d;
        lq0 lq0Var = lq0.EVENT_ID_UNSPECIFIED;
        ((st1) ts3Var.a).a(15203, -1L, null, ynVar.name());
        throw new oe4();
    }

    public static pr0 a(oe4 oe4Var) {
        return (pr0) pr0.z().j(ul3.STATUS_FAILURE_ARCHITECTURE_NOT_SUPPORTED).b();
    }
}
