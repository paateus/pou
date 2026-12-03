package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class he0 extends ud0 {
    public he0(int i) {
        super(i);
    }

    @Override // defpackage.ud0, defpackage.il2
    public ArrayList b() {
        ArrayList arrayList = new ArrayList();
        int iA = a();
        for (int i = 0; i <= 20; i++) {
            arrayList.add(new xd0(this, (100000 * i) + iA));
        }
        return arrayList;
    }

    @Override // defpackage.ud0
    public String e() {
        return App.Y1(mw.f((a() / 1000) % 100));
    }

    public Bitmap j() {
        return ((xd0) b().get(0)).p();
    }
}
