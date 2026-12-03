package defpackage;

import defpackage.tz0;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class w02 implements tz0.a {
    public final t02 a;
    public final List b;
    public final int c;
    public final yc0 d;
    public final t22 e;
    public final int f;
    public final int g;
    public final int h;
    public int i;

    public w02(t02 t02Var, List list, int i, yc0 yc0Var, t22 t22Var, int i2, int i3, int i4) {
        t02Var.getClass();
        list.getClass();
        t22Var.getClass();
        this.a = t02Var;
        this.b = list;
        this.c = i;
        this.d = yc0Var;
        this.e = t22Var;
        this.f = i2;
        this.g = i3;
        this.h = i4;
    }

    public static /* synthetic */ w02 d(w02 w02Var, int i, yc0 yc0Var, t22 t22Var, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = w02Var.c;
        }
        if ((i5 & 2) != 0) {
            yc0Var = w02Var.d;
        }
        if ((i5 & 4) != 0) {
            t22Var = w02Var.e;
        }
        if ((i5 & 8) != 0) {
            i2 = w02Var.f;
        }
        if ((i5 & 16) != 0) {
            i3 = w02Var.g;
        }
        if ((i5 & 32) != 0) {
            i4 = w02Var.h;
        }
        int i6 = i3;
        int i7 = i4;
        return w02Var.c(i, yc0Var, t22Var, i2, i6, i7);
    }

    @Override // tz0.a
    public h32 a(t22 t22Var) {
        t22Var.getClass();
        if (this.c >= this.b.size()) {
            t72.a("Check failed.");
            return null;
        }
        this.i++;
        yc0 yc0Var = this.d;
        if (yc0Var != null) {
            if (!yc0Var.j().g(t22Var.j())) {
                g91.a("network interceptor ", this.b.get(this.c - 1), " must retain the same host and port");
                return null;
            }
            if (this.i != 1) {
                g91.a("network interceptor ", this.b.get(this.c - 1), " must call proceed() exactly once");
                return null;
            }
        }
        w02 w02VarD = d(this, this.c + 1, null, t22Var, 0, 0, 0, 58, null);
        tz0 tz0Var = (tz0) this.b.get(this.c);
        h32 h32VarIntercept = tz0Var.intercept(w02VarD);
        if (h32VarIntercept == null) {
            throw new NullPointerException("interceptor " + tz0Var + " returned null");
        }
        if (this.d != null && this.c + 1 < this.b.size() && w02VarD.i != 1) {
            g91.a("network interceptor ", tz0Var, " must call proceed() exactly once");
            return null;
        }
        if (h32VarIntercept.a() != null) {
            return h32VarIntercept;
        }
        g91.a("interceptor ", tz0Var, " returned a response with no body");
        return null;
    }

    @Override // tz0.a
    public t22 b() {
        return this.e;
    }

    public final w02 c(int i, yc0 yc0Var, t22 t22Var, int i2, int i3, int i4) {
        t22Var.getClass();
        return new w02(this.a, this.b, i, yc0Var, t22Var, i2, i3, i4);
    }

    @Override // tz0.a
    public gp call() {
        return this.a;
    }

    public final t02 e() {
        return this.a;
    }

    public final int f() {
        return this.f;
    }

    public final yc0 g() {
        return this.d;
    }

    public final int h() {
        return this.g;
    }

    public final t22 i() {
        return this.e;
    }

    public final int j() {
        return this.h;
    }

    public int k() {
        return this.g;
    }
}
