package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ym2 extends fn1 {
    public ym2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.P5));
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        lm2 lm2VarL0 = ((j60) this).e.l0();
        ut1 ut1VarH0 = ((j60) this).e.h0();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new um2(this, lm2VarL0, ut1VarH0));
        arrayList.add(new in2(this, lm2VarL0, ut1VarH0));
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
