package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class j42 implements jt2, it2 {
    public static final TreeMap i = new TreeMap();
    public volatile String a;
    public final long[] b;
    public final double[] c;
    public final String[] d;
    public final byte[][] e;
    public final int[] f;
    public final int g;
    public int h;

    public j42(int i2) {
        this.g = i2;
        int i3 = i2 + 1;
        this.f = new int[i3];
        this.b = new long[i3];
        this.c = new double[i3];
        this.d = new String[i3];
        this.e = new byte[i3][];
    }

    public static j42 c(String str, int i2) {
        TreeMap treeMap = i;
        synchronized (treeMap) {
            try {
                Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i2));
                if (entryCeilingEntry == null) {
                    j42 j42Var = new j42(i2);
                    j42Var.d(str, i2);
                    return j42Var;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                j42 j42Var2 = (j42) entryCeilingEntry.getValue();
                j42Var2.d(str, i2);
                return j42Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void e() {
        TreeMap treeMap = i;
        if (treeMap.size() <= 15) {
            return;
        }
        int size = treeMap.size() - 10;
        Iterator it = treeMap.descendingKeySet().iterator();
        while (true) {
            int i2 = size - 1;
            if (size <= 0) {
                return;
            }
            it.next();
            it.remove();
            size = i2;
        }
    }

    @Override // defpackage.it2
    public void H(int i2, double d) {
        this.f[i2] = 3;
        this.c[i2] = d;
    }

    @Override // defpackage.it2
    public void V(int i2, long j) {
        this.f[i2] = 2;
        this.b[i2] = j;
    }

    @Override // defpackage.jt2
    public String a() {
        return this.a;
    }

    @Override // defpackage.jt2
    public void b(it2 it2Var) {
        for (int i2 = 1; i2 <= this.h; i2++) {
            int i3 = this.f[i2];
            if (i3 == 1) {
                it2Var.s0(i2);
            } else if (i3 == 2) {
                it2Var.V(i2, this.b[i2]);
            } else if (i3 == 3) {
                it2Var.H(i2, this.c[i2]);
            } else if (i3 == 4) {
                it2Var.z(i2, this.d[i2]);
            } else if (i3 == 5) {
                it2Var.b0(i2, this.e[i2]);
            }
        }
    }

    @Override // defpackage.it2
    public void b0(int i2, byte[] bArr) {
        this.f[i2] = 5;
        this.e[i2] = bArr;
    }

    public void d(String str, int i2) {
        this.a = str;
        this.h = i2;
    }

    public void f() {
        TreeMap treeMap = i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.g), this);
            e();
        }
    }

    @Override // defpackage.it2
    public void s0(int i2) {
        this.f[i2] = 1;
    }

    @Override // defpackage.it2
    public void z(int i2, String str) {
        this.f[i2] = 4;
        this.d[i2] = str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
