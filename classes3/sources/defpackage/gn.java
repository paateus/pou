package defpackage;

import defpackage.h32;
import defpackage.t22;
import defpackage.tz0;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class gn implements tz0 {
    public final w10 a;

    public gn(w10 w10Var) {
        w10Var.getClass();
        this.a = w10Var;
    }

    public final String a(List list) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                tv.v();
            }
            v10 v10Var = (v10) obj;
            if (i > 0) {
                sb.append("; ");
            }
            sb.append(v10Var.i());
            sb.append('=');
            sb.append(v10Var.n());
            i = i2;
        }
        return sb.toString();
    }

    @Override // defpackage.tz0
    public h32 intercept(tz0.a aVar) {
        i32 i32VarA;
        aVar.getClass();
        t22 t22VarB = aVar.b();
        t22.a aVarI = t22VarB.i();
        u22 u22VarA = t22VarB.a();
        if (u22VarA != null) {
            nd1 nd1VarContentType = u22VarA.contentType();
            if (nd1VarContentType != null) {
                aVarI.f("Content-Type", nd1VarContentType.toString());
            }
            long jContentLength = u22VarA.contentLength();
            if (jContentLength != -1) {
                aVarI.f("Content-Length", String.valueOf(jContentLength));
                aVarI.j("Transfer-Encoding");
            } else {
                aVarI.f("Transfer-Encoding", "chunked");
                aVarI.j("Content-Length");
            }
        }
        boolean z = false;
        if (t22VarB.d("Host") == null) {
            aVarI.f("Host", l23.S(t22VarB.j(), false, 1, null));
        }
        if (t22VarB.d("Connection") == null) {
            aVarI.f("Connection", "Keep-Alive");
        }
        if (t22VarB.d("Accept-Encoding") == null && t22VarB.d("Range") == null) {
            aVarI.f("Accept-Encoding", "gzip");
            z = true;
        }
        List listB = this.a.b(t22VarB.j());
        if (!listB.isEmpty()) {
            aVarI.f("Cookie", a(listB));
        }
        if (t22VarB.d("User-Agent") == null) {
            aVarI.f("User-Agent", "okhttp/4.11.0");
        }
        h32 h32VarA = aVar.a(aVarI.b());
        ax0.f(this.a, t22VarB.j(), h32VarA.l());
        h32.a aVarS = h32VarA.p().s(t22VarB);
        if (z && as2.z("gzip", h32.k(h32VarA, "Content-Encoding", null, 2, null), true) && ax0.b(h32VarA) && (i32VarA = h32VarA.a()) != null) {
            vq0 vq0Var = new vq0(i32VarA.source());
            aVarS.l(h32VarA.l().e().g("Content-Encoding").g("Content-Length").d());
            aVarS.b(new x02(h32.k(h32VarA, "Content-Type", null, 2, null), -1L, bm1.d(vq0Var)));
        }
        return aVarS.c();
    }
}
