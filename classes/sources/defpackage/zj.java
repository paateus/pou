package defpackage;

import android.window.BackEvent;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zj {
    public static final a e = new a(null);
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    /* JADX WARN: Illegal instructions before constructor call */
    public zj(BackEvent backEvent) {
        backEvent.getClass();
        ld ldVar = ld.a;
        this(ldVar.d(backEvent), ldVar.e(backEvent), ldVar.b(backEvent), ldVar.c(backEvent));
    }

    public String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public a() {
        }
    }

    public zj(float f, float f2, float f3, int i) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = i;
    }
}
