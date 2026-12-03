package org.chromium.net.impl;

import java.time.Duration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class b {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a {
        public final boolean a;
        public final String b;
        public final String c;
        public final boolean d;
        public final boolean e;
        public final boolean f;
        public final int g;
        public final String h;
        public final boolean i;
        public final int j;
        public final long k;

        public a(boolean z, String str, String str2, boolean z2, boolean z3, boolean z4, int i, String str3, boolean z5, int i2, long j) {
            this.a = z;
            this.b = str;
            this.c = str2;
            this.d = z2;
            this.e = z3;
            this.f = z4;
            this.g = i;
            this.h = str3;
            this.i = z5;
            this.j = i2;
            this.k = j;
        }

        public long a() {
            return this.k;
        }

        public String b() {
            return this.h;
        }

        public int c() {
            return this.g;
        }

        public int d() {
            return this.j;
        }

        public boolean e() {
            return this.f;
        }

        public boolean f() {
            return this.e;
        }

        public boolean g() {
            return this.i;
        }

        public boolean h() {
            return this.a;
        }

        public boolean i() {
            return this.d;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: org.chromium.net.impl.b$b, reason: collision with other inner class name */
    public static final class C0012b {
        public long a;
        public a b;
        public int c = -1;
        public c d = c.CRONET_SOURCE_UNSPECIFIED;
        public Boolean e;
        public e f;
        public e g;
        public int h;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: org.chromium.net.impl.b$b$a */
        public enum a {
            API,
            IMPL
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum c {
        CRONET_SOURCE_UNSPECIFIED,
        CRONET_SOURCE_STATICALLY_LINKED,
        CRONET_SOURCE_PLAY_SERVICES,
        CRONET_SOURCE_FALLBACK,
        CRONET_SOURCE_PLATFORM,
        CRONET_SOURCE_FAKE
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class d {
        public final long A;
        public final long B;
        public final long a;
        public final long b;
        public final long c;
        public final long d;
        public final int e;
        public final Duration f;
        public final Duration g;
        public final String h;
        public final boolean i;
        public final boolean j;
        public final EnumC0013b k;
        public final int l;
        public final int m;
        public final int n;
        public final boolean o;
        public final boolean p;
        public final int q;
        public final int r;
        public final int s;
        public final int t;
        public final a u;
        public final boolean v;
        public final String w;
        public final c x;
        public final long y;
        public final long z;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public enum a {
            UNKNOWN,
            NETWORK,
            OTHER
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: org.chromium.net.impl.b$d$b, reason: collision with other inner class name */
        public enum EnumC0013b {
            SUCCEEDED,
            ERROR,
            CANCELLED
        }

        public d(long j, long j2, long j3, long j4, int i, Duration duration, Duration duration2, String str, boolean z, boolean z2, EnumC0013b enumC0013b, int i2, int i3, int i4, boolean z3, boolean z4, int i5, int i6, int i7, int i8, a aVar, boolean z5, String str2, c cVar, long j5, long j6, long j7, long j8) {
            this.a = j;
            this.b = j2;
            this.c = j3;
            this.d = j4;
            this.e = i;
            this.f = duration;
            this.g = duration2;
            this.h = str;
            this.i = z;
            this.j = z2;
            this.k = enumC0013b;
            this.l = i2;
            this.m = i3;
            this.n = i4;
            this.o = z3;
            this.p = z4;
            this.q = i5;
            this.r = i6;
            this.s = i7;
            this.t = i8;
            this.u = aVar;
            this.v = z5;
            this.w = str2;
            this.x = cVar;
            this.y = j5;
            this.z = j6;
            this.A = j7;
            this.B = j8;
        }

        public int A() {
            return this.q;
        }

        public boolean B() {
            return this.i;
        }

        public boolean a() {
            return this.j;
        }

        public int b() {
            return this.t;
        }

        public c c() {
            return this.x;
        }

        public String d() {
            return this.w;
        }

        public a e() {
            return this.u;
        }

        public boolean f() {
            return this.p;
        }

        public Duration g() {
            return this.f;
        }

        public boolean h() {
            return this.o;
        }

        public boolean i() {
            return this.v;
        }

        public String j() {
            return this.h;
        }

        public int k() {
            return this.r;
        }

        public int l() {
            return this.l;
        }

        public int m() {
            return this.n;
        }

        public int n() {
            return this.s;
        }

        public int o() {
            return this.m;
        }

        public long p() {
            return this.b;
        }

        public long q() {
            return this.a;
        }

        public long r() {
            return this.d;
        }

        public long s() {
            return this.c;
        }

        public int t() {
            return this.e;
        }

        public EnumC0013b u() {
            return this.k;
        }

        public long v() {
            return this.A;
        }

        public long w() {
            return this.y;
        }

        public long x() {
            return this.z;
        }

        public long y() {
            return this.B;
        }

        public Duration z() {
            return this.g;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class e {
        public final int a;
        public final int b;
        public final int c;
        public final int d;

        public e(String str) {
            String[] strArrSplit = str.split("\\.");
            this.a = Integer.parseInt(strArrSplit[0]);
            this.b = Integer.parseInt(strArrSplit[1]);
            this.c = Integer.parseInt(strArrSplit[2]);
            this.d = Integer.parseInt(strArrSplit[3]);
        }

        public int a() {
            return this.c;
        }

        public int b() {
            return this.a;
        }

        public int c() {
            return this.b;
        }

        public int d() {
            return this.d;
        }

        public String toString() {
            return this.a + "." + this.b + "." + this.c + "." + this.d;
        }
    }

    public abstract long a();

    public abstract void b(C0012b c0012b);

    public abstract void c(long j, a aVar, e eVar, c cVar);

    public abstract void d(long j, d dVar);
}
