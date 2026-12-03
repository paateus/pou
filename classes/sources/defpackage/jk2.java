package defpackage;

import androidx.room.g;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class jk2 {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final g b;
    public volatile kt2 c;

    public jk2(g gVar) {
        this.b = gVar;
    }

    public kt2 a() {
        b();
        return e(this.a.compareAndSet(false, true));
    }

    public void b() {
        this.b.assertNotMainThread();
    }

    public final kt2 c() {
        return this.b.compileStatement(d());
    }

    public abstract String d();

    public final kt2 e(boolean z) {
        if (!z) {
            return c();
        }
        if (this.c == null) {
            this.c = c();
        }
        return this.c;
    }

    public void f(kt2 kt2Var) {
        if (kt2Var == this.c) {
            this.a.set(false);
        }
    }
}
