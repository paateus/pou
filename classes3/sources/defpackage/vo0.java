package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class vo0 extends fn1 {
    public ArrayList U;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ tt1 b;
        public final /* synthetic */ vo0 c;

        public a(vo0 vo0Var, ArrayList arrayList, tt1 tt1Var) {
            this.a = arrayList;
            this.b = tt1Var;
            this.c = vo0Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((fo0) obj).j();
            }
            tt1 tt1Var = this.b;
            if (tt1Var != null) {
                tt1Var.i();
            }
        }
    }

    public vo0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ArrayList arrayList) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.v5));
        this.U = arrayList;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayListI = ((j60) this).b.K.a.i();
        if (App.D0) {
            int size = arrayListI.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                if (((xn0) arrayListI.get(size)).D()) {
                    arrayListI.remove(size);
                }
            }
        }
        if (!((j60) this).a.h4()) {
            int size2 = arrayListI.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    break;
                }
                if (((xn0) arrayListI.get(size2)).K()) {
                    arrayListI.remove(size2);
                }
            }
        }
        SparseArray sparseArray = new SparseArray();
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayListI.size();
        int i = 0;
        for (int i2 = 0; i2 < size3; i2++) {
            jl2 jl2Var = (xn0) arrayListI.get(i2);
            do0 do0Var = (do0) ((j60) this).b.K.h(jl2Var);
            arrayList3.add(Integer.valueOf(((jl2Var.C() && do0Var.h.d() == 0) ? 10000000 : 0) + (do0Var.o * 10000) + ((size3 - i2) * 100) + jl2Var.f()));
            sparseArray.put(jl2Var.f(), do0Var);
        }
        Collections.sort(arrayList3);
        Collections.reverse(arrayList3);
        int size4 = arrayList3.size();
        tt1 tt1Var = null;
        while (i < size4) {
            Object obj = arrayList3.get(i);
            i++;
            do0 do0Var2 = (do0) sparseArray.get(((Integer) obj).intValue() % 100);
            ArrayList arrayList4 = this.U;
            if (arrayList4 == null || arrayList4.contains(Integer.valueOf(do0Var2.e()))) {
                if (arrayList.size() == 11) {
                    tt1Var = new tt1(this, n23.B());
                    arrayList.add(tt1Var);
                }
                fo0 fo0Var = new fo0(this, do0Var2);
                arrayList.add(fo0Var);
                arrayList2.add(fo0Var);
            }
        }
        new a(this, arrayList2, tt1Var).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }

    public void o() {
        super/*j60*/.o();
        ((j60) this).a.q1();
    }
}
