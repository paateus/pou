package com.google.crypto.tink;

import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.subtle.Base64;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Deprecated
/* loaded from: /content/classes2.dex */
public final class JsonKeysetWriter implements KeysetWriter {
    public static final Charset b = Charset.forName("UTF-8");
    public final OutputStream a;

    @Override // com.google.crypto.tink.KeysetWriter
    public void a(Keyset keyset) throws IOException {
        try {
            try {
                OutputStream outputStream = this.a;
                String string = d(keyset).toString();
                Charset charset = b;
                outputStream.write(string.getBytes(charset));
                this.a.write(System.lineSeparator().getBytes(charset));
            } catch (JsonParseException e) {
                throw new IOException(e);
            }
        } finally {
            this.a.close();
        }
    }

    public final JsonObject b(KeyData keyData) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.B("typeUrl", keyData.Z());
        jsonObject.B("value", Base64.e(keyData.a0().L()));
        jsonObject.B("keyMaterialType", keyData.Y().name());
        return jsonObject;
    }

    public final JsonObject c(Keyset.Key key) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.x("keyData", b(key.Y()));
        jsonObject.B("status", key.b0().name());
        jsonObject.z("keyId", Long.valueOf(e(key.Z())));
        jsonObject.B("outputPrefixType", key.a0().name());
        return jsonObject;
    }

    public final JsonObject d(Keyset keyset) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.z("primaryKeyId", Long.valueOf(e(keyset.b0())));
        JsonArray jsonArray = new JsonArray();
        Iterator it = keyset.a0().iterator();
        while (it.hasNext()) {
            jsonArray.x(c((Keyset.Key) it.next()));
        }
        jsonObject.x("key", jsonArray);
        return jsonObject;
    }

    public final long e(int i) {
        return i & 4294967295L;
    }
}
