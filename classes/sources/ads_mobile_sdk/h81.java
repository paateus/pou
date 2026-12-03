package ads_mobile_sdk;

import java.io.Closeable;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h81 implements Closeable {
    public final int a;
    public final String b;
    public final Map c;
    public final p53 d;
    public final o50 e;
    public final String f;

    public h81(int i, String str, Map map, p53 p53Var, o50 o50Var, String str2) {
        this.a = i;
        this.b = str;
        this.c = map;
        this.d = p53Var;
        this.e = o50Var;
        this.f = str2;
    }

    public final p53 a() {
        return this.d;
    }

    public final int b() {
        return this.a;
    }

    public final Map c() {
        return this.c;
    }

    public final String d() {
        return this.b;
    }

    public final String e() {
        return this.f;
    }

    public final boolean f() {
        int i = this.a;
        return 200 <= i && i < 300;
    }

    public /* synthetic */ h81(int i, String str, Map map, p53 p53Var, o50 o50Var, String str2, int i2) {
        this(i, str, map, p53Var, o50Var, str2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
