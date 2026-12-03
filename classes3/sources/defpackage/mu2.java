package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class mu2 {
    public final String a;
    public final boolean b;
    public tu2 c;
    public long d;

    public mu2(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.d = -1L;
    }

    public final boolean a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final long c() {
        return this.d;
    }

    public final tu2 d() {
        return this.c;
    }

    public final void e(tu2 tu2Var) {
        tu2Var.getClass();
        tu2 tu2Var2 = this.c;
        if (tu2Var2 == tu2Var) {
            return;
        }
        if (tu2Var2 == null) {
            this.c = tu2Var;
        } else {
            t72.a("task is in multiple queues");
        }
    }

    public abstract long f();

    public final void g(long j) {
        this.d = j;
    }

    public String toString() {
        return this.a;
    }

    public /* synthetic */ mu2(String str, boolean z, int i, d50 d50Var) {
        this(str, (i & 2) != 0 ? true : z);
    }
}
