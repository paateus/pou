package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class et0 extends ft0 implements s50 {
    public final Handler c;
    public final String d;
    public final boolean e;
    public final et0 f;

    public et0(Handler handler, String str, boolean z) {
        super(null);
        this.c = handler;
        this.d = str;
        this.e = z;
        this.f = z ? this : new et0(handler, str, true);
    }

    public static void j0(xp xpVar, et0 et0Var) {
        xpVar.n(et0Var, j03.a);
    }

    public static void p0(et0 et0Var, Runnable runnable) {
        et0Var.c.removeCallbacks(runnable);
    }

    public static j03 q0(et0 et0Var, Runnable runnable, Throwable th) {
        et0Var.c.removeCallbacks(runnable);
        return j03.a;
    }

    @Override // defpackage.s50
    public h70 d(long j, final Runnable runnable, a20 a20Var) {
        if (this.c.postDelayed(runnable, h02.f(j, 4611686018427387903L))) {
            return new h70() { // from class: bt0
                @Override // defpackage.h70
                public final void e() {
                    et0.p0(this.a, runnable);
                }
            };
        }
        w0(a20Var, runnable);
        return sk1.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof et0)) {
            return false;
        }
        et0 et0Var = (et0) obj;
        return et0Var.c == this.c && et0Var.e == this.e;
    }

    @Override // defpackage.s50
    public void h(long j, final xp xpVar) {
        final Runnable runnable = new Runnable() { // from class: ct0
            @Override // java.lang.Runnable
            public final void run() {
                et0.j0(xpVar, this);
            }
        };
        if (this.c.postDelayed(runnable, h02.f(j, 4611686018427387903L))) {
            xpVar.i(new nm0() { // from class: dt0
                @Override // defpackage.nm0
                public final Object invoke(Object obj) {
                    return et0.q0(this.a, runnable, (Throwable) obj);
                }
            });
        } else {
            w0(xpVar.getContext(), runnable);
        }
    }

    public int hashCode() {
        return (this.e ? 1231 : 1237) ^ System.identityHashCode(this.c);
    }

    @Override // defpackage.h20
    public void j(a20 a20Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        w0(a20Var, runnable);
    }

    @Override // defpackage.h20
    public boolean n(a20 a20Var) {
        return (this.e && vz0.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    @Override // defpackage.h20
    public String toString() {
        String strO = O();
        if (strO == null) {
            strO = this.d;
            if (strO == null) {
                strO = this.c.toString();
            }
            if (this.e) {
                return strO + ".immediate";
            }
        }
        return strO;
    }

    public final void w0(a20 a20Var, Runnable runnable) {
        j21.c(a20Var, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        c70.b().j(a20Var, runnable);
    }

    @Override // defpackage.mb1
    /* renamed from: y0, reason: merged with bridge method [inline-methods] */
    public et0 u() {
        return this.f;
    }

    public /* synthetic */ et0(Handler handler, String str, int i, d50 d50Var) {
        this(handler, (i & 2) != 0 ? null : str);
    }

    public et0(Handler handler, String str) {
        this(handler, str, false);
    }
}
