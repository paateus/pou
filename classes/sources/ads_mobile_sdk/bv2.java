package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.google.common.base.Function;
import com.google.common.util.concurrent.FluentFuture;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import defpackage.ld4;
import defpackage.xf4;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class bv2 implements ld4 {
    public final Context a;
    public final ExecutorService b;
    public final defpackage.b04 c;
    public final String d;
    public final j61 e;
    public final String f;
    public final ts3 g;
    public final pv2 h;

    public bv2(Context context, ExecutorService executorService, na naVar, defpackage.b04 b04Var, ts3 ts3Var, pv2 pv2Var) {
        this.a = context;
        this.b = executorService;
        this.c = b04Var;
        this.g = ts3Var;
        this.h = pv2Var;
        this.d = naVar.M();
        this.e = a(naVar.L());
        this.f = naVar.S().A();
    }

    public final pr0 a(xf4 xf4Var) {
        if (((p71) xf4Var).a != 200) {
            ts3 ts3Var = this.g;
            lq0 lq0Var = lq0.EVENT_ID_UNSPECIFIED;
            ((st1) ts3Var.a).a(20002, -1L, null, new String(defpackage.ft3.b(), StandardCharsets.UTF_8));
            return (pr0) pr0.z().j(ul3.STATUS_FAILURE_INVALID_RESPONSE_HTTP_ERROR).b();
        }
        try {
            String str = new String(((p71) xf4Var).b);
            if (TextUtils.isEmpty(str)) {
                this.g.b(lq0.EVENT_ID_ORCAS_FETCHER_PROGRAM_EMPTY_RESPONSE);
                return (pr0) pr0.z().j(ul3.STATUS_FAILURE_INVALID_RESPONSE_EMPTY_BYTECODE).b();
            }
            db dbVarA = db.a(defpackage.mq3.b(str, true), er0.b());
            if (dbVarA.w().y() && dbVarA.w().z()) {
                if (this.h.a(dbVarA)) {
                    return (pr0) pr0.z().i((iv2) iv2.A().h(dbVarA.w().x()).j(dbVarA.v()).b()).h(dbVarA.w().w()).j(ul3.STATUS_UPDATE_PROGRAM_BYTECODE).b();
                }
                this.g.b(lq0.EVENT_ID_ORCAS_FETCHER_PROGRAM_SIGNATURE_VERIFICATION_FAILURE);
                return (pr0) pr0.z().j(ul3.STATUS_FAILURE_INVALID_RESPONSE_SIGNATURE_VALIDATION_FAILED).b();
            }
            this.g.b(lq0.EVENT_ID_ORCAS_FETCHER_PROGRAM_EMPTY_RESPONSE);
            return (pr0) pr0.z().j(ul3.STATUS_FAILURE_INVALID_RESPONSE_EMPTY_BYTECODE).b();
        } catch (Throwable th) {
            ts3 ts3Var2 = this.g;
            lq0 lq0Var2 = lq0.EVENT_ID_UNSPECIFIED;
            ((st1) ts3Var2.a).a(20004, -1L, th, null);
            return (pr0) pr0.z().j(ul3.STATUS_FAILURE_INVALID_RESPONSE_DECODE_FAILURE).b();
        }
    }

    @Override // defpackage.ld4
    public final ListenableFuture a() {
        int i;
        ts3 ts3Var = this.g;
        lq0 lq0Var = lq0.EVENT_ID_ORCAS_FETCHER_FETCH_PROGRAM;
        defpackage.b04 b04Var = this.c;
        gv gvVarL = ab.v().i(du.a(defpackage.ft3.b())).h(Build.VERSION.SDK_INT).p(Build.MODEL).l(this.a.getPackageName());
        try {
            i = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            i = -1;
        }
        return ts3Var.a(lq0Var, (ListenableFuture) FluentFuture.H(((q71) b04Var).a(Uri.parse(this.f).buildUpon().appendQueryParameter("aspq", defpackage.mq3.a(true).h(((ab) gvVarL.m(i).n(this.d).q().j(this.e).b()).c())).build().toString(), false, new byte[0], null)).I(new Function() { // from class: dh3
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return this.a.a((xf4) obj);
            }
        }, this.b).F(UnknownHostException.class, new Function() { // from class: eh3
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return this.a.a((UnknownHostException) obj);
            }
        }, MoreExecutors.a()).F(SocketException.class, new Function() { // from class: fh3
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return this.a.a((SocketException) obj);
            }
        }, MoreExecutors.a()));
    }

    public static j61 a(ma maVar) {
        j61 j61VarA = j61.a(maVar.getNumber());
        return j61VarA != null ? j61VarA : j61.UNKNOWN_HOST_TYPE;
    }

    public final pr0 a(UnknownHostException unknownHostException) {
        this.g.b(lq0.EVENT_ID_ORCAS_FETCHER_PROGRAM_UNKNOWN_HOST_EXCEPTION);
        return (pr0) pr0.z().j(ul3.STATUS_FAILURE_INVALID_RESPONSE_HTTP_RUNTIME_EXCEPTION).b();
    }

    public final pr0 a(SocketException socketException) {
        this.g.b(lq0.EVENT_ID_ORCAS_FETCHER_PROGRAM_SOCKET_EXCEPTION);
        return (pr0) pr0.z().j(ul3.STATUS_FAILURE_INVALID_RESPONSE_HTTP_RUNTIME_EXCEPTION).b();
    }
}
