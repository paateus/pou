package ads_mobile_sdk;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class or extends t71 implements nm0 {
    public static final or a = new or();

    public or() {
        super(1);
    }

    public final Object invoke(Object obj) {
        JsonElement jsonElement = (JsonElement) obj;
        jsonElement.getClass();
        Iterable iterable = (Iterable) yr.g.invoke(jsonElement);
        ArrayList arrayList = new ArrayList(uv.w(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        return arrayList;
    }
}
