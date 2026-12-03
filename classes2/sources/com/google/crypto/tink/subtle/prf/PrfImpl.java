package com.google.crypto.tink.subtle.prf;

import com.google.crypto.tink.prf.Prf;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public class PrfImpl implements Prf {
    public final StreamingPrf a;

    public PrfImpl(StreamingPrf streamingPrf) {
        this.a = streamingPrf;
    }

    public static byte[] b(InputStream inputStream, int i) throws GeneralSecurityException, IOException {
        try {
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = inputStream.read(bArr, i2, i - i2);
                if (i3 <= 0) {
                    throw new GeneralSecurityException("Provided StreamingPrf terminated before providing requested number of bytes.");
                }
                i2 += i3;
            }
            return bArr;
        } catch (IOException e) {
            throw new GeneralSecurityException(e);
        }
    }

    public static PrfImpl c(StreamingPrf streamingPrf) {
        return new PrfImpl(streamingPrf);
    }

    @Override // com.google.crypto.tink.prf.Prf
    public byte[] a(byte[] bArr, int i) throws GeneralSecurityException {
        if (bArr == null) {
            av3.a("Invalid input provided.");
            return null;
        }
        if (i > 0) {
            return b(this.a.a(bArr), i);
        }
        av3.a("Invalid outputLength specified.");
        return null;
    }
}
