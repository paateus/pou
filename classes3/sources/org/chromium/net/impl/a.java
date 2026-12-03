package org.chromium.net.impl;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.util.Base64;
import defpackage.c33;
import defpackage.kn;
import defpackage.x23;
import java.io.File;
import java.net.IDN;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;
import org.chromium.net.CronetEngine;
import org.chromium.net.ICronetEngineBuilder;
import org.chromium.net.ProxyOptions;
import org.chromium.net.impl.b;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class a extends ICronetEngineBuilder {
    public static final Pattern p = Pattern.compile("^[0-9\\.]*$");
    public static int q = x23.b();
    public final org.chromium.net.impl.b a;
    public final Context b;
    public final List c = new ArrayList();
    public final List d = new ArrayList();
    public boolean e;
    public String f;
    public String g;
    public boolean h;
    public boolean i;
    public boolean j;
    public EnumC0011a k;
    public long l;
    public String m;
    public boolean n;
    public c33 o;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: org.chromium.net.impl.a$a, reason: collision with other inner class name */
    public enum EnumC0011a {
        DISABLED(0, false),
        DISK(1, true),
        DISK_NO_HTTP(1, false),
        MEMORY(2, true);

        public final int a;
        public final boolean b;

        EnumC0011a(int i, boolean z) {
            this.b = z;
            this.a = i;
        }

        public static EnumC0011a e(int i) {
            if (i == 0) {
                return DISABLED;
            }
            if (i == 1) {
                return MEMORY;
            }
            if (i == 2) {
                return DISK_NO_HTTP;
            }
            if (i == 3) {
                return DISK;
            }
            kn.a("Unknown public builder cache mode");
            return null;
        }

        public int f() {
            return this.a;
        }

        public int i() {
            int iOrdinal = ordinal();
            if (iOrdinal == 0) {
                return 0;
            }
            if (iOrdinal == 1) {
                return 3;
            }
            if (iOrdinal == 2) {
                return 2;
            }
            if (iOrdinal == 3) {
                return 1;
            }
            kn.a("Unknown internal builder cache mode");
            return 0;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b {
        public final String a;
        public final byte[][] b;
        public final boolean c;
        public final Date d;

        public b(String str, byte[][] bArr, boolean z, Date date) {
            this.a = str;
            this.b = bArr;
            this.c = z;
            this.d = date;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class c {
        public final String a;
        public final int b;
        public final int c;

        public c(String str, int i, int i2) {
            this.a = str;
            this.b = i;
            this.c = i2;
        }
    }

    public a(Context context, b.c cVar) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.a = org.chromium.net.impl.c.a(applicationContext, cVar);
        try {
            i(true);
            e(true);
            d(false);
            f(0, 0L);
            g(false);
            h(true);
            o(jUptimeMillis, true, cVar);
        } catch (Throwable th) {
            o(jUptimeMillis, false, cVar);
            throw th;
        }
    }

    public static String B(String str) {
        if (p.matcher(str).matches()) {
            m80.a("Hostname ", str, " is illegal. A hostname should not consist of digits and/or dots only.");
            return null;
        }
        if (str.length() > 255) {
            m80.a("Hostname ", str, " is too long. The name of the host does not comply with RFC 1122 and RFC 1123.");
            return null;
        }
        try {
            return IDN.toASCII(str, 2);
        } catch (IllegalArgumentException unused) {
            m80.a("Hostname ", str, " is illegal. The name of the host does not comply with RFC 1122 and RFC 1123.");
            return null;
        }
    }

    public b.a A() {
        return new b.a(r(), m(), z(), s(), n(), c(), q(), k(), p(), 0, getLogCronetInitializationRef());
    }

    public a a(String str, Set set, boolean z, Date date) {
        Objects.requireNonNull(str, "The hostname cannot be null.");
        Objects.requireNonNull(set, "The set of SHA256 pins cannot be null.");
        Objects.requireNonNull(date, "The pin expiration date cannot be null.");
        String strB = B(str);
        HashMap map = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            byte[] bArr = (byte[]) it.next();
            if (bArr == null || bArr.length != 32) {
                kn.a("Public key pin is invalid");
                return null;
            }
            map.put(Base64.encodeToString(bArr, 0), bArr);
        }
        this.d.add(new b(strB, (byte[][]) map.values().toArray(new byte[map.size()][]), z, date));
        return this;
    }

    public a b(String str, int i, int i2) {
        if (str.contains("/")) {
            kn.a("Illegal QUIC Hint Host: ".concat(str));
            return null;
        }
        this.c.add(new c(str, i, i2));
        return this;
    }

    public boolean c() {
        return this.j;
    }

    public a d(boolean z) {
        this.j = z;
        return this;
    }

    public a e(boolean z) {
        this.i = z;
        return this;
    }

    public a f(int i, long j) {
        EnumC0011a enumC0011aE = EnumC0011a.e(i);
        if (enumC0011aE.f() == 1 && z() == null) {
            kn.a("Storage path must be set");
            return null;
        }
        this.k = enumC0011aE;
        this.l = j;
        return this;
    }

    public a g(boolean z) {
        this.n = z;
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public String getDefaultUserAgent() {
        return z13.b(this.b);
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public abstract long getLogCronetInitializationRef();

    @Override // org.chromium.net.ICronetEngineBuilder
    public Set getSupportedConfigOptions() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return Collections.unmodifiableSet(hashSet);
    }

    public a h(boolean z) {
        this.e = z;
        return this;
    }

    public a i(boolean z) {
        this.h = z;
        return this;
    }

    public String k() {
        return this.m;
    }

    public Context l() {
        return this.b;
    }

    public String m() {
        return this.f;
    }

    public boolean n() {
        return this.i;
    }

    public final void o(long j, boolean z, b.c cVar) {
        if (q >= 30) {
            return;
        }
        b.C0012b c0012b = new b.C0012b();
        c0012b.e = Boolean.FALSE;
        try {
            c0012b.b = b.C0012b.a.IMPL;
            c0012b.h = Process.myUid();
            c0012b.g = new b.e(ImplVersion.getCronetVersion());
            c0012b.d = cVar;
            c0012b.f = new b.e(x23.a());
            c0012b.a = getLogCronetInitializationRef();
            c0012b.e = Boolean.valueOf(z);
        } finally {
            c0012b.c = (int) (SystemClock.uptimeMillis() - j);
            this.a.b(c0012b);
        }
    }

    public boolean p() {
        return this.n;
    }

    public int q() {
        return this.k.i();
    }

    public boolean r() {
        return this.e;
    }

    public boolean s() {
        return this.h;
    }

    public a t(String str) {
        this.m = str;
        return this;
    }

    public a v(ProxyOptions proxyOptions) {
        if (proxyOptions != null) {
            this.o = new c33(proxyOptions);
        }
        return this;
    }

    public a w(String str) {
        if (new File(str).isDirectory()) {
            this.g = str;
            return this;
        }
        kn.a("Storage path must be set to existing directory");
        return null;
    }

    public a y(String str) {
        this.f = str;
        return this;
    }

    public String z() {
        return this.g;
    }

    public a j(boolean z) {
        return this;
    }

    public a u(CronetEngine.Builder.LibraryLoader libraryLoader) {
        return this;
    }

    public a x(int i) {
        return this;
    }
}
