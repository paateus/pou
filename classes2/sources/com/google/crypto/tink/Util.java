package com.google.crypto.tink;

import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.proto.KeysetInfo;
import com.google.crypto.tink.proto.OutputPrefixType;
import defpackage.av3;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class Util {
    public static final Charset a = Charset.forName("UTF-8");

    private Util() {
    }

    public static KeysetInfo.KeyInfo a(Keyset.Key key) {
        return (KeysetInfo.KeyInfo) KeysetInfo.KeyInfo.Y().E(key.Y().Z()).D(key.b0()).C(key.a0()).B(key.Z()).build();
    }

    public static KeysetInfo b(Keyset keyset) {
        KeysetInfo.Builder builderC = KeysetInfo.Y().C(keyset.b0());
        Iterator it = keyset.a0().iterator();
        while (it.hasNext()) {
            builderC.B(a((Keyset.Key) it.next()));
        }
        return (KeysetInfo) builderC.build();
    }

    public static byte[] c(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static void d(Keyset.Key key) throws GeneralSecurityException {
        if (!key.c0()) {
            throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(key.Z())));
        }
        if (key.a0() == OutputPrefixType.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(key.Z())));
        }
        if (key.b0() == KeyStatusType.UNKNOWN_STATUS) {
            throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(key.Z())));
        }
    }

    public static void e(Keyset keyset) throws GeneralSecurityException {
        int iB0 = keyset.b0();
        int i = 0;
        boolean z = false;
        boolean z2 = true;
        for (Keyset.Key key : keyset.a0()) {
            if (key.b0() == KeyStatusType.ENABLED) {
                d(key);
                if (key.Z() == iB0) {
                    if (z) {
                        av3.a("keyset contains multiple primary keys");
                        return;
                    }
                    z = true;
                }
                if (key.Y().Y() != KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC) {
                    z2 = false;
                }
                i++;
            }
        }
        if (i == 0) {
            av3.a("keyset must contain at least one ENABLED key");
        } else {
            if (z || z2) {
                return;
            }
            av3.a("keyset doesn't contain a valid primary key");
        }
    }
}
