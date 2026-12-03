package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import com.google.crypto.tink.shaded.protobuf.WireFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
final class ExtensionSchemaLite extends ExtensionSchema<GeneratedMessageLite.ExtensionDescriptor> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.ExtensionSchemaLite$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            a = iArr;
            try {
                iArr[WireFormat.FieldType.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WireFormat.FieldType.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WireFormat.FieldType.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WireFormat.FieldType.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WireFormat.FieldType.g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WireFormat.FieldType.h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[WireFormat.FieldType.i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[WireFormat.FieldType.j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[WireFormat.FieldType.o.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[WireFormat.FieldType.q.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[WireFormat.FieldType.r.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[WireFormat.FieldType.s.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[WireFormat.FieldType.t.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[WireFormat.FieldType.p.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[WireFormat.FieldType.n.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[WireFormat.FieldType.k.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[WireFormat.FieldType.l.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[WireFormat.FieldType.m.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public int a(Map.Entry entry) {
        return ((GeneratedMessageLite.ExtensionDescriptor) entry.getKey()).getNumber();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public Object b(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i) {
        return extensionRegistryLite.a(messageLite, i);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public FieldSet c(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).extensions;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public FieldSet d(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).T();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public boolean e(MessageLite messageLite) {
        return messageLite instanceof GeneratedMessageLite.ExtendableMessage;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public void f(Object obj) {
        c(obj).u();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public Object g(Object obj, Reader reader, Object obj2, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet, Object obj3, UnknownFieldSchema unknownFieldSchema) {
        Object objI;
        ArrayList arrayList;
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj2;
        int iC = generatedExtension.c();
        Object objValueOf = null;
        if (generatedExtension.d.isRepeated() && generatedExtension.d.isPacked()) {
            switch (AnonymousClass1.a[generatedExtension.a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    reader.F(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    reader.A(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    reader.l(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    reader.j(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    reader.n(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    reader.I(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    reader.r(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    reader.u(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    reader.f(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    reader.d(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    reader.m(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    reader.a(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    reader.e(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    reader.o(arrayList);
                    obj3 = SchemaUtil.B(obj, iC, arrayList, generatedExtension.d.d(), obj3, unknownFieldSchema);
                    break;
                default:
                    i42.a("Type cannot be packed: ", generatedExtension.d.getLiteType());
                    return null;
            }
            fieldSet.y(generatedExtension.d, arrayList);
            return obj3;
        }
        if (generatedExtension.a() != WireFormat.FieldType.p) {
            switch (AnonymousClass1.a[generatedExtension.a().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(reader.readDouble());
                    break;
                case 2:
                    objValueOf = Float.valueOf(reader.readFloat());
                    break;
                case 3:
                    objValueOf = Long.valueOf(reader.G());
                    break;
                case 4:
                    objValueOf = Long.valueOf(reader.b());
                    break;
                case 5:
                    objValueOf = Integer.valueOf(reader.B());
                    break;
                case 6:
                    objValueOf = Long.valueOf(reader.c());
                    break;
                case 7:
                    objValueOf = Integer.valueOf(reader.g());
                    break;
                case 8:
                    objValueOf = Boolean.valueOf(reader.h());
                    break;
                case 9:
                    objValueOf = Integer.valueOf(reader.k());
                    break;
                case 10:
                    objValueOf = Integer.valueOf(reader.D());
                    break;
                case 11:
                    objValueOf = Long.valueOf(reader.i());
                    break;
                case 12:
                    objValueOf = Integer.valueOf(reader.s());
                    break;
                case 13:
                    objValueOf = Long.valueOf(reader.t());
                    break;
                case 14:
                    t72.a("Shouldn't reach here.");
                    return null;
                case 15:
                    objValueOf = reader.z();
                    break;
                case 16:
                    objValueOf = reader.v();
                    break;
                case 17:
                    if (!generatedExtension.d()) {
                        Object objI2 = fieldSet.i(generatedExtension.d);
                        if (objI2 instanceof GeneratedMessageLite) {
                            Schema schemaD = Protobuf.a().d(objI2);
                            if (!((GeneratedMessageLite) objI2).C()) {
                                Object objF = schemaD.f();
                                schemaD.a(objF, objI2);
                                fieldSet.y(generatedExtension.d, objF);
                                objI2 = objF;
                            }
                            reader.L(objI2, schemaD, extensionRegistryLite);
                            return obj3;
                        }
                    }
                    objValueOf = reader.M(generatedExtension.b().getClass(), extensionRegistryLite);
                    break;
                case 18:
                    if (!generatedExtension.d()) {
                        Object objI3 = fieldSet.i(generatedExtension.d);
                        if (objI3 instanceof GeneratedMessageLite) {
                            Schema schemaD2 = Protobuf.a().d(objI3);
                            if (!((GeneratedMessageLite) objI3).C()) {
                                Object objF2 = schemaD2.f();
                                schemaD2.a(objF2, objI3);
                                fieldSet.y(generatedExtension.d, objF2);
                                objI3 = objF2;
                            }
                            reader.J(objI3, schemaD2, extensionRegistryLite);
                            return obj3;
                        }
                    }
                    objValueOf = reader.N(generatedExtension.b().getClass(), extensionRegistryLite);
                    break;
            }
        } else {
            int iB = reader.B();
            if (generatedExtension.d.d().findValueByNumber(iB) == null) {
                return SchemaUtil.L(obj, iC, iB, obj3, unknownFieldSchema);
            }
            objValueOf = Integer.valueOf(iB);
        }
        if (generatedExtension.d()) {
            fieldSet.a(generatedExtension.d, objValueOf);
            return obj3;
        }
        int i = AnonymousClass1.a[generatedExtension.a().ordinal()];
        if ((i == 17 || i == 18) && (objI = fieldSet.i(generatedExtension.d)) != null) {
            objValueOf = Internal.h(objI, objValueOf);
        }
        fieldSet.y(generatedExtension.d, objValueOf);
        return obj3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public void h(Reader reader, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet) {
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj;
        fieldSet.y(generatedExtension.d, reader.N(generatedExtension.b().getClass(), extensionRegistryLite));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public void i(ByteString byteString, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet) {
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj;
        MessageLite.Builder builderNewBuilderForType = generatedExtension.b().newBuilderForType();
        CodedInputStream codedInputStreamE = byteString.E();
        builderNewBuilderForType.h(codedInputStreamE, extensionRegistryLite);
        fieldSet.y(generatedExtension.d, builderNewBuilderForType.buildPartial());
        codedInputStreamE.a(0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public void j(Writer writer, Map.Entry entry) {
        GeneratedMessageLite.ExtensionDescriptor extensionDescriptor = (GeneratedMessageLite.ExtensionDescriptor) entry.getKey();
        if (!extensionDescriptor.isRepeated()) {
            switch (AnonymousClass1.a[extensionDescriptor.getLiteType().ordinal()]) {
                case 1:
                    writer.writeDouble(extensionDescriptor.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    writer.writeFloat(extensionDescriptor.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    writer.writeInt64(extensionDescriptor.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    writer.writeUInt64(extensionDescriptor.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    writer.writeInt32(extensionDescriptor.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    writer.writeFixed64(extensionDescriptor.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    writer.writeFixed32(extensionDescriptor.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    writer.writeBool(extensionDescriptor.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    writer.writeUInt32(extensionDescriptor.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    writer.writeSFixed32(extensionDescriptor.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    writer.writeSFixed64(extensionDescriptor.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    writer.writeSInt32(extensionDescriptor.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    writer.writeSInt64(extensionDescriptor.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    writer.writeInt32(extensionDescriptor.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    writer.A(extensionDescriptor.getNumber(), (ByteString) entry.getValue());
                    break;
                case 16:
                    writer.writeString(extensionDescriptor.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    writer.x(extensionDescriptor.getNumber(), entry.getValue(), Protobuf.a().c(entry.getValue().getClass()));
                    break;
                case 18:
                    writer.v(extensionDescriptor.getNumber(), entry.getValue(), Protobuf.a().c(entry.getValue().getClass()));
                    break;
            }
        }
        switch (AnonymousClass1.a[extensionDescriptor.getLiteType().ordinal()]) {
            case 1:
                SchemaUtil.Q(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 2:
                SchemaUtil.U(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 3:
                SchemaUtil.X(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 4:
                SchemaUtil.f0(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 5:
                SchemaUtil.W(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 6:
                SchemaUtil.T(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 7:
                SchemaUtil.S(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 8:
                SchemaUtil.O(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 9:
                SchemaUtil.e0(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 10:
                SchemaUtil.Z(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 11:
                SchemaUtil.a0(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 12:
                SchemaUtil.b0(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 13:
                SchemaUtil.c0(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 14:
                SchemaUtil.W(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, extensionDescriptor.isPacked());
                break;
            case 15:
                SchemaUtil.P(extensionDescriptor.getNumber(), (List) entry.getValue(), writer);
                break;
            case 16:
                SchemaUtil.d0(extensionDescriptor.getNumber(), (List) entry.getValue(), writer);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    SchemaUtil.V(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, Protobuf.a().c(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    SchemaUtil.Y(extensionDescriptor.getNumber(), (List) entry.getValue(), writer, Protobuf.a().c(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}
