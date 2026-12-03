package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hm2 implements jt2 {
    public final String a;
    public final Object[] b;

    public hm2(String str, Object[] objArr) {
        this.a = str;
        this.b = objArr;
    }

    public static void c(it2 it2Var, int i, Object obj) {
        if (obj == null) {
            it2Var.s0(i);
            return;
        }
        if (obj instanceof byte[]) {
            it2Var.b0(i, (byte[]) obj);
            return;
        }
        if (obj instanceof Float) {
            it2Var.H(i, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            it2Var.H(i, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Long) {
            it2Var.V(i, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof Integer) {
            it2Var.V(i, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Short) {
            it2Var.V(i, ((Short) obj).shortValue());
            return;
        }
        if (obj instanceof Byte) {
            it2Var.V(i, ((Byte) obj).byteValue());
            return;
        }
        if (obj instanceof String) {
            it2Var.z(i, (String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            it2Var.V(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
            return;
        }
        throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: null, byte[], float, double, long, int, short, byte, string");
    }

    public static void d(it2 it2Var, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i = 0;
        while (i < length) {
            Object obj = objArr[i];
            i++;
            c(it2Var, i, obj);
        }
    }

    @Override // defpackage.jt2
    public String a() {
        return this.a;
    }

    @Override // defpackage.jt2
    public void b(it2 it2Var) {
        d(it2Var, this.b);
    }

    public hm2(String str) {
        this(str, null);
    }
}
