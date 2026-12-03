package defpackage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class mg0 extends kg0 {
    public static final ByteBuffer d(int i, CharsetEncoder charsetEncoder) {
        charsetEncoder.getClass();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i * ((int) Math.ceil(charsetEncoder.maxBytesPerChar())));
        byteBufferAllocate.getClass();
        return byteBufferAllocate;
    }

    public static final void e(File file, Charset charset, nm0 nm0Var) {
        file.getClass();
        charset.getClass();
        nm0Var.getClass();
        dv2.c(new BufferedReader(new InputStreamReader(new FileInputStream(file), charset)), nm0Var);
    }

    public static final CharsetEncoder f(Charset charset) {
        charset.getClass();
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        return charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
    }

    public static final List g(File file, Charset charset) {
        file.getClass();
        charset.getClass();
        final ArrayList arrayList = new ArrayList();
        e(file, charset, new nm0() { // from class: lg0
            public final Object invoke(Object obj) {
                return mg0.i(arrayList, (String) obj);
            }
        });
        return arrayList;
    }

    public static /* synthetic */ List h(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = zs.b;
        }
        return g(file, charset);
    }

    public static final j03 i(ArrayList arrayList, String str) {
        str.getClass();
        arrayList.add(str);
        return j03.a;
    }

    public static final String j(File file, Charset charset) {
        file.getClass();
        charset.getClass();
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strE = dv2.e(inputStreamReader);
            fu.a(inputStreamReader, (Throwable) null);
            return strE;
        } finally {
        }
    }

    public static /* synthetic */ String k(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = zs.b;
        }
        return j(file, charset);
    }

    public static void l(File file, String str, Charset charset) {
        file.getClass();
        str.getClass();
        charset.getClass();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            n(fileOutputStream, str, charset);
            j03 j03Var = j03.a;
            fu.a(fileOutputStream, (Throwable) null);
        } finally {
        }
    }

    public static /* synthetic */ void m(File file, String str, Charset charset, int i, Object obj) {
        if ((i & 2) != 0) {
            charset = zs.b;
        }
        l(file, str, charset);
    }

    public static final void n(OutputStream outputStream, String str, Charset charset) throws IOException {
        outputStream.getClass();
        str.getClass();
        charset.getClass();
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            bytes.getClass();
            outputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderF = f(charset);
        CharBuffer charBufferAllocate = CharBuffer.allocate(8192);
        charsetEncoderF.getClass();
        ByteBuffer byteBufferD = d(8192, charsetEncoderF);
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int iMin = Math.min(8192 - i2, str.length() - i);
            int i3 = i + iMin;
            char[] cArrArray = charBufferAllocate.array();
            cArrArray.getClass();
            str.getChars(i, i3, cArrArray, i2);
            charBufferAllocate.limit(iMin + i2);
            i2 = 1;
            if (!charsetEncoderF.encode(charBufferAllocate, byteBufferD, i3 == str.length()).isUnderflow()) {
                t72.a("Check failed.");
                return;
            }
            outputStream.write(byteBufferD.array(), 0, byteBufferD.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i2 = 0;
            }
            charBufferAllocate.clear();
            byteBufferD.clear();
            i = i3;
        }
    }
}
