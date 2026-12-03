package defpackage;

import android.content.Context;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class bv {
    public final Context a;
    public final int b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public final Context a;
        public int b;

        public a(Context context) {
            Objects.requireNonNull(context, "context must not be null");
            Context applicationContext = context.getApplicationContext();
            this.a = applicationContext != null ? applicationContext : context;
        }

        public bv a() {
            return new bv(this.a, this.b);
        }

        public a b(int i) {
            this.b = i;
            return this;
        }
    }

    public bv(Context context, int i) {
        this.a = context;
        this.b = i;
    }

    public Context a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }
}
