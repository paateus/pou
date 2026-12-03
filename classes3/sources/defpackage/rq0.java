package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class rq0 extends fn1 {
    public ArrayList U;
    public y13 V;
    public int W;
    public a23 X;
    public boolean Y;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ rq0 b;

        public a(rq0 rq0Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = rq0Var;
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
                if (l60Var instanceof nq0) {
                    ((nq0) l60Var).f();
                }
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements qq0 {
        public final /* synthetic */ fn1 a;
        public final /* synthetic */ rq0 b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements m32 {
            public final /* synthetic */ ArrayList a;
            public final /* synthetic */ b b;

            public a(b bVar, ArrayList arrayList) {
                this.a = arrayList;
                this.b = bVar;
            }

            @Override // defpackage.m32
            public void q0() {
                ArrayList arrayList = this.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((nq0) obj).f();
                }
            }
        }

        public b(rq0 rq0Var, fn1 fn1Var) {
            this.a = fn1Var;
            this.b = rq0Var;
        }

        @Override // defpackage.qq0
        public void a(ArrayList arrayList, int i) {
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                nq0 nq0Var = new nq0(this.a, (mq0) obj, this.b.X);
                this.b.M(nq0Var, r4.G - 1);
                arrayList2.add(nq0Var);
            }
            rq0 rq0Var = this.b;
            if (i > 0) {
                rq0Var.W = i;
            } else {
                rq0Var.U(rq0Var.G - 1);
            }
            this.b.Y = false;
            n23.H(new a(this, arrayList2));
        }
    }

    public rq0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, y13 y13Var, ArrayList arrayList, int i, a23 a23Var) {
        super(app, zp2Var, g33Var, j60Var, true, App.X1(xz1.s2), false);
        this.V = y13Var;
        this.U = arrayList;
        this.W = i;
        this.X = a23Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        y13 y13Var = this.V;
        if (!y13Var.f && this.X == null) {
            arrayList.add(new hk1(this, y13Var));
        }
        ArrayList arrayList2 = this.U;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            mq0 mq0Var = (mq0) obj;
            if (mq0Var.b()) {
                arrayList.add(new nq0(this, mq0Var, this.X));
            }
        }
        if (this.W > 0) {
            arrayList.add(new ja1(this));
        }
        n23.H(new a(this, new ArrayList(arrayList)));
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }

    public void b0() {
        if (this.Y) {
            return;
        }
        this.Y = true;
        ((j60) this).a.h.P(this.V, this.W, new b(this, this));
    }
}
