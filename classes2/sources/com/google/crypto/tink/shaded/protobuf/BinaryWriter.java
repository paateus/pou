package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.Internal;
import com.google.crypto.tink.shaded.protobuf.MapEntryLite;
import com.google.crypto.tink.shaded.protobuf.Utf8;
import com.google.crypto.tink.shaded.protobuf.WireFormat;
import com.google.crypto.tink.shaded.protobuf.Writer;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.jq0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
abstract class BinaryWriter extends ByteOutput implements Writer {
    public final BufferAllocator a;
    public final int b;
    public final ArrayDeque c;
    public int d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.BinaryWriter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            a = iArr;
            try {
                iArr[WireFormat.FieldType.j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WireFormat.FieldType.i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WireFormat.FieldType.h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WireFormat.FieldType.g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WireFormat.FieldType.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WireFormat.FieldType.q.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[WireFormat.FieldType.r.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[WireFormat.FieldType.s.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[WireFormat.FieldType.t.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[WireFormat.FieldType.k.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[WireFormat.FieldType.o.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[WireFormat.FieldType.f.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[WireFormat.FieldType.d.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[WireFormat.FieldType.c.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[WireFormat.FieldType.m.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[WireFormat.FieldType.n.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[WireFormat.FieldType.p.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SafeDirectWriter extends BinaryWriter {
        public ByteBuffer e;
        public int f;
        public int g;

        private int r0() {
            return this.f - this.g;
        }

        private int w0() {
            return this.g + 1;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void A(int i, ByteString byteString) {
            try {
                byteString.Y(this);
                L(10);
                p0(byteString.size());
                k0(i, 2);
            } catch (IOException e) {
                cx0.a(e);
            }
        }

        public final void A0(int i) {
            int i2 = this.g;
            this.g = i2 - 4;
            this.e.putInt(i2 - 3, (i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE | ((266338304 & i) << 3) | (((2080768 & i) | 2097152) << 2) | (((i & 16256) | 16384) << 1));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void B(byte[] bArr, int i, int i2) {
            if (w0() < i2) {
                u0(i2);
            }
            int i3 = this.g - i2;
            this.g = i3;
            Java8Compatibility.c(this.e, i3 + 1);
            this.e.put(bArr, i, i2);
        }

        public final void B0(int i) {
            ByteBuffer byteBuffer = this.e;
            int i2 = this.g;
            this.g = i2 - 1;
            byteBuffer.put(i2, (byte) i);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void C(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (w0() < iRemaining) {
                this.d += iRemaining;
                this.c.addFirst(AllocatedBuffer.i(byteBuffer));
                t0();
            } else {
                int i = this.g - iRemaining;
                this.g = i;
                Java8Compatibility.c(this.e, i + 1);
                this.e.put(byteBuffer);
            }
        }

        public final void C0(int i) {
            int i2 = this.g - 3;
            this.g = i2;
            this.e.putInt(i2, (((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) << 8) | ((2080768 & i) << 10) | (((i & 16256) | 16384) << 9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void D(byte[] bArr, int i, int i2) {
            if (w0() < i2) {
                this.d += i2;
                this.c.addFirst(AllocatedBuffer.k(bArr, i, i2));
                t0();
            } else {
                int i3 = this.g - i2;
                this.g = i3;
                Java8Compatibility.c(this.e, i3 + 1);
                this.e.put(bArr, i, i2);
            }
        }

        public final void D0(int i) {
            int i2 = this.g;
            this.g = i2 - 2;
            this.e.putShort(i2 - 1, (short) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE | ((i & 16256) << 1)));
        }

        public final void E0(long j) {
            int i = this.g;
            this.g = i - 8;
            this.e.putLong(i - 7, (j & 127) | 128 | ((71494644084506624L & j) << 7) | (((558551906910208L & j) | 562949953421312L) << 6) | (((4363686772736L & j) | 4398046511104L) << 5) | (((34091302912L & j) | 34359738368L) << 4) | (((266338304 & j) | 268435456) << 3) | (((2080768 & j) | 2097152) << 2) | (((16256 & j) | 16384) << 1));
        }

        public final void F0(long j) {
            int i = this.g;
            this.g = i - 8;
            this.e.putLong(i - 7, (j & 127) | 128 | (((71494644084506624L & j) | 72057594037927936L) << 7) | (((558551906910208L & j) | 562949953421312L) << 6) | (((4363686772736L & j) | 4398046511104L) << 5) | (((34091302912L & j) | 34359738368L) << 4) | (((266338304 & j) | 268435456) << 3) | (((2080768 & j) | 2097152) << 2) | (((16256 & j) | 16384) << 1));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public int G() {
            return this.d + r0();
        }

        public final void G0(long j) {
            int i = this.g;
            this.g = i - 5;
            this.e.putLong(i - 7, (((j & 127) | 128) << 24) | ((34091302912L & j) << 28) | (((266338304 & j) | 268435456) << 27) | (((2080768 & j) | 2097152) << 26) | (((16256 & j) | 16384) << 25));
        }

        public final void H0(long j) {
            A0((int) j);
        }

        public final void I0(long j) {
            ByteBuffer byteBuffer = this.e;
            int i = this.g;
            this.g = i - 1;
            byteBuffer.put(i, (byte) (j >>> 56));
            F0(j & 72057594037927935L);
        }

        public final void J0(long j) {
            B0((int) j);
        }

        public final void K0(long j) {
            int i = this.g - 7;
            this.g = i;
            this.e.putLong(i, (((j & 127) | 128) << 8) | ((558551906910208L & j) << 14) | (((4363686772736L & j) | 4398046511104L) << 13) | (((34091302912L & j) | 34359738368L) << 12) | (((266338304 & j) | 268435456) << 11) | (((2080768 & j) | 2097152) << 10) | (((16256 & j) | 16384) << 9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void L(int i) {
            if (w0() < i) {
                u0(i);
            }
        }

        public final void L0(long j) {
            int i = this.g;
            this.g = i - 6;
            this.e.putLong(i - 7, (((j & 127) | 128) << 16) | ((4363686772736L & j) << 21) | (((34091302912L & j) | 34359738368L) << 20) | (((266338304 & j) | 268435456) << 19) | (((2080768 & j) | 2097152) << 18) | (((16256 & j) | 16384) << 17));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void M(boolean z) {
            x0(z ? (byte) 1 : (byte) 0);
        }

        public final void M0(long j) {
            ByteBuffer byteBuffer = this.e;
            int i = this.g;
            this.g = i - 1;
            byteBuffer.put(i, (byte) (j >>> 63));
            ByteBuffer byteBuffer2 = this.e;
            int i2 = this.g;
            this.g = i2 - 1;
            byteBuffer2.put(i2, (byte) (((j >>> 56) & 127) | 128));
            F0(j & 72057594037927935L);
        }

        public final void N0(long j) {
            C0((int) j);
        }

        public final void O0(long j) {
            D0((int) j);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void R(int i) {
            int i2 = this.g;
            this.g = i2 - 4;
            this.e.putInt(i2 - 3, i);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void U(long j) {
            int i = this.g;
            this.g = i - 8;
            this.e.putLong(i - 7, j);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void Z(int i) {
            if (i >= 0) {
                p0(i);
            } else {
                q0(i);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void e0(int i) {
            p0(CodedOutputStream.z0(i));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void g(int i, Object obj) {
            int iG = G();
            Protobuf.a().e(obj, this);
            int iG2 = G() - iG;
            L(10);
            p0(iG2);
            k0(i, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void h0(long j) {
            q0(CodedOutputStream.A0(j));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void i(int i) {
            k0(i, 3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void k0(int i, int i2) {
            p0(WireFormat.c(i, i2));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void p(int i) {
            k0(i, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void p0(int i) {
            if ((i & (-128)) == 0) {
                B0(i);
                return;
            }
            if ((i & (-16384)) == 0) {
                D0(i);
                return;
            }
            if (((-2097152) & i) == 0) {
                C0(i);
            } else if (((-268435456) & i) == 0) {
                A0(i);
            } else {
                z0(i);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void q0(long j) {
            switch (BinaryWriter.F(j)) {
                case 1:
                    J0(j);
                    break;
                case 2:
                    O0(j);
                    break;
                case 3:
                    N0(j);
                    break;
                case 4:
                    H0(j);
                    break;
                case 5:
                    G0(j);
                    break;
                case 6:
                    L0(j);
                    break;
                case 7:
                    K0(j);
                    break;
                case 8:
                    E0(j);
                    break;
                case 9:
                    I0(j);
                    break;
                case 10:
                    M0(j);
                    break;
            }
        }

        public void s0() {
            if (this.e != null) {
                this.d += r0();
                Java8Compatibility.c(this.e, this.g + 1);
                this.e = null;
                this.g = 0;
                this.f = 0;
            }
        }

        public final void t0() {
            v0(H());
        }

        public final void u0(int i) {
            v0(I(i));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void v(int i, Object obj, Schema schema) {
            int iG = G();
            schema.i(obj, this);
            int iG2 = G() - iG;
            L(10);
            p0(iG2);
            k0(i, 2);
        }

        public final void v0(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.d()) {
                v44.a("Allocated buffer does not have NIO buffer");
                return;
            }
            ByteBuffer byteBufferF = allocatedBuffer.f();
            if (!byteBufferF.isDirect()) {
                v44.a("Allocator returned non-direct buffer");
                return;
            }
            s0();
            this.c.addFirst(allocatedBuffer);
            this.e = byteBufferF;
            Java8Compatibility.a(byteBufferF, byteBufferF.capacity());
            Java8Compatibility.c(this.e, 0);
            this.e.order(ByteOrder.LITTLE_ENDIAN);
            int iLimit = this.e.limit() - 1;
            this.f = iLimit;
            this.g = iLimit;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeBool(int i, boolean z) {
            L(6);
            x0(z ? (byte) 1 : (byte) 0);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeFixed32(int i, int i2) {
            L(9);
            R(i2);
            k0(i, 5);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeFixed64(int i, long j) {
            L(13);
            U(j);
            k0(i, 1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeInt32(int i, int i2) {
            L(15);
            Z(i2);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeSInt32(int i, int i2) {
            L(10);
            e0(i2);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeSInt64(int i, long j) {
            L(15);
            h0(j);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeString(int i, String str) {
            int iG = G();
            y0(str);
            int iG2 = G() - iG;
            L(10);
            p0(iG2);
            k0(i, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeUInt32(int i, int i2) {
            L(10);
            p0(i2);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeUInt64(int i, long j) {
            L(15);
            q0(j);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void x(int i, Object obj, Schema schema) {
            k0(i, 4);
            schema.i(obj, this);
            k0(i, 3);
        }

        public void x0(byte b) {
            ByteBuffer byteBuffer = this.e;
            int i = this.g;
            this.g = i - 1;
            byteBuffer.put(i, b);
        }

        public void y0(String str) {
            int i;
            int i2;
            int i3;
            char cCharAt;
            L(str.length());
            int length = str.length() - 1;
            this.g -= length;
            while (length >= 0 && (cCharAt = str.charAt(length)) < '\u0080') {
                this.e.put(this.g + length, (byte) cCharAt);
                length--;
            }
            int i4 = this.g;
            if (length == -1) {
                this.g = i4 - 1;
                return;
            }
            this.g = i4 + length;
            while (length >= 0) {
                char cCharAt2 = str.charAt(length);
                if (cCharAt2 < '\u0080' && (i3 = this.g) >= 0) {
                    ByteBuffer byteBuffer = this.e;
                    this.g = i3 - 1;
                    byteBuffer.put(i3, (byte) cCharAt2);
                } else if (cCharAt2 < '\u0800' && (i2 = this.g) > 0) {
                    ByteBuffer byteBuffer2 = this.e;
                    this.g = i2 - 1;
                    byteBuffer2.put(i2, (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                    ByteBuffer byteBuffer3 = this.e;
                    int i5 = this.g;
                    this.g = i5 - 1;
                    byteBuffer3.put(i5, (byte) ((cCharAt2 >>> 6) | 960));
                } else if ((cCharAt2 < '\ud800' || '\udfff' < cCharAt2) && (i = this.g) > 1) {
                    ByteBuffer byteBuffer4 = this.e;
                    this.g = i - 1;
                    byteBuffer4.put(i, (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                    ByteBuffer byteBuffer5 = this.e;
                    int i6 = this.g;
                    this.g = i6 - 1;
                    byteBuffer5.put(i6, (byte) (((cCharAt2 >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                    ByteBuffer byteBuffer6 = this.e;
                    int i7 = this.g;
                    this.g = i7 - 1;
                    byteBuffer6.put(i7, (byte) ((cCharAt2 >>> '\f') | 480));
                } else {
                    if (this.g > 2) {
                        if (length != 0) {
                            char cCharAt3 = str.charAt(length - 1);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                ByteBuffer byteBuffer7 = this.e;
                                int i8 = this.g;
                                this.g = i8 - 1;
                                byteBuffer7.put(i8, (byte) ((codePoint & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                ByteBuffer byteBuffer8 = this.e;
                                int i9 = this.g;
                                this.g = i9 - 1;
                                byteBuffer8.put(i9, (byte) (((codePoint >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                ByteBuffer byteBuffer9 = this.e;
                                int i10 = this.g;
                                this.g = i10 - 1;
                                byteBuffer9.put(i10, (byte) (((codePoint >>> 12) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                ByteBuffer byteBuffer10 = this.e;
                                int i11 = this.g;
                                this.g = i11 - 1;
                                byteBuffer10.put(i11, (byte) ((codePoint >>> 18) | 240));
                            }
                        }
                        throw new Utf8.UnpairedSurrogateException(length - 1, length);
                    }
                    L(length);
                    length++;
                }
                length--;
            }
        }

        public final void z0(int i) {
            ByteBuffer byteBuffer = this.e;
            int i2 = this.g;
            this.g = i2 - 1;
            byteBuffer.put(i2, (byte) (i >>> 28));
            int i3 = this.g;
            this.g = i3 - 4;
            this.e.putInt(i3 - 3, (i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE | ((((i >>> 21) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) << 24) | ((((i >>> 14) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) << 16) | ((((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) << 8));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SafeHeapWriter extends BinaryWriter {
        public AllocatedBuffer e;
        public byte[] f;
        public int g;
        public int h;
        public int i;
        public int j;
        public int k;

        private void A0(int i) {
            byte[] bArr = this.f;
            int i2 = this.k;
            int i3 = i2 - 1;
            this.k = i3;
            bArr[i2] = (byte) (i >>> 21);
            int i4 = i2 - 2;
            this.k = i4;
            bArr[i3] = (byte) (((i >>> 14) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
            int i5 = i2 - 3;
            this.k = i5;
            bArr[i4] = (byte) (((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
            this.k = i2 - 4;
            bArr[i5] = (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
        }

        private void B0(int i) {
            byte[] bArr = this.f;
            int i2 = this.k;
            this.k = i2 - 1;
            bArr[i2] = (byte) i;
        }

        private void C0(int i) {
            byte[] bArr = this.f;
            int i2 = this.k;
            int i3 = i2 - 1;
            this.k = i3;
            bArr[i2] = (byte) (i >>> 14);
            int i4 = i2 - 2;
            this.k = i4;
            bArr[i3] = (byte) (((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
            this.k = i2 - 3;
            bArr[i4] = (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
        }

        private void D0(int i) {
            byte[] bArr = this.f;
            int i2 = this.k;
            int i3 = i2 - 1;
            this.k = i3;
            bArr[i2] = (byte) (i >>> 7);
            this.k = i2 - 2;
            bArr[i3] = (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
        }

        private void E0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (j >>> 49);
            int i3 = i - 2;
            this.k = i3;
            bArr[i2] = (byte) (((j >>> 42) & 127) | 128);
            int i4 = i - 3;
            this.k = i4;
            bArr[i3] = (byte) (((j >>> 35) & 127) | 128);
            int i5 = i - 4;
            this.k = i5;
            bArr[i4] = (byte) (((j >>> 28) & 127) | 128);
            int i6 = i - 5;
            this.k = i6;
            bArr[i5] = (byte) (((j >>> 21) & 127) | 128);
            int i7 = i - 6;
            this.k = i7;
            bArr[i6] = (byte) (((j >>> 14) & 127) | 128);
            int i8 = i - 7;
            this.k = i8;
            bArr[i7] = (byte) (((j >>> 7) & 127) | 128);
            this.k = i - 8;
            bArr[i8] = (byte) ((j & 127) | 128);
        }

        private void F0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (j >>> 28);
            int i3 = i - 2;
            this.k = i3;
            bArr[i2] = (byte) (((j >>> 21) & 127) | 128);
            int i4 = i - 3;
            this.k = i4;
            bArr[i3] = (byte) (((j >>> 14) & 127) | 128);
            int i5 = i - 4;
            this.k = i5;
            bArr[i4] = (byte) (((j >>> 7) & 127) | 128);
            this.k = i - 5;
            bArr[i5] = (byte) ((j & 127) | 128);
        }

        private void G0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (j >>> 21);
            int i3 = i - 2;
            this.k = i3;
            bArr[i2] = (byte) (((j >>> 14) & 127) | 128);
            int i4 = i - 3;
            this.k = i4;
            bArr[i3] = (byte) (((j >>> 7) & 127) | 128);
            this.k = i - 4;
            bArr[i4] = (byte) ((j & 127) | 128);
        }

        private void H0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (j >>> 56);
            int i3 = i - 2;
            this.k = i3;
            bArr[i2] = (byte) (((j >>> 49) & 127) | 128);
            int i4 = i - 3;
            this.k = i4;
            bArr[i3] = (byte) (((j >>> 42) & 127) | 128);
            int i5 = i - 4;
            this.k = i5;
            bArr[i4] = (byte) (((j >>> 35) & 127) | 128);
            int i6 = i - 5;
            this.k = i6;
            bArr[i5] = (byte) (((j >>> 28) & 127) | 128);
            int i7 = i - 6;
            this.k = i7;
            bArr[i6] = (byte) (((j >>> 21) & 127) | 128);
            int i8 = i - 7;
            this.k = i8;
            bArr[i7] = (byte) (((j >>> 14) & 127) | 128);
            int i9 = i - 8;
            this.k = i9;
            bArr[i8] = (byte) (((j >>> 7) & 127) | 128);
            this.k = i - 9;
            bArr[i9] = (byte) ((j & 127) | 128);
        }

        private void I0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            this.k = i - 1;
            bArr[i] = (byte) j;
        }

        private void J0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (j >>> 42);
            int i3 = i - 2;
            this.k = i3;
            bArr[i2] = (byte) (((j >>> 35) & 127) | 128);
            int i4 = i - 3;
            this.k = i4;
            bArr[i3] = (byte) (((j >>> 28) & 127) | 128);
            int i5 = i - 4;
            this.k = i5;
            bArr[i4] = (byte) (((j >>> 21) & 127) | 128);
            int i6 = i - 5;
            this.k = i6;
            bArr[i5] = (byte) (((j >>> 14) & 127) | 128);
            int i7 = i - 6;
            this.k = i7;
            bArr[i6] = (byte) (((j >>> 7) & 127) | 128);
            this.k = i - 7;
            bArr[i7] = (byte) ((j & 127) | 128);
        }

        private void K0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (j >>> 35);
            int i3 = i - 2;
            this.k = i3;
            bArr[i2] = (byte) (((j >>> 28) & 127) | 128);
            int i4 = i - 3;
            this.k = i4;
            bArr[i3] = (byte) (((j >>> 21) & 127) | 128);
            int i5 = i - 4;
            this.k = i5;
            bArr[i4] = (byte) (((j >>> 14) & 127) | 128);
            int i6 = i - 5;
            this.k = i6;
            bArr[i5] = (byte) (((j >>> 7) & 127) | 128);
            this.k = i - 6;
            bArr[i6] = (byte) ((j & 127) | 128);
        }

        private void L0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (j >>> 63);
            int i3 = i - 2;
            this.k = i3;
            bArr[i2] = (byte) (((j >>> 56) & 127) | 128);
            int i4 = i - 3;
            this.k = i4;
            bArr[i3] = (byte) (((j >>> 49) & 127) | 128);
            int i5 = i - 4;
            this.k = i5;
            bArr[i4] = (byte) (((j >>> 42) & 127) | 128);
            int i6 = i - 5;
            this.k = i6;
            bArr[i5] = (byte) (((j >>> 35) & 127) | 128);
            int i7 = i - 6;
            this.k = i7;
            bArr[i6] = (byte) (((j >>> 28) & 127) | 128);
            int i8 = i - 7;
            this.k = i8;
            bArr[i7] = (byte) (((j >>> 21) & 127) | 128);
            int i9 = i - 8;
            this.k = i9;
            bArr[i8] = (byte) (((j >>> 14) & 127) | 128);
            int i10 = i - 9;
            this.k = i10;
            bArr[i9] = (byte) (((j >>> 7) & 127) | 128);
            this.k = i - 10;
            bArr[i10] = (byte) ((j & 127) | 128);
        }

        private void M0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (((int) j) >>> 14);
            int i3 = i - 2;
            this.k = i3;
            bArr[i2] = (byte) (((j >>> 7) & 127) | 128);
            this.k = i - 3;
            bArr[i3] = (byte) ((j & 127) | 128);
        }

        private void N0(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (j >>> 7);
            this.k = i - 2;
            bArr[i2] = (byte) ((((int) j) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
        }

        private void t0() {
            v0(J());
        }

        private void u0(int i) {
            v0(K(i));
        }

        private void v0(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.c()) {
                v44.a("Allocator returned non-heap buffer");
                return;
            }
            s0();
            this.c.addFirst(allocatedBuffer);
            this.e = allocatedBuffer;
            this.f = allocatedBuffer.a();
            int iB = allocatedBuffer.b();
            this.h = allocatedBuffer.e() + iB;
            int iG = iB + allocatedBuffer.g();
            this.g = iG;
            this.i = iG - 1;
            int i = this.h - 1;
            this.j = i;
            this.k = i;
        }

        private void z0(int i) {
            byte[] bArr = this.f;
            int i2 = this.k;
            int i3 = i2 - 1;
            this.k = i3;
            bArr[i2] = (byte) (i >>> 28);
            int i4 = i2 - 2;
            this.k = i4;
            bArr[i3] = (byte) (((i >>> 21) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
            int i5 = i2 - 3;
            this.k = i5;
            bArr[i4] = (byte) (((i >>> 14) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
            int i6 = i2 - 4;
            this.k = i6;
            bArr[i5] = (byte) (((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
            this.k = i2 - 5;
            bArr[i6] = (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void A(int i, ByteString byteString) {
            try {
                byteString.Y(this);
                L(10);
                p0(byteString.size());
                k0(i, 2);
            } catch (IOException e) {
                cx0.a(e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void B(byte[] bArr, int i, int i2) {
            if (w0() < i2) {
                u0(i2);
            }
            int i3 = this.k - i2;
            this.k = i3;
            System.arraycopy(bArr, i, this.f, i3 + 1, i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void C(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (w0() < iRemaining) {
                this.d += iRemaining;
                this.c.addFirst(AllocatedBuffer.i(byteBuffer));
                t0();
            }
            int i = this.k - iRemaining;
            this.k = i;
            byteBuffer.get(this.f, i + 1, iRemaining);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void D(byte[] bArr, int i, int i2) {
            if (w0() < i2) {
                this.d += i2;
                this.c.addFirst(AllocatedBuffer.k(bArr, i, i2));
                t0();
            } else {
                int i3 = this.k - i2;
                this.k = i3;
                System.arraycopy(bArr, i, this.f, i3 + 1, i2);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public int G() {
            return this.d + r0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void L(int i) {
            if (w0() < i) {
                u0(i);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void M(boolean z) {
            x0(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void R(int i) {
            byte[] bArr = this.f;
            int i2 = this.k;
            int i3 = i2 - 1;
            this.k = i3;
            bArr[i2] = (byte) (i >> 24);
            int i4 = i2 - 2;
            this.k = i4;
            bArr[i3] = (byte) (i >> 16);
            int i5 = i2 - 3;
            this.k = i5;
            bArr[i4] = (byte) (i >> 8);
            this.k = i2 - 4;
            bArr[i5] = (byte) i;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void U(long j) {
            byte[] bArr = this.f;
            int i = this.k;
            int i2 = i - 1;
            this.k = i2;
            bArr[i] = (byte) (j >> 56);
            int i3 = i - 2;
            this.k = i3;
            bArr[i2] = (byte) (j >> 48);
            int i4 = i - 3;
            this.k = i4;
            bArr[i3] = (byte) (j >> 40);
            int i5 = i - 4;
            this.k = i5;
            bArr[i4] = (byte) (j >> 32);
            int i6 = i - 5;
            this.k = i6;
            bArr[i5] = (byte) (j >> 24);
            int i7 = i - 6;
            this.k = i7;
            bArr[i6] = (byte) (j >> 16);
            int i8 = i - 7;
            this.k = i8;
            bArr[i7] = (byte) (j >> 8);
            this.k = i - 8;
            bArr[i8] = (byte) j;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void Z(int i) {
            if (i >= 0) {
                p0(i);
            } else {
                q0(i);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void e0(int i) {
            p0(CodedOutputStream.z0(i));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void g(int i, Object obj) {
            int iG = G();
            Protobuf.a().e(obj, this);
            int iG2 = G() - iG;
            L(10);
            p0(iG2);
            k0(i, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void h0(long j) {
            q0(CodedOutputStream.A0(j));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void i(int i) {
            k0(i, 3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void k0(int i, int i2) {
            p0(WireFormat.c(i, i2));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void p(int i) {
            k0(i, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void p0(int i) {
            if ((i & (-128)) == 0) {
                B0(i);
                return;
            }
            if ((i & (-16384)) == 0) {
                D0(i);
                return;
            }
            if (((-2097152) & i) == 0) {
                C0(i);
            } else if (((-268435456) & i) == 0) {
                A0(i);
            } else {
                z0(i);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void q0(long j) {
            switch (BinaryWriter.F(j)) {
                case 1:
                    I0(j);
                    break;
                case 2:
                    N0(j);
                    break;
                case 3:
                    M0(j);
                    break;
                case 4:
                    G0(j);
                    break;
                case 5:
                    F0(j);
                    break;
                case 6:
                    K0(j);
                    break;
                case 7:
                    J0(j);
                    break;
                case 8:
                    E0(j);
                    break;
                case 9:
                    H0(j);
                    break;
                case 10:
                    L0(j);
                    break;
            }
        }

        public int r0() {
            return this.j - this.k;
        }

        public void s0() {
            if (this.e != null) {
                this.d += r0();
                AllocatedBuffer allocatedBuffer = this.e;
                allocatedBuffer.h((this.k - allocatedBuffer.b()) + 1);
                this.e = null;
                this.k = 0;
                this.j = 0;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void v(int i, Object obj, Schema schema) {
            int iG = G();
            schema.i(obj, this);
            int iG2 = G() - iG;
            L(10);
            p0(iG2);
            k0(i, 2);
        }

        public int w0() {
            return this.k - this.i;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeBool(int i, boolean z) {
            L(6);
            x0(z ? (byte) 1 : (byte) 0);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeFixed32(int i, int i2) {
            L(9);
            R(i2);
            k0(i, 5);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeFixed64(int i, long j) {
            L(13);
            U(j);
            k0(i, 1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeInt32(int i, int i2) {
            L(15);
            Z(i2);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeSInt32(int i, int i2) {
            L(10);
            e0(i2);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeSInt64(int i, long j) {
            L(15);
            h0(j);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeString(int i, String str) {
            int iG = G();
            y0(str);
            int iG2 = G() - iG;
            L(10);
            p0(iG2);
            k0(i, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeUInt32(int i, int i2) {
            L(10);
            p0(i2);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeUInt64(int i, long j) {
            L(15);
            q0(j);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void x(int i, Object obj, Schema schema) {
            k0(i, 4);
            schema.i(obj, this);
            k0(i, 3);
        }

        public void x0(byte b) {
            byte[] bArr = this.f;
            int i = this.k;
            this.k = i - 1;
            bArr[i] = b;
        }

        public void y0(String str) {
            int i;
            int i2;
            int i3;
            char cCharAt;
            L(str.length());
            int length = str.length() - 1;
            this.k -= length;
            while (length >= 0 && (cCharAt = str.charAt(length)) < '\u0080') {
                this.f[this.k + length] = (byte) cCharAt;
                length--;
            }
            int i4 = this.k;
            if (length == -1) {
                this.k = i4 - 1;
                return;
            }
            this.k = i4 + length;
            while (length >= 0) {
                char cCharAt2 = str.charAt(length);
                if (cCharAt2 < '\u0080' && (i3 = this.k) > this.i) {
                    byte[] bArr = this.f;
                    this.k = i3 - 1;
                    bArr[i3] = (byte) cCharAt2;
                } else if (cCharAt2 < '\u0800' && (i2 = this.k) > this.g) {
                    byte[] bArr2 = this.f;
                    int i5 = i2 - 1;
                    this.k = i5;
                    bArr2[i2] = (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                    this.k = i2 - 2;
                    bArr2[i5] = (byte) ((cCharAt2 >>> 6) | 960);
                } else if ((cCharAt2 < '\ud800' || '\udfff' < cCharAt2) && (i = this.k) > this.g + 1) {
                    byte[] bArr3 = this.f;
                    int i6 = i - 1;
                    this.k = i6;
                    bArr3[i] = (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                    int i7 = i - 2;
                    this.k = i7;
                    bArr3[i6] = (byte) (((cCharAt2 >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                    this.k = i - 3;
                    bArr3[i7] = (byte) ((cCharAt2 >>> '\f') | 480);
                } else {
                    if (this.k > this.g + 2) {
                        if (length != 0) {
                            char cCharAt3 = str.charAt(length - 1);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                byte[] bArr4 = this.f;
                                int i8 = this.k;
                                int i9 = i8 - 1;
                                this.k = i9;
                                bArr4[i8] = (byte) ((codePoint & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                                int i10 = i8 - 2;
                                this.k = i10;
                                bArr4[i9] = (byte) (((codePoint >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                                int i11 = i8 - 3;
                                this.k = i11;
                                bArr4[i10] = (byte) (((codePoint >>> 12) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                                this.k = i8 - 4;
                                bArr4[i11] = (byte) ((codePoint >>> 18) | 240);
                            }
                        }
                        throw new Utf8.UnpairedSurrogateException(length - 1, length);
                    }
                    L(length);
                    length++;
                }
                length--;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class UnsafeDirectWriter extends BinaryWriter {
        public ByteBuffer e;
        public long f;
        public long g;
        public long h;

        private void A0(int i) {
            long j = this.h;
            this.h = j - 1;
            UnsafeUtil.Q(j, (byte) (i >>> 28));
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (((i >>> 21) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((i >>> 14) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            long j5 = this.h;
            this.h = j5 - 1;
            UnsafeUtil.Q(j5, (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private void B0(int i) {
            long j = this.h;
            this.h = j - 1;
            UnsafeUtil.Q(j, (byte) (i >>> 21));
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (((i >>> 14) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private void C0(int i) {
            long j = this.h;
            this.h = j - 1;
            UnsafeUtil.Q(j, (byte) i);
        }

        private void D0(int i) {
            long j = this.h;
            this.h = j - 1;
            UnsafeUtil.Q(j, (byte) (i >>> 14));
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private void E0(int i) {
            long j = this.h;
            this.h = j - 1;
            UnsafeUtil.Q(j, (byte) (i >>> 7));
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private void F0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (j >>> 49));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((j >>> 42) & 127) | 128));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (((j >>> 35) & 127) | 128));
            long j5 = this.h;
            this.h = j5 - 1;
            UnsafeUtil.Q(j5, (byte) (((j >>> 28) & 127) | 128));
            long j6 = this.h;
            this.h = j6 - 1;
            UnsafeUtil.Q(j6, (byte) (((j >>> 21) & 127) | 128));
            long j7 = this.h;
            this.h = j7 - 1;
            UnsafeUtil.Q(j7, (byte) (((j >>> 14) & 127) | 128));
            long j8 = this.h;
            this.h = j8 - 1;
            UnsafeUtil.Q(j8, (byte) (((j >>> 7) & 127) | 128));
            long j9 = this.h;
            this.h = j9 - 1;
            UnsafeUtil.Q(j9, (byte) ((j & 127) | 128));
        }

        private void G0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (j >>> 28));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((j >>> 21) & 127) | 128));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (((j >>> 14) & 127) | 128));
            long j5 = this.h;
            this.h = j5 - 1;
            UnsafeUtil.Q(j5, (byte) (((j >>> 7) & 127) | 128));
            long j6 = this.h;
            this.h = j6 - 1;
            UnsafeUtil.Q(j6, (byte) ((j & 127) | 128));
        }

        private void H0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (j >>> 21));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((j >>> 14) & 127) | 128));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (((j >>> 7) & 127) | 128));
            long j5 = this.h;
            this.h = j5 - 1;
            UnsafeUtil.Q(j5, (byte) ((j & 127) | 128));
        }

        private void I0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (j >>> 56));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((j >>> 49) & 127) | 128));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (((j >>> 42) & 127) | 128));
            long j5 = this.h;
            this.h = j5 - 1;
            UnsafeUtil.Q(j5, (byte) (((j >>> 35) & 127) | 128));
            long j6 = this.h;
            this.h = j6 - 1;
            UnsafeUtil.Q(j6, (byte) (((j >>> 28) & 127) | 128));
            long j7 = this.h;
            this.h = j7 - 1;
            UnsafeUtil.Q(j7, (byte) (((j >>> 21) & 127) | 128));
            long j8 = this.h;
            this.h = j8 - 1;
            UnsafeUtil.Q(j8, (byte) (((j >>> 14) & 127) | 128));
            long j9 = this.h;
            this.h = j9 - 1;
            UnsafeUtil.Q(j9, (byte) (((j >>> 7) & 127) | 128));
            long j10 = this.h;
            this.h = j10 - 1;
            UnsafeUtil.Q(j10, (byte) ((j & 127) | 128));
        }

        private void J0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) j);
        }

        private void K0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (j >>> 42));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((j >>> 35) & 127) | 128));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (((j >>> 28) & 127) | 128));
            long j5 = this.h;
            this.h = j5 - 1;
            UnsafeUtil.Q(j5, (byte) (((j >>> 21) & 127) | 128));
            long j6 = this.h;
            this.h = j6 - 1;
            UnsafeUtil.Q(j6, (byte) (((j >>> 14) & 127) | 128));
            long j7 = this.h;
            this.h = j7 - 1;
            UnsafeUtil.Q(j7, (byte) (((j >>> 7) & 127) | 128));
            long j8 = this.h;
            this.h = j8 - 1;
            UnsafeUtil.Q(j8, (byte) ((j & 127) | 128));
        }

        private void L0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (j >>> 35));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((j >>> 28) & 127) | 128));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (((j >>> 21) & 127) | 128));
            long j5 = this.h;
            this.h = j5 - 1;
            UnsafeUtil.Q(j5, (byte) (((j >>> 14) & 127) | 128));
            long j6 = this.h;
            this.h = j6 - 1;
            UnsafeUtil.Q(j6, (byte) (((j >>> 7) & 127) | 128));
            long j7 = this.h;
            this.h = j7 - 1;
            UnsafeUtil.Q(j7, (byte) ((j & 127) | 128));
        }

        private void M0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (j >>> 63));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((j >>> 56) & 127) | 128));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (((j >>> 49) & 127) | 128));
            long j5 = this.h;
            this.h = j5 - 1;
            UnsafeUtil.Q(j5, (byte) (((j >>> 42) & 127) | 128));
            long j6 = this.h;
            this.h = j6 - 1;
            UnsafeUtil.Q(j6, (byte) (((j >>> 35) & 127) | 128));
            long j7 = this.h;
            this.h = j7 - 1;
            UnsafeUtil.Q(j7, (byte) (((j >>> 28) & 127) | 128));
            long j8 = this.h;
            this.h = j8 - 1;
            UnsafeUtil.Q(j8, (byte) (((j >>> 21) & 127) | 128));
            long j9 = this.h;
            this.h = j9 - 1;
            UnsafeUtil.Q(j9, (byte) (((j >>> 14) & 127) | 128));
            long j10 = this.h;
            this.h = j10 - 1;
            UnsafeUtil.Q(j10, (byte) (((j >>> 7) & 127) | 128));
            long j11 = this.h;
            this.h = j11 - 1;
            UnsafeUtil.Q(j11, (byte) ((j & 127) | 128));
        }

        private void N0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (((int) j) >>> 14));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (((j >>> 7) & 127) | 128));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) ((j & 127) | 128));
        }

        private void O0(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (j >>> 7));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) ((((int) j) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private int s0() {
            return (int) (this.g - this.h);
        }

        private void u0() {
            w0(H());
        }

        private void v0(int i) {
            w0(I(i));
        }

        private void w0(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.d()) {
                v44.a("Allocated buffer does not have NIO buffer");
                return;
            }
            ByteBuffer byteBufferF = allocatedBuffer.f();
            if (!byteBufferF.isDirect()) {
                v44.a("Allocator returned non-direct buffer");
                return;
            }
            t0();
            this.c.addFirst(allocatedBuffer);
            this.e = byteBufferF;
            Java8Compatibility.a(byteBufferF, byteBufferF.capacity());
            Java8Compatibility.c(this.e, 0);
            long jK = UnsafeUtil.k(this.e);
            this.f = jK;
            long jLimit = jK + (this.e.limit() - 1);
            this.g = jLimit;
            this.h = jLimit;
        }

        private int x0() {
            return r0() + 1;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void A(int i, ByteString byteString) {
            try {
                byteString.Y(this);
                L(10);
                p0(byteString.size());
                k0(i, 2);
            } catch (IOException e) {
                cx0.a(e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void B(byte[] bArr, int i, int i2) {
            if (x0() < i2) {
                v0(i2);
            }
            this.h -= i2;
            Java8Compatibility.c(this.e, r0() + 1);
            this.e.put(bArr, i, i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void C(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (x0() < iRemaining) {
                this.d += iRemaining;
                this.c.addFirst(AllocatedBuffer.i(byteBuffer));
                u0();
            } else {
                this.h -= iRemaining;
                Java8Compatibility.c(this.e, r0() + 1);
                this.e.put(byteBuffer);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void D(byte[] bArr, int i, int i2) {
            if (x0() < i2) {
                this.d += i2;
                this.c.addFirst(AllocatedBuffer.k(bArr, i, i2));
                u0();
            } else {
                this.h -= i2;
                Java8Compatibility.c(this.e, r0() + 1);
                this.e.put(bArr, i, i2);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public int G() {
            return this.d + s0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void L(int i) {
            if (x0() < i) {
                v0(i);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void M(boolean z) {
            y0(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void R(int i) {
            long j = this.h;
            this.h = j - 1;
            UnsafeUtil.Q(j, (byte) (i >> 24));
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (i >> 16));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (i >> 8));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) i);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void U(long j) {
            long j2 = this.h;
            this.h = j2 - 1;
            UnsafeUtil.Q(j2, (byte) (j >> 56));
            long j3 = this.h;
            this.h = j3 - 1;
            UnsafeUtil.Q(j3, (byte) (j >> 48));
            long j4 = this.h;
            this.h = j4 - 1;
            UnsafeUtil.Q(j4, (byte) (j >> 40));
            long j5 = this.h;
            this.h = j5 - 1;
            UnsafeUtil.Q(j5, (byte) (j >> 32));
            long j6 = this.h;
            this.h = j6 - 1;
            UnsafeUtil.Q(j6, (byte) (j >> 24));
            long j7 = this.h;
            this.h = j7 - 1;
            UnsafeUtil.Q(j7, (byte) (j >> 16));
            long j8 = this.h;
            this.h = j8 - 1;
            UnsafeUtil.Q(j8, (byte) (j >> 8));
            long j9 = this.h;
            this.h = j9 - 1;
            UnsafeUtil.Q(j9, (byte) j);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void Z(int i) {
            if (i >= 0) {
                p0(i);
            } else {
                q0(i);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void e0(int i) {
            p0(CodedOutputStream.z0(i));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void g(int i, Object obj) {
            int iG = G();
            Protobuf.a().e(obj, this);
            int iG2 = G() - iG;
            L(10);
            p0(iG2);
            k0(i, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void h0(long j) {
            q0(CodedOutputStream.A0(j));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void i(int i) {
            k0(i, 3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void k0(int i, int i2) {
            p0(WireFormat.c(i, i2));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void p(int i) {
            k0(i, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void p0(int i) {
            if ((i & (-128)) == 0) {
                C0(i);
                return;
            }
            if ((i & (-16384)) == 0) {
                E0(i);
                return;
            }
            if (((-2097152) & i) == 0) {
                D0(i);
            } else if (((-268435456) & i) == 0) {
                B0(i);
            } else {
                A0(i);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void q0(long j) {
            switch (BinaryWriter.F(j)) {
                case 1:
                    J0(j);
                    break;
                case 2:
                    O0(j);
                    break;
                case 3:
                    N0(j);
                    break;
                case 4:
                    H0(j);
                    break;
                case 5:
                    G0(j);
                    break;
                case 6:
                    L0(j);
                    break;
                case 7:
                    K0(j);
                    break;
                case 8:
                    F0(j);
                    break;
                case 9:
                    I0(j);
                    break;
                case 10:
                    M0(j);
                    break;
            }
        }

        public final int r0() {
            return (int) (this.h - this.f);
        }

        public void t0() {
            if (this.e != null) {
                this.d += s0();
                Java8Compatibility.c(this.e, r0() + 1);
                this.e = null;
                this.h = 0L;
                this.g = 0L;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void v(int i, Object obj, Schema schema) {
            int iG = G();
            schema.i(obj, this);
            int iG2 = G() - iG;
            L(10);
            p0(iG2);
            k0(i, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeBool(int i, boolean z) {
            L(6);
            y0(z ? (byte) 1 : (byte) 0);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeFixed32(int i, int i2) {
            L(9);
            R(i2);
            k0(i, 5);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeFixed64(int i, long j) {
            L(13);
            U(j);
            k0(i, 1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeInt32(int i, int i2) {
            L(15);
            Z(i2);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeSInt32(int i, int i2) {
            L(10);
            e0(i2);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeSInt64(int i, long j) {
            L(15);
            h0(j);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeString(int i, String str) {
            int iG = G();
            z0(str);
            int iG2 = G() - iG;
            L(10);
            p0(iG2);
            k0(i, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeUInt32(int i, int i2) {
            L(10);
            p0(i2);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeUInt64(int i, long j) {
            L(15);
            q0(j);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void x(int i, Object obj, Schema schema) {
            k0(i, 4);
            schema.i(obj, this);
            k0(i, 3);
        }

        public void y0(byte b) {
            long j = this.h;
            this.h = j - 1;
            UnsafeUtil.Q(j, b);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void z0(String str) {
            char cCharAt;
            L(str.length());
            int length = str.length();
            while (true) {
                length--;
                if (length < 0 || (cCharAt = str.charAt(length)) >= '\u0080') {
                    break;
                }
                long j = this.h;
                this.h = j - 1;
                UnsafeUtil.Q(j, (byte) cCharAt);
            }
            if (length == -1) {
                return;
            }
            while (length >= 0) {
                char cCharAt2 = str.charAt(length);
                if (cCharAt2 < '\u0080') {
                    long j2 = this.h;
                    if (j2 >= this.f) {
                        this.h = j2 - 1;
                        UnsafeUtil.Q(j2, (byte) cCharAt2);
                    } else if (cCharAt2 < '\u0800') {
                        long j3 = this.h;
                        if (j3 > this.f) {
                            this.h = j3 - 1;
                            UnsafeUtil.Q(j3, (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                            long j4 = this.h;
                            this.h = j4 - 1;
                            UnsafeUtil.Q(j4, (byte) ((cCharAt2 >>> 6) | 960));
                        } else if (cCharAt2 < '\ud800' || '\udfff' < cCharAt2) {
                            long j5 = this.h;
                            if (j5 > this.f + 1) {
                                this.h = j5 - 1;
                                UnsafeUtil.Q(j5, (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                long j6 = this.h;
                                this.h = j6 - 1;
                                UnsafeUtil.Q(j6, (byte) (((cCharAt2 >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                long j7 = this.h;
                                this.h = j7 - 1;
                                UnsafeUtil.Q(j7, (byte) ((cCharAt2 >>> '\f') | 480));
                            } else {
                                if (this.h > this.f + 2) {
                                    if (length != 0) {
                                        char cCharAt3 = str.charAt(length - 1);
                                        if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                            length--;
                                            int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                            long j8 = this.h;
                                            this.h = j8 - 1;
                                            UnsafeUtil.Q(j8, (byte) ((codePoint & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                            long j9 = this.h;
                                            this.h = j9 - 1;
                                            UnsafeUtil.Q(j9, (byte) (((codePoint >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                            long j10 = this.h;
                                            this.h = j10 - 1;
                                            UnsafeUtil.Q(j10, (byte) (((codePoint >>> 12) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                            long j11 = this.h;
                                            this.h = j11 - 1;
                                            UnsafeUtil.Q(j11, (byte) ((codePoint >>> 18) | 240));
                                        }
                                    }
                                    throw new Utf8.UnpairedSurrogateException(length - 1, length);
                                }
                                L(length);
                                length++;
                            }
                        }
                    }
                }
                length--;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class UnsafeHeapWriter extends BinaryWriter {
        public AllocatedBuffer e;
        public byte[] f;
        public long g;
        public long h;
        public long i;
        public long j;
        public long k;

        private void A0(int i) {
            byte[] bArr = this.f;
            long j = this.k;
            this.k = j - 1;
            UnsafeUtil.R(bArr, j, (byte) (i >>> 28));
            byte[] bArr2 = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr2, j2, (byte) (((i >>> 21) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            byte[] bArr3 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr3, j3, (byte) (((i >>> 14) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            byte[] bArr4 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr4, j4, (byte) (((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            byte[] bArr5 = this.f;
            long j5 = this.k;
            this.k = j5 - 1;
            UnsafeUtil.R(bArr5, j5, (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private void B0(int i) {
            byte[] bArr = this.f;
            long j = this.k;
            this.k = j - 1;
            UnsafeUtil.R(bArr, j, (byte) (i >>> 21));
            byte[] bArr2 = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr2, j2, (byte) (((i >>> 14) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            byte[] bArr3 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr3, j3, (byte) (((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            byte[] bArr4 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr4, j4, (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private void C0(int i) {
            byte[] bArr = this.f;
            long j = this.k;
            this.k = j - 1;
            UnsafeUtil.R(bArr, j, (byte) i);
        }

        private void D0(int i) {
            byte[] bArr = this.f;
            long j = this.k;
            this.k = j - 1;
            UnsafeUtil.R(bArr, j, (byte) (i >>> 14));
            byte[] bArr2 = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr2, j2, (byte) (((i >>> 7) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
            byte[] bArr3 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr3, j3, (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private void E0(int i) {
            byte[] bArr = this.f;
            long j = this.k;
            this.k = j - 1;
            UnsafeUtil.R(bArr, j, (byte) (i >>> 7));
            byte[] bArr2 = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr2, j2, (byte) ((i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private void F0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (j >>> 49));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) (((j >>> 42) & 127) | 128));
            byte[] bArr3 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr3, j4, (byte) (((j >>> 35) & 127) | 128));
            byte[] bArr4 = this.f;
            long j5 = this.k;
            this.k = j5 - 1;
            UnsafeUtil.R(bArr4, j5, (byte) (((j >>> 28) & 127) | 128));
            byte[] bArr5 = this.f;
            long j6 = this.k;
            this.k = j6 - 1;
            UnsafeUtil.R(bArr5, j6, (byte) (((j >>> 21) & 127) | 128));
            byte[] bArr6 = this.f;
            long j7 = this.k;
            this.k = j7 - 1;
            UnsafeUtil.R(bArr6, j7, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr7 = this.f;
            long j8 = this.k;
            this.k = j8 - 1;
            UnsafeUtil.R(bArr7, j8, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr8 = this.f;
            long j9 = this.k;
            this.k = j9 - 1;
            UnsafeUtil.R(bArr8, j9, (byte) ((j & 127) | 128));
        }

        private void G0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (j >>> 28));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) (((j >>> 21) & 127) | 128));
            byte[] bArr3 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr3, j4, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr4 = this.f;
            long j5 = this.k;
            this.k = j5 - 1;
            UnsafeUtil.R(bArr4, j5, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr5 = this.f;
            long j6 = this.k;
            this.k = j6 - 1;
            UnsafeUtil.R(bArr5, j6, (byte) ((j & 127) | 128));
        }

        private void H0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (j >>> 21));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr3 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr3, j4, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr4 = this.f;
            long j5 = this.k;
            this.k = j5 - 1;
            UnsafeUtil.R(bArr4, j5, (byte) ((j & 127) | 128));
        }

        private void I0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (j >>> 56));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) (((j >>> 49) & 127) | 128));
            byte[] bArr3 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr3, j4, (byte) (((j >>> 42) & 127) | 128));
            byte[] bArr4 = this.f;
            long j5 = this.k;
            this.k = j5 - 1;
            UnsafeUtil.R(bArr4, j5, (byte) (((j >>> 35) & 127) | 128));
            byte[] bArr5 = this.f;
            long j6 = this.k;
            this.k = j6 - 1;
            UnsafeUtil.R(bArr5, j6, (byte) (((j >>> 28) & 127) | 128));
            byte[] bArr6 = this.f;
            long j7 = this.k;
            this.k = j7 - 1;
            UnsafeUtil.R(bArr6, j7, (byte) (((j >>> 21) & 127) | 128));
            byte[] bArr7 = this.f;
            long j8 = this.k;
            this.k = j8 - 1;
            UnsafeUtil.R(bArr7, j8, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr8 = this.f;
            long j9 = this.k;
            this.k = j9 - 1;
            UnsafeUtil.R(bArr8, j9, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr9 = this.f;
            long j10 = this.k;
            this.k = j10 - 1;
            UnsafeUtil.R(bArr9, j10, (byte) ((j & 127) | 128));
        }

        private void J0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) j);
        }

        private void K0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (j >>> 42));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) (((j >>> 35) & 127) | 128));
            byte[] bArr3 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr3, j4, (byte) (((j >>> 28) & 127) | 128));
            byte[] bArr4 = this.f;
            long j5 = this.k;
            this.k = j5 - 1;
            UnsafeUtil.R(bArr4, j5, (byte) (((j >>> 21) & 127) | 128));
            byte[] bArr5 = this.f;
            long j6 = this.k;
            this.k = j6 - 1;
            UnsafeUtil.R(bArr5, j6, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr6 = this.f;
            long j7 = this.k;
            this.k = j7 - 1;
            UnsafeUtil.R(bArr6, j7, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr7 = this.f;
            long j8 = this.k;
            this.k = j8 - 1;
            UnsafeUtil.R(bArr7, j8, (byte) ((j & 127) | 128));
        }

        private void L0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (j >>> 35));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) (((j >>> 28) & 127) | 128));
            byte[] bArr3 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr3, j4, (byte) (((j >>> 21) & 127) | 128));
            byte[] bArr4 = this.f;
            long j5 = this.k;
            this.k = j5 - 1;
            UnsafeUtil.R(bArr4, j5, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr5 = this.f;
            long j6 = this.k;
            this.k = j6 - 1;
            UnsafeUtil.R(bArr5, j6, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr6 = this.f;
            long j7 = this.k;
            this.k = j7 - 1;
            UnsafeUtil.R(bArr6, j7, (byte) ((j & 127) | 128));
        }

        private void M0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (j >>> 63));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) (((j >>> 56) & 127) | 128));
            byte[] bArr3 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr3, j4, (byte) (((j >>> 49) & 127) | 128));
            byte[] bArr4 = this.f;
            long j5 = this.k;
            this.k = j5 - 1;
            UnsafeUtil.R(bArr4, j5, (byte) (((j >>> 42) & 127) | 128));
            byte[] bArr5 = this.f;
            long j6 = this.k;
            this.k = j6 - 1;
            UnsafeUtil.R(bArr5, j6, (byte) (((j >>> 35) & 127) | 128));
            byte[] bArr6 = this.f;
            long j7 = this.k;
            this.k = j7 - 1;
            UnsafeUtil.R(bArr6, j7, (byte) (((j >>> 28) & 127) | 128));
            byte[] bArr7 = this.f;
            long j8 = this.k;
            this.k = j8 - 1;
            UnsafeUtil.R(bArr7, j8, (byte) (((j >>> 21) & 127) | 128));
            byte[] bArr8 = this.f;
            long j9 = this.k;
            this.k = j9 - 1;
            UnsafeUtil.R(bArr8, j9, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr9 = this.f;
            long j10 = this.k;
            this.k = j10 - 1;
            UnsafeUtil.R(bArr9, j10, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr10 = this.f;
            long j11 = this.k;
            this.k = j11 - 1;
            UnsafeUtil.R(bArr10, j11, (byte) ((j & 127) | 128));
        }

        private void N0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (((int) j) >>> 14));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr3 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr3, j4, (byte) ((j & 127) | 128));
        }

        private void O0(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (j >>> 7));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) ((((int) j) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
        }

        private void u0() {
            w0(J());
        }

        private void v0(int i) {
            w0(K(i));
        }

        private void w0(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.c()) {
                v44.a("Allocator returned non-heap buffer");
                return;
            }
            t0();
            this.c.addFirst(allocatedBuffer);
            this.e = allocatedBuffer;
            this.f = allocatedBuffer.a();
            long jB = allocatedBuffer.b();
            this.h = allocatedBuffer.e() + jB;
            long jG = jB + allocatedBuffer.g();
            this.g = jG;
            this.i = jG - 1;
            long j = this.h - 1;
            this.j = j;
            this.k = j;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void A(int i, ByteString byteString) {
            try {
                byteString.Y(this);
                L(10);
                p0(byteString.size());
                k0(i, 2);
            } catch (IOException e) {
                cx0.a(e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void B(byte[] bArr, int i, int i2) {
            if (i < 0 || i + i2 > bArr.length) {
                kr3.a("value.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            L(i2);
            this.k -= i2;
            System.arraycopy(bArr, i, this.f, r0() + 1, i2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void C(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (x0() < iRemaining) {
                this.d += iRemaining;
                this.c.addFirst(AllocatedBuffer.i(byteBuffer));
                u0();
            }
            this.k -= iRemaining;
            byteBuffer.get(this.f, r0() + 1, iRemaining);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void D(byte[] bArr, int i, int i2) {
            if (i < 0 || i + i2 > bArr.length) {
                kr3.a("value.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            if (x0() >= i2) {
                this.k -= i2;
                System.arraycopy(bArr, i, this.f, r0() + 1, i2);
            } else {
                this.d += i2;
                this.c.addFirst(AllocatedBuffer.k(bArr, i, i2));
                u0();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public int G() {
            return this.d + s0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void L(int i) {
            if (x0() < i) {
                v0(i);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void M(boolean z) {
            y0(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void R(int i) {
            byte[] bArr = this.f;
            long j = this.k;
            this.k = j - 1;
            UnsafeUtil.R(bArr, j, (byte) (i >> 24));
            byte[] bArr2 = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr2, j2, (byte) (i >> 16));
            byte[] bArr3 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr3, j3, (byte) (i >> 8));
            byte[] bArr4 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr4, j4, (byte) i);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void U(long j) {
            byte[] bArr = this.f;
            long j2 = this.k;
            this.k = j2 - 1;
            UnsafeUtil.R(bArr, j2, (byte) (j >> 56));
            byte[] bArr2 = this.f;
            long j3 = this.k;
            this.k = j3 - 1;
            UnsafeUtil.R(bArr2, j3, (byte) (j >> 48));
            byte[] bArr3 = this.f;
            long j4 = this.k;
            this.k = j4 - 1;
            UnsafeUtil.R(bArr3, j4, (byte) (j >> 40));
            byte[] bArr4 = this.f;
            long j5 = this.k;
            this.k = j5 - 1;
            UnsafeUtil.R(bArr4, j5, (byte) (j >> 32));
            byte[] bArr5 = this.f;
            long j6 = this.k;
            this.k = j6 - 1;
            UnsafeUtil.R(bArr5, j6, (byte) (j >> 24));
            byte[] bArr6 = this.f;
            long j7 = this.k;
            this.k = j7 - 1;
            UnsafeUtil.R(bArr6, j7, (byte) (j >> 16));
            byte[] bArr7 = this.f;
            long j8 = this.k;
            this.k = j8 - 1;
            UnsafeUtil.R(bArr7, j8, (byte) (j >> 8));
            byte[] bArr8 = this.f;
            long j9 = this.k;
            this.k = j9 - 1;
            UnsafeUtil.R(bArr8, j9, (byte) j);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void Z(int i) {
            if (i >= 0) {
                p0(i);
            } else {
                q0(i);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void e0(int i) {
            p0(CodedOutputStream.z0(i));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void g(int i, Object obj) {
            int iG = G();
            Protobuf.a().e(obj, this);
            int iG2 = G() - iG;
            L(10);
            p0(iG2);
            k0(i, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void h0(long j) {
            q0(CodedOutputStream.A0(j));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void i(int i) {
            k0(i, 3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void k0(int i, int i2) {
            p0(WireFormat.c(i, i2));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void p(int i) {
            k0(i, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void p0(int i) {
            if ((i & (-128)) == 0) {
                C0(i);
                return;
            }
            if ((i & (-16384)) == 0) {
                E0(i);
                return;
            }
            if (((-2097152) & i) == 0) {
                D0(i);
            } else if (((-268435456) & i) == 0) {
                B0(i);
            } else {
                A0(i);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryWriter
        public void q0(long j) {
            switch (BinaryWriter.F(j)) {
                case 1:
                    J0(j);
                    break;
                case 2:
                    O0(j);
                    break;
                case 3:
                    N0(j);
                    break;
                case 4:
                    H0(j);
                    break;
                case 5:
                    G0(j);
                    break;
                case 6:
                    L0(j);
                    break;
                case 7:
                    K0(j);
                    break;
                case 8:
                    F0(j);
                    break;
                case 9:
                    I0(j);
                    break;
                case 10:
                    M0(j);
                    break;
            }
        }

        public final int r0() {
            return (int) this.k;
        }

        public int s0() {
            return (int) (this.j - this.k);
        }

        public void t0() {
            if (this.e != null) {
                this.d += s0();
                this.e.h((r0() - this.e.b()) + 1);
                this.e = null;
                this.k = 0L;
                this.j = 0L;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void v(int i, Object obj, Schema schema) {
            int iG = G();
            schema.i(obj, this);
            int iG2 = G() - iG;
            L(10);
            p0(iG2);
            k0(i, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeBool(int i, boolean z) {
            L(6);
            y0(z ? (byte) 1 : (byte) 0);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeFixed32(int i, int i2) {
            L(9);
            R(i2);
            k0(i, 5);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeFixed64(int i, long j) {
            L(13);
            U(j);
            k0(i, 1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeInt32(int i, int i2) {
            L(15);
            Z(i2);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeSInt32(int i, int i2) {
            L(10);
            e0(i2);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeSInt64(int i, long j) {
            L(15);
            h0(j);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeString(int i, String str) {
            int iG = G();
            z0(str);
            int iG2 = G() - iG;
            L(10);
            p0(iG2);
            k0(i, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeUInt32(int i, int i2) {
            L(10);
            p0(i2);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void writeUInt64(int i, long j) {
            L(15);
            q0(j);
            k0(i, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Writer
        public void x(int i, Object obj, Schema schema) {
            k0(i, 4);
            schema.i(obj, this);
            k0(i, 3);
        }

        public int x0() {
            return (int) (this.k - this.i);
        }

        public void y0(byte b) {
            byte[] bArr = this.f;
            long j = this.k;
            this.k = j - 1;
            UnsafeUtil.R(bArr, j, b);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void z0(String str) {
            char cCharAt;
            L(str.length());
            int length = str.length();
            while (true) {
                length--;
                if (length < 0 || (cCharAt = str.charAt(length)) >= '\u0080') {
                    break;
                }
                byte[] bArr = this.f;
                long j = this.k;
                this.k = j - 1;
                UnsafeUtil.R(bArr, j, (byte) cCharAt);
            }
            if (length == -1) {
                return;
            }
            while (length >= 0) {
                char cCharAt2 = str.charAt(length);
                if (cCharAt2 < '\u0080') {
                    long j2 = this.k;
                    if (j2 > this.i) {
                        byte[] bArr2 = this.f;
                        this.k = j2 - 1;
                        UnsafeUtil.R(bArr2, j2, (byte) cCharAt2);
                    } else if (cCharAt2 < '\u0800') {
                        long j3 = this.k;
                        if (j3 > this.g) {
                            byte[] bArr3 = this.f;
                            this.k = j3 - 1;
                            UnsafeUtil.R(bArr3, j3, (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                            byte[] bArr4 = this.f;
                            long j4 = this.k;
                            this.k = j4 - 1;
                            UnsafeUtil.R(bArr4, j4, (byte) ((cCharAt2 >>> 6) | 960));
                        } else if (cCharAt2 < '\ud800' || '\udfff' < cCharAt2) {
                            long j5 = this.k;
                            if (j5 > this.g + 1) {
                                byte[] bArr5 = this.f;
                                this.k = j5 - 1;
                                UnsafeUtil.R(bArr5, j5, (byte) ((cCharAt2 & '?') | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                byte[] bArr6 = this.f;
                                long j6 = this.k;
                                this.k = j6 - 1;
                                UnsafeUtil.R(bArr6, j6, (byte) (((cCharAt2 >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                byte[] bArr7 = this.f;
                                long j7 = this.k;
                                this.k = j7 - 1;
                                UnsafeUtil.R(bArr7, j7, (byte) ((cCharAt2 >>> '\f') | 480));
                            } else {
                                if (this.k > this.g + 2) {
                                    if (length != 0) {
                                        char cCharAt3 = str.charAt(length - 1);
                                        if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                            length--;
                                            int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                            byte[] bArr8 = this.f;
                                            long j8 = this.k;
                                            this.k = j8 - 1;
                                            UnsafeUtil.R(bArr8, j8, (byte) ((codePoint & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                            byte[] bArr9 = this.f;
                                            long j9 = this.k;
                                            this.k = j9 - 1;
                                            UnsafeUtil.R(bArr9, j9, (byte) (((codePoint >>> 6) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                            byte[] bArr10 = this.f;
                                            long j10 = this.k;
                                            this.k = j10 - 1;
                                            UnsafeUtil.R(bArr10, j10, (byte) (((codePoint >>> 12) & 63) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE));
                                            byte[] bArr11 = this.f;
                                            long j11 = this.k;
                                            this.k = j11 - 1;
                                            UnsafeUtil.R(bArr11, j11, (byte) ((codePoint >>> 18) | 240));
                                        }
                                    }
                                    throw new Utf8.UnpairedSurrogateException(length - 1, length);
                                }
                                L(length);
                                length++;
                            }
                        }
                    }
                }
                length--;
            }
        }
    }

    public static byte F(long j) {
        byte b;
        if (((-128) & j) == 0) {
            return (byte) 1;
        }
        if (j < 0) {
            return (byte) 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            b = 6;
        } else {
            b = 2;
        }
        if (((-2097152) & j) != 0) {
            b = (byte) (b + 2);
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? (byte) (b + 1) : b;
    }

    public static final void d0(Writer writer, int i, WireFormat.FieldType fieldType, Object obj) {
        switch (AnonymousClass1.a[fieldType.ordinal()]) {
            case 1:
                writer.writeBool(i, ((Boolean) obj).booleanValue());
                break;
            case 2:
                writer.writeFixed32(i, ((Integer) obj).intValue());
                break;
            case 3:
                writer.writeFixed64(i, ((Long) obj).longValue());
                break;
            case 4:
                writer.writeInt32(i, ((Integer) obj).intValue());
                break;
            case 5:
                writer.writeInt64(i, ((Long) obj).longValue());
                break;
            case 6:
                writer.writeSFixed32(i, ((Integer) obj).intValue());
                break;
            case 7:
                writer.writeSFixed64(i, ((Long) obj).longValue());
                break;
            case 8:
                writer.writeSInt32(i, ((Integer) obj).intValue());
                break;
            case 9:
                writer.writeSInt64(i, ((Long) obj).longValue());
                break;
            case 10:
                writer.writeString(i, (String) obj);
                break;
            case 11:
                writer.writeUInt32(i, ((Integer) obj).intValue());
                break;
            case 12:
                writer.writeUInt64(i, ((Long) obj).longValue());
                break;
            case 13:
                writer.writeFloat(i, ((Float) obj).floatValue());
                break;
            case 14:
                writer.writeDouble(i, ((Double) obj).doubleValue());
                break;
            case 15:
                writer.g(i, obj);
                break;
            case 16:
                writer.A(i, (ByteString) obj);
                break;
            case 17:
                if (!(obj instanceof Internal.EnumLite)) {
                    if (!(obj instanceof Integer)) {
                        kn.a("Unexpected type for enum in map.");
                        break;
                    } else {
                        writer.writeEnum(i, ((Integer) obj).intValue());
                        break;
                    }
                } else {
                    writer.writeEnum(i, ((Internal.EnumLite) obj).getNumber());
                    break;
                }
            default:
                jq0.a("Unsupported map value type for: ", fieldType);
                break;
        }
    }

    public abstract int G();

    public final AllocatedBuffer H() {
        return this.a.a(this.b);
    }

    public final AllocatedBuffer I(int i) {
        return this.a.a(Math.max(i, this.b));
    }

    public final AllocatedBuffer J() {
        return this.a.b(this.b);
    }

    public final AllocatedBuffer K(int i) {
        return this.a.b(Math.max(i, this.b));
    }

    public abstract void L(int i);

    public abstract void M(boolean z);

    public final void N(int i, BooleanArrayList booleanArrayList, boolean z) {
        if (!z) {
            for (int size = booleanArrayList.size() - 1; size >= 0; size--) {
                writeBool(i, booleanArrayList.getBoolean(size));
            }
            return;
        }
        L(booleanArrayList.size() + 10);
        int iG = G();
        for (int size2 = booleanArrayList.size() - 1; size2 >= 0; size2--) {
            M(booleanArrayList.getBoolean(size2));
        }
        p0(G() - iG);
        k0(i, 2);
    }

    public final void O(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeBool(i, ((Boolean) list.get(size)).booleanValue());
            }
            return;
        }
        L(list.size() + 10);
        int iG = G();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            M(((Boolean) list.get(size2)).booleanValue());
        }
        p0(G() - iG);
        k0(i, 2);
    }

    public final void P(int i, DoubleArrayList doubleArrayList, boolean z) {
        if (!z) {
            for (int size = doubleArrayList.size() - 1; size >= 0; size--) {
                writeDouble(i, doubleArrayList.getDouble(size));
            }
            return;
        }
        L((doubleArrayList.size() * 8) + 10);
        int iG = G();
        for (int size2 = doubleArrayList.size() - 1; size2 >= 0; size2--) {
            U(Double.doubleToRawLongBits(doubleArrayList.getDouble(size2)));
        }
        p0(G() - iG);
        k0(i, 2);
    }

    public final void Q(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeDouble(i, ((Double) list.get(size)).doubleValue());
            }
            return;
        }
        L((list.size() * 8) + 10);
        int iG = G();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            U(Double.doubleToRawLongBits(((Double) list.get(size2)).doubleValue()));
        }
        p0(G() - iG);
        k0(i, 2);
    }

    public abstract void R(int i);

    public final void S(int i, IntArrayList intArrayList, boolean z) {
        if (!z) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeFixed32(i, intArrayList.getInt(size));
            }
            return;
        }
        L((intArrayList.size() * 4) + 10);
        int iG = G();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            R(intArrayList.getInt(size2));
        }
        p0(G() - iG);
        k0(i, 2);
    }

    public final void T(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeFixed32(i, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        L((list.size() * 4) + 10);
        int iG = G();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            R(((Integer) list.get(size2)).intValue());
        }
        p0(G() - iG);
        k0(i, 2);
    }

    public abstract void U(long j);

    public final void V(int i, LongArrayList longArrayList, boolean z) {
        if (!z) {
            for (int size = longArrayList.size() - 1; size >= 0; size--) {
                writeFixed64(i, longArrayList.getLong(size));
            }
            return;
        }
        L((longArrayList.size() * 8) + 10);
        int iG = G();
        for (int size2 = longArrayList.size() - 1; size2 >= 0; size2--) {
            U(longArrayList.getLong(size2));
        }
        p0(G() - iG);
        k0(i, 2);
    }

    public final void W(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeFixed64(i, ((Long) list.get(size)).longValue());
            }
            return;
        }
        L((list.size() * 8) + 10);
        int iG = G();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            U(((Long) list.get(size2)).longValue());
        }
        p0(G() - iG);
        k0(i, 2);
    }

    public final void X(int i, FloatArrayList floatArrayList, boolean z) {
        if (!z) {
            for (int size = floatArrayList.size() - 1; size >= 0; size--) {
                writeFloat(i, floatArrayList.getFloat(size));
            }
            return;
        }
        L((floatArrayList.size() * 4) + 10);
        int iG = G();
        for (int size2 = floatArrayList.size() - 1; size2 >= 0; size2--) {
            R(Float.floatToRawIntBits(floatArrayList.getFloat(size2)));
        }
        p0(G() - iG);
        k0(i, 2);
    }

    public final void Y(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeFloat(i, ((Float) list.get(size)).floatValue());
            }
            return;
        }
        L((list.size() * 4) + 10);
        int iG = G();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            R(Float.floatToRawIntBits(((Float) list.get(size2)).floatValue()));
        }
        p0(G() - iG);
        k0(i, 2);
    }

    public abstract void Z(int i);

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void a(int i, List list, boolean z) {
        if (list instanceof FloatArrayList) {
            X(i, (FloatArrayList) list, z);
        } else {
            Y(i, list, z);
        }
    }

    public final void a0(int i, IntArrayList intArrayList, boolean z) {
        if (!z) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeInt32(i, intArrayList.getInt(size));
            }
            return;
        }
        L((intArrayList.size() * 10) + 10);
        int iG = G();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            Z(intArrayList.getInt(size2));
        }
        p0(G() - iG);
        k0(i, 2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void b(int i, Object obj) {
        k0(1, 4);
        if (obj instanceof ByteString) {
            A(3, (ByteString) obj);
        } else {
            g(3, obj);
        }
        writeUInt32(2, i);
        k0(1, 3);
    }

    public final void b0(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeInt32(i, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        L((list.size() * 10) + 10);
        int iG = G();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Z(((Integer) list.get(size2)).intValue());
        }
        p0(G() - iG);
        k0(i, 2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void c(int i, List list, boolean z) {
        j(i, list, z);
    }

    public final void c0(int i, Object obj) {
        if (obj instanceof String) {
            writeString(i, (String) obj);
        } else {
            A(i, (ByteString) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void d(int i, List list, boolean z) {
        if (list instanceof LongArrayList) {
            n0(i, (LongArrayList) list, z);
        } else {
            o0(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final Writer.FieldOrder e() {
        return Writer.FieldOrder.DESCENDING;
    }

    public abstract void e0(int i);

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void f(int i, List list) {
        if (!(list instanceof LazyStringList)) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeString(i, (String) list.get(size));
            }
            return;
        }
        LazyStringList lazyStringList = (LazyStringList) list;
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            c0(i, lazyStringList.getRaw(size2));
        }
    }

    public final void f0(int i, IntArrayList intArrayList, boolean z) {
        if (!z) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeSInt32(i, intArrayList.getInt(size));
            }
            return;
        }
        L((intArrayList.size() * 5) + 10);
        int iG = G();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            e0(intArrayList.getInt(size2));
        }
        p0(G() - iG);
        k0(i, 2);
    }

    public final void g0(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeSInt32(i, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        L((list.size() * 5) + 10);
        int iG = G();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            e0(((Integer) list.get(size2)).intValue());
        }
        p0(G() - iG);
        k0(i, 2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void h(int i, List list, boolean z) {
        if (list instanceof IntArrayList) {
            a0(i, (IntArrayList) list, z);
        } else {
            b0(i, list, z);
        }
    }

    public abstract void h0(long j);

    public final void i0(int i, LongArrayList longArrayList, boolean z) {
        if (!z) {
            for (int size = longArrayList.size() - 1; size >= 0; size--) {
                writeSInt64(i, longArrayList.getLong(size));
            }
            return;
        }
        L((longArrayList.size() * 10) + 10);
        int iG = G();
        for (int size2 = longArrayList.size() - 1; size2 >= 0; size2--) {
            h0(longArrayList.getLong(size2));
        }
        p0(G() - iG);
        k0(i, 2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void j(int i, List list, boolean z) {
        if (list instanceof LongArrayList) {
            V(i, (LongArrayList) list, z);
        } else {
            W(i, list, z);
        }
    }

    public final void j0(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeSInt64(i, ((Long) list.get(size)).longValue());
            }
            return;
        }
        L((list.size() * 10) + 10);
        int iG = G();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            h0(((Long) list.get(size2)).longValue());
        }
        p0(G() - iG);
        k0(i, 2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void k(int i, List list, boolean z) {
        l(i, list, z);
    }

    public abstract void k0(int i, int i2);

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void l(int i, List list, boolean z) {
        if (list instanceof IntArrayList) {
            S(i, (IntArrayList) list, z);
        } else {
            T(i, list, z);
        }
    }

    public final void l0(int i, IntArrayList intArrayList, boolean z) {
        if (!z) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeUInt32(i, intArrayList.getInt(size));
            }
            return;
        }
        L((intArrayList.size() * 5) + 10);
        int iG = G();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            p0(intArrayList.getInt(size2));
        }
        p0(G() - iG);
        k0(i, 2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void m(int i, List list, boolean z) {
        if (list instanceof BooleanArrayList) {
            N(i, (BooleanArrayList) list, z);
        } else {
            O(i, list, z);
        }
    }

    public final void m0(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeUInt32(i, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        L((list.size() * 5) + 10);
        int iG = G();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            p0(((Integer) list.get(size2)).intValue());
        }
        p0(G() - iG);
        k0(i, 2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void n(int i, List list, boolean z) {
        if (list instanceof IntArrayList) {
            l0(i, (IntArrayList) list, z);
        } else {
            m0(i, list, z);
        }
    }

    public final void n0(int i, LongArrayList longArrayList, boolean z) {
        if (!z) {
            for (int size = longArrayList.size() - 1; size >= 0; size--) {
                writeUInt64(i, longArrayList.getLong(size));
            }
            return;
        }
        L((longArrayList.size() * 10) + 10);
        int iG = G();
        for (int size2 = longArrayList.size() - 1; size2 >= 0; size2--) {
            q0(longArrayList.getLong(size2));
        }
        p0(G() - iG);
        k0(i, 2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void o(int i, List list, boolean z) {
        if (list instanceof LongArrayList) {
            i0(i, (LongArrayList) list, z);
        } else {
            j0(i, list, z);
        }
    }

    public final void o0(int i, List list, boolean z) {
        if (!z) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeUInt64(i, ((Long) list.get(size)).longValue());
            }
            return;
        }
        L((list.size() * 10) + 10);
        int iG = G();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            q0(((Long) list.get(size2)).longValue());
        }
        p0(G() - iG);
        k0(i, 2);
    }

    public abstract void p0(int i);

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void q(int i, List list, boolean z) {
        if (list instanceof IntArrayList) {
            f0(i, (IntArrayList) list, z);
        } else {
            g0(i, list, z);
        }
    }

    public abstract void q0(long j);

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void r(int i, List list, boolean z) {
        d(i, list, z);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void s(int i, List list, boolean z) {
        h(i, list, z);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void t(int i, List list, boolean z) {
        if (list instanceof DoubleArrayList) {
            P(i, (DoubleArrayList) list, z);
        } else {
            Q(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void u(int i, List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            A(i, (ByteString) list.get(size));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public void w(int i, MapEntryLite.Metadata metadata, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            int iG = G();
            d0(this, 2, metadata.c, entry.getValue());
            d0(this, 1, metadata.a, entry.getKey());
            p0(G() - iG);
            k0(i, 2);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void writeDouble(int i, double d) {
        writeFixed64(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void writeEnum(int i, int i2) {
        writeInt32(i, i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void writeFloat(int i, float f) {
        writeFixed32(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void writeInt64(int i, long j) {
        writeUInt64(i, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void writeSFixed32(int i, int i2) {
        writeFixed32(i, i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void writeSFixed64(int i, long j) {
        writeFixed64(i, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void y(int i, List list, Schema schema) {
        for (int size = list.size() - 1; size >= 0; size--) {
            x(i, list.get(size), schema);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Writer
    public final void z(int i, List list, Schema schema) {
        for (int size = list.size() - 1; size >= 0; size--) {
            v(i, list.get(size), schema);
        }
    }
}
