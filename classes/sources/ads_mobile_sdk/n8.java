package ads_mobile_sdk;

import defpackage.hc4;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class n8 extends defpackage.go3 {
    public final ex0 c;
    public final defpackage.dm3 d;
    public final o20 e;

    public n8(ex0 ex0Var, defpackage.dm3 dm3Var, o20 o20Var) {
        ex0Var.getClass();
        dm3Var.getClass();
        o20Var.getClass();
        this.c = ex0Var;
        this.d = dm3Var;
        this.e = o20Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(n8 n8Var, r10 r10Var) {
        m8 m8Var;
        if (r10Var instanceof m8) {
            m8Var = (m8) r10Var;
            int i = m8Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                m8Var.d = i - Integer.MIN_VALUE;
            } else {
                m8Var = new m8(n8Var, r10Var);
            }
        }
        Object obj = m8Var.b;
        Object objF = xz0.f();
        int i2 = m8Var.d;
        if (i2 == 0) {
            n32.b(obj);
            ex0 ex0Var = n8Var.c;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:ad_request_http_client_enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                defpackage.dm3 dm3Var = n8Var.d;
                ex0 ex0Var2 = n8Var.c;
                int iIntValue = ((Number) ex0Var2.a("gads:ad_request_http_client_max_idle_connections", defpackage.hh3.a(ex0Var2, "gads:ad_request_http_client_max_idle_connections", "key", 5), yr.f)).intValue();
                ex0 ex0Var3 = n8Var.c;
                ex0Var3.getClass();
                a aVar = s80.b;
                long jZ = s80.z(((s80) ex0Var3.a("gads:ad_request_http_client_connection_pool_keep_alive_minutes", hc4.a(5, defpackage.w80.f, "gads:ad_request_http_client_connection_pool_keep_alive_minutes", "key"), yr.m)).W());
                m8Var.a = n8Var;
                m8Var.d = 1;
                if (dm3Var.a(iIntValue, jZ, m8Var) == objF) {
                    return objF;
                }
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n8Var = m8Var.a;
            n32.b(obj);
        }
        ex0 ex0Var4 = n8Var.c;
        ex0Var4.getClass();
        if (((Boolean) ex0Var4.a("gads:preconnect_initialization_task_enabled", Boolean.TRUE, yr.b)).booleanValue()) {
            n8Var.g();
        }
        return new q01(j03.a);
    }

    public final void g() {
        ex0 ex0Var = this.c;
        ex0Var.getClass();
        List listO = tv.o(new String[]{"https://googleads.g.doubleclick.net", "https://pubads.g.doubleclick.net"});
        listO.getClass();
        Iterator it = ((List) ex0Var.a("gads:preconnect_urls", listO, yr.g)).iterator();
        while (it.hasNext()) {
            zn.d(this.e, (a20) null, (s20) null, new l8(this, (String) it.next(), null), 3, (Object) null);
        }
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        return a(this, r10Var);
    }
}
