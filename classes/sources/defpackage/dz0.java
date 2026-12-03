package defpackage;

import androidx.work.b;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class dz0 {
    public static final String a = wa1.f("InputMerger");

    public static dz0 a(String str) {
        try {
            return (dz0) Class.forName(str).newInstance();
        } catch (Exception e) {
            wa1.c().b(a, "Trouble instantiating + " + str, e);
            return null;
        }
    }

    public abstract b b(List list);
}
