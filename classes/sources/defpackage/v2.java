package defpackage;

import android.app.ActivityOptions;
import android.os.Build;
import android.os.Bundle;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class v2 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a extends v2 {
        public final ActivityOptions a;

        public a(ActivityOptions activityOptions) {
            this.a = activityOptions;
        }

        @Override // defpackage.v2
        public v2 b(int i) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 34) {
                d.a(this.a, i);
                return this;
            }
            if (i2 >= 33) {
                c.a(this.a, i != 2);
            }
            return this;
        }

        @Override // defpackage.v2
        public Bundle c() {
            return this.a.toBundle();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b {
        public static ActivityOptions a() {
            return ActivityOptions.makeBasic();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class c {
        public static void a(ActivityOptions activityOptions, boolean z) {
            activityOptions.setPendingIntentBackgroundActivityLaunchAllowed(z);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class d {
        public static ActivityOptions a(ActivityOptions activityOptions, int i) {
            return activityOptions.setPendingIntentBackgroundActivityStartMode(i);
        }
    }

    public static v2 a() {
        return new a(b.a());
    }

    public abstract v2 b(int i);

    public abstract Bundle c();
}
