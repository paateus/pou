package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class xl0 extends fn1 {
    public int U;
    public y13 V;
    public ArrayList W;
    public a23 X;
    public int Y;
    public b23 Z;
    public boolean a0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements b23 {
        public final /* synthetic */ fn1 a;
        public final /* synthetic */ xl0 b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: xl0$a$a, reason: collision with other inner class name */
        public class C0028a implements m32 {
            public final /* synthetic */ ArrayList a;
            public final /* synthetic */ a b;

            public C0028a(a aVar, ArrayList arrayList) {
                this.a = arrayList;
                this.b = aVar;
            }

            @Override // defpackage.m32
            public void q0() {
                ArrayList arrayList = this.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((yl0) obj).f();
                }
            }
        }

        public a(xl0 xl0Var, fn1 fn1Var) {
            this.a = fn1Var;
            this.b = xl0Var;
        }

        @Override // defpackage.b23
        public void a(ArrayList arrayList, int i) {
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                yl0 yl0Var = new yl0(this.a, (y13) obj, this.b.X);
                this.b.M(yl0Var, r4.G - 1);
                arrayList2.add(yl0Var);
            }
            xl0 xl0Var = this.b;
            if (i > 0) {
                xl0Var.Y = i;
            } else {
                xl0Var.U(xl0Var.G - 1);
            }
            this.b.a0 = false;
            n23.H(new C0028a(this, arrayList2));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements m32 {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ xl0 b;

        public b(xl0 xl0Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = xl0Var;
        }

        @Override // defpackage.m32
        public void q0() {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l60 l60Var = (l60) obj;
                if (l60Var instanceof yl0) {
                    ((yl0) l60Var).f();
                }
            }
        }
    }

    public xl0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, int i, y13 y13Var, ArrayList arrayList, int i2, a23 a23Var) {
        super(app, zp2Var, g33Var, j60Var, true, b0(app, i), false);
        this.U = i;
        this.V = y13Var;
        this.W = arrayList;
        this.Y = i2;
        this.X = a23Var;
        this.Z = new a(this, this);
    }

    public static String b0(App app, int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : app.getString(xz1.i6) : app.getString(xz1.u1) : app.getString(xz1.s6) : app.getString(xz1.s1);
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.W;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new yl0(this, (y13) obj, this.X));
        }
        if (this.Y > 0) {
            arrayList.add(new ia1(this));
        }
        n23.H(new b(this, new ArrayList(arrayList)));
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }

    public void c0() {
        if (this.a0) {
            return;
        }
        this.a0 = true;
        int i = this.U;
        if (i == 1) {
            ((j60) this).a.h.N(this.V, this.Y, this.Z);
        } else if (i == 2) {
            ((j60) this).a.h.Q(this.V, this.Y, this.Z);
        } else {
            if (i != 3) {
                return;
            }
            ((j60) this).a.h.O(this.V, this.Y, this.Z);
        }
    }
}
