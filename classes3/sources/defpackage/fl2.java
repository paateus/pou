package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class fl2 {
    public c62 a;

    public fl2(int i) {
        this.a = new c62(i);
    }

    public final jl2 b(int i) {
        if (i == 0) {
            return null;
        }
        return c(i, new SparseArray(), new SparseArray());
    }

    public final jl2 c(int i, SparseArray sparseArray, SparseArray sparseArray2) {
        fl2 fl2Var;
        int i2;
        SparseArray sparseArray3;
        SparseArray sparseArray4;
        jl2 jl2VarP = null;
        if (i == 0) {
            return null;
        }
        il2 il2VarM = m(i);
        if (il2VarM != null) {
            fl2Var = this;
            i2 = i;
            sparseArray3 = sparseArray;
            sparseArray4 = sparseArray2;
            try {
                jl2VarP = fl2Var.p(i2, il2VarM, sparseArray3, sparseArray4, 0);
            } catch (StackOverflowError unused) {
            }
            if (jl2VarP != null) {
                return jl2VarP;
            }
        } else {
            fl2Var = this;
            i2 = i;
            sparseArray3 = sparseArray;
            sparseArray4 = sparseArray2;
        }
        try {
            jl2 jl2VarP2 = fl2Var.p(i2, null, sparseArray3, sparseArray4, 0);
            if (jl2VarP2 != null) {
                return jl2VarP2;
            }
        } catch (StackOverflowError unused2) {
        }
        return fl2Var.e();
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListI = i();
        if (arrayListI != null) {
            arrayList.addAll(arrayListI);
        }
        ArrayList arrayListH = h();
        if (arrayListH != null) {
            int size = arrayListH.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListH.get(i);
                i++;
                o((il2) obj, arrayList);
            }
        }
        return arrayList;
    }

    public final jl2 e() {
        ArrayList arrayListI = i();
        int i = 0;
        if (arrayListI != null && arrayListI.size() > 0) {
            return (jl2) arrayListI.get(0);
        }
        ArrayList arrayListH = h();
        if (arrayListH == null) {
            return null;
        }
        int size = arrayListH.size();
        while (i < size) {
            Object obj = arrayListH.get(i);
            i++;
            jl2 jl2VarN = n((il2) obj);
            if (jl2VarN != null) {
                return jl2VarN;
            }
        }
        return null;
    }

    public final ArrayList f(il2 il2Var, SparseArray sparseArray) {
        int iA = il2Var != null ? il2Var.a() : 0;
        ArrayList arrayList = (ArrayList) sparseArray.get(iA);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayListB = il2Var != null ? il2Var.b() : i();
        if (arrayListB != null) {
            sparseArray.put(iA, arrayListB);
        }
        return arrayListB;
    }

    public abstract String g(int i, int i2);

    public abstract ArrayList h();

    public abstract ArrayList i();

    public abstract String j();

    public final ArrayList k(il2 il2Var, SparseArray sparseArray) {
        int iA = il2Var != null ? il2Var.a() : 0;
        ArrayList arrayList = (ArrayList) sparseArray.get(iA);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayListC = il2Var != null ? il2Var.c() : h();
        if (arrayListC != null) {
            sparseArray.put(iA, arrayListC);
        }
        return arrayListC;
    }

    public int l() {
        return this.a.d();
    }

    public abstract il2 m(int i);

    public final jl2 n(il2 il2Var) {
        ArrayList arrayListB = il2Var.b();
        int i = 0;
        if (arrayListB != null && arrayListB.size() > 0) {
            return (jl2) arrayListB.get(0);
        }
        ArrayList arrayListC = il2Var.c();
        if (arrayListC == null) {
            return null;
        }
        int size = arrayListC.size();
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            jl2 jl2VarN = n((il2) obj);
            if (jl2VarN != null) {
                return jl2VarN;
            }
        }
        return null;
    }

    public final void o(il2 il2Var, ArrayList arrayList) {
        ArrayList arrayListB = il2Var.b();
        if (arrayListB != null) {
            arrayList.addAll(arrayListB);
        }
        ArrayList arrayListC = il2Var.c();
        if (arrayListC != null) {
            int size = arrayListC.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListC.get(i);
                i++;
                o((il2) obj, arrayList);
            }
        }
    }

    public final jl2 p(int i, il2 il2Var, SparseArray sparseArray, SparseArray sparseArray2, int i2) {
        int i3 = i2 + 1;
        if (i2 == 100) {
            return null;
        }
        ArrayList arrayListF = f(il2Var, sparseArray);
        int i4 = 0;
        if (arrayListF != null) {
            int size = arrayListF.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayListF.get(i5);
                i5++;
                jl2 jl2Var = (jl2) obj;
                if (jl2Var.f() == i) {
                    return jl2Var;
                }
            }
        }
        ArrayList arrayListK = k(il2Var, sparseArray2);
        if (arrayListK != null) {
            int size2 = arrayListK.size();
            while (i4 < size2) {
                Object obj2 = arrayListK.get(i4);
                i4++;
                jl2 jl2VarP = p(i, (il2) obj2, sparseArray, sparseArray2, i3);
                if (jl2VarP != null) {
                    return jl2VarP;
                }
            }
        }
        return null;
    }

    public boolean q(int i, int i2) {
        return false;
    }

    public boolean r() {
        return false;
    }

    public int a(int i, int i2, int i3) {
        return i;
    }
}
