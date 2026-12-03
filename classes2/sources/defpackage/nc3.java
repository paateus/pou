package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public class nc3 extends k3 {
    public final o3 a;
    public final m3 b;
    public final jn3 c;
    public wc3 d;
    public r3 e;
    public boolean f;
    public boolean g;
    public final String h;
    public boolean i;
    public boolean j;

    public nc3(m3 m3Var, o3 o3Var, String str) {
        this.c = new jn3();
        this.f = false;
        this.g = false;
        this.b = m3Var;
        this.a = o3Var;
        this.h = str;
        l(null);
        this.e = (o3Var.c() == q3.HTML || o3Var.c() == q3.JAVASCRIPT) ? new sc3(str, o3Var.j()) : new ye3(str, o3Var.f(), o3Var.g());
        this.e.y();
        ti3.e().b(this);
        this.e.d(m3Var);
    }

    @Override // defpackage.k3
    public void a(View view, vl0 vl0Var, String str) {
        if (this.g) {
            return;
        }
        this.c.c(view, vl0Var, str);
    }

    @Override // defpackage.k3
    public void c() {
        if (this.g) {
            return;
        }
        this.d.clear();
        y();
        this.g = true;
        n().u();
        ti3.e().d(this);
        n().o();
        this.e = null;
    }

    @Override // defpackage.k3
    public void d(View view) {
        if (this.g || o() == view) {
            return;
        }
        l(view);
        n().a();
        h(view);
    }

    @Override // defpackage.k3
    public void e(View view) {
        if (this.g) {
            return;
        }
        this.c.g(view);
    }

    @Override // defpackage.k3
    public void f() {
        if (this.f || this.e == null) {
            return;
        }
        this.f = true;
        ti3.e().f(this);
        this.e.b(tr3.d().c());
        this.e.l(pc3.a().c());
        this.e.f(this, this.a);
    }

    public final void g() {
        if (this.i) {
            t72.a("Impression event can only be sent once");
        }
    }

    public final void h(View view) {
        Collection<nc3> collectionC = ti3.e().c();
        if (collectionC == null || collectionC.isEmpty()) {
            return;
        }
        for (nc3 nc3Var : collectionC) {
            if (nc3Var != this && nc3Var.o() == view) {
                nc3Var.d.clear();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i(List list) {
        if (q()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                View view = (View) ((wc3) it.next()).get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            throw null;
        }
    }

    public void j(JSONObject jSONObject) {
        k();
        n().m(jSONObject);
        this.j = true;
    }

    public final void k() {
        if (this.j) {
            t72.a("Loaded event can only be sent once");
        }
    }

    public final void l(View view) {
        this.d = new wc3(view);
    }

    public String m() {
        return this.h;
    }

    public r3 n() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View o() {
        return (View) this.d.get();
    }

    public List p() {
        return this.c.a();
    }

    public boolean q() {
        return false;
    }

    public boolean r() {
        return this.f && !this.g;
    }

    public boolean s() {
        return this.g;
    }

    public boolean t() {
        return this.b.b();
    }

    public boolean u() {
        return this.b.c();
    }

    public boolean v() {
        return this.f;
    }

    public void w() {
        g();
        n().v();
        this.i = true;
    }

    public void x() {
        k();
        n().x();
        this.j = true;
    }

    public void y() {
        if (this.g) {
            return;
        }
        this.c.f();
    }

    public nc3(m3 m3Var, o3 o3Var) {
        this(m3Var, o3Var, UUID.randomUUID().toString());
    }
}
