package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class u70 extends il2 {
    public u70(int i) {
        super(i);
    }

    @Override // defpackage.il2
    public ArrayList b() {
        ArrayList arrayList = new ArrayList();
        for (int i = 1; i <= 20; i++) {
            arrayList.add(new t70(this, i));
        }
        return arrayList;
    }

    @Override // defpackage.il2
    public ArrayList c() {
        return null;
    }

    public Bitmap e() {
        return t70.p(a(), 2);
    }
}
