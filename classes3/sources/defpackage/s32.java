package defpackage;

import defpackage.t22;
import defpackage.tz0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class s32 implements tz0 {
    public static final a b = new a(null);
    public final am1 a;

    public s32(am1 am1Var) {
        am1Var.getClass();
        this.a = am1Var;
    }

    public final t22 a(h32 h32Var, String str) {
        String strK;
        ex0 ex0VarO;
        if (!this.a.u() || (strK = h32.k(h32Var, "Location", null, 2, null)) == null || (ex0VarO = h32Var.G().j().o(strK)) == null) {
            return null;
        }
        if (!vz0.a(ex0VarO.p(), h32Var.G().j().p()) && !this.a.v()) {
            return null;
        }
        t22.a aVarI = h32Var.G().i();
        if (bx0.b(str)) {
            int iE = h32Var.e();
            bx0 bx0Var = bx0.a;
            boolean z = bx0Var.d(str) || iE == 308 || iE == 307;
            if (!bx0Var.c(str) || iE == 308 || iE == 307) {
                aVarI.h(str, z ? h32Var.G().a() : null);
            } else {
                aVarI.h("GET", null);
            }
            if (!z) {
                aVarI.j("Transfer-Encoding");
                aVarI.j("Content-Length");
                aVarI.j("Content-Type");
            }
        }
        if (!l23.j(h32Var.G().j(), ex0VarO)) {
            aVarI.j("Authorization");
        }
        return aVarI.o(ex0VarO).b();
    }

    public final t22 b(h32 h32Var, yc0 yc0Var) throws ProtocolException {
        u02 u02VarH;
        q42 q42VarZ = (yc0Var == null || (u02VarH = yc0Var.h()) == null) ? null : u02VarH.z();
        int iE = h32Var.e();
        String strH = h32Var.G().h();
        if (iE != 307 && iE != 308) {
            if (iE == 401) {
                return this.a.g().a(q42VarZ, h32Var);
            }
            if (iE == 421) {
                u22 u22VarA = h32Var.G().a();
                if ((u22VarA != null && u22VarA.isOneShot()) || yc0Var == null || !yc0Var.l()) {
                    return null;
                }
                yc0Var.h().x();
                return h32Var.G();
            }
            if (iE == 503) {
                h32 h32VarT = h32Var.t();
                if ((h32VarT == null || h32VarT.e() != 503) && f(h32Var, Integer.MAX_VALUE) == 0) {
                    return h32Var.G();
                }
                return null;
            }
            if (iE == 407) {
                q42VarZ.getClass();
                if (q42VarZ.b().type() == Proxy.Type.HTTP) {
                    return this.a.F().a(q42VarZ, h32Var);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (iE == 408) {
                if (!this.a.I()) {
                    return null;
                }
                u22 u22VarA2 = h32Var.G().a();
                if (u22VarA2 != null && u22VarA2.isOneShot()) {
                    return null;
                }
                h32 h32VarT2 = h32Var.t();
                if ((h32VarT2 == null || h32VarT2.e() != 408) && f(h32Var, 0) <= 0) {
                    return h32Var.G();
                }
                return null;
            }
            switch (iE) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        return a(h32Var, strH);
    }

    public final boolean c(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    public final boolean d(IOException iOException, t02 t02Var, t22 t22Var, boolean z) {
        if (this.a.I()) {
            return !(z && e(iOException, t22Var)) && c(iOException, z) && t02Var.A();
        }
        return false;
    }

    public final boolean e(IOException iOException, t22 t22Var) {
        u22 u22VarA = t22Var.a();
        return (u22VarA != null && u22VarA.isOneShot()) || (iOException instanceof FileNotFoundException);
    }

    public final int f(h32 h32Var, int i) throws NumberFormatException {
        String strK = h32.k(h32Var, "Retry-After", null, 2, null);
        if (strK == null) {
            return i;
        }
        if (!new i12("\\d+").e(strK)) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strK);
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003e, code lost:
    
        r7 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        r0 = r1.r();
        r6 = b(r7, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
    
        if (r6 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r0 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (r0.m() == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
    
        r1.C();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        r1.l(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        r0 = r6.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (r0 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
    
        if (r0.isOneShot() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        r1.l(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006c, code lost:
    
        r0 = r7.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
    
        if (r0 != null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0073, code lost:
    
        defpackage.l23.m(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007a, code lost:
    
        if (r8 > 20) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0090, code lost:
    
        throw new java.net.ProtocolException(vz0.h("Too many follow-up requests: ", java.lang.Integer.valueOf(r8)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
    
        if (r7 == null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        r0 = r0.p().p(r7.p().b(null).c()).c();
     */
    @Override // defpackage.tz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h32 intercept(tz0.a aVar) {
        t22 t22VarB;
        aVar.getClass();
        w02 w02Var = (w02) aVar;
        t22 t22VarI = w02Var.i();
        t02 t02VarE = w02Var.e();
        List listL = tv.l();
        int i = 0;
        h32 h32Var = null;
        while (true) {
            boolean z = true;
            while (true) {
                t02VarE.j(t22VarI, z);
                try {
                    if (t02VarE.v()) {
                        throw new IOException("Canceled");
                    }
                    try {
                        try {
                            h32 h32VarA = w02Var.a(t22VarI);
                            break;
                        } catch (s42 e) {
                            if (!d(e.c(), t02VarE, t22VarI, false)) {
                                throw l23.Z(e.b(), listL);
                            }
                            listL = bw.j0(listL, e.b());
                        }
                    } catch (IOException e2) {
                        if (!d(e2, t02VarE, t22VarI, !(e2 instanceof az))) {
                            throw l23.Z(e2, listL);
                        }
                        listL = bw.j0(listL, e2);
                    }
                    t02VarE.l(true);
                    z = false;
                } catch (Throwable th) {
                    t02VarE.l(true);
                    throw th;
                }
            }
            t02VarE.l(true);
            t22VarI = t22VarB;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public a() {
        }
    }
}
