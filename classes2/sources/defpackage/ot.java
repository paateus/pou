package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ot {
    public final String a;
    public List b;
    public final List c;
    public final Set d;
    public final List e;
    public final List f;
    public final List g;

    public ot(String str) {
        str.getClass();
        this.a = str;
        this.b = tv.l();
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    public static /* synthetic */ void b(ot otVar, String str, y82 y82Var, List list, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            list = tv.l();
        }
        if ((i & 8) != 0) {
            z = false;
        }
        otVar.a(str, y82Var, list, z);
    }

    public final void a(String str, y82 y82Var, List list, boolean z) {
        str.getClass();
        y82Var.getClass();
        list.getClass();
        if (!this.d.add(str)) {
            om3.a("Element with name '", str, "' is already registered");
            return;
        }
        this.c.add(str);
        this.e.add(y82Var);
        this.f.add(list);
        this.g.add(Boolean.valueOf(z));
    }

    public final List c() {
        return this.b;
    }

    public final List d() {
        return this.f;
    }

    public final List e() {
        return this.e;
    }

    public final List f() {
        return this.c;
    }

    public final List g() {
        return this.g;
    }

    public final void h(List list) {
        list.getClass();
        this.b = list;
    }
}
