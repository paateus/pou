package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public enum bn1 {
    UNSET(0),
    TRUE(1),
    FALSE(2);

    public final int a;

    bn1(int i) {
        this.a = i;
    }

    public static bn1 e(Boolean bool) {
        return bool == null ? UNSET : bool.booleanValue() ? TRUE : FALSE;
    }

    public int f() {
        return this.a;
    }
}
