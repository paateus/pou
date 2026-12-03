package com.google.crypto.tink;

import com.google.crypto.tink.internal.JsonParser;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.subtle.Base64;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class JsonKeysetReader implements KeysetReader {
    public static final Charset c = Charset.forName("UTF-8");
    public final InputStream a;
    public boolean b = false;

    public JsonKeysetReader(InputStream inputStream) {
        this.a = inputStream;
    }

    public static int a(JsonElement jsonElement) throws IOException {
        if (!jsonElement.w()) {
            uq0.a("invalid key id: not a JSON primitive");
            return 0;
        }
        if (!jsonElement.k().D()) {
            uq0.a("invalid key id: not a JSON number");
            return 0;
        }
        try {
            long jA = JsonParser.a(jsonElement.k().q());
            if (jA <= 4294967295L && jA >= -2147483648L) {
                return (int) jA;
            }
            uq0.a("invalid key id");
            return 0;
        } catch (NumberFormatException e) {
            throw new IOException(e);
        }
    }

    public static KeyData.KeyMaterialType b(String str) {
        str.getClass();
        switch (str) {
            case "REMOTE":
                return KeyData.KeyMaterialType.REMOTE;
            case "SYMMETRIC":
                return KeyData.KeyMaterialType.SYMMETRIC;
            case "ASYMMETRIC_PRIVATE":
                return KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE;
            case "ASYMMETRIC_PUBLIC":
                return KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC;
            default:
                throw new JsonParseException("unknown key material type: ".concat(str));
        }
    }

    public static OutputPrefixType c(String str) {
        str.getClass();
        switch (str) {
            case "LEGACY":
                return OutputPrefixType.LEGACY;
            case "RAW":
                return OutputPrefixType.RAW;
            case "TINK":
                return OutputPrefixType.TINK;
            case "CRUNCHY":
                return OutputPrefixType.CRUNCHY;
            default:
                throw new JsonParseException("unknown output prefix type: ".concat(str));
        }
    }

    public static KeyStatusType d(String str) {
        str.getClass();
        switch (str) {
            case "ENABLED":
                return KeyStatusType.ENABLED;
            case "DESTROYED":
                return KeyStatusType.DESTROYED;
            case "DISABLED":
                return KeyStatusType.DISABLED;
            default:
                throw new JsonParseException("unknown status: ".concat(str));
        }
    }

    public static JsonKeysetReader h(String str) {
        return new JsonKeysetReader(new ByteArrayInputStream(str.getBytes(c)));
    }

    public final KeyData e(JsonObject jsonObject) {
        if (jsonObject.I("typeUrl") && jsonObject.I("value") && jsonObject.I("keyMaterialType")) {
            return (KeyData) KeyData.b0().C(jsonObject.E("typeUrl").r()).D(ByteString.q(this.b ? Base64.i(jsonObject.E("value").r()) : Base64.a(jsonObject.E("value").r()))).B(b(jsonObject.E("keyMaterialType").r())).build();
        }
        throw new JsonParseException("invalid keyData");
    }

    public final Keyset.Key f(JsonObject jsonObject) {
        if (!jsonObject.I("keyData") || !jsonObject.I("status") || !jsonObject.I("keyId") || !jsonObject.I("outputPrefixType")) {
            throw new JsonParseException("invalid key");
        }
        JsonElement jsonElementE = jsonObject.E("keyData");
        if (jsonElementE.v()) {
            return (Keyset.Key) Keyset.Key.d0().F(d(jsonObject.E("status").r())).D(a(jsonObject.E("keyId"))).E(c(jsonObject.E("outputPrefixType").r())).C(e(jsonElementE.i())).build();
        }
        throw new JsonParseException("invalid key: keyData must be an object");
    }

    public final Keyset g(JsonObject jsonObject) {
        if (!jsonObject.I("key")) {
            throw new JsonParseException("invalid keyset: no key");
        }
        JsonElement jsonElementE = jsonObject.E("key");
        if (!jsonElementE.s()) {
            throw new JsonParseException("invalid keyset: key must be an array");
        }
        JsonArray jsonArrayH = jsonElementE.h();
        if (jsonArrayH.size() == 0) {
            throw new JsonParseException("invalid keyset: key is empty");
        }
        Keyset.Builder builderC0 = Keyset.c0();
        if (jsonObject.I("primaryKeyId")) {
            builderC0.E(a(jsonObject.E("primaryKeyId")));
        }
        for (int i = 0; i < jsonArrayH.size(); i++) {
            builderC0.B(f(jsonArrayH.B(i).i()));
        }
        return (Keyset) builderC0.build();
    }

    @Override // com.google.crypto.tink.KeysetReader
    public Keyset read() throws IOException {
        try {
            try {
                return g(JsonParser.c(new String(Util.c(this.a), c)).i());
            } finally {
                InputStream inputStream = this.a;
                if (inputStream != null) {
                    inputStream.close();
                }
            }
        } catch (JsonParseException | IllegalStateException e) {
            throw new IOException(e);
        }
    }
}
