package defpackage;

import defpackage.t42;
import java.io.IOException;
import java.net.Socket;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class ad0 {
    public final v02 a;
    public final u3 b;
    public final t02 c;
    public final pc0 d;
    public t42.b e;
    public t42 f;
    public int g;
    public int h;
    public int i;
    public q42 j;

    public ad0(v02 v02Var, u3 u3Var, t02 t02Var, pc0 pc0Var) {
        v02Var.getClass();
        u3Var.getClass();
        t02Var.getClass();
        pc0Var.getClass();
        this.a = v02Var;
        this.b = u3Var;
        this.c = t02Var;
        this.d = pc0Var;
    }

    public final zc0 a(am1 am1Var, w02 w02Var) {
        ad0 ad0Var;
        am1Var.getClass();
        w02Var.getClass();
        try {
            ad0Var = this;
        } catch (IOException e) {
            e = e;
            ad0Var = this;
        } catch (s42 e2) {
            e = e2;
            ad0Var = this;
        }
        try {
            return ad0Var.c(w02Var.f(), w02Var.h(), w02Var.j(), am1Var.C(), am1Var.I(), !vz0.a(w02Var.i().h(), "GET")).w(am1Var, w02Var);
        } catch (IOException e3) {
            e = e3;
            IOException iOException = e;
            ad0Var.h(iOException);
            throw new s42(iOException);
        } catch (s42 e4) {
            e = e4;
            s42 s42Var = e;
            ad0Var.h(s42Var.c());
            throw s42Var;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final u02 b(int i, int i2, int i3, int i4, boolean z) throws IOException {
        List listA;
        Socket socketZ;
        if (this.c.v()) {
            uq0.a("Canceled");
            return null;
        }
        u02 u02VarN = this.c.n();
        if (u02VarN != null) {
            synchronized (u02VarN) {
                try {
                    socketZ = (u02VarN.p() || !g(u02VarN.z().a().l())) ? this.c.z() : null;
                    j03 j03Var = j03.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.c.n() != null) {
                if (socketZ == null) {
                    return u02VarN;
                }
                t72.a("Check failed.");
                return null;
            }
            if (socketZ != null) {
                l23.n(socketZ);
            }
            this.d.l(this.c, u02VarN);
        }
        this.g = 0;
        this.h = 0;
        this.i = 0;
        if (this.a.a(this.b, this.c, null, false)) {
            u02 u02VarN2 = this.c.n();
            u02VarN2.getClass();
            this.d.k(this.c, u02VarN2);
            return u02VarN2;
        }
        q42 q42VarC = this.j;
        try {
            if (q42VarC == null) {
                t42.b bVar = this.e;
                if (bVar != null) {
                    bVar.getClass();
                    if (bVar.b()) {
                        t42.b bVar2 = this.e;
                        bVar2.getClass();
                        q42VarC = bVar2.c();
                    }
                }
                t42 t42Var = this.f;
                if (t42Var == null) {
                    t42Var = new t42(this.b, this.c.m().w(), this.c, this.d);
                    this.f = t42Var;
                }
                t42.b bVarC = t42Var.c();
                this.e = bVarC;
                listA = bVarC.a();
                if (this.c.v()) {
                    uq0.a("Canceled");
                    return null;
                }
                if (this.a.a(this.b, this.c, listA, false)) {
                    u02 u02VarN3 = this.c.n();
                    u02VarN3.getClass();
                    this.d.k(this.c, u02VarN3);
                    return u02VarN3;
                }
                q42VarC = bVarC.c();
                u02 u02Var = new u02(this.a, q42VarC);
                this.c.B(u02Var);
                u02Var.f(i, i2, i3, i4, z, this.c, this.d);
                this.c.B(null);
                this.c.m().w().a(u02Var.z());
                if (this.a.a(this.b, this.c, listA, true)) {
                    synchronized (u02Var) {
                        this.a.f(u02Var);
                        this.c.d(u02Var);
                        j03 j03Var2 = j03.a;
                    }
                    this.d.k(this.c, u02Var);
                    return u02Var;
                }
                u02 u02VarN4 = this.c.n();
                u02VarN4.getClass();
                this.j = q42VarC;
                l23.n(u02Var.D());
                this.d.k(this.c, u02VarN4);
                return u02VarN4;
            }
            q42VarC.getClass();
            this.j = null;
            u02Var.f(i, i2, i3, i4, z, this.c, this.d);
            this.c.B(null);
            this.c.m().w().a(u02Var.z());
            if (this.a.a(this.b, this.c, listA, true)) {
            }
        } catch (Throwable th2) {
            this.c.B(null);
            throw th2;
        }
        listA = null;
        u02 u02Var2 = new u02(this.a, q42VarC);
        this.c.B(u02Var2);
    }

    public final u02 c(int i, int i2, int i3, int i4, boolean z, boolean z2) throws IOException {
        while (true) {
            u02 u02VarB = b(i, i2, i3, i4, z);
            if (u02VarB.u(z2)) {
                return u02VarB;
            }
            u02VarB.y();
            if (this.j == null) {
                t42.b bVar = this.e;
                if (bVar == null ? true : bVar.b()) {
                    continue;
                } else {
                    t42 t42Var = this.f;
                    if (!(t42Var != null ? t42Var.a() : true)) {
                        uq0.a("exhausted all routes");
                        return null;
                    }
                }
            }
        }
    }

    public final u3 d() {
        return this.b;
    }

    public final boolean e() {
        t42 t42Var;
        if (this.g == 0 && this.h == 0 && this.i == 0) {
            return false;
        }
        if (this.j != null) {
            return true;
        }
        q42 q42VarF = f();
        if (q42VarF != null) {
            this.j = q42VarF;
            return true;
        }
        t42.b bVar = this.e;
        if ((bVar != null && bVar.b()) || (t42Var = this.f) == null) {
            return true;
        }
        return t42Var.a();
    }

    public final q42 f() {
        u02 u02VarN;
        if (this.g > 1 || this.h > 1 || this.i > 0 || (u02VarN = this.c.n()) == null) {
            return null;
        }
        synchronized (u02VarN) {
            if (u02VarN.q() != 0) {
                return null;
            }
            if (l23.j(u02VarN.z().a().l(), d().l())) {
                return u02VarN.z();
            }
            return null;
        }
    }

    public final boolean g(ex0 ex0Var) {
        ex0Var.getClass();
        ex0 ex0VarL = this.b.l();
        return ex0Var.l() == ex0VarL.l() && vz0.a(ex0Var.h(), ex0VarL.h());
    }

    public final void h(IOException iOException) {
        iOException.getClass();
        this.j = null;
        if ((iOException instanceof br2) && ((br2) iOException).a == nc0.REFUSED_STREAM) {
            this.g++;
        } else if (iOException instanceof az) {
            this.h++;
        } else {
            this.i++;
        }
    }
}
