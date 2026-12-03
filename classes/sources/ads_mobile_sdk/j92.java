package ads_mobile_sdk;

import android.content.Context;
import android.os.SystemClock;
import com.google.common.base.Splitter;
import com.google.gson.JsonObject;
import defpackage.cn1;
import defpackage.d94;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j92 implements defpackage.nf3 {
    public final Context a;
    public final String b;
    public final String c;
    public final km d;
    public final Optional e;
    public final d94 f;
    public final AtomicBoolean g;
    public final AtomicBoolean h;
    public final i92 i;

    public j92(Context context, String str, String str2, km kmVar, Optional optional, d94 d94Var) {
        context.getClass();
        str.getClass();
        str2.getClass();
        kmVar.getClass();
        optional.getClass();
        d94Var.getClass();
        this.a = context;
        this.b = str;
        this.c = str2;
        this.d = kmVar;
        this.e = optional;
        this.f = d94Var;
        this.g = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        this.i = new i92();
    }

    public final Object b(r10 r10Var) {
        r31 r31Var = (r31) cn1.b(this.e);
        if (r31Var == null) {
            return j03.a;
        }
        JsonObject jsonObjectA = this.i.a(this.a, this.b, this.c, this.d);
        Splitter splitter = f01.a;
        f01.b("Calling: AFMA_updateActiveView(" + jsonObjectA + ");", null);
        Object objB = r31Var.b(jsonObjectA, "AFMA_updateActiveView", r10Var);
        return objB == xz0.f() ? objB : j03.a;
    }

    @Override // defpackage.nf3
    public final Object b(ey3 ey3Var, r10 r10Var) {
        this.i.a = this.h.get() ? false : ey3Var.b;
        i92 i92Var = this.i;
        this.f.getClass();
        i92Var.d = SystemClock.elapsedRealtime();
        this.i.f = ey3Var;
        if (!this.g.get()) {
            return j03.a;
        }
        Object objB = b(r10Var);
        return objB == xz0.f() ? objB : j03.a;
    }
}
