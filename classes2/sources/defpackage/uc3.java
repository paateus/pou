package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: /content/classes2.dex */
public class uc3 {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashSet d = new HashSet();
    public final HashSet e = new HashSet();
    public final HashSet f = new HashSet();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();
    public final Map i = new WeakHashMap();
    public boolean j;

    public static class a {
        public final hm3 a;
        public final ArrayList b = new ArrayList();

        public a(hm3 hm3Var, String str) {
            this.a = hm3Var;
            b(str);
        }

        public hm3 a() {
            return this.a;
        }

        public void b(String str) {
            this.b.add(str);
        }

        public ArrayList c() {
            return this.b;
        }
    }

    public View a(String str) {
        return (View) this.c.get(str);
    }

    public final Boolean b(View view) {
        boolean zHasWindowFocus = view.hasWindowFocus();
        Map map = this.i;
        if (zHasWindowFocus) {
            map.remove(view);
            return Boolean.FALSE;
        }
        boolean zContainsKey = map.containsKey(view);
        Map map2 = this.i;
        if (zContainsKey) {
            return (Boolean) map2.get(view);
        }
        Boolean bool = Boolean.FALSE;
        map2.put(view, bool);
        return bool;
    }

    public final String c(View view, boolean z) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (b(view).booleanValue() && !z) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String strA = xp3.a(view);
            if (strA != null) {
                return strA;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.d.addAll(hashSet);
        return null;
    }

    public void d() {
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.j = false;
        this.h.clear();
    }

    public final void e(nc3 nc3Var) {
        Iterator it = nc3Var.p().iterator();
        while (it.hasNext()) {
            f((hm3) it.next(), nc3Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(hm3 hm3Var, nc3 nc3Var) {
        View view = (View) hm3Var.c().get();
        if (view == null) {
            return;
        }
        a aVar = (a) this.b.get(view);
        if (aVar != null) {
            aVar.b(nc3Var.m());
        } else {
            this.b.put(view, new a(hm3Var, nc3Var.m()));
        }
    }

    public a g(View view) {
        a aVar = (a) this.b.get(view);
        if (aVar != null) {
            this.b.remove(view);
        }
        return aVar;
    }

    public String h(String str) {
        return (String) this.g.get(str);
    }

    public HashSet i() {
        return this.f;
    }

    public String j(View view) {
        if (this.a.size() == 0) {
            return null;
        }
        String str = (String) this.a.get(view);
        if (str != null) {
            this.a.remove(view);
        }
        return str;
    }

    public HashSet k() {
        return this.e;
    }

    public boolean l(String str) {
        return this.h.contains(str);
    }

    public wh3 m(View view) {
        return this.d.contains(view) ? wh3.PARENT_VIEW : this.j ? wh3.OBSTRUCTION_VIEW : wh3.UNDERLYING_VIEW;
    }

    public void n() {
        this.j = true;
    }

    public void o() {
        ti3 ti3VarE = ti3.e();
        if (ti3VarE != null) {
            for (nc3 nc3Var : ti3VarE.a()) {
                View viewO = nc3Var.o();
                if (nc3Var.r()) {
                    String strM = nc3Var.m();
                    if (viewO != null) {
                        boolean zE = xp3.e(viewO);
                        if (zE) {
                            this.h.add(strM);
                        }
                        String strC = c(viewO, zE);
                        if (strC == null) {
                            this.e.add(strM);
                            this.a.put(viewO, strM);
                            e(nc3Var);
                        } else if (strC != "noWindowFocus") {
                            this.f.add(strM);
                            this.c.put(strM, viewO);
                            this.g.put(strM, strC);
                        }
                    } else {
                        this.f.add(strM);
                        this.g.put(strM, "noAdView");
                    }
                }
            }
        }
    }

    public boolean p(View view) {
        if (!this.i.containsKey(view)) {
            return true;
        }
        this.i.put(view, Boolean.TRUE);
        return false;
    }
}
