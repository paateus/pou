package com.google.crypto.tink.shaded.protobuf;

import com.unity3d.services.core.fid.Constants;
import defpackage.nk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
final class ManifestSchemaFactory implements SchemaFactory {
    public static final MessageInfoFactory b = new MessageInfoFactory() { // from class: com.google.crypto.tink.shaded.protobuf.ManifestSchemaFactory.1
        @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
        public MessageInfo a(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
        public boolean b(Class cls) {
            return false;
        }
    };
    public final MessageInfoFactory a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.ManifestSchemaFactory$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ProtoSyntax.values().length];
            a = iArr;
            try {
                iArr[ProtoSyntax.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class CompositeMessageInfoFactory implements MessageInfoFactory {
        public MessageInfoFactory[] a;

        public CompositeMessageInfoFactory(MessageInfoFactory... messageInfoFactoryArr) {
            this.a = messageInfoFactoryArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
        public MessageInfo a(Class cls) {
            for (MessageInfoFactory messageInfoFactory : this.a) {
                if (messageInfoFactory.b(cls)) {
                    return messageInfoFactory.a(cls);
                }
            }
            nk.a("No factory is available for message type: ".concat(cls.getName()));
            return null;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
        public boolean b(Class cls) {
            for (MessageInfoFactory messageInfoFactory : this.a) {
                if (messageInfoFactory.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public ManifestSchemaFactory(MessageInfoFactory messageInfoFactory) {
        this.a = (MessageInfoFactory) Internal.b(messageInfoFactory, "messageInfoFactory");
    }

    public static boolean b(MessageInfo messageInfo) {
        return AnonymousClass2.a[messageInfo.getSyntax().ordinal()] != 1;
    }

    public static MessageInfoFactory c() {
        return new CompositeMessageInfoFactory(GeneratedMessageInfoFactory.c(), d());
    }

    public static MessageInfoFactory d() {
        if (Protobuf.d) {
            return b;
        }
        try {
            return (MessageInfoFactory) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
        } catch (Exception unused) {
            return b;
        }
    }

    public static Schema e(Class cls, MessageInfo messageInfo) {
        if (f(cls)) {
            return MessageSchema.T(cls, messageInfo, NewInstanceSchemas.b(), ListFieldSchemas.b(), SchemaUtil.N(), b(messageInfo) ? ExtensionSchemas.b() : null, MapFieldSchemas.b());
        }
        NewInstanceSchema newInstanceSchemaA = NewInstanceSchemas.a();
        ExtensionSchema extensionSchemaA = null;
        ListFieldSchema listFieldSchemaA = ListFieldSchemas.a();
        UnknownFieldSchema unknownFieldSchemaM = SchemaUtil.M();
        if (b(messageInfo)) {
            extensionSchemaA = ExtensionSchemas.a();
        }
        return MessageSchema.T(cls, messageInfo, newInstanceSchemaA, listFieldSchemaA, unknownFieldSchemaM, extensionSchemaA, MapFieldSchemas.a());
    }

    public static boolean f(Class cls) {
        return Protobuf.d || GeneratedMessageLite.class.isAssignableFrom(cls);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.SchemaFactory
    public Schema a(Class cls) {
        SchemaUtil.J(cls);
        MessageInfo messageInfoA = this.a.a(cls);
        return messageInfoA.a() ? f(cls) ? MessageSetSchema.m(SchemaUtil.N(), ExtensionSchemas.b(), messageInfoA.b()) : MessageSetSchema.m(SchemaUtil.M(), ExtensionSchemas.a(), messageInfoA.b()) : e(cls, messageInfoA);
    }

    public ManifestSchemaFactory() {
        this(c());
    }
}
