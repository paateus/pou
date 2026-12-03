package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import defpackage.cd3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public class jx2 implements cd3.a {
    public static jx2 i = new jx2();
    public static Handler j = new Handler(Looper.getMainLooper());
    public static Handler k = null;
    public static final Runnable l = new b();
    public static final Runnable m = new c();
    public int b;
    public long h;
    public List a = new ArrayList();
    public boolean c = false;
    public final List d = new ArrayList();
    public fd3 f = new fd3();
    public lf3 e = new lf3();
    public of3 g = new of3(new di3());

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            jx2.this.g.c();
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() throws JSONException {
            jx2.p().u();
        }
    }

    public class c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (jx2.k != null) {
                jx2.k.post(jx2.l);
                jx2.k.postDelayed(jx2.m, 200L);
            }
        }
    }

    public static jx2 p() {
        return i;
    }

    @Override // cd3.a
    public void a(View view, cd3 cd3Var, JSONObject jSONObject, boolean z) throws JSONException {
        ci3 ci3VarM;
        jx2 jx2Var;
        if (zp3.d(view) && (ci3VarM = this.f.m(view)) != ci3.UNDERLYING_VIEW) {
            JSONObject jSONObjectA = cd3Var.a(view);
            bi3.j(jSONObject, jSONObjectA);
            if (j(view, jSONObjectA)) {
                jx2Var = this;
            } else {
                boolean z2 = z || g(view, jSONObjectA);
                if (this.c && ci3VarM == ci3.OBSTRUCTION_VIEW && !z2) {
                    this.d.add(new hd3(view));
                }
                jx2Var = this;
                jx2Var.e(view, cd3Var, jSONObjectA, ci3VarM, z2);
            }
            jx2Var.b++;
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

    public final void e(View view, cd3 cd3Var, JSONObject jSONObject, ci3 ci3Var, boolean z) {
        cd3Var.a(view, jSONObject, this, ci3Var == ci3.PARENT_VIEW, z);
    }

    public final void f(String str, View view, JSONObject jSONObject) throws JSONException {
        cd3 cd3VarB = this.e.b();
        String strG = this.f.g(str);
        if (strG != null) {
            JSONObject jSONObjectA = cd3VarB.a(view);
            bi3.h(jSONObjectA, str);
            bi3.n(jSONObjectA, strG);
            bi3.j(jSONObject, jSONObjectA);
        }
    }

    public final boolean g(View view, JSONObject jSONObject) {
        this.f.i(view);
        return false;
    }

    public final boolean j(View view, JSONObject jSONObject) throws JSONException {
        String strK = this.f.k(view);
        if (strK == null) {
            return false;
        }
        bi3.h(jSONObject, strK);
        bi3.g(jSONObject, Boolean.valueOf(this.f.o(view)));
        this.f.l();
        return true;
    }

    public final void l() {
        d(pn3.b() - this.h);
    }

    public final void m() {
        this.b = 0;
        this.d.clear();
        this.c = false;
        Iterator it = zh3.e().a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (((yc3) it.next()).l()) {
                this.c = true;
                break;
            }
        }
        this.h = pn3.b();
    }

    public void n() throws JSONException {
        jx2 jx2Var;
        this.f.n();
        long jB = pn3.b();
        cd3 cd3VarA = this.e.a();
        if (this.f.h().size() > 0) {
            Iterator it = this.f.h().iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                JSONObject jSONObjectA = cd3VarA.a(null);
                f(str, this.f.a(str), jSONObjectA);
                bi3.m(jSONObjectA);
                HashSet hashSet = new HashSet();
                hashSet.add(str);
                this.g.b(jSONObjectA, hashSet, jB);
            }
        }
        if (this.f.j().size() > 0) {
            JSONObject jSONObjectA2 = cd3VarA.a(null);
            jx2Var = this;
            jx2Var.e(null, cd3VarA, jSONObjectA2, ci3.PARENT_VIEW, false);
            bi3.m(jSONObjectA2);
            jx2Var.g.d(jSONObjectA2, jx2Var.f.j(), jB);
            if (jx2Var.c) {
                Iterator it2 = zh3.e().a().iterator();
                while (it2.hasNext()) {
                    ((yc3) it2.next()).f(jx2Var.d);
                }
            }
        } else {
            jx2Var = this;
            jx2Var.g.c();
        }
        jx2Var.f.c();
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
    }
}
