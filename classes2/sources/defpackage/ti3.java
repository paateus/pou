package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* loaded from: /content/classes2.dex */
public class ti3 {
    public static ti3 c = new ti3();
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();

    public static ti3 e() {
        return c;
    }

    public Collection a() {
        return Collections.unmodifiableCollection(this.b);
    }

    public void b(nc3 nc3Var) {
        this.a.add(nc3Var);
    }

    public Collection c() {
        return Collections.unmodifiableCollection(this.a);
    }

    public void d(nc3 nc3Var) {
        boolean zG = g();
        this.a.remove(nc3Var);
        this.b.remove(nc3Var);
        if (!zG || g()) {
            return;
        }
        tr3.d().f();
    }

    public void f(nc3 nc3Var) {
        boolean zG = g();
        this.b.add(nc3Var);
        if (zG) {
            return;
        }
        tr3.d().e();
    }

    public boolean g() {
        return this.b.size() > 0;
    }
}
