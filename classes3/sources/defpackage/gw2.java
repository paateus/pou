package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class gw2 {
    public long a;

    public gw2() {
        b();
    }

    public float a() {
        return (((System.nanoTime() - this.a) / 1000) * 1.0f) / 1000.0f;
    }

    public void b() {
        this.a = System.nanoTime();
    }
}
