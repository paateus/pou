package defpackage;

import defpackage.h32;
import defpackage.pu0;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class sw0 implements zc0 {
    public static final a g = new a(null);
    public static final List h = l23.w("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List i = l23.w("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final u02 a;
    public final w02 b;
    public final rw0 c;
    public volatile uw0 d;
    public final ny1 e;
    public volatile boolean f;

    public sw0(am1 am1Var, u02 u02Var, w02 w02Var, rw0 rw0Var) {
        am1Var.getClass();
        u02Var.getClass();
        w02Var.getClass();
        rw0Var.getClass();
        this.a = u02Var;
        this.b = w02Var;
        this.c = rw0Var;
        List listD = am1Var.D();
        ny1 ny1Var = ny1.H2_PRIOR_KNOWLEDGE;
        this.e = listD.contains(ny1Var) ? ny1Var : ny1.HTTP_2;
    }

    @Override // defpackage.zc0
    public cp2 a(h32 h32Var) {
        h32Var.getClass();
        uw0 uw0Var = this.d;
        uw0Var.getClass();
        return uw0Var.p();
    }

    @Override // defpackage.zc0
    public void b() {
        uw0 uw0Var = this.d;
        uw0Var.getClass();
        uw0Var.n().close();
    }

    @Override // defpackage.zc0
    public jm2 c(t22 t22Var, long j) {
        t22Var.getClass();
        uw0 uw0Var = this.d;
        uw0Var.getClass();
        return uw0Var.n();
    }

    @Override // defpackage.zc0
    public void cancel() {
        this.f = true;
        uw0 uw0Var = this.d;
        if (uw0Var == null) {
            return;
        }
        uw0Var.f(nc0.CANCEL);
    }

    @Override // defpackage.zc0
    public long d(h32 h32Var) {
        h32Var.getClass();
        if (ax0.b(h32Var)) {
            return l23.v(h32Var);
        }
        return 0L;
    }

    @Override // defpackage.zc0
    public h32.a e(boolean z) throws NumberFormatException, IOException {
        uw0 uw0Var = this.d;
        if (uw0Var == null) {
            uq0.a("stream wasn't created");
            return null;
        }
        h32.a aVarB = g.b(uw0Var.E(), this.e);
        if (z && aVarB.h() == 100) {
            return null;
        }
        return aVarB;
    }

    @Override // defpackage.zc0
    public u02 f() {
        return this.a;
    }

    @Override // defpackage.zc0
    public void g(t22 t22Var) throws IOException {
        t22Var.getClass();
        if (this.d != null) {
            return;
        }
        this.d = this.c.C0(g.a(t22Var), t22Var.a() != null);
        boolean z = this.f;
        uw0 uw0Var = this.d;
        if (z) {
            uw0Var.getClass();
            uw0Var.f(nc0.CANCEL);
            uq0.a("Canceled");
            return;
        }
        uw0Var.getClass();
        cw2 cw2VarV = uw0Var.v();
        long jH = this.b.h();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        cw2VarV.g(jH, timeUnit);
        uw0 uw0Var2 = this.d;
        uw0Var2.getClass();
        uw0Var2.G().g(this.b.j(), timeUnit);
    }

    @Override // defpackage.zc0
    public void h() {
        this.c.flush();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final List a(t22 t22Var) {
            t22Var.getClass();
            pu0 pu0VarE = t22Var.e();
            ArrayList arrayList = new ArrayList(pu0VarE.size() + 4);
            arrayList.add(new ou0(ou0.g, t22Var.h()));
            arrayList.add(new ou0(ou0.h, x22.a.c(t22Var.j())));
            String strD = t22Var.d("Host");
            if (strD != null) {
                arrayList.add(new ou0(ou0.j, strD));
            }
            arrayList.add(new ou0(ou0.i, t22Var.j().p()));
            int size = pu0VarE.size();
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                String strD2 = pu0VarE.d(i);
                Locale locale = Locale.US;
                locale.getClass();
                String lowerCase = strD2.toLowerCase(locale);
                lowerCase.getClass();
                if (!sw0.h.contains(lowerCase) || (vz0.a(lowerCase, "te") && vz0.a(pu0VarE.g(i), "trailers"))) {
                    arrayList.add(new ou0(lowerCase, pu0VarE.g(i)));
                }
                i = i2;
            }
            return arrayList;
        }

        public final h32.a b(pu0 pu0Var, ny1 ny1Var) throws ProtocolException, NumberFormatException {
            pu0Var.getClass();
            ny1Var.getClass();
            pu0.a aVar = new pu0.a();
            int size = pu0Var.size();
            hq2 hq2VarA = null;
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                String strD = pu0Var.d(i);
                String strG = pu0Var.g(i);
                if (vz0.a(strD, ":status")) {
                    hq2VarA = hq2.d.a(vz0.h("HTTP/1.1 ", strG));
                } else if (!sw0.i.contains(strD)) {
                    aVar.c(strD, strG);
                }
                i = i2;
            }
            if (hq2VarA != null) {
                return new h32.a().q(ny1Var).g(hq2VarA.b).n(hq2VarA.c).l(aVar.d());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }

        public a() {
        }
    }
}
