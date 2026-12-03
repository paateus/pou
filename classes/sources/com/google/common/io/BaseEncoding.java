package com.google.common.io;

import com.google.common.base.Ascii;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import defpackage.pk;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class BaseEncoding {
    public static final BaseEncoding a = new Base64Encoding("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
    public static final BaseEncoding b = new Base64Encoding("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
    public static final BaseEncoding c = new StandardBaseEncoding("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
    public static final BaseEncoding d = new StandardBaseEncoding("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
    public static final BaseEncoding e = new Base16Encoding("base16()", "0123456789ABCDEF");

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.io.BaseEncoding$1, reason: invalid class name */
    class AnonymousClass1 extends ByteSink {
        public final /* synthetic */ CharSink a;
        public final /* synthetic */ BaseEncoding b;

        @Override // com.google.common.io.ByteSink
        public OutputStream a() {
            return this.b.k(this.a.a());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.io.BaseEncoding$2, reason: invalid class name */
    class AnonymousClass2 extends ByteSource {
        public final /* synthetic */ CharSource a;
        public final /* synthetic */ BaseEncoding b;

        @Override // com.google.common.io.ByteSource
        public InputStream a() {
            return this.b.g(this.a.a());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class DecodingException extends IOException {
        public DecodingException(String str) {
            super(str);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SeparatedBaseEncoding extends BaseEncoding {
        public final BaseEncoding f;
        public final String g;
        public final int h;

        public SeparatedBaseEncoding(BaseEncoding baseEncoding, String str, int i) {
            this.f = (BaseEncoding) Preconditions.r(baseEncoding);
            this.g = (String) Preconditions.r(str);
            this.h = i;
            Preconditions.g(i > 0, "Cannot add a separator after every %s chars", i);
        }

        @Override // com.google.common.io.BaseEncoding
        public int f(byte[] bArr, CharSequence charSequence) {
            StringBuilder sb = new StringBuilder(charSequence.length());
            for (int i = 0; i < charSequence.length(); i++) {
                char cCharAt = charSequence.charAt(i);
                if (this.g.indexOf(cCharAt) < 0) {
                    sb.append(cCharAt);
                }
            }
            return this.f.f(bArr, sb);
        }

        @Override // com.google.common.io.BaseEncoding
        public InputStream g(Reader reader) {
            return this.f.g(BaseEncoding.m(reader, this.g));
        }

        @Override // com.google.common.io.BaseEncoding
        public void j(Appendable appendable, byte[] bArr, int i, int i2) {
            this.f.j(BaseEncoding.r(appendable, this.g, this.h), bArr, i, i2);
        }

        @Override // com.google.common.io.BaseEncoding
        public OutputStream k(Writer writer) {
            return this.f.k(BaseEncoding.s(writer, this.g, this.h));
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding n() {
            return this.f.n().u(this.g, this.h);
        }

        @Override // com.google.common.io.BaseEncoding
        public int o(int i) {
            return this.f.o(i);
        }

        @Override // com.google.common.io.BaseEncoding
        public int p(int i) {
            int iP = this.f.p(i);
            return iP + (this.g.length() * IntMath.d(Math.max(0, iP - 1), this.h, RoundingMode.FLOOR));
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding q() {
            return this.f.q().u(this.g, this.h);
        }

        @Override // com.google.common.io.BaseEncoding
        public CharSequence t(CharSequence charSequence) {
            return this.f.t(charSequence);
        }

        public String toString() {
            return this.f + ".withSeparator(\"" + this.g + "\", " + this.h + ")";
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding u(String str, int i) {
            throw new UnsupportedOperationException("Already have a separator");
        }
    }

    public static BaseEncoding a() {
        return e;
    }

    public static BaseEncoding b() {
        return a;
    }

    public static BaseEncoding c() {
        return b;
    }

    public static byte[] l(byte[] bArr, int i) {
        if (i == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return bArr2;
    }

    public static Reader m(final Reader reader, final String str) {
        Preconditions.r(reader);
        Preconditions.r(str);
        return new Reader() { // from class: com.google.common.io.BaseEncoding.3
            @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                reader.close();
            }

            @Override // java.io.Reader
            public int read() throws IOException {
                int i;
                do {
                    i = reader.read();
                    if (i == -1) {
                        break;
                    }
                } while (str.indexOf((char) i) >= 0);
                return i;
            }

            @Override // java.io.Reader
            public int read(char[] cArr, int i, int i2) {
                throw new UnsupportedOperationException();
            }
        };
    }

    public static Appendable r(Appendable appendable, String str, int i) {
        Preconditions.r(appendable);
        Preconditions.r(str);
        Preconditions.d(i > 0);
        return new Appendable(i, appendable, str) { // from class: com.google.common.io.BaseEncoding.4
            public int a;
            public final /* synthetic */ int b;
            public final /* synthetic */ Appendable c;
            public final /* synthetic */ String d;

            {
                this.b = i;
                this.c = appendable;
                this.d = str;
                this.a = i;
            }

            @Override // java.lang.Appendable
            public Appendable append(char c2) throws IOException {
                if (this.a == 0) {
                    this.c.append(this.d);
                    this.a = this.b;
                }
                this.c.append(c2);
                this.a--;
                return this;
            }

            @Override // java.lang.Appendable
            public Appendable append(CharSequence charSequence, int i2, int i3) {
                throw new UnsupportedOperationException();
            }

            @Override // java.lang.Appendable
            public Appendable append(CharSequence charSequence) {
                throw new UnsupportedOperationException();
            }
        };
    }

    public static Writer s(final Writer writer, String str, int i) {
        final Appendable appendableR = r(writer, str, i);
        return new Writer() { // from class: com.google.common.io.BaseEncoding.5
            @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                writer.close();
            }

            @Override // java.io.Writer, java.io.Flushable
            public void flush() throws IOException {
                writer.flush();
            }

            @Override // java.io.Writer
            public void write(int i2) throws IOException {
                appendableR.append((char) i2);
            }

            @Override // java.io.Writer
            public void write(char[] cArr, int i2, int i3) {
                throw new UnsupportedOperationException();
            }
        };
    }

    public final byte[] d(CharSequence charSequence) {
        try {
            return e(charSequence);
        } catch (DecodingException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final byte[] e(CharSequence charSequence) {
        CharSequence charSequenceT = t(charSequence);
        byte[] bArr = new byte[o(charSequenceT.length())];
        return l(bArr, f(bArr, charSequenceT));
    }

    public abstract int f(byte[] bArr, CharSequence charSequence);

    public abstract InputStream g(Reader reader);

    public String h(byte[] bArr) {
        return i(bArr, 0, bArr.length);
    }

    public final String i(byte[] bArr, int i, int i2) {
        Preconditions.w(i, i + i2, bArr.length);
        StringBuilder sb = new StringBuilder(p(i2));
        try {
            j(sb, bArr, i, i2);
            return sb.toString();
        } catch (IOException e2) {
            mn.a(e2);
            return null;
        }
    }

    public abstract void j(Appendable appendable, byte[] bArr, int i, int i2);

    public abstract OutputStream k(Writer writer);

    public abstract BaseEncoding n();

    public abstract int o(int i);

    public abstract int p(int i);

    public abstract BaseEncoding q();

    public CharSequence t(CharSequence charSequence) {
        return (CharSequence) Preconditions.r(charSequence);
    }

    public abstract BaseEncoding u(String str, int i);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Base64Encoding extends StandardBaseEncoding {
        public Base64Encoding(Alphabet alphabet, Character ch) {
            super(alphabet, ch);
            Preconditions.d(alphabet.b.length == 64);
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding, com.google.common.io.BaseEncoding
        public int f(byte[] bArr, CharSequence charSequence) throws DecodingException {
            Preconditions.r(bArr);
            CharSequence charSequenceT = t(charSequence);
            int i = 0;
            if (!this.f.h(charSequenceT.length())) {
                pk.a("Invalid input length ", charSequenceT.length());
                return 0;
            }
            int i2 = 0;
            while (i < charSequenceT.length()) {
                int i3 = i + 2;
                int iC = (this.f.c(charSequenceT.charAt(i)) << 18) | (this.f.c(charSequenceT.charAt(i + 1)) << 12);
                int i4 = i2 + 1;
                bArr[i2] = (byte) (iC >>> 16);
                if (i3 < charSequenceT.length()) {
                    int i5 = i + 3;
                    int iC2 = iC | (this.f.c(charSequenceT.charAt(i3)) << 6);
                    int i6 = i2 + 2;
                    bArr[i4] = (byte) ((iC2 >>> 8) & 255);
                    if (i5 < charSequenceT.length()) {
                        i += 4;
                        i2 += 3;
                        bArr[i6] = (byte) ((iC2 | this.f.c(charSequenceT.charAt(i5))) & 255);
                    } else {
                        i2 = i6;
                        i = i5;
                    }
                } else {
                    i2 = i4;
                    i = i3;
                }
            }
            return i2;
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding, com.google.common.io.BaseEncoding
        public void j(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
            Preconditions.r(appendable);
            int i3 = i + i2;
            Preconditions.w(i, i3, bArr.length);
            while (i2 >= 3) {
                int i4 = i + 2;
                int i5 = ((bArr[i + 1] & 255) << 8) | ((bArr[i] & 255) << 16);
                i += 3;
                int i6 = i5 | (bArr[i4] & 255);
                appendable.append(this.f.d(i6 >>> 18));
                appendable.append(this.f.d((i6 >>> 12) & 63));
                appendable.append(this.f.d((i6 >>> 6) & 63));
                appendable.append(this.f.d(i6 & 63));
                i2 -= 3;
            }
            if (i < i3) {
                v(appendable, bArr, i, i3 - i);
            }
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding
        public BaseEncoding w(Alphabet alphabet, Character ch) {
            return new Base64Encoding(alphabet, ch);
        }

        public Base64Encoding(String str, String str2, Character ch) {
            this(new Alphabet(str, str2.toCharArray()), ch);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class StandardBaseEncoding extends BaseEncoding {
        public final Alphabet f;
        public final Character g;
        public volatile BaseEncoding h;

        public StandardBaseEncoding(Alphabet alphabet, Character ch) {
            this.f = (Alphabet) Preconditions.r(alphabet);
            Preconditions.k(ch == null || !alphabet.j(ch.charValue()), "Padding character %s was already in alphabet", ch);
            this.g = ch;
        }

        public boolean equals(Object obj) {
            if (obj instanceof StandardBaseEncoding) {
                StandardBaseEncoding standardBaseEncoding = (StandardBaseEncoding) obj;
                if (this.f.equals(standardBaseEncoding.f) && Objects.equals(this.g, standardBaseEncoding.g)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.io.BaseEncoding
        public int f(byte[] bArr, CharSequence charSequence) throws DecodingException {
            Alphabet alphabet;
            Preconditions.r(bArr);
            CharSequence charSequenceT = t(charSequence);
            if (!this.f.h(charSequenceT.length())) {
                pk.a("Invalid input length ", charSequenceT.length());
                return 0;
            }
            int i = 0;
            int i2 = 0;
            while (i < charSequenceT.length()) {
                long jC = 0;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    alphabet = this.f;
                    if (i3 >= alphabet.e) {
                        break;
                    }
                    jC <<= alphabet.d;
                    if (i + i3 < charSequenceT.length()) {
                        jC |= this.f.c(charSequenceT.charAt(i4 + i));
                        i4++;
                    }
                    i3++;
                }
                int i5 = alphabet.f;
                int i6 = (i5 * 8) - (i4 * alphabet.d);
                int i7 = (i5 - 1) * 8;
                while (i7 >= i6) {
                    bArr[i2] = (byte) ((jC >>> i7) & 255);
                    i7 -= 8;
                    i2++;
                }
                i += this.f.e;
            }
            return i2;
        }

        @Override // com.google.common.io.BaseEncoding
        public InputStream g(final Reader reader) {
            Preconditions.r(reader);
            return new InputStream() { // from class: com.google.common.io.BaseEncoding.StandardBaseEncoding.2
                public int a = 0;
                public int b = 0;
                public int c = 0;
                public boolean d = false;

                @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    reader.close();
                }

                /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
                
                    defpackage.pk.a("Padding cannot start at index ", r4.c);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
                
                    return 0;
                 */
                @Override // java.io.InputStream
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public int read() throws IOException {
                    int i;
                    while (true) {
                        int i2 = reader.read();
                        if (i2 != -1) {
                            this.c++;
                            char c = (char) i2;
                            Character ch = StandardBaseEncoding.this.g;
                            if (ch != null && ch.charValue() == c) {
                                if (!this.d && ((i = this.c) == 1 || !StandardBaseEncoding.this.f.h(i - 1))) {
                                    break;
                                }
                                this.d = true;
                            } else {
                                if (this.d) {
                                    throw new DecodingException("Expected padding character but found '" + c + "' at index " + this.c);
                                }
                                int i3 = this.a;
                                Alphabet alphabet = StandardBaseEncoding.this.f;
                                int i4 = i3 << alphabet.d;
                                this.a = i4;
                                int iC = alphabet.c(c) | i4;
                                this.a = iC;
                                int i5 = this.b + StandardBaseEncoding.this.f.d;
                                this.b = i5;
                                if (i5 >= 8) {
                                    int i6 = i5 - 8;
                                    this.b = i6;
                                    return (iC >> i6) & 255;
                                }
                            }
                        } else {
                            if (this.d || StandardBaseEncoding.this.f.h(this.c)) {
                                return -1;
                            }
                            pk.a("Invalid input length ", this.c);
                            return 0;
                        }
                    }
                }

                @Override // java.io.InputStream
                public int read(byte[] bArr, int i, int i2) throws IOException {
                    int i3 = i2 + i;
                    Preconditions.w(i, i3, bArr.length);
                    int i4 = i;
                    while (i4 < i3) {
                        int i5 = read();
                        if (i5 == -1) {
                            int i6 = i4 - i;
                            if (i6 == 0) {
                                return -1;
                            }
                            return i6;
                        }
                        bArr[i4] = (byte) i5;
                        i4++;
                    }
                    return i4 - i;
                }
            };
        }

        public int hashCode() {
            return Objects.hashCode(this.g) ^ this.f.hashCode();
        }

        @Override // com.google.common.io.BaseEncoding
        public void j(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
            Preconditions.r(appendable);
            Preconditions.w(i, i + i2, bArr.length);
            int i3 = 0;
            while (i3 < i2) {
                v(appendable, bArr, i + i3, Math.min(this.f.f, i2 - i3));
                i3 += this.f.f;
            }
        }

        @Override // com.google.common.io.BaseEncoding
        public OutputStream k(final Writer writer) {
            Preconditions.r(writer);
            return new OutputStream() { // from class: com.google.common.io.BaseEncoding.StandardBaseEncoding.1
                public int a = 0;
                public int b = 0;
                public int c = 0;

                @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    int i = this.b;
                    if (i > 0) {
                        int i2 = this.a;
                        Alphabet alphabet = StandardBaseEncoding.this.f;
                        writer.write(alphabet.d((i2 << (alphabet.d - i)) & alphabet.c));
                        this.c++;
                        if (StandardBaseEncoding.this.g != null) {
                            while (true) {
                                int i3 = this.c;
                                StandardBaseEncoding standardBaseEncoding = StandardBaseEncoding.this;
                                if (i3 % standardBaseEncoding.f.e == 0) {
                                    break;
                                }
                                writer.write(standardBaseEncoding.g.charValue());
                                this.c++;
                            }
                        }
                    }
                    writer.close();
                }

                @Override // java.io.OutputStream, java.io.Flushable
                public void flush() throws IOException {
                    writer.flush();
                }

                @Override // java.io.OutputStream
                public void write(int i) throws IOException {
                    this.a = (i & 255) | (this.a << 8);
                    this.b += 8;
                    while (true) {
                        int i2 = this.b;
                        Alphabet alphabet = StandardBaseEncoding.this.f;
                        int i3 = alphabet.d;
                        if (i2 < i3) {
                            return;
                        }
                        writer.write(alphabet.d((this.a >> (i2 - i3)) & alphabet.c));
                        this.c++;
                        this.b -= StandardBaseEncoding.this.f.d;
                    }
                }
            };
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding n() {
            BaseEncoding baseEncodingW = this.h;
            if (baseEncodingW == null) {
                Alphabet alphabetI = this.f.i();
                baseEncodingW = alphabetI == this.f ? this : w(alphabetI, this.g);
                this.h = baseEncodingW;
            }
            return baseEncodingW;
        }

        @Override // com.google.common.io.BaseEncoding
        public int o(int i) {
            return (int) (((this.f.d * i) + 7) / 8);
        }

        @Override // com.google.common.io.BaseEncoding
        public int p(int i) {
            Alphabet alphabet = this.f;
            return alphabet.e * IntMath.d(i, alphabet.f, RoundingMode.CEILING);
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding q() {
            return this.g == null ? this : w(this.f, null);
        }

        @Override // com.google.common.io.BaseEncoding
        public CharSequence t(CharSequence charSequence) {
            Preconditions.r(charSequence);
            Character ch = this.g;
            if (ch == null) {
                return charSequence;
            }
            char cCharValue = ch.charValue();
            int length = charSequence.length() - 1;
            while (length >= 0 && charSequence.charAt(length) == cCharValue) {
                length--;
            }
            return charSequence.subSequence(0, length + 1);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("BaseEncoding.");
            sb.append(this.f);
            if (8 % this.f.d != 0) {
                if (this.g == null) {
                    sb.append(".omitPadding()");
                } else {
                    sb.append(".withPadChar('");
                    sb.append(this.g);
                    sb.append("')");
                }
            }
            return sb.toString();
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding u(String str, int i) {
            for (int i2 = 0; i2 < str.length(); i2++) {
                Preconditions.k(!this.f.j(str.charAt(i2)), "Separator (%s) cannot contain alphabet characters", str);
            }
            Character ch = this.g;
            if (ch != null) {
                Preconditions.k(str.indexOf(ch.charValue()) < 0, "Separator (%s) cannot contain padding character", str);
            }
            return new SeparatedBaseEncoding(this, str, i);
        }

        public void v(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
            Preconditions.r(appendable);
            Preconditions.w(i, i + i2, bArr.length);
            int i3 = 0;
            Preconditions.d(i2 <= this.f.f);
            long j = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                j = (j | (bArr[i + i4] & 255)) << 8;
            }
            int i5 = ((i2 + 1) * 8) - this.f.d;
            while (i3 < i2 * 8) {
                Alphabet alphabet = this.f;
                appendable.append(alphabet.d(((int) (j >>> (i5 - i3))) & alphabet.c));
                i3 += this.f.d;
            }
            if (this.g != null) {
                while (i3 < this.f.f * 8) {
                    appendable.append(this.g.charValue());
                    i3 += this.f.d;
                }
            }
        }

        public BaseEncoding w(Alphabet alphabet, Character ch) {
            return new StandardBaseEncoding(alphabet, ch);
        }

        public StandardBaseEncoding(String str, String str2, Character ch) {
            this(new Alphabet(str, str2.toCharArray()), ch);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Base16Encoding extends StandardBaseEncoding {
        public final char[] i;

        public Base16Encoding(Alphabet alphabet) {
            super(alphabet, null);
            this.i = new char[512];
            Preconditions.d(alphabet.b.length == 16);
            for (int i = 0; i < 256; i++) {
                this.i[i] = alphabet.d(i >>> 4);
                this.i[i | 256] = alphabet.d(i & 15);
            }
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding, com.google.common.io.BaseEncoding
        public int f(byte[] bArr, CharSequence charSequence) throws DecodingException {
            Preconditions.r(bArr);
            int i = 0;
            if (charSequence.length() % 2 == 1) {
                pk.a("Invalid input length ", charSequence.length());
                return 0;
            }
            int i2 = 0;
            while (i < charSequence.length()) {
                bArr[i2] = (byte) ((this.f.c(charSequence.charAt(i)) << 4) | this.f.c(charSequence.charAt(i + 1)));
                i += 2;
                i2++;
            }
            return i2;
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding, com.google.common.io.BaseEncoding
        public void j(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
            Preconditions.r(appendable);
            Preconditions.w(i, i + i2, bArr.length);
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = bArr[i + i3] & 255;
                appendable.append(this.i[i4]);
                appendable.append(this.i[i4 | 256]);
            }
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding
        public BaseEncoding w(Alphabet alphabet, Character ch) {
            return new Base16Encoding(alphabet);
        }

        public Base16Encoding(String str, String str2) {
            this(new Alphabet(str, str2.toCharArray()));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Alphabet {
        public final String a;
        public final char[] b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final byte[] g;
        public final boolean[] h;
        public final boolean i;

        public Alphabet(String str, char[] cArr, byte[] bArr, boolean z) {
            this.a = (String) Preconditions.r(str);
            this.b = (char[]) Preconditions.r(cArr);
            try {
                int iH = IntMath.h(cArr.length, RoundingMode.UNNECESSARY);
                this.d = iH;
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iH);
                int i = 1 << (3 - iNumberOfTrailingZeros);
                this.e = i;
                this.f = iH >> iNumberOfTrailingZeros;
                this.c = cArr.length - 1;
                this.g = bArr;
                boolean[] zArr = new boolean[i];
                for (int i2 = 0; i2 < this.f; i2++) {
                    zArr[IntMath.d(i2 * 8, this.d, RoundingMode.CEILING)] = true;
                }
                this.h = zArr;
                this.i = z;
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e);
            }
        }

        public static byte[] b(char[] cArr) {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i = 0; i < cArr.length; i++) {
                char c = cArr[i];
                boolean z = true;
                Preconditions.f(c < '\u0080', "Non-ASCII character: %s", c);
                if (bArr[c] != -1) {
                    z = false;
                }
                Preconditions.f(z, "Duplicate character: %s", c);
                bArr[c] = (byte) i;
            }
            return bArr;
        }

        public int c(char c) throws DecodingException {
            if (c > '\u007f') {
                throw new DecodingException("Unrecognized character: 0x" + Integer.toHexString(c));
            }
            byte b = this.g[c];
            if (b != -1) {
                return b;
            }
            if (c > ' ' && c != '\u007f') {
                throw new DecodingException("Unrecognized character: " + c);
            }
            throw new DecodingException("Unrecognized character: 0x" + Integer.toHexString(c));
        }

        public char d(int i) {
            return this.b[i];
        }

        public final boolean e() {
            for (char c : this.b) {
                if (Ascii.a(c)) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof Alphabet) {
                Alphabet alphabet = (Alphabet) obj;
                if (this.i == alphabet.i && Arrays.equals(this.b, alphabet.b)) {
                    return true;
                }
            }
            return false;
        }

        public final boolean f() {
            for (char c : this.b) {
                if (Ascii.b(c)) {
                    return true;
                }
            }
            return false;
        }

        public Alphabet g() {
            if (this.i) {
                return this;
            }
            byte[] bArr = this.g;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            int i = 65;
            while (true) {
                if (i > 90) {
                    return new Alphabet(this.a + ".ignoreCase()", this.b, bArrCopyOf, true);
                }
                int i2 = i | 32;
                byte[] bArr2 = this.g;
                byte b = bArr2[i];
                byte b2 = bArr2[i2];
                if (b == -1) {
                    bArrCopyOf[i] = b2;
                } else {
                    Preconditions.z(b2 == -1, "Can't ignoreCase() since '%s' and '%s' encode different values", (char) i, (char) i2);
                    bArrCopyOf[i2] = b;
                }
                i++;
            }
        }

        public boolean h(int i) {
            return this.h[i % this.e];
        }

        public int hashCode() {
            return Arrays.hashCode(this.b) + (this.i ? 1231 : 1237);
        }

        public Alphabet i() {
            if (!f()) {
                return this;
            }
            Preconditions.y(!e(), "Cannot call lowerCase() on a mixed-case alphabet");
            char[] cArr = new char[this.b.length];
            int i = 0;
            while (true) {
                char[] cArr2 = this.b;
                if (i >= cArr2.length) {
                    break;
                }
                cArr[i] = Ascii.c(cArr2[i]);
                i++;
            }
            Alphabet alphabet = new Alphabet(this.a + ".lowerCase()", cArr);
            return this.i ? alphabet.g() : alphabet;
        }

        public boolean j(char c) {
            byte[] bArr = this.g;
            return c < bArr.length && bArr[c] != -1;
        }

        public String toString() {
            return this.a;
        }

        public Alphabet(String str, char[] cArr) {
            this(str, cArr, b(cArr), false);
        }
    }
}
