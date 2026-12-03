package defpackage;

import me.pou.app.App;
import org.chromium.net.NetworkException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class w43 extends kl2 {
    public w43(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, s43 s43Var) {
        super(app, zp2Var, g33Var, j60Var, s43Var);
    }

    @Override // defpackage.kl2
    public void K(gl2 gl2Var, boolean z) {
        s43 s43Var = (s43) gl2Var;
        x43 x43Var = ((j60) this).b.E;
        m42 m42Var = ((j60) this).e;
        if (m42Var instanceof m42) {
            m42 m42Var2 = m42Var;
            switch (m42Var2.b0()) {
                case 1:
                    x43Var.b = s43Var;
                    break;
                case 2:
                    x43Var.c = s43Var;
                    break;
                case 3:
                    x43Var.d = s43Var;
                    break;
                case 4:
                    x43Var.f = s43Var;
                    break;
                case 5:
                    x43Var.e = s43Var;
                    break;
                case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                    x43Var.g = s43Var;
                    break;
            }
            m42Var2.x0.a();
        } else {
            x43Var.h = s43Var;
            ((zn1) m42Var).G0.a();
        }
        ((j60) this).b.c = true;
        super.K(gl2Var, z);
    }

    @Override // defpackage.kl2
    public String L(gl2 gl2Var) {
        s43 s43Var = (s43) gl2Var;
        m42 m42Var = ((j60) this).e;
        if (!(m42Var instanceof m42)) {
            ((zn1) m42Var).W0.e(s43Var);
            return s43Var.m(((j60) this).a);
        }
        m42 m42Var2 = m42Var;
        switch (m42Var2.b0()) {
            case 1:
                m42Var2.o0(s43Var);
                break;
            case 2:
                m42Var2.k0(s43Var);
                break;
            case 3:
                m42Var2.p0(s43Var);
                break;
            case 4:
                m42Var2.m0(s43Var);
                break;
            case 5:
                m42Var2.l0(s43Var);
                break;
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                m42Var2.n0(s43Var);
                break;
        }
        return m42.c0(m42Var2.b0());
    }

    public void i() {
        x43 x43Var = ((j60) this).b.E;
        m42 m42Var = ((j60) this).e;
        if (m42Var instanceof m42) {
            m42 m42Var2 = m42Var;
            switch (m42Var2.b0()) {
                case 1:
                    m42Var2.o0(x43Var.b);
                    break;
                case 2:
                    m42Var2.k0(x43Var.c);
                    break;
                case 3:
                    m42Var2.p0(x43Var.d);
                    break;
                case 4:
                    m42Var2.m0(x43Var.f);
                    break;
                case 5:
                    m42Var2.l0(x43Var.e);
                    break;
                case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                    m42Var2.n0(x43Var.g);
                    break;
            }
        } else {
            ((zn1) m42Var).W0.e(x43Var.h);
        }
        super/*j60*/.i();
    }
}
