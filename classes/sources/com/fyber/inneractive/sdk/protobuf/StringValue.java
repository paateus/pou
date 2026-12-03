package com.fyber.inneractive.sdk.protobuf;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.pg3;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class StringValue extends z0 implements e2 {
    private static final StringValue DEFAULT_INSTANCE;
    private static volatile m2 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private String value_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        StringValue stringValue = new StringValue();
        DEFAULT_INSTANCE = stringValue;
        z0.registerDefaultInstance(StringValue.class, stringValue);
    }

    private StringValue() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = getDefaultInstance().getValue();
    }

    public static StringValue getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static g3 newBuilder() {
        return (g3) DEFAULT_INSTANCE.createBuilder();
    }

    public static StringValue of(String str) {
        g3 g3VarNewBuilder = newBuilder();
        g3VarNewBuilder.c();
        ((StringValue) g3VarNewBuilder.b).setValue(str);
        return (StringValue) g3VarNewBuilder.a();
    }

    public static StringValue parseDelimitedFrom(InputStream inputStream) {
        return (StringValue) z0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static StringValue parseFrom(ByteBuffer byteBuffer) {
        return (StringValue) z0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static m2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(String str) {
        str.getClass();
        this.value_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValueBytes(s sVar) {
        sVar.getClass();
        b.checkByteStringIsUtf8(sVar);
        this.value_ = sVar.f();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.z0
    public final Object dynamicMethod(y0 y0Var, Object obj, Object obj2) {
        m2 u0Var;
        switch (f3.a[y0Var.ordinal()]) {
            case 1:
                return new StringValue();
            case 2:
                return new g3();
            case 3:
                return z0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0208", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                m2 m2Var = PARSER;
                if (m2Var != null) {
                    return m2Var;
                }
                synchronized (StringValue.class) {
                    try {
                        u0Var = PARSER;
                        if (u0Var == null) {
                            u0Var = new u0();
                            PARSER = u0Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return u0Var;
            case 6:
                return (byte) 1;
            default:
                pg3.a();
            case 7:
                return null;
        }
    }

    public String getValue() {
        return this.value_;
    }

    public s getValueBytes() {
        return s.a(this.value_);
    }

    public static g3 newBuilder(StringValue stringValue) {
        return (g3) DEFAULT_INSTANCE.createBuilder(stringValue);
    }

    public static StringValue parseDelimitedFrom(InputStream inputStream, h0 h0Var) {
        return (StringValue) z0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h0Var);
    }

    public static StringValue parseFrom(ByteBuffer byteBuffer, h0 h0Var) {
        return (StringValue) z0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h0Var);
    }

    public static StringValue parseFrom(s sVar) {
        return (StringValue) z0.parseFrom(DEFAULT_INSTANCE, sVar);
    }

    public static StringValue parseFrom(s sVar, h0 h0Var) {
        return (StringValue) z0.parseFrom(DEFAULT_INSTANCE, sVar, h0Var);
    }

    public static StringValue parseFrom(byte[] bArr) {
        return (StringValue) z0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static StringValue parseFrom(byte[] bArr, h0 h0Var) {
        return (StringValue) z0.parseFrom(DEFAULT_INSTANCE, bArr, h0Var);
    }

    public static StringValue parseFrom(InputStream inputStream) {
        return (StringValue) z0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static StringValue parseFrom(InputStream inputStream, h0 h0Var) {
        return (StringValue) z0.parseFrom(DEFAULT_INSTANCE, inputStream, h0Var);
    }

    public static StringValue parseFrom(w wVar) {
        return (StringValue) z0.parseFrom(DEFAULT_INSTANCE, wVar);
    }

    public static StringValue parseFrom(w wVar, h0 h0Var) {
        return (StringValue) z0.parseFrom(DEFAULT_INSTANCE, wVar, h0Var);
    }
}
