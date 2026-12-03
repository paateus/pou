package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class r93 extends q93 {
    public static final String j = wa1.f("WorkContinuationImpl");
    public final z93 a;
    public final String b;
    public final gd0 c;
    public final List d;
    public final List e;
    public final List f;
    public final List g;
    public boolean h;
    public zm1 i;

    public r93(z93 z93Var, String str, gd0 gd0Var, List list, List list2) {
        this.a = z93Var;
        this.b = str;
        this.c = gd0Var;
        this.d = list;
        this.g = list2;
        this.e = new ArrayList(list.size());
        this.f = new ArrayList();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f.addAll(((r93) it.next()).f);
            }
        }
        for (int i = 0; i < list.size(); i++) {
            String strA = ((ja3) list.get(i)).a();
            this.e.add(strA);
            this.f.add(strA);
        }
    }

    public static boolean i(r93 r93Var, Set set) {
        set.addAll(r93Var.c());
        Set setL = l(r93Var);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (setL.contains((String) it.next())) {
                return true;
            }
        }
        List listE = r93Var.e();
        if (listE != null && !listE.isEmpty()) {
            Iterator it2 = listE.iterator();
            while (it2.hasNext()) {
                if (i((r93) it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(r93Var.c());
        return false;
    }

    public static Set l(r93 r93Var) {
        HashSet hashSet = new HashSet();
        List listE = r93Var.e();
        if (listE != null && !listE.isEmpty()) {
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((r93) it.next()).c());
            }
        }
        return hashSet;
    }

    public zm1 a() {
        if (this.h) {
            wa1.c().h(j, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.e)), new Throwable[0]);
        } else {
            fc0 fc0Var = new fc0(this);
            this.a.p().b(fc0Var);
            this.i = fc0Var.d();
        }
        return this.i;
    }

    public gd0 b() {
        return this.c;
    }

    public List c() {
        return this.e;
    }

    public String d() {
        return this.b;
    }

    public List e() {
        return this.g;
    }

    public List f() {
        return this.d;
    }

    public z93 g() {
        return this.a;
    }

    public boolean h() {
        return i(this, new HashSet());
    }

    public boolean j() {
        return this.h;
    }

    public void k() {
        this.h = true;
    }

    public r93(z93 z93Var, List list) {
        this(z93Var, null, gd0.KEEP, list, null);
    }
}
