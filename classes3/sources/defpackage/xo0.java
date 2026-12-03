package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class xo0 extends o2 {
    public int d;

    public xo0() {
        super(new wo0(), null);
    }

    @Override // defpackage.o2
    public j2 f(jl2 jl2Var) {
        return ((xn0) jl2Var).q(this);
    }

    @Override // defpackage.o2
    public void n(String str, int i, int i2) {
        int i3 = 0;
        if (!str.equals("")) {
            try {
                m(new JSONObject(str), i, i2);
                if (i2 < 74) {
                    ArrayList arrayListL = l();
                    int size = arrayListL.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayListL.get(i4);
                        i4++;
                        j2 j2Var = (j2) obj;
                        j2Var.b();
                        j2Var.r();
                    }
                }
            } catch (Exception unused) {
            }
        }
        ArrayList arrayListI = this.a.i();
        int size2 = arrayListI.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayListI.get(i5);
            i5++;
            jl2 jl2Var = (jl2) obj2;
            if (g(jl2Var.f()) == null) {
                c(jl2Var);
            }
        }
        ArrayList arrayListL2 = l();
        int size3 = arrayListL2.size();
        while (i3 < size3) {
            Object obj3 = arrayListL2.get(i3);
            i3++;
            int i6 = ((do0) ((j2) obj3)).o;
            if (i6 > this.d) {
                this.d = i6;
            }
        }
    }

    @Override // defpackage.o2
    public void o() {
        ArrayList arrayListI = this.a.i();
        int size = arrayListI.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListI.get(i);
            i++;
            c((jl2) obj);
        }
    }

    @Override // defpackage.o2
    public JSONObject p() {
        if (this.d > 0) {
            ArrayList arrayListL = l();
            int size = arrayListL.size();
            float f = size / this.d;
            int size2 = arrayListL.size();
            int i = 0;
            while (i < size2) {
                Object obj = arrayListL.get(i);
                i++;
                ((do0) ((j2) obj)).o = (int) (r5.o * f);
            }
            this.d = size;
        }
        return super.p();
    }

    public void q(hv hvVar, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            ((do0) g(1)).n.g(jSONObject.optInt("fFG"));
            ((do0) g(2)).n.g(jSONObject.optInt("fJG"));
            ((do0) g(3)).n.g(jSONObject.optInt("fFFG"));
            ((do0) g(4)).n.g(jSONObject.optInt("fMG"));
            ((do0) g(5)).n.g(jSONObject.optInt("fSG"));
            ((do0) g(6)).n.g(jSONObject.optInt("fG6"));
            ((do0) g(7)).n.g(jSONObject.optInt("fG7"));
            Iterator it = l().iterator();
            while (it.hasNext()) {
                hvVar.l.a(((do0) it.next()).n.d());
            }
        } catch (Exception unused) {
        }
    }
}
