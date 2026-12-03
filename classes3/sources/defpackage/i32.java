package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class i32 implements Closeable {
    public static final b Companion = new b(null);
    private Reader reader;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends Reader {
        public final xn a;
        public final Charset b;
        public boolean c;
        public Reader d;

        public a(xn xnVar, Charset charset) {
            xnVar.getClass();
            charset.getClass();
            this.a = xnVar;
            this.b = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            j03 j03Var;
            this.c = true;
            Reader reader = this.d;
            if (reader == null) {
                j03Var = null;
            } else {
                reader.close();
                j03Var = j03.a;
            }
            if (j03Var == null) {
                this.a.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            cArr.getClass();
            if (this.c) {
                uq0.a("Stream closed");
                return 0;
            }
            Reader inputStreamReader = this.d;
            if (inputStreamReader == null) {
                inputStreamReader = new InputStreamReader(this.a.M0(), l23.J(this.a, this.b));
                this.d = inputStreamReader;
            }
            return inputStreamReader.read(cArr, i, i2);
        }
    }

    public static final i32 create(xn xnVar, nd1 nd1Var, long j) {
        return Companion.a(xnVar, nd1Var, j);
    }

    public final Charset b() {
        nd1 nd1VarContentType = contentType();
        Charset charsetC = nd1VarContentType == null ? null : nd1VarContentType.c(zs.b);
        return charsetC == null ? zs.b : charsetC;
    }

    public final InputStream byteStream() {
        return source().M0();
    }

    public final uo byteString() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            uq0.a(vz0.h("Cannot buffer entire body for content length: ", Long.valueOf(jContentLength)));
            return null;
        }
        xn xnVarSource = source();
        try {
            uo uoVarO0 = xnVarSource.o0();
            fu.a(xnVarSource, (Throwable) null);
            int iB = uoVarO0.B();
            if (jContentLength == -1 || jContentLength == iB) {
                return uoVarO0;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + iB + ") disagree");
        } finally {
        }
    }

    public final byte[] bytes() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            uq0.a(vz0.h("Cannot buffer entire body for content length: ", Long.valueOf(jContentLength)));
            return null;
        }
        xn xnVarSource = source();
        try {
            byte[] bArrI = xnVarSource.I();
            fu.a(xnVarSource, (Throwable) null);
            int length = bArrI.length;
            if (jContentLength == -1 || jContentLength == length) {
                return bArrI;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + length + ") disagree");
        } finally {
        }
    }

    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader != null) {
            return reader;
        }
        a aVar = new a(source(), b());
        this.reader = aVar;
        return aVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        l23.m(source());
    }

    public abstract long contentLength();

    public abstract nd1 contentType();

    public abstract xn source();

    public final String string() {
        xn xnVarSource = source();
        try {
            String strK0 = xnVarSource.k0(l23.J(xnVarSource, b()));
            fu.a(xnVarSource, (Throwable) null);
            return strK0;
        } finally {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a extends i32 {
            public final /* synthetic */ nd1 d;
            public final /* synthetic */ long e;
            public final /* synthetic */ xn f;

            public a(nd1 nd1Var, long j, xn xnVar) {
                this.d = nd1Var;
                this.e = j;
                this.f = xnVar;
            }

            @Override // defpackage.i32
            public long contentLength() {
                return this.e;
            }

            @Override // defpackage.i32
            public nd1 contentType() {
                return this.d;
            }

            @Override // defpackage.i32
            public xn source() {
                return this.f;
            }
        }

        public /* synthetic */ b(d50 d50Var) {
            this();
        }

        public static /* synthetic */ i32 i(b bVar, byte[] bArr, nd1 nd1Var, int i, Object obj) {
            if ((i & 1) != 0) {
                nd1Var = null;
            }
            return bVar.h(bArr, nd1Var);
        }

        public final i32 a(xn xnVar, nd1 nd1Var, long j) {
            xnVar.getClass();
            return new a(nd1Var, j, xnVar);
        }

        public final i32 b(uo uoVar, nd1 nd1Var) {
            uoVar.getClass();
            return a(new pn().i0(uoVar), nd1Var, uoVar.B());
        }

        public final i32 c(nd1 nd1Var, long j, xn xnVar) {
            xnVar.getClass();
            return a(xnVar, nd1Var, j);
        }

        public final i32 d(nd1 nd1Var, uo uoVar) {
            uoVar.getClass();
            return b(uoVar, nd1Var);
        }

        public final i32 e(nd1 nd1Var, String str) {
            str.getClass();
            return g(str, nd1Var);
        }

        public final i32 f(nd1 nd1Var, byte[] bArr) {
            bArr.getClass();
            return h(bArr, nd1Var);
        }

        public final i32 g(String str, nd1 nd1Var) {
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
            pn pnVarI0 = new pn().I0(str, charset);
            return a(pnVarI0, nd1Var, pnVarI0.size());
        }

        public final i32 h(byte[] bArr, nd1 nd1Var) {
            bArr.getClass();
            return a(new pn().write(bArr), nd1Var, bArr.length);
        }

        public b() {
        }
    }

    public static final i32 create(uo uoVar, nd1 nd1Var) {
        return Companion.b(uoVar, nd1Var);
    }

    public static final i32 create(nd1 nd1Var, long j, xn xnVar) {
        return Companion.c(nd1Var, j, xnVar);
    }

    public static final i32 create(nd1 nd1Var, uo uoVar) {
        return Companion.d(nd1Var, uoVar);
    }

    public static final i32 create(nd1 nd1Var, String str) {
        return Companion.e(nd1Var, str);
    }

    public static final i32 create(nd1 nd1Var, byte[] bArr) {
        return Companion.f(nd1Var, bArr);
    }

    public static final i32 create(String str, nd1 nd1Var) {
        return Companion.g(str, nd1Var);
    }

    public static final i32 create(byte[] bArr, nd1 nd1Var) {
        return Companion.h(bArr, nd1Var);
    }
}
