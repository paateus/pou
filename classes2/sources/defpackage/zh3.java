package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* loaded from: /content/classes2.dex */
public class zh3 {
    public static zh3 c = new zh3();
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();

    public static zh3 e() {
        return c;
    }

    public Collection a() {
        return Collections.unmodifiableCollection(this.b);
    }

    public void b(yc3 yc3Var) {
        this.a.add(yc3Var);
    }

    public Collection c() {
        return Collections.unmodifiableCollection(this.a);
    }

    public void d(yc3 yc3Var) {
        boolean zG = g();
        this.a.remove(yc3Var);
        this.b.remove(yc3Var);
        if (!zG || g()) {
            return;
        }
        yp3.d().f();
    }

    public void f(yc3 yc3Var) {
        boolean zG = g();
        this.b.add(yc3Var);
        if (zG) {
            return;
        }
        yp3.d().e();
    }

    public boolean g() {
        return this.b.size() > 0;
    }
}
