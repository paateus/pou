package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class c72 extends fn1 {
    public do0 U;

    public c72(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, do0 do0Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.w), false);
        this.U = do0Var;
    }

    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new e72(this, this.U, "today", "today"));
        arrayList.add(new e72(this, this.U, "week", "this_week"));
        arrayList.add(new e72(this, this.U, "month", "this_month"));
        arrayList.add(new e72(this, this.U, "alltime", "all_time"));
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
