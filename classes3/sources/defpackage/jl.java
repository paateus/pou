package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class jl extends il2 {
    public jl(int i) {
        super(i);
    }

    @Override // defpackage.il2
    public ArrayList b() {
        ArrayList arrayList = new ArrayList();
        for (int i = 1; i <= 20; i++) {
            arrayList.add(new il(this, i));
        }
        return arrayList;
    }

    @Override // defpackage.il2
    public ArrayList c() {
        return null;
    }

    public Bitmap e() {
        return il.p(a(), 2);
    }

    public String f() {
        int iA = a();
        return iA != 10 ? iA != 20 ? iA != 30 ? iA != 40 ? "" : App.Y1("wizard") : "Grandpa" : "Goatee" : "Patch";
    }

    public int g() {
        return a() != 40 ? 110 : 150;
    }
}
