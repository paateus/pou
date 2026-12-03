package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class xq2 extends ArrayList {
    public ar2 a;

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
            ar2 ar2Var = (ar2) obj;
            if (((gl2) ar2Var.a.get()).c == i) {
                this.a = ar2Var;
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
    public boolean add(ar2 ar2Var) {
        if (ar2Var.a == null) {
            return false;
        }
        super.add(ar2Var);
        if (this.a != null) {
            return true;
        }
        this.a = ar2Var;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ar2 i(ar2 ar2Var) {
        int iIndexOf = indexOf(ar2Var);
        int size = size();
        if (size <= 0) {
            return null;
        }
        int i = iIndexOf + 1;
        return i == size ? (ar2) get(0) : (ar2) get(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ar2 q(ar2 ar2Var) {
        int iIndexOf = indexOf(ar2Var);
        int size = size();
        if (size <= 0) {
            return null;
        }
        int i = iIndexOf - 1;
        return i < 0 ? (ar2) get(size - 1) : (ar2) get(i);
    }

    public final ar2 r(int i) {
        int size = size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = get(i2);
            i2++;
            ar2 ar2Var = (ar2) obj;
            if (((gl2) ar2Var.a.get()).c == i) {
                return ar2Var;
            }
        }
        return null;
    }

    public final boolean s() {
        return v(this.a);
    }

    public final boolean v(ar2 ar2Var) {
        boolean zA = ar2Var.a();
        if (zA) {
            w(ar2Var);
        }
        return zA;
    }

    public final void w(ar2 ar2Var) {
        if (ar2Var == this.a) {
            if (size() == 1) {
                this.a = null;
            } else {
                f();
            }
        }
        remove(ar2Var);
    }
}
