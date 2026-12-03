package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class w81 {
    public static char a(int i) {
        boolean z = i < 27;
        return (char) ((z ? 65 : 97) + (i - (z ? 1 : 27)));
    }

    public static int b(char c) {
        return (c - (c < 'a' ? 'A' : 'a')) + 1;
    }

    public static List c(boolean z, List list) {
        ArrayList arrayList = new ArrayList();
        int i = z ? 1 : 27;
        int i2 = i + 26;
        while (i < i2) {
            arrayList.add(Integer.valueOf(i));
            i++;
        }
        if (list != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!list.contains(arrayList.get(size))) {
                    arrayList.remove(size);
                }
            }
        }
        return arrayList;
    }
}
