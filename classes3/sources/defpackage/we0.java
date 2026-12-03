package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class we0 extends il2 {
    public we0(int i) {
        super(i);
    }

    private String f() {
        int iA = a();
        return iA != 100 ? iA != 200 ? "" : "thick" : "thin";
    }

    @Override // defpackage.il2
    public ArrayList b() {
        ArrayList arrayList = new ArrayList();
        if (a() == 200) {
            arrayList.add(new ze0(this, 1));
        }
        for (int i = 2; i <= 20; i++) {
            if (i != 18) {
                arrayList.add(new ze0(this, i));
            }
        }
        return arrayList;
    }

    @Override // defpackage.il2
    public ArrayList c() {
        return null;
    }

    public String e() {
        return App.Y1(f());
    }
}
