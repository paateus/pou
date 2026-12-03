package ads_mobile_sdk;

import android.content.Context;
import androidx.work.a;
import androidx.work.b;
import com.google.android.libraries.ads.mobile.sdk.internal.offline.OfflinePingSender;
import com.google.common.base.Splitter;
import defpackage.ja3;
import defpackage.ng1;
import defpackage.nz;
import defpackage.vg4;
import defpackage.xm1;
import defpackage.y93;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lc2 {
    public final Context a;
    public final int b;
    public final long c;
    public final vg4 d;
    public final ng1 e;
    public boolean f;

    public lc2(Context context, int i, long j, vg4 vg4Var) {
        context.getClass();
        vg4Var.getClass();
        this.a = context;
        this.b = i;
        this.c = j;
        this.d = vg4Var;
        this.e = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(lc2 lc2Var, r10 r10Var) {
        jc2 jc2Var;
        ng1 ng1Var;
        y93 y93VarD;
        defpackage.nz nzVarA;
        Class cls;
        String str;
        lc2 lc2Var2;
        b.a aVar;
        if (r10Var instanceof jc2) {
            jc2Var = (jc2) r10Var;
            int i = jc2Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                jc2Var.j = i - Integer.MIN_VALUE;
            } else {
                jc2Var = new jc2(lc2Var, r10Var);
            }
        }
        Object obj = jc2Var.h;
        Object objF = xz0.f();
        int i2 = jc2Var.j;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1 ng1Var2 = lc2Var.e;
                jc2Var.a = lc2Var;
                jc2Var.b = ng1Var2;
                jc2Var.j = 1;
                if (ng1Var2.c(null, jc2Var) != objF) {
                    ng1Var = ng1Var2;
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aVar = jc2Var.g;
                str = jc2Var.f;
                nzVarA = jc2Var.e;
                cls = jc2Var.d;
                y93VarD = jc2Var.c;
                ng1Var = jc2Var.b;
                lc2Var2 = jc2Var.a;
                n32.b(obj);
                androidx.work.b bVarA = aVar.g(str, (String) obj).f("HTTP_CLIENT_TIMEOUT", lc2Var2.c).a();
                bVarA.getClass();
                ja3 ja3VarB = ((xm1.a) ((xm1.a) ((xm1.a) new xm1.a(cls).e(nzVarA)).f(bVarA)).a("offline_ping_sender_work")).b();
                ja3VarB.getClass();
                y93VarD.b((xm1) ja3VarB);
                ng1Var.b(null);
                return j03.a;
            }
            ng1 ng1Var3 = jc2Var.b;
            lc2 lc2Var3 = jc2Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            lc2Var = lc2Var3;
            if (!lc2Var.f) {
                try {
                    y93.e(lc2Var.a, new a.b().a());
                    lc2Var.f = true;
                } catch (Exception e) {
                    Splitter splitter = f01.a;
                    f01.a(new kc2(e));
                }
            }
            y93VarD = y93.d(lc2Var.a);
            y93VarD.a("offline_ping_sender_work");
            nzVarA = new nz.a().b(defpackage.ek1.CONNECTED).a();
            nzVarA.getClass();
            b.a aVarE = new b.a().e("OFFLINE_DATABASE_VERSION", lc2Var.b);
            vg4 vg4Var = lc2Var.d;
            jc2Var.a = lc2Var;
            jc2Var.b = ng1Var;
            jc2Var.c = y93VarD;
            jc2Var.d = OfflinePingSender.class;
            jc2Var.e = nzVarA;
            jc2Var.f = "USER_AGENT";
            jc2Var.g = aVarE;
            jc2Var.j = 2;
            Object objA = vg4Var.a(jc2Var);
            if (objA != objF) {
                cls = OfflinePingSender.class;
                obj = objA;
                str = "USER_AGENT";
                lc2Var2 = lc2Var;
                aVar = aVarE;
                androidx.work.b bVarA2 = aVar.g(str, (String) obj).f("HTTP_CLIENT_TIMEOUT", lc2Var2.c).a();
                bVarA2.getClass();
                ja3 ja3VarB2 = ((xm1.a) ((xm1.a) ((xm1.a) new xm1.a(cls).e(nzVarA)).f(bVarA2)).a("offline_ping_sender_work")).b();
                ja3VarB2.getClass();
                y93VarD.b((xm1) ja3VarB2);
                ng1Var.b(null);
                return j03.a;
            }
            return objF;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }
}
