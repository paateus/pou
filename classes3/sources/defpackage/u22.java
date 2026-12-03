package defpackage;

import java.io.File;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class u22 {
    public static final a Companion = new a(null);

    public static final u22 create(uo uoVar, nd1 nd1Var) {
        return Companion.a(uoVar, nd1Var);
    }

    public abstract long contentLength();

    public abstract nd1 contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(wn wnVar);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: u22$a$a, reason: collision with other inner class name */
        public static final class C0019a extends u22 {
            public final /* synthetic */ nd1 c;
            public final /* synthetic */ File d;

            public C0019a(nd1 nd1Var, File file) {
                this.c = nd1Var;
                this.d = file;
            }

            @Override // defpackage.u22
            public long contentLength() {
                return this.d.length();
            }

            @Override // defpackage.u22
            public nd1 contentType() {
                return this.c;
            }

            @Override // defpackage.u22
            public void writeTo(wn wnVar) {
                wnVar.getClass();
                cp2 cp2VarJ = bm1.j(this.d);
                try {
                    wnVar.R(cp2VarJ);
                    fu.a(cp2VarJ, (Throwable) null);
                } finally {
                }
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class b extends u22 {
            public final /* synthetic */ nd1 c;
            public final /* synthetic */ uo d;

            public b(nd1 nd1Var, uo uoVar) {
                this.c = nd1Var;
                this.d = uoVar;
            }

            @Override // defpackage.u22
            public long contentLength() {
                return this.d.B();
            }

            @Override // defpackage.u22
            public nd1 contentType() {
                return this.c;
            }

            @Override // defpackage.u22
            public void writeTo(wn wnVar) {
                wnVar.getClass();
                wnVar.i0(this.d);
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class c extends u22 {
            public final /* synthetic */ nd1 c;
            public final /* synthetic */ int d;
            public final /* synthetic */ byte[] e;
            public final /* synthetic */ int f;

            public c(nd1 nd1Var, int i, byte[] bArr, int i2) {
                this.c = nd1Var;
                this.d = i;
                this.e = bArr;
                this.f = i2;
            }

            @Override // defpackage.u22
            public long contentLength() {
                return this.d;
            }

            @Override // defpackage.u22
            public nd1 contentType() {
                return this.c;
            }

            @Override // defpackage.u22
            public void writeTo(wn wnVar) {
                wnVar.getClass();
                wnVar.write(this.e, this.f, this.d);
            }
        }

        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public static /* synthetic */ u22 n(a aVar, nd1 nd1Var, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                i = 0;
            }
            if ((i3 & 8) != 0) {
                i2 = bArr.length;
            }
            return aVar.g(nd1Var, bArr, i, i2);
        }

        public static /* synthetic */ u22 o(a aVar, byte[] bArr, nd1 nd1Var, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                nd1Var = null;
            }
            if ((i3 & 2) != 0) {
                i = 0;
            }
            if ((i3 & 4) != 0) {
                i2 = bArr.length;
            }
            return aVar.m(bArr, nd1Var, i, i2);
        }

        public final u22 a(uo uoVar, nd1 nd1Var) {
            uoVar.getClass();
            return new b(nd1Var, uoVar);
        }

        public final u22 b(nd1 nd1Var, uo uoVar) {
            uoVar.getClass();
            return a(uoVar, nd1Var);
        }

        public final u22 c(nd1 nd1Var, File file) {
            file.getClass();
            return h(file, nd1Var);
        }

        public final u22 d(nd1 nd1Var, String str) {
            str.getClass();
            return i(str, nd1Var);
        }

        public final u22 e(nd1 nd1Var, byte[] bArr) {
            bArr.getClass();
            return n(this, nd1Var, bArr, 0, 0, 12, null);
        }

        public final u22 f(nd1 nd1Var, byte[] bArr, int i) {
            bArr.getClass();
            return n(this, nd1Var, bArr, i, 0, 8, null);
        }

        public final u22 g(nd1 nd1Var, byte[] bArr, int i, int i2) {
            bArr.getClass();
            return m(bArr, nd1Var, i, i2);
        }

        public final u22 h(File file, nd1 nd1Var) {
            file.getClass();
            return new C0019a(nd1Var, file);
        }

        public final u22 i(String str, nd1 nd1Var) {
            str.getClass();
            Charset charset = zs.b;
            if (nd1Var != null) {
                Charset charsetD = nd1.d(nd1Var, null, 1, null);
                if (charsetD == null) {
                    nd1Var = nd1.e.b(nd1Var + "; charset=utf-8");
                } else {
                    charset = charsetD;
                }
            }
            byte[] bytes = str.getBytes(charset);
            bytes.getClass();
            return m(bytes, nd1Var, 0, bytes.length);
        }

        public final u22 j(byte[] bArr) {
            bArr.getClass();
            return o(this, bArr, null, 0, 0, 7, null);
        }

        public final u22 k(byte[] bArr, nd1 nd1Var) {
            bArr.getClass();
            return o(this, bArr, nd1Var, 0, 0, 6, null);
        }

        public final u22 l(byte[] bArr, nd1 nd1Var, int i) {
            bArr.getClass();
            return o(this, bArr, nd1Var, i, 0, 4, null);
        }

        public final u22 m(byte[] bArr, nd1 nd1Var, int i, int i2) {
            bArr.getClass();
            l23.l(bArr.length, i, i2);
            return new c(nd1Var, i2, bArr, i);
        }

        public a() {
        }
    }

    public static final u22 create(nd1 nd1Var, uo uoVar) {
        return Companion.b(nd1Var, uoVar);
    }

    public static final u22 create(nd1 nd1Var, File file) {
        return Companion.c(nd1Var, file);
    }

    public static final u22 create(nd1 nd1Var, String str) {
        return Companion.d(nd1Var, str);
    }

    public static final u22 create(nd1 nd1Var, byte[] bArr) {
        return Companion.e(nd1Var, bArr);
    }

    public static final u22 create(nd1 nd1Var, byte[] bArr, int i) {
        return Companion.f(nd1Var, bArr, i);
    }

    public static final u22 create(nd1 nd1Var, byte[] bArr, int i, int i2) {
        return Companion.g(nd1Var, bArr, i, i2);
    }

    public static final u22 create(File file, nd1 nd1Var) {
        return Companion.h(file, nd1Var);
    }

    public static final u22 create(String str, nd1 nd1Var) {
        return Companion.i(str, nd1Var);
    }

    public static final u22 create(byte[] bArr) {
        return Companion.j(bArr);
    }

    public static final u22 create(byte[] bArr, nd1 nd1Var) {
        return Companion.k(bArr, nd1Var);
    }

    public static final u22 create(byte[] bArr, nd1 nd1Var, int i) {
        return Companion.l(bArr, nd1Var, i);
    }

    public static final u22 create(byte[] bArr, nd1 nd1Var, int i, int i2) {
        return Companion.m(bArr, nd1Var, i, i2);
    }
}
