package androidx.work;

import androidx.work.b;
import defpackage.dz0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class OverwritingInputMerger extends dz0 {
    @Override // defpackage.dz0
    public b b(List list) {
        b.a aVar = new b.a();
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            map.putAll(((b) it.next()).i());
        }
        aVar.d(map);
        return aVar.a();
    }
}
