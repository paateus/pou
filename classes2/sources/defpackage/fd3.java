package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: /content/classes2.dex */
public class fd3 {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashSet d = new HashSet();
    public final HashSet e = new HashSet();
    public final HashSet f = new HashSet();
    public final HashMap g = new HashMap();
    public final Map h = new WeakHashMap();
    public boolean i;

    public static class a {
        public abstract nm3 a();

        public abstract ArrayList b();
    }

    public View a(String str) {
        return (View) this.c.get(str);
    }

    public final String b(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (f(view).booleanValue()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String strA = zp3.a(view);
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

    public void c() {
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.i = false;
    }

    public final void d(yc3 yc3Var) {
        Iterator it = yc3Var.j().iterator();
        while (it.hasNext()) {
            ae3.a(it.next());
            e(null, yc3Var);
        }
    }

    public final void e(nm3 nm3Var, yc3 yc3Var) {
        throw null;
    }

    public final Boolean f(View view) {
        boolean zHasWindowFocus = view.hasWindowFocus();
        Map map = this.h;
        if (zHasWindowFocus) {
            map.remove(view);
            return Boolean.FALSE;
        }
        boolean zContainsKey = map.containsKey(view);
        Map map2 = this.h;
        if (zContainsKey) {
            return (Boolean) map2.get(view);
        }
        Boolean bool = Boolean.FALSE;
        map2.put(view, bool);
        return bool;
    }

    public String g(String str) {
        return (String) this.g.get(str);
    }

    public HashSet h() {
        return this.f;
    }

    public a i(View view) {
        return (a) this.b.get(view);
    }

    public HashSet j() {
        return this.e;
    }

    public String k(View view) {
        if (this.a.size() == 0) {
            return null;
        }
        String str = (String) this.a.get(view);
        if (str != null) {
            this.a.remove(view);
        }
        return str;
    }

    public void l() {
        this.i = true;
    }

    public ci3 m(View view) {
        return this.d.contains(view) ? ci3.PARENT_VIEW : this.i ? ci3.OBSTRUCTION_VIEW : ci3.UNDERLYING_VIEW;
    }

    public void n() {
        zh3 zh3VarE = zh3.e();
        if (zh3VarE != null) {
            for (yc3 yc3Var : zh3VarE.a()) {
                View viewH = yc3Var.h();
                if (yc3Var.m()) {
                    String strO = yc3Var.o();
                    if (viewH != null) {
                        String strB = b(viewH);
                        if (strB == null) {
                            this.e.add(strO);
                            this.a.put(viewH, strO);
                            d(yc3Var);
                        } else if (strB != "noWindowFocus") {
                            this.f.add(strO);
                            this.c.put(strO, viewH);
                            this.g.put(strO, strB);
                        }
                    } else {
                        this.f.add(strO);
                        this.g.put(strO, "noAdView");
                    }
                }
            }
        }
    }

    public boolean o(View view) {
        if (!this.h.containsKey(view)) {
            return true;
        }
        this.h.put(view, Boolean.TRUE);
        return false;
    }
}
