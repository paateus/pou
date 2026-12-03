package defpackage;

import defpackage.en1;
import defpackage.i32;
import defpackage.pc0;
import defpackage.pu0;
import defpackage.u22;
import defpackage.uo;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class l23 {
    public static final byte[] a;
    public static final pu0 b = pu0.b.g(new String[0]);
    public static final i32 c;
    public static final u22 d;
    public static final en1 e;
    public static final TimeZone f;
    public static final i12 g;
    public static final boolean h;
    public static final String i;

    static {
        byte[] bArr = new byte[0];
        a = bArr;
        c = i32.b.i(i32.Companion, bArr, null, 1, null);
        d = u22.a.o(u22.Companion, bArr, null, 0, 0, 7, null);
        en1.a aVar = en1.d;
        uo.a aVar2 = uo.d;
        e = aVar.d(aVar2.b("efbbbf"), aVar2.b("feff"), aVar2.b("fffe"), aVar2.b("0000ffff"), aVar2.b("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        timeZone.getClass();
        f = timeZone;
        g = new i12("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        h = false;
        i = es2.x0(es2.w0(am1.class.getName(), "okhttp3."), "Client");
    }

    public static /* synthetic */ int A(String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = str.length();
        }
        return z(str, i2, i3);
    }

    public static final int B(String str, int i2, int i3) {
        str.getClass();
        int i4 = i3 - 1;
        if (i2 <= i4) {
            while (true) {
                int i5 = i4 - 1;
                char cCharAt = str.charAt(i4);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i4 + 1;
                }
                if (i4 == i2) {
                    break;
                }
                i4 = i5;
            }
        }
        return i2;
    }

    public static /* synthetic */ int C(String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = str.length();
        }
        return B(str, i2, i3);
    }

    public static final int D(String str, int i2) {
        str.getClass();
        int length = str.length();
        while (i2 < length) {
            int i3 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt != ' ' && cCharAt != '\t') {
                return i2;
            }
            i2 = i3;
        }
        return str.length();
    }

    public static final String[] E(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        strArr2.getClass();
        comparator.getClass();
        ArrayList arrayList = new ArrayList();
        int length = strArr.length;
        int i2 = 0;
        while (i2 < length) {
            String str = strArr[i2];
            i2++;
            int length2 = strArr2.length;
            int i3 = 0;
            while (true) {
                if (i3 < length2) {
                    String str2 = strArr2[i3];
                    i3++;
                    if (comparator.compare(str, str2) == 0) {
                        arrayList.add(str);
                        break;
                    }
                }
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        vo.a("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        return null;
    }

    public static final boolean F(eg0 eg0Var, File file) {
        eg0Var.getClass();
        file.getClass();
        jm2 jm2VarB = eg0Var.b(file);
        try {
            try {
                eg0Var.f(file);
                fu.a(jm2VarB, (Throwable) null);
                return true;
            } catch (IOException unused) {
                j03 j03Var = j03.a;
                fu.a(jm2VarB, (Throwable) null);
                eg0Var.f(file);
                return false;
            }
        } finally {
        }
    }

    public static final boolean G(Socket socket, xn xnVar) throws SocketException {
        socket.getClass();
        xnVar.getClass();
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !xnVar.K();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public static final boolean H(String str) {
        str.getClass();
        return as2.z(str, "Authorization", true) || as2.z(str, "Cookie", true) || as2.z(str, "Proxy-Authorization", true) || as2.z(str, "Set-Cookie", true);
    }

    public static final int I(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' > c2 || c2 >= 'G') {
            return -1;
        }
        return c2 - '7';
    }

    public static final Charset J(xn xnVar, Charset charset) {
        xnVar.getClass();
        charset.getClass();
        int iE0 = xnVar.E0(e);
        if (iE0 == -1) {
            return charset;
        }
        if (iE0 == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            charset2.getClass();
            return charset2;
        }
        if (iE0 == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            charset3.getClass();
            return charset3;
        }
        if (iE0 == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            charset4.getClass();
            return charset4;
        }
        if (iE0 == 3) {
            return zs.a.a();
        }
        if (iE0 == 4) {
            return zs.a.b();
        }
        cl3.a();
        return null;
    }

    public static final int K(xn xnVar) {
        xnVar.getClass();
        return d(xnVar.readByte(), 255) | (d(xnVar.readByte(), 255) << 16) | (d(xnVar.readByte(), 255) << 8);
    }

    public static final int L(pn pnVar, byte b2) throws EOFException {
        pnVar.getClass();
        int i2 = 0;
        while (!pnVar.K() && pnVar.m(0L) == b2) {
            i2++;
            pnVar.readByte();
        }
        return i2;
    }

    public static final boolean M(cp2 cp2Var, int i2, TimeUnit timeUnit) {
        cp2Var.getClass();
        timeUnit.getClass();
        long jNanoTime = System.nanoTime();
        long jC = cp2Var.timeout().e() ? cp2Var.timeout().c() - jNanoTime : Long.MAX_VALUE;
        cp2Var.timeout().d(Math.min(jC, timeUnit.toNanos(i2)) + jNanoTime);
        try {
            pn pnVar = new pn();
            while (cp2Var.read(pnVar, 8192L) != -1) {
                pnVar.c();
            }
            if (jC == Long.MAX_VALUE) {
                cp2Var.timeout().a();
                return true;
            }
            cp2Var.timeout().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                cp2Var.timeout().a();
                return false;
            }
            cp2Var.timeout().d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                cp2Var.timeout().a();
            } else {
                cp2Var.timeout().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final ThreadFactory N(final String str, final boolean z) {
        str.getClass();
        return new ThreadFactory() { // from class: k23
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return l23.O(str, z, runnable);
            }
        };
    }

    public static final Thread O(String str, boolean z, Runnable runnable) {
        str.getClass();
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(z);
        return thread;
    }

    public static final List P(pu0 pu0Var) {
        pu0Var.getClass();
        qz0 qz0VarN = h02.n(0, pu0Var.size());
        ArrayList arrayList = new ArrayList(uv.w(qz0VarN, 10));
        nz0 it = qz0VarN.iterator();
        while (it.hasNext()) {
            int iNextInt = it.nextInt();
            arrayList.add(new ou0(pu0Var.d(iNextInt), pu0Var.g(iNextInt)));
        }
        return arrayList;
    }

    public static final pu0 Q(List list) {
        list.getClass();
        pu0.a aVar = new pu0.a();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ou0 ou0Var = (ou0) it.next();
            aVar.c(ou0Var.a().E(), ou0Var.b().E());
        }
        return aVar.d();
    }

    public static final String R(ex0 ex0Var, boolean z) {
        String strH;
        ex0Var.getClass();
        if (es2.R(ex0Var.h(), ":", false, 2, (Object) null)) {
            strH = "[" + ex0Var.h() + ']';
        } else {
            strH = ex0Var.h();
        }
        if (!z && ex0Var.l() == ex0.k.c(ex0Var.p())) {
            return strH;
        }
        return strH + ':' + ex0Var.l();
    }

    public static /* synthetic */ String S(ex0 ex0Var, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        return R(ex0Var, z);
    }

    public static final List T(List list) {
        list.getClass();
        List listUnmodifiableList = Collections.unmodifiableList(bw.x0(list));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final Map U(Map map) {
        map.getClass();
        if (map.isEmpty()) {
            return dc1.i();
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        mapUnmodifiableMap.getClass();
        return mapUnmodifiableMap;
    }

    public static final long V(String str, long j) {
        str.getClass();
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j;
        }
    }

    public static final int W(String str, int i2) {
        Long lValueOf;
        if (str == null) {
            lValueOf = null;
        } else {
            try {
                lValueOf = Long.valueOf(Long.parseLong(str));
            } catch (NumberFormatException unused) {
            }
        }
        if (lValueOf == null) {
            return i2;
        }
        long jLongValue = lValueOf.longValue();
        if (jLongValue > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (jLongValue < 0) {
            return 0;
        }
        return (int) jLongValue;
    }

    public static final String X(String str, int i2, int i3) {
        str.getClass();
        int iZ = z(str, i2, i3);
        return str.substring(iZ, B(str, iZ, i3));
    }

    public static /* synthetic */ String Y(String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = str.length();
        }
        return X(str, i2, i3);
    }

    public static final Throwable Z(Exception exc, List list) {
        exc.getClass();
        list.getClass();
        if (list.size() > 1) {
            System.out.println(list);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xc0.a(exc, (Exception) it.next());
        }
        return exc;
    }

    public static final void a0(wn wnVar, int i2) {
        wnVar.getClass();
        wnVar.writeByte((i2 >>> 16) & 255);
        wnVar.writeByte((i2 >>> 8) & 255);
        wnVar.writeByte(i2 & 255);
    }

    public static final void c(List list, Object obj) {
        list.getClass();
        if (list.contains(obj)) {
            return;
        }
        list.add(obj);
    }

    public static final int d(byte b2, int i2) {
        return b2 & i2;
    }

    public static final int e(short s, int i2) {
        return s & i2;
    }

    public static final long f(int i2, long j) {
        return i2 & j;
    }

    public static final pc0.c g(final pc0 pc0Var) {
        pc0Var.getClass();
        return new pc0.c() { // from class: j23
            @Override // pc0.c
            public final pc0 a(gp gpVar) {
                return l23.h(pc0Var, gpVar);
            }
        };
    }

    public static final pc0 h(pc0 pc0Var, gp gpVar) {
        pc0Var.getClass();
        gpVar.getClass();
        return pc0Var;
    }

    public static final boolean i(String str) {
        str.getClass();
        return g.e(str);
    }

    public static final boolean j(ex0 ex0Var, ex0 ex0Var2) {
        ex0Var.getClass();
        ex0Var2.getClass();
        return vz0.a(ex0Var.h(), ex0Var2.h()) && ex0Var.l() == ex0Var2.l() && vz0.a(ex0Var.p(), ex0Var2.p());
    }

    public static final int k(String str, long j, TimeUnit timeUnit) {
        str.getClass();
        if (j < 0) {
            zl1.a(vz0.h(str, " < 0"));
            return 0;
        }
        if (timeUnit == null) {
            t72.a("unit == null");
            return 0;
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            i23.a(vz0.h(str, " too large."));
            return 0;
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        i23.a(vz0.h(str, " too small."));
        return 0;
    }

    public static final void l(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void m(Closeable closeable) throws IOException {
        closeable.getClass();
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void n(Socket socket) throws IOException {
        socket.getClass();
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (!vz0.a(e3.getMessage(), "bio == null")) {
                throw e3;
            }
        } catch (Exception unused) {
        }
    }

    public static final String[] o(String[] strArr, String str) {
        strArr.getClass();
        str.getClass();
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length + 1);
        strArr2[oj.M(strArr2)] = str;
        return strArr2;
    }

    public static final int p(String str, char c2, int i2, int i3) {
        str.getClass();
        while (i2 < i3) {
            int i4 = i2 + 1;
            if (str.charAt(i2) == c2) {
                return i2;
            }
            i2 = i4;
        }
        return i3;
    }

    public static final int q(String str, String str2, int i2, int i3) {
        str.getClass();
        str2.getClass();
        while (i2 < i3) {
            int i4 = i2 + 1;
            if (es2.Q(str2, str.charAt(i2), false, 2, (Object) null)) {
                return i2;
            }
            i2 = i4;
        }
        return i3;
    }

    public static /* synthetic */ int r(String str, char c2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = str.length();
        }
        return p(str, c2, i2, i3);
    }

    public static final boolean s(cp2 cp2Var, int i2, TimeUnit timeUnit) {
        cp2Var.getClass();
        timeUnit.getClass();
        try {
            return M(cp2Var, i2, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String t(String str, Object... objArr) {
        str.getClass();
        objArr.getClass();
        jr2 jr2Var = jr2.a;
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final boolean u(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        comparator.getClass();
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            int length = strArr.length;
            int i2 = 0;
            while (i2 < length) {
                String str = strArr[i2];
                i2++;
                Iterator itA = cj.a(strArr2);
                while (itA.hasNext()) {
                    if (comparator.compare(str, (String) itA.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long v(h32 h32Var) {
        h32Var.getClass();
        String strA = h32Var.l().a("Content-Length");
        if (strA == null) {
            return -1L;
        }
        return V(strA, -1L);
    }

    public static final List w(Object... objArr) {
        objArr.getClass();
        Object[] objArr2 = (Object[]) objArr.clone();
        List listUnmodifiableList = Collections.unmodifiableList(tv.o(Arrays.copyOf(objArr2, objArr2.length)));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final int x(String[] strArr, String str, Comparator comparator) {
        strArr.getClass();
        str.getClass();
        comparator.getClass();
        int length = strArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (comparator.compare(strArr[i2], str) == 0) {
                return i2;
            }
        }
        return -1;
    }

    public static final int y(String str) {
        str.getClass();
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (vz0.b(cCharAt, 31) <= 0 || vz0.b(cCharAt, 127) >= 0) {
                return i2;
            }
            i2 = i3;
        }
        return -1;
    }

    public static final int z(String str, int i2, int i3) {
        str.getClass();
        while (i2 < i3) {
            int i4 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i2;
            }
            i2 = i4;
        }
        return i3;
    }
}
