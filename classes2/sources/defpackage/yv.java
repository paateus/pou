package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class yv extends xv {
    public static boolean B(Collection collection, Iterable iterable) {
        collection.getClass();
        iterable.getClass();
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z = true;
            }
        }
        return z;
    }

    public static boolean C(Collection collection, Object[] objArr) {
        collection.getClass();
        objArr.getClass();
        return collection.addAll(mj.c(objArr));
    }

    public static final Collection D(Iterable iterable) {
        iterable.getClass();
        return iterable instanceof Collection ? (Collection) iterable : bw.v0(iterable);
    }

    public static final boolean E(Iterable iterable, nm0 nm0Var, boolean z) {
        Iterator it = iterable.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (((Boolean) nm0Var.invoke(it.next())).booleanValue() == z) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    public static final boolean F(List list, nm0 nm0Var, boolean z) {
        int i;
        if (!(list instanceof RandomAccess)) {
            list.getClass();
            return E(ey2.b(list), nm0Var, z);
        }
        int iN = tv.n(list);
        if (iN >= 0) {
            int i2 = 0;
            i = 0;
            while (true) {
                Object obj = list.get(i2);
                if (((Boolean) nm0Var.invoke(obj)).booleanValue() != z) {
                    if (i != i2) {
                        list.set(i, obj);
                    }
                    i++;
                }
                if (i2 == iN) {
                    break;
                }
                i2++;
            }
        } else {
            i = 0;
        }
        if (i >= list.size()) {
            return false;
        }
        int iN2 = tv.n(list);
        if (i > iN2) {
            return true;
        }
        while (true) {
            list.remove(iN2);
            if (iN2 == i) {
                return true;
            }
            iN2--;
        }
    }

    public static boolean G(Iterable iterable, nm0 nm0Var) {
        iterable.getClass();
        nm0Var.getClass();
        return E(iterable, nm0Var, true);
    }

    public static boolean H(List list, nm0 nm0Var) {
        list.getClass();
        nm0Var.getClass();
        return F(list, nm0Var, true);
    }

    public static Object I(List list) {
        list.getClass();
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }

    public static Object J(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    public static Object K(List list) {
        list.getClass();
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(tv.n(list));
    }

    public static Object L(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(tv.n(list));
    }
}
