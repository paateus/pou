package defpackage;

import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class md implements ky {
    public static final Set c = new HashSet();
    public final String a;
    public final String b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a {
        public static final Set a = new HashSet(Arrays.asList(j63.d().b()));
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b extends md {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.md
        public final boolean b() {
            return true;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class c extends md {
        public c(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.md
        public final boolean b() {
            return true;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class d extends md {
        public d(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.md
        public final boolean b() {
            return false;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class e extends md {
        public e(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.md
        public final boolean b() {
            return Build.VERSION.SDK_INT >= 26;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class f extends md {
        public f(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.md
        public final boolean b() {
            return Build.VERSION.SDK_INT >= 27;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class g extends md {
        public g(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.md
        public final boolean b() {
            return Build.VERSION.SDK_INT >= 28;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class h extends md {
        public h(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.md
        public final boolean b() {
            return Build.VERSION.SDK_INT >= 29;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class i extends md {
        public i(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.md
        public final boolean b() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    public md(String str, String str2) {
        this.a = str;
        this.b = str2;
        c.add(this);
    }

    public static Set d() {
        return Collections.unmodifiableSet(c);
    }

    @Override // defpackage.ky
    public String a() {
        return this.a;
    }

    public abstract boolean b();

    public boolean c() {
        return dn.b(a.a, this.b);
    }

    @Override // defpackage.ky
    public boolean isSupported() {
        return b() || c();
    }
}
