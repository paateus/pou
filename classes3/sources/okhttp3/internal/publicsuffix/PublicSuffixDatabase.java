package okhttp3.internal.publicsuffix;

import defpackage.bm1;
import defpackage.ds1;
import defpackage.l23;
import defpackage.t72;
import defpackage.vq0;
import defpackage.xn;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class PublicSuffixDatabase {
    public static final a e = new a(null);
    public static final byte[] f = {42};
    public static final List g = sv.e("*");
    public static final PublicSuffixDatabase h = new PublicSuffixDatabase();
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final CountDownLatch b = new CountDownLatch(1);
    public byte[] c;
    public byte[] d;

    public final List b(List list) throws InterruptedException {
        String str;
        String str2;
        String strB;
        if (this.a.get() || !this.a.compareAndSet(false, true)) {
            try {
                this.b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            e();
        }
        if (this.c == null) {
            t72.a("Unable to load publicsuffixes.gz resource from the classpath.");
            return null;
        }
        int size = list.size();
        byte[][] bArr = new byte[size][];
        for (int i = 0; i < size; i++) {
            String str3 = (String) list.get(i);
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            byte[] bytes = str3.getBytes(charset);
            bytes.getClass();
            bArr[i] = bytes;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                str = null;
                break;
            }
            int i3 = i2 + 1;
            a aVar = e;
            byte[] bArr2 = this.c;
            if (bArr2 == null) {
                vz0.l("publicSuffixListBytes");
                bArr2 = null;
            }
            String strB2 = aVar.b(bArr2, bArr, i2);
            if (strB2 != null) {
                str = strB2;
                break;
            }
            i2 = i3;
        }
        if (size > 1) {
            byte[][] bArr3 = (byte[][]) bArr.clone();
            int length = bArr3.length - 1;
            int i4 = 0;
            while (i4 < length) {
                int i5 = i4 + 1;
                bArr3[i4] = f;
                a aVar2 = e;
                byte[] bArr4 = this.c;
                if (bArr4 == null) {
                    vz0.l("publicSuffixListBytes");
                    bArr4 = null;
                }
                String strB3 = aVar2.b(bArr4, bArr3, i4);
                if (strB3 != null) {
                    str2 = strB3;
                    break;
                }
                i4 = i5;
            }
            str2 = null;
        } else {
            str2 = null;
        }
        if (str2 != null) {
            int i6 = size - 1;
            int i7 = 0;
            while (i7 < i6) {
                int i8 = i7 + 1;
                a aVar3 = e;
                byte[] bArr5 = this.d;
                if (bArr5 == null) {
                    vz0.l("publicSuffixExceptionListBytes");
                    bArr5 = null;
                }
                strB = aVar3.b(bArr5, bArr, i7);
                if (strB != null) {
                    break;
                }
                i7 = i8;
            }
            strB = null;
        } else {
            strB = null;
        }
        if (strB != null) {
            return es2.E0(vz0.h("!", strB), new char[]{'.'}, false, 0, 6, (Object) null);
        }
        if (str == null && str2 == null) {
            return g;
        }
        List listE0 = str == null ? null : es2.E0(str, new char[]{'.'}, false, 0, 6, (Object) null);
        if (listE0 == null) {
            listE0 = tv.l();
        }
        List listE02 = str2 != null ? es2.E0(str2, new char[]{'.'}, false, 0, 6, (Object) null) : null;
        if (listE02 == null) {
            listE02 = tv.l();
        }
        return listE0.size() > listE02.size() ? listE0 : listE02;
    }

    public final String c(String str) throws InterruptedException {
        int size;
        int size2;
        str.getClass();
        String unicode = IDN.toUnicode(str);
        unicode.getClass();
        List listF = f(unicode);
        List listB = b(listF);
        if (listF.size() == listB.size() && ((String) listB.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listB.get(0)).charAt(0) == '!') {
            size = listF.size();
            size2 = listB.size();
        } else {
            size = listF.size();
            size2 = listB.size() + 1;
        }
        return x82.n(x82.j(bw.M(f(str)), size - size2), ".", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (nm0) null, 62, (Object) null);
    }

    public final void d() {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream == null) {
            return;
        }
        xn xnVarD = bm1.d(new vq0(bm1.k(resourceAsStream)));
        try {
            byte[] bArrU0 = xnVarD.u0(xnVarD.readInt());
            byte[] bArrU02 = xnVarD.u0(xnVarD.readInt());
            j03 j03Var = j03.a;
            fu.a(xnVarD, (Throwable) null);
            synchronized (this) {
                bArrU0.getClass();
                this.c = bArrU0;
                bArrU02.getClass();
                this.d = bArrU02;
            }
            this.b.countDown();
        } finally {
        }
    }

    public final void e() {
        boolean z = false;
        while (true) {
            try {
                try {
                    d();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e2) {
                    ds1.a.g().k("Failed to read public suffix list", 5, e2);
                    if (!z) {
                        return;
                    }
                }
            } finally {
                if (z) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public final List f(String str) {
        List listE0 = es2.E0(str, new char[]{'.'}, false, 0, 6, (Object) null);
        return vz0.a(bw.e0(listE0), "") ? bw.S(listE0, 1) : listE0;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final String b(byte[] bArr, byte[][] bArr2, int i) {
            int i2;
            int iD;
            boolean z;
            int iD2;
            int length = bArr.length;
            int i3 = 0;
            while (i3 < length) {
                int i4 = (i3 + length) / 2;
                while (i4 > -1 && bArr[i4] != 10) {
                    i4--;
                }
                int i5 = i4 + 1;
                int i6 = 1;
                while (true) {
                    i2 = i5 + i6;
                    if (bArr[i2] == 10) {
                        break;
                    }
                    i6++;
                }
                int i7 = i2 - i5;
                int i8 = i;
                boolean z2 = false;
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    if (z2) {
                        iD = 46;
                        z = false;
                    } else {
                        boolean z3 = z2;
                        iD = l23.d(bArr2[i8][i9], 255);
                        z = z3;
                    }
                    iD2 = iD - l23.d(bArr[i5 + i10], 255);
                    if (iD2 != 0) {
                        break;
                    }
                    i10++;
                    i9++;
                    if (i10 == i7) {
                        break;
                    }
                    if (bArr2[i8].length != i9) {
                        z2 = z;
                    } else {
                        if (i8 == bArr2.length - 1) {
                            break;
                        }
                        i8++;
                        z2 = true;
                        i9 = -1;
                    }
                }
                if (iD2 >= 0) {
                    if (iD2 <= 0) {
                        int i11 = i7 - i10;
                        int length2 = bArr2[i8].length - i9;
                        int length3 = bArr2.length;
                        for (int i12 = i8 + 1; i12 < length3; i12++) {
                            length2 += bArr2[i12].length;
                        }
                        if (length2 >= i11) {
                            if (length2 <= i11) {
                                Charset charset = StandardCharsets.UTF_8;
                                charset.getClass();
                                return new String(bArr, i5, i7, charset);
                            }
                        }
                    }
                    i3 = i2 + 1;
                }
                length = i4;
            }
            return null;
        }

        public final PublicSuffixDatabase c() {
            return PublicSuffixDatabase.h;
        }

        public a() {
        }
    }
}
