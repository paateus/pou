package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

/* loaded from: /content/classes2.dex */
public class yc3 extends j3 {
    public static final Pattern k = Pattern.compile("^[a-zA-Z0-9 ]+$");
    public final n3 a;
    public final l3 b;
    public hd3 d;
    public s3 e;
    public final String h;
    public boolean i;
    public boolean j;
    public final List c = new ArrayList();
    public boolean f = false;
    public boolean g = false;

    public yc3(l3 l3Var, n3 n3Var) {
        this.b = l3Var;
        this.a = n3Var;
        String string = UUID.randomUUID().toString();
        this.h = string;
        k(null);
        this.e = (n3Var.c() == p3.HTML || n3Var.c() == p3.JAVASCRIPT) ? new dd3(string, n3Var.j()) : new xe3(string, n3Var.f(), n3Var.g());
        this.e.t();
        zh3.e().b(this);
        this.e.d(l3Var);
    }

    @Override // defpackage.j3
    public void b() {
        if (this.g) {
            return;
        }
        this.d.clear();
        u();
        this.g = true;
        p().p();
        zh3.e().d(this);
        p().l();
        this.e = null;
    }

    @Override // defpackage.j3
    public void c(View view) {
        if (this.g) {
            return;
        }
        cp3.d(view, "AdView is null");
        if (h() == view) {
            return;
        }
        k(view);
        p().a();
        i(view);
    }

    @Override // defpackage.j3
    public void d() {
        if (this.f) {
            return;
        }
        this.f = true;
        zh3.e().f(this);
        this.e.b(yp3.d().c());
        this.e.i(ad3.a().c());
        this.e.e(this, this.a);
    }

    public final void e() {
        if (this.i) {
            t72.a("Impression event can only be sent once");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void f(List list) {
        if (l()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                View view = (View) ((hd3) it.next()).get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            throw null;
        }
    }

    public final void g() {
        if (this.j) {
            t72.a("Loaded event can only be sent once");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View h() {
        return (View) this.d.get();
    }

    public final void i(View view) {
        Collection<yc3> collectionC = zh3.e().c();
        if (collectionC == null || collectionC.isEmpty()) {
            return;
        }
        for (yc3 yc3Var : collectionC) {
            if (yc3Var != this && yc3Var.h() == view) {
                yc3Var.d.clear();
            }
        }
    }

    public List j() {
        return this.c;
    }

    public final void k(View view) {
        this.d = new hd3(view);
    }

    public boolean l() {
        return false;
    }

    public boolean m() {
        return this.f && !this.g;
    }

    public boolean n() {
        return this.g;
    }

    public String o() {
        return this.h;
    }

    public s3 p() {
        return this.e;
    }

    public boolean q() {
        return this.b.b();
    }

    public boolean r() {
        return this.f;
    }

    public void s() {
        e();
        p().q();
        this.i = true;
    }

    public void t() {
        g();
        p().s();
        this.j = true;
    }

    public void u() {
        if (this.g) {
            return;
        }
        this.c.clear();
    }
}
