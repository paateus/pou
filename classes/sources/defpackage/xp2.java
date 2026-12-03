package defpackage;

import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class xp2 {
    public static final Set c = new HashSet();
    public final String a;
    public final String b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a extends xp2 {
        public a(String str, String str2) {
            super(str, str2);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b extends xp2 {
        public b(String str, String str2) {
            super(str, str2);
        }
    }

    public xp2(String str, String str2) {
        this.a = str;
        this.b = str2;
        c.add(this);
    }
}
