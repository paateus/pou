package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class p2 extends ArrayList {
    public n2 a;

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        super.clear();
        this.a = null;
    }

    public final void d(int i) {
        int size = size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = get(i2);
            i2++;
            n2 n2Var = (n2) obj;
            if (((i2) n2Var.a.get()).e() == i) {
                this.a = n2Var;
            }
        }
    }

    public final void f() {
        this.a = i(this.a);
    }

    public final void g() {
        this.a = q(this.a);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean add(n2 n2Var) {
        if (n2Var.a == null) {
            return false;
        }
        super.add(n2Var);
        if (this.a != null) {
            return true;
        }
        this.a = n2Var;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n2 i(n2 n2Var) {
        int iIndexOf = indexOf(n2Var);
        int size = size();
        if (size <= 0) {
            return null;
        }
        int i = iIndexOf + 1;
        return i == size ? (n2) get(0) : (n2) get(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final n2 q(n2 n2Var) {
        int iIndexOf = indexOf(n2Var);
        int size = size();
        if (size <= 0) {
            return null;
        }
        int i = iIndexOf - 1;
        return i < 0 ? (n2) get(size - 1) : (n2) get(i);
    }

    public final boolean r() {
        return s(this.a);
    }

    public final boolean s(n2 n2Var) {
        boolean zA = n2Var.a();
        if (zA) {
            v(n2Var);
        }
        return zA;
    }

    public final void v(n2 n2Var) {
        if (n2Var == this.a) {
            if (size() == 1) {
                this.a = null;
            } else {
                f();
            }
        }
        remove(n2Var);
    }
}
