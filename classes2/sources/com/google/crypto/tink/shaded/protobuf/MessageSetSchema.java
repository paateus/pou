package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.ArrayDecoders;
import com.google.crypto.tink.shaded.protobuf.FieldSet;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.LazyField;
import com.google.crypto.tink.shaded.protobuf.WireFormat;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
final class MessageSetSchema<T> implements Schema<T> {
    public final MessageLite a;
    public final UnknownFieldSchema b;
    public final boolean c;
    public final ExtensionSchema d;

    public MessageSetSchema(UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MessageLite messageLite) {
        this.b = unknownFieldSchema;
        this.c = extensionSchema.e(messageLite);
        this.d = extensionSchema;
        this.a = messageLite;
    }

    private int k(UnknownFieldSchema unknownFieldSchema, Object obj) {
        return unknownFieldSchema.i(unknownFieldSchema.g(obj));
    }

    private void l(UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
        UnknownFieldSchema unknownFieldSchema2;
        Object objF = unknownFieldSchema.f(obj);
        FieldSet fieldSetD = extensionSchema.d(obj);
        while (reader.w() != Integer.MAX_VALUE) {
            try {
                MessageSetSchema<T> messageSetSchema = this;
                unknownFieldSchema2 = unknownFieldSchema;
                ExtensionSchema extensionSchema2 = extensionSchema;
                Reader reader2 = reader;
                ExtensionRegistryLite extensionRegistryLite2 = extensionRegistryLite;
                try {
                    if (!messageSetSchema.n(reader2, extensionRegistryLite2, extensionSchema2, fieldSetD, unknownFieldSchema2, objF)) {
                        unknownFieldSchema2.o(obj, objF);
                        return;
                    }
                    this = messageSetSchema;
                    reader = reader2;
                    extensionRegistryLite = extensionRegistryLite2;
                    extensionSchema = extensionSchema2;
                    unknownFieldSchema = unknownFieldSchema2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    unknownFieldSchema2.o(obj, objF);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                unknownFieldSchema2 = unknownFieldSchema;
            }
        }
        unknownFieldSchema.o(obj, objF);
    }

    public static MessageSetSchema m(UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MessageLite messageLite) {
        return new MessageSetSchema(unknownFieldSchema, extensionSchema, messageLite);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void a(Object obj, Object obj2) {
        SchemaUtil.I(this.b, obj, obj2);
        if (this.c) {
            SchemaUtil.G(this.d, obj, obj2);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void b(Object obj) {
        this.b.j(obj);
        this.d.f(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public final boolean c(Object obj) {
        return this.d.c(obj).p();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public boolean d(Object obj, Object obj2) {
        if (!this.b.g(obj).equals(this.b.g(obj2))) {
            return false;
        }
        if (this.c) {
            return this.d.c(obj).equals(this.d.c(obj2));
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public int e(Object obj) {
        int iK = k(this.b, obj);
        return this.c ? iK + this.d.c(obj).j() : iK;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public Object f() {
        MessageLite messageLite = this.a;
        return messageLite instanceof GeneratedMessageLite ? ((GeneratedMessageLite) messageLite).I() : messageLite.newBuilderForType().buildPartial();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public int g(Object obj) {
        int iHashCode = this.b.g(obj).hashCode();
        return this.c ? (iHashCode * 53) + this.d.c(obj).hashCode() : iHashCode;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cf A[EDGE_INSN: B:62:0x00cf->B:34:0x00cf BREAK  A[LOOP:1: B:17:0x006f->B:65:0x006f], SYNTHETIC] */
    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void h(Object obj, byte[] bArr, int i, int i2, ArrayDecoders.Registers registers) throws InvalidProtocolBufferException {
        int iJ;
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLiteK = generatedMessageLite.unknownFields;
        if (unknownFieldSetLiteK == UnknownFieldSetLite.c()) {
            unknownFieldSetLiteK = UnknownFieldSetLite.k();
            generatedMessageLite.unknownFields = unknownFieldSetLiteK;
        }
        UnknownFieldSetLite unknownFieldSetLite = unknownFieldSetLiteK;
        FieldSet fieldSetT = ((GeneratedMessageLite.ExtendableMessage) obj).T();
        GeneratedMessageLite.GeneratedExtension generatedExtension = null;
        while (i < i2) {
            int iJ2 = ArrayDecoders.J(bArr, i, registers);
            int i3 = registers.a;
            if (i3 == WireFormat.a) {
                int i4 = i2;
                ArrayDecoders.Registers registers2 = registers;
                int i5 = 0;
                ByteString byteString = null;
                while (true) {
                    if (iJ2 >= i4) {
                        iJ = iJ2;
                        break;
                    }
                    iJ = ArrayDecoders.J(bArr, iJ2, registers2);
                    int i6 = registers2.a;
                    int iA = WireFormat.a(i6);
                    int iB = WireFormat.b(i6);
                    if (iA != 2) {
                        if (iA == 3) {
                            if (generatedExtension != null) {
                                iJ2 = ArrayDecoders.q(Protobuf.a().c(generatedExtension.b().getClass()), bArr, iJ, i4, registers2);
                                fieldSetT.y(generatedExtension.d, registers2.c);
                            } else if (iB == 2) {
                                iJ2 = ArrayDecoders.c(bArr, iJ, registers2);
                                byteString = (ByteString) registers2.c;
                            }
                        }
                        if (i6 != WireFormat.b) {
                            break;
                        } else {
                            iJ2 = ArrayDecoders.Q(i6, bArr, iJ, i4, registers2);
                        }
                    } else if (iB == 0) {
                        iJ2 = ArrayDecoders.J(bArr, iJ, registers2);
                        i5 = registers2.a;
                        generatedExtension = (GeneratedMessageLite.GeneratedExtension) this.d.b(registers2.d, this.a, i5);
                    } else if (i6 != WireFormat.b) {
                    }
                }
                if (byteString != null) {
                    unknownFieldSetLite.n(WireFormat.c(i5, 2), byteString);
                }
                i = iJ;
                i2 = i4;
                registers = registers2;
            } else if (WireFormat.b(i3) == 2) {
                generatedExtension = (GeneratedMessageLite.GeneratedExtension) this.d.b(registers.d, this.a, WireFormat.a(i3));
                if (generatedExtension != null) {
                    i = ArrayDecoders.q(Protobuf.a().c(generatedExtension.b().getClass()), bArr, iJ2, i2, registers);
                    fieldSetT.y(generatedExtension.d, registers.c);
                } else {
                    i = ArrayDecoders.H(i3, bArr, iJ2, i2, unknownFieldSetLite, registers);
                }
            } else {
                i = ArrayDecoders.Q(i3, bArr, iJ2, i2, registers);
            }
        }
        if (i != i2) {
            throw InvalidProtocolBufferException.h();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void i(Object obj, Writer writer) {
        Iterator itT = this.d.c(obj).t();
        while (itT.hasNext()) {
            Map.Entry entry = (Map.Entry) itT.next();
            FieldSet.FieldDescriptorLite fieldDescriptorLite = (FieldSet.FieldDescriptorLite) entry.getKey();
            if (fieldDescriptorLite.getLiteJavaType() != WireFormat.JavaType.MESSAGE || fieldDescriptorLite.isRepeated() || fieldDescriptorLite.isPacked()) {
                t72.a("Found invalid MessageSet item.");
                return;
            } else if (entry instanceof LazyField.LazyEntry) {
                writer.b(fieldDescriptorLite.getNumber(), ((LazyField.LazyEntry) entry).a().e());
            } else {
                writer.b(fieldDescriptorLite.getNumber(), entry.getValue());
            }
        }
        o(this.b, obj, writer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void j(Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
        l(this.b, this.d, obj, reader, extensionRegistryLite);
    }

    public final boolean n(Reader reader, ExtensionRegistryLite extensionRegistryLite, ExtensionSchema extensionSchema, FieldSet fieldSet, UnknownFieldSchema unknownFieldSchema, Object obj) throws InvalidProtocolBufferException {
        int iQ = reader.q();
        int iK = 0;
        if (iQ != WireFormat.a) {
            if (WireFormat.b(iQ) != 2) {
                return reader.C();
            }
            Object objB = extensionSchema.b(extensionRegistryLite, this.a, WireFormat.a(iQ));
            if (objB == null) {
                return unknownFieldSchema.m(obj, reader, 0);
            }
            extensionSchema.h(reader, objB, extensionRegistryLite, fieldSet);
            return true;
        }
        Object objB2 = null;
        ByteString byteStringZ = null;
        while (reader.w() != Integer.MAX_VALUE) {
            int iQ2 = reader.q();
            if (iQ2 != WireFormat.c) {
                if (iQ2 != WireFormat.d) {
                    if (iQ2 == WireFormat.b || !reader.C()) {
                        break;
                    }
                } else if (objB2 != null) {
                    extensionSchema.h(reader, objB2, extensionRegistryLite, fieldSet);
                } else {
                    byteStringZ = reader.z();
                }
            } else {
                iK = reader.k();
                objB2 = extensionSchema.b(extensionRegistryLite, this.a, iK);
            }
        }
        if (reader.q() != WireFormat.b) {
            throw InvalidProtocolBufferException.b();
        }
        if (byteStringZ != null) {
            if (objB2 != null) {
                extensionSchema.i(byteStringZ, objB2, extensionRegistryLite, fieldSet);
            } else {
                unknownFieldSchema.d(obj, iK, byteStringZ);
            }
        }
        return true;
    }

    public final void o(UnknownFieldSchema unknownFieldSchema, Object obj, Writer writer) {
        unknownFieldSchema.s(unknownFieldSchema.g(obj), writer);
    }
}
