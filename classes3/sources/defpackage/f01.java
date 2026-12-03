package defpackage;

import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class f01 implements uj {
    public final q70 d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            a = iArr;
        }
    }

    public /* synthetic */ f01(q70 q70Var, int i, d50 d50Var) {
        this((i & 1) != 0 ? q70.b : q70Var);
    }

    @Override // defpackage.uj
    public t22 a(q42 q42Var, h32 h32Var) {
        u3 u3VarA;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        h32Var.getClass();
        List<yr> listD = h32Var.d();
        t22 t22VarG = h32Var.G();
        ex0 ex0VarJ = t22VarG.j();
        boolean z = h32Var.e() == 407;
        Proxy proxyB = q42Var == null ? null : q42Var.b();
        if (proxyB == null) {
            proxyB = Proxy.NO_PROXY;
        }
        for (yr yrVar : listD) {
            if (as2.z("Basic", yrVar.c(), true)) {
                q70 q70VarC = (q42Var == null || (u3VarA = q42Var.a()) == null) ? null : u3VarA.c();
                if (q70VarC == null) {
                    q70VarC = this.d;
                }
                if (z) {
                    SocketAddress socketAddressAddress = proxyB.address();
                    if (socketAddressAddress == null) {
                        vo.a("null cannot be cast to non-null type java.net.InetSocketAddress");
                        return null;
                    }
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(inetSocketAddress.getHostName(), b(proxyB, ex0VarJ, q70VarC), inetSocketAddress.getPort(), ex0VarJ.p(), yrVar.b(), yrVar.c(), ex0VarJ.r(), Authenticator.RequestorType.PROXY);
                } else {
                    String strH = ex0VarJ.h();
                    proxyB.getClass();
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(strH, b(proxyB, ex0VarJ, q70VarC), ex0VarJ.l(), ex0VarJ.p(), yrVar.b(), yrVar.c(), ex0VarJ.r(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str = z ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    userName.getClass();
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    password.getClass();
                    return t22VarG.i().f(str, e30.a(userName, new String(password), yrVar.a())).b();
                }
            }
        }
        return null;
    }

    public final InetAddress b(Proxy proxy, ex0 ex0Var, q70 q70Var) {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : a.a[type.ordinal()]) == 1) {
            return (InetAddress) bw.U(q70Var.a(ex0Var.h()));
        }
        SocketAddress socketAddressAddress = proxy.address();
        if (socketAddressAddress == null) {
            vo.a("null cannot be cast to non-null type java.net.InetSocketAddress");
            return null;
        }
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        address.getClass();
        return address;
    }

    public f01(q70 q70Var) {
        q70Var.getClass();
        this.d = q70Var;
    }
}
