package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class au1 extends fn1 {
    public ut1 U;

    public au1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ut1 ut1Var) {
        super(app, zp2Var, g33Var, j60Var, true, App.X1(xz1.L4));
        this.U = ut1Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new qm(this, this.U));
        arrayList.add(new rn1(this, this.U));
        arrayList.add(new pj1(this, this.U));
        sd0 sd0Var = ((j60) this).b.O;
        ut1 ut1Var = this.U;
        arrayList.add(new pd0(this, new td0(sd0Var, ut1Var.V, true, ut1Var)));
        pe0 pe0Var = ((j60) this).b.R;
        ut1 ut1Var2 = this.U;
        arrayList.add(new ue0(this, new se0(pe0Var, ut1Var2.V, true, ut1Var2)));
        hf0 hf0Var = ((j60) this).b.P;
        ut1 ut1Var3 = this.U;
        arrayList.add(new ef0(this, new if0(hf0Var, ut1Var3.V, true, ut1Var3)));
        tf0 tf0Var = ((j60) this).b.Q;
        ut1 ut1Var4 = this.U;
        arrayList.add(new qf0(this, new uf0(tf0Var, ut1Var4.V, true, ut1Var4)));
        ae0 ae0Var = ((j60) this).b.S;
        ut1 ut1Var5 = this.U;
        arrayList.add(new fe0(this, new de0(ae0Var, ut1Var5.V, true, ut1Var5)));
        pc1 pc1Var = ((j60) this).b.r0;
        ut1 ut1Var6 = this.U;
        arrayList.add(new mc1(this, new qc1(pc1Var, ut1Var6.V, true, ut1Var6)));
        arrayList.add(new yf1(this, this.U));
        arrayList.add(new pl(this, this.U));
        arrayList.add(new y91(this, this.U));
        arrayList.add(new ju0(this, this.U));
        arrayList.add(new t73(this, this.U));
        arrayList.add(new wt0(this, this.U));
        arrayList.add(new rq2(this, new vq2(((j60) this).b.a0, this.U)));
        arrayList.add(new bl2(this, new zk2(((j60) this).b.n0, this.U)));
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
