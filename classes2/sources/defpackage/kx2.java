package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import defpackage.rc3;
import defpackage.uc3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public class kx2 implements rc3.a {
    public static kx2 i = new kx2();
    public static Handler j = new Handler(Looper.getMainLooper());
    public static Handler k = null;
    public static final Runnable l = new b();
    public static final Runnable m = new c();
    public int b;
    public long h;
    public List a = new ArrayList();
    public boolean c = false;
    public final List d = new ArrayList();
    public uc3 f = new uc3();
    public cf3 e = new cf3();
    public ef3 g = new ef3(new xh3());

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            kx2.this.g.c();
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() throws JSONException {
            kx2.p().u();
        }
    }

    public class c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (kx2.k != null) {
                kx2.k.post(kx2.l);
                kx2.k.postDelayed(kx2.m, 200L);
            }
        }
    }

    public static kx2 p() {
        return i;
    }

    @Override // rc3.a
    public void a(View view, rc3 rc3Var, JSONObject jSONObject, boolean z) throws JSONException {
        wh3 wh3VarM;
        kx2 kx2Var;
        if (xp3.f(view) && (wh3VarM = this.f.m(view)) != wh3.UNDERLYING_VIEW) {
            JSONObject jSONObjectA = rc3Var.a(view);
            vh3.j(jSONObject, jSONObjectA);
            if (j(view, jSONObjectA)) {
                kx2Var = this;
            } else {
                boolean z2 = z || g(view, jSONObjectA);
                if (this.c && wh3VarM == wh3.OBSTRUCTION_VIEW && !z2) {
                    this.d.add(new wc3(view));
                }
                kx2Var = this;
                kx2Var.e(view, rc3Var, jSONObjectA, wh3VarM, z2);
            }
            kx2Var.b++;
        }
    }

    public final void d(long j2) {
        if (this.a.size() > 0) {
            Iterator it = this.a.iterator();
            if (it.hasNext()) {
                ae3.a(it.next());
                throw null;
            }
        }
    }

    public final void e(View view, rc3 rc3Var, JSONObject jSONObject, wh3 wh3Var, boolean z) {
        rc3Var.a(view, jSONObject, this, wh3Var == wh3.PARENT_VIEW, z);
    }

    public final void f(String str, View view, JSONObject jSONObject) throws JSONException {
        rc3 rc3VarB = this.e.b();
        String strH = this.f.h(str);
        if (strH != null) {
            JSONObject jSONObjectA = rc3VarB.a(view);
            vh3.h(jSONObjectA, str);
            vh3.o(jSONObjectA, strH);
            vh3.j(jSONObject, jSONObjectA);
        }
    }

    public final boolean g(View view, JSONObject jSONObject) throws JSONException {
        uc3.a aVarG = this.f.g(view);
        if (aVarG == null) {
            return false;
        }
        vh3.f(jSONObject, aVarG);
        return true;
    }

    public final boolean j(View view, JSONObject jSONObject) throws JSONException {
        String strJ = this.f.j(view);
        if (strJ == null) {
            return false;
        }
        vh3.h(jSONObject, strJ);
        vh3.g(jSONObject, Boolean.valueOf(this.f.p(view)));
        vh3.n(jSONObject, Boolean.valueOf(this.f.l(strJ)));
        this.f.n();
        return true;
    }

    public final void l() {
        d(kn3.b() - this.h);
    }

    public final void m() {
        this.b = 0;
        this.d.clear();
        this.c = false;
        Iterator it = ti3.e().a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (((nc3) it.next()).q()) {
                this.c = true;
                break;
            }
        }
        this.h = kn3.b();
    }

    public void n() throws JSONException {
        kx2 kx2Var;
        this.f.o();
        long jB = kn3.b();
        rc3 rc3VarA = this.e.a();
        if (this.f.i().size() > 0) {
            Iterator it = this.f.i().iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                JSONObject jSONObjectA = rc3VarA.a(null);
                f(str, this.f.a(str), jSONObjectA);
                vh3.m(jSONObjectA);
                HashSet hashSet = new HashSet();
                hashSet.add(str);
                this.g.b(jSONObjectA, hashSet, jB);
            }
        }
        if (this.f.k().size() > 0) {
            JSONObject jSONObjectA2 = rc3VarA.a(null);
            kx2Var = this;
            kx2Var.e(null, rc3VarA, jSONObjectA2, wh3.PARENT_VIEW, false);
            vh3.m(jSONObjectA2);
            kx2Var.g.d(jSONObjectA2, kx2Var.f.k(), jB);
            if (kx2Var.c) {
                Iterator it2 = ti3.e().a().iterator();
                while (it2.hasNext()) {
                    ((nc3) it2.next()).i(kx2Var.d);
                }
            }
        } else {
            kx2Var = this;
            kx2Var.g.c();
        }
        kx2Var.f.d();
    }

    public void o() {
        t();
    }

    public void q() {
        r();
    }

    public final void r() {
        if (k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            k = handler;
            handler.post(l);
            k.postDelayed(m, 200L);
        }
    }

    public void s() {
        o();
        this.a.clear();
        j.post(new a());
    }

    public final void t() {
        Handler handler = k;
        if (handler != null) {
            handler.removeCallbacks(m);
            k = null;
        }
    }

    public final void u() throws JSONException {
        m();
        n();
        l();
        rt3.f().a();
    }
}
