package defpackage;

import ads_mobile_sdk.vj;
import ads_mobile_sdk.xj;
import ads_mobile_sdk.zj;
import android.util.Pair;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class og3 {
    public static int a(int i, int i2) {
        int iJ = j(i);
        int iJ2 = j(i2);
        if (iJ == 1) {
            if (iJ2 == 1) {
                return 0;
            }
            if (iJ2 == 2) {
                return -1;
            }
            kn.a(y94.a("Unknown digestAlgorithm2: ", iJ2));
            return 0;
        }
        if (iJ != 2) {
            kn.a(y94.a("Unknown digestAlgorithm1: ", iJ));
            return 0;
        }
        if (iJ2 == 1) {
            return 1;
        }
        if (iJ2 == 2) {
            return 0;
        }
        kn.a(y94.a("Unknown digestAlgorithm2: ", iJ2));
        return 0;
    }

    public static String b(int i) {
        if (i == 1) {
            return "SHA-256";
        }
        if (i == 2) {
            return "SHA-512";
        }
        kn.a(y94.a("Unknown content digest algorthm: ", i));
        return null;
    }

    public static ByteBuffer c(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() < 4) {
            throw new IOException("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
        }
        int i = byteBuffer.getInt();
        if (i < 0) {
            kn.a("Negative length");
            return null;
        }
        if (i <= byteBuffer.remaining()) {
            return d(byteBuffer, i);
        }
        throw new IOException("Length-prefixed field longer than remaining buffer. Field length: " + i + ", remaining: " + byteBuffer.remaining());
    }

    public static ByteBuffer d(ByteBuffer byteBuffer, int i) {
        if (i < 0) {
            kn.a(y94.a("size: ", i));
            return null;
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i2 = i + iPosition;
        if (i2 < iPosition || i2 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i2);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i2);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    public static void e(byte[] bArr, int i) {
        bArr[1] = (byte) (i & 255);
        bArr[2] = (byte) ((i >>> 8) & 255);
        bArr[3] = (byte) ((i >>> 16) & 255);
        bArr[4] = (byte) ((i >>> 24) & 255);
    }

    public static X509Certificate[] f(ByteBuffer byteBuffer, HashMap map, CertificateFactory certificateFactory) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        String str;
        Pair pairCreate;
        ByteBuffer byteBufferC = c(byteBuffer);
        ByteBuffer byteBufferC2 = c(byteBuffer);
        byte[] bArrK = k(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArrK2 = null;
        int i = 0;
        int i2 = -1;
        byte[] bArrK3 = null;
        while (byteBufferC2.hasRemaining()) {
            i++;
            try {
                ByteBuffer byteBufferC3 = c(byteBufferC2);
                if (byteBufferC3.remaining() < 8) {
                    throw new SecurityException("Signature record too short");
                }
                int i3 = byteBufferC3.getInt();
                arrayList.add(Integer.valueOf(i3));
                if (i3 != 513 && i3 != 514 && i3 != 769) {
                    switch (i3) {
                        case 257:
                        case 258:
                        case 259:
                        case 260:
                            break;
                        default:
                            continue;
                    }
                }
                if (i2 == -1 || a(i3, i2) > 0) {
                    bArrK3 = k(byteBufferC3);
                    i2 = i3;
                }
            } catch (IOException e) {
                e = e;
                throw new SecurityException(y94.a("Failed to parse signature record #", i), e);
            } catch (BufferUnderflowException e2) {
                e = e2;
                throw new SecurityException(y94.a("Failed to parse signature record #", i), e);
            }
        }
        if (i2 == -1) {
            if (i == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        if (i2 == 513 || i2 == 514) {
            str = "EC";
        } else if (i2 != 769) {
            switch (i2) {
                case 257:
                case 258:
                case 259:
                case 260:
                    str = "RSA";
                    break;
                default:
                    on.a("Unknown signature algorithm: 0x", Long.toHexString(i2));
                    return null;
            }
        } else {
            str = "DSA";
        }
        if (i2 == 513) {
            pairCreate = Pair.create("SHA256withECDSA", null);
        } else if (i2 == 514) {
            pairCreate = Pair.create("SHA512withECDSA", null);
        } else if (i2 != 769) {
            switch (i2) {
                case 257:
                    pairCreate = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                    break;
                case 258:
                    pairCreate = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                    break;
                case 259:
                    pairCreate = Pair.create("SHA256withRSA", null);
                    break;
                case 260:
                    pairCreate = Pair.create("SHA512withRSA", null);
                    break;
                default:
                    on.a("Unknown signature algorithm: 0x", Long.toHexString(i2));
                    return null;
            }
        } else {
            pairCreate = Pair.create("SHA256withDSA", null);
        }
        String str2 = (String) pairCreate.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrK));
            Signature signature = Signature.getInstance(str2);
            signature.initVerify(publicKeyGeneratePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(byteBufferC);
            if (!signature.verify(bArrK3)) {
                throw new SecurityException(str2 + " signature did not verify");
            }
            byteBufferC.clear();
            ByteBuffer byteBufferC4 = c(byteBufferC);
            ArrayList arrayList2 = new ArrayList();
            int i4 = 0;
            while (byteBufferC4.hasRemaining()) {
                i4++;
                try {
                    ByteBuffer byteBufferC5 = c(byteBufferC4);
                    if (byteBufferC5.remaining() < 8) {
                        throw new IOException("Record too short");
                    }
                    int i5 = byteBufferC5.getInt();
                    arrayList2.add(Integer.valueOf(i5));
                    if (i5 == i2) {
                        bArrK2 = k(byteBufferC5);
                    }
                } catch (IOException e3) {
                    e = e3;
                    throw new IOException(y94.a("Failed to parse digest record #", i4), e);
                } catch (BufferUnderflowException e4) {
                    e = e4;
                    throw new IOException(y94.a("Failed to parse digest record #", i4), e);
                }
            }
            if (!arrayList.equals(arrayList2)) {
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            int iJ = j(i2);
            byte[] bArr = (byte[]) map.put(Integer.valueOf(iJ), bArrK2);
            if (bArr != null && !MessageDigest.isEqual(bArr, bArrK2)) {
                throw new SecurityException(b(iJ).concat(" contents digest does not match the digest specified by a preceding signer"));
            }
            ByteBuffer byteBufferC6 = c(byteBufferC);
            ArrayList arrayList3 = new ArrayList();
            int i6 = 0;
            while (byteBufferC6.hasRemaining()) {
                i6++;
                byte[] bArrK4 = k(byteBufferC6);
                try {
                    arrayList3.add(new zj((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrK4)), bArrK4));
                } catch (CertificateException e5) {
                    throw new SecurityException(y94.a("Failed to decode certificate #", i6), e5);
                }
            }
            if (arrayList3.isEmpty()) {
                throw new SecurityException("No certificates listed");
            }
            if (Arrays.equals(bArrK, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
            }
            throw new SecurityException("Public key mismatch between certificate and signature record");
        } catch (InvalidAlgorithmParameterException e6) {
            e = e6;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (InvalidKeyException e7) {
            e = e7;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (NoSuchAlgorithmException e8) {
            e = e8;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (SignatureException e9) {
            e = e9;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (InvalidKeySpecException e10) {
            e = e10;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        }
    }

    public static byte[][] g(int[] iArr, ec4[] ec4VarArr) throws DigestException {
        long j;
        byte[][] bArr;
        String str;
        int i;
        int i2;
        ec4[] ec4VarArr2 = ec4VarArr;
        int length = ec4VarArr2.length;
        int i3 = 0;
        long size = 0;
        while (true) {
            j = 1048576;
            if (i3 >= length) {
                break;
            }
            size += (ec4VarArr2[i3].size() + 1048575) / 1048576;
            i3++;
        }
        if (size >= 2097151) {
            throw new DigestException("Too many chunks: " + size);
        }
        int i4 = (int) size;
        byte[][] bArr2 = new byte[iArr.length][];
        int i5 = 0;
        while (true) {
            byte[][] bArr3 = null;
            if (i5 >= iArr.length) {
                byte[] bArr4 = new byte[5];
                bArr4[0] = -91;
                int length2 = iArr.length;
                MessageDigest[] messageDigestArr = new MessageDigest[length2];
                int i6 = 0;
                while (true) {
                    bArr = bArr3;
                    str = " digest not supported";
                    if (i6 >= iArr.length) {
                        break;
                    }
                    String strB = b(iArr[i6]);
                    try {
                        messageDigestArr[i6] = MessageDigest.getInstance(strB);
                        i6++;
                        bArr3 = bArr;
                    } catch (NoSuchAlgorithmException e) {
                        en3.a(strB.concat(" digest not supported"), e);
                        return bArr;
                    }
                }
                int length3 = ec4VarArr2.length;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                while (i7 < length3) {
                    ec4 ec4Var = ec4VarArr2[i7];
                    int i10 = i7;
                    long size2 = ec4Var.size();
                    long j2 = 0;
                    int i11 = i9;
                    while (size2 > 0) {
                        String str2 = str;
                        int i12 = i8;
                        int iMin = (int) Math.min(size2, j);
                        e(bArr4, iMin);
                        for (int i13 = 0; i13 < length2; i13++) {
                            messageDigestArr[i13].update(bArr4);
                        }
                        long j3 = j2;
                        try {
                            ec4Var.a(messageDigestArr, j3, iMin);
                            int i14 = 0;
                            while (i14 < iArr.length) {
                                int i15 = iArr[i14];
                                byte[] bArr5 = bArr2[i14];
                                byte[] bArr6 = bArr4;
                                if (i15 == 1) {
                                    i = 32;
                                } else {
                                    if (i15 != 2) {
                                        kn.a(y94.a("Unknown content digest algorthm: ", i15));
                                        return bArr;
                                    }
                                    i = 64;
                                }
                                MessageDigest messageDigest = messageDigestArr[i14];
                                int i16 = length3;
                                int i17 = i11;
                                long j4 = size2;
                                int iDigest = messageDigest.digest(bArr5, (i17 * i) + 5, i);
                                if (iDigest != i) {
                                    throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + iDigest);
                                }
                                i14++;
                                i11 = i17;
                                bArr4 = bArr6;
                                length3 = i16;
                                size2 = j4;
                            }
                            long j5 = iMin;
                            i11++;
                            bArr4 = bArr4;
                            j2 = j3 + j5;
                            size2 -= j5;
                            str = str2;
                            i8 = i12;
                            length3 = length3;
                            j = 1048576;
                        } catch (IOException e2) {
                            throw new DigestException("Failed to digest chunk #" + i11 + " of section #" + i12, e2);
                        }
                    }
                    i8++;
                    i7 = i10 + 1;
                    ec4VarArr2 = ec4VarArr;
                    i9 = i11;
                    length3 = length3;
                    j = 1048576;
                }
                String str3 = str;
                byte[][] bArr7 = new byte[iArr.length][];
                for (int i18 = 0; i18 < iArr.length; i18++) {
                    int i19 = iArr[i18];
                    byte[] bArr8 = bArr2[i18];
                    String strB2 = b(i19);
                    try {
                        bArr7[i18] = MessageDigest.getInstance(strB2).digest(bArr8);
                    } catch (NoSuchAlgorithmException e3) {
                        en3.a(strB2.concat(str3), e3);
                        return bArr;
                    }
                }
                return bArr7;
            }
            int i20 = iArr[i5];
            if (i20 == 1) {
                i2 = 32;
            } else {
                if (i20 != 2) {
                    kn.a(y94.a("Unknown content digest algorthm: ", i20));
                    return null;
                }
                i2 = 64;
            }
            byte[] bArr9 = new byte[(i2 * i4) + 5];
            bArr9[0] = 90;
            e(bArr9, i4);
            bArr2[i5] = bArr9;
            i5++;
        }
    }

    public static X509Certificate[][] h(RandomAccessFile randomAccessFile) throws fe4, IOException, CertificateException {
        Pair pairA;
        if (randomAccessFile.length() < 22) {
            pairA = null;
        } else {
            pairA = vd4.a(randomAccessFile, 0);
            if (pairA == null) {
                pairA = vd4.a(randomAccessFile, 65535);
            }
        }
        if (pairA == null) {
            throw new fe4("Not an APK file: ZIP End of Central Directory record not found in file with " + randomAccessFile.length() + " bytes");
        }
        ByteBuffer byteBuffer = (ByteBuffer) pairA.first;
        long jLongValue = ((Long) pairA.second).longValue();
        long j = jLongValue - 20;
        if (j >= 0) {
            randomAccessFile.seek(j);
            if (randomAccessFile.readInt() == 1347094023) {
                throw new fe4("ZIP64 APK not supported");
            }
        }
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        if (byteOrderOrder != byteOrder) {
            kn.a("ByteBuffer byte order must be little endian");
            return null;
        }
        long j2 = byteBuffer.getInt(byteBuffer.position() + 16) & 4294967295L;
        if (j2 >= jLongValue) {
            throw new fe4("ZIP Central Directory offset out of range: " + j2 + ". ZIP End of Central Directory offset: " + jLongValue);
        }
        if (byteBuffer.order() != byteOrder) {
            kn.a("ByteBuffer byte order must be little endian");
            return null;
        }
        if (j2 + (byteBuffer.getInt(byteBuffer.position() + 12) & 4294967295L) != jLongValue) {
            throw new fe4("ZIP Central Directory is not immediately followed by End of Central Directory");
        }
        if (j2 < 32) {
            throw new fe4("APK too small for APK Signing Block. ZIP Central Directory offset: " + j2);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
        byteBufferAllocate.order(byteOrder);
        randomAccessFile.seek(j2 - byteBufferAllocate.capacity());
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        int i = 8;
        if (byteBufferAllocate.getLong(8) != 2334950737559900225L || byteBufferAllocate.getLong(16) != 3617552046287187010L) {
            throw new fe4("No APK Signing Block before ZIP Central Directory");
        }
        long j3 = byteBufferAllocate.getLong(0);
        if (j3 < byteBufferAllocate.capacity() || j3 > 2147483639) {
            throw new fe4("APK Signing Block size out of range: " + j3);
        }
        int i2 = (int) (8 + j3);
        long j4 = j2 - i2;
        if (j4 < 0) {
            throw new fe4("APK Signing Block offset out of range: " + j4);
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i2);
        byteBufferAllocate2.order(byteOrder);
        randomAccessFile.seek(j4);
        randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
        long j5 = byteBufferAllocate2.getLong(0);
        if (j5 != j3) {
            throw new fe4("APK Signing Block sizes in header and footer do not match: " + j5 + " vs " + j3);
        }
        Pair pairCreate = Pair.create(byteBufferAllocate2, Long.valueOf(j4));
        ByteBuffer byteBuffer2 = (ByteBuffer) pairCreate.first;
        long jLongValue2 = ((Long) pairCreate.second).longValue();
        if (byteBuffer2.order() != byteOrder) {
            kn.a("ByteBuffer byte order must be little endian");
            return null;
        }
        int iCapacity = byteBuffer2.capacity() - 24;
        if (iCapacity < 8) {
            mg3.a("end < start: ", iCapacity, " < 8");
            return null;
        }
        int iCapacity2 = byteBuffer2.capacity();
        if (iCapacity > byteBuffer2.capacity()) {
            lg3.a("end > capacity: ", iCapacity, " > ", iCapacity2);
            return null;
        }
        int iLimit = byteBuffer2.limit();
        int iPosition = byteBuffer2.position();
        try {
            byteBuffer2.position(0);
            byteBuffer2.limit(iCapacity);
            byteBuffer2.position(8);
            ByteBuffer byteBufferSlice = byteBuffer2.slice();
            byteBufferSlice.order(byteBuffer2.order());
            byteBuffer2.position(0);
            byteBuffer2.limit(iLimit);
            byteBuffer2.position(iPosition);
            int i3 = 0;
            while (byteBufferSlice.hasRemaining()) {
                i3++;
                if (byteBufferSlice.remaining() < i) {
                    throw new fe4(y94.a("Insufficient data to read size of APK Signing Block entry #", i3));
                }
                long j6 = byteBufferSlice.getLong();
                if (j6 < 4 || j6 > 2147483647L) {
                    throw new fe4("APK Signing Block entry #" + i3 + " size out of range: " + j6);
                }
                int i4 = (int) j6;
                int iPosition2 = byteBufferSlice.position() + i4;
                if (i4 > byteBufferSlice.remaining()) {
                    throw new fe4("APK Signing Block entry #" + i3 + " size out of range: " + i4 + ", available: " + byteBufferSlice.remaining());
                }
                if (byteBufferSlice.getInt() == 1896449818) {
                    ByteBuffer byteBufferD = d(byteBufferSlice, i4 - 4);
                    FileChannel channel = randomAccessFile.getChannel();
                    HashMap map = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    try {
                        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                        try {
                            ByteBuffer byteBufferC = c(byteBufferD);
                            int i5 = 0;
                            while (byteBufferC.hasRemaining()) {
                                i5++;
                                try {
                                    arrayList.add(f(c(byteBufferC), map, certificateFactory));
                                } catch (IOException | SecurityException | BufferUnderflowException e) {
                                    throw new SecurityException("Failed to parse/verify signer #" + i5 + " block", e);
                                }
                            }
                            if (i5 < 1) {
                                throw new SecurityException("No signers found");
                            }
                            if (map.isEmpty()) {
                                throw new SecurityException("No content digests found");
                            }
                            if (map.isEmpty()) {
                                throw new SecurityException("No digests provided");
                            }
                            xj xjVar = new xj(channel, 0L, jLongValue2);
                            xj xjVar2 = new xj(channel, j2, jLongValue - j2);
                            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                            ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                            byteBufferDuplicate.order(byteOrder2);
                            if (byteBufferDuplicate.order() != byteOrder2) {
                                kn.a("ByteBuffer byte order must be little endian");
                                return null;
                            }
                            int iPosition3 = byteBufferDuplicate.position() + 16;
                            if (jLongValue2 < 0 || jLongValue2 > 4294967295L) {
                                throw new IllegalArgumentException("uint32 value of out range: " + jLongValue2);
                            }
                            byteBufferDuplicate.putInt(byteBufferDuplicate.position() + iPosition3, (int) jLongValue2);
                            vj vjVar = new vj(byteBufferDuplicate);
                            int size = map.size();
                            int[] iArr = new int[size];
                            Iterator it = map.keySet().iterator();
                            int i6 = 0;
                            while (it.hasNext()) {
                                iArr[i6] = ((Integer) it.next()).intValue();
                                i6++;
                            }
                            try {
                                byte[][] bArrG = g(iArr, new ec4[]{xjVar, xjVar2, vjVar});
                                for (int i7 = 0; i7 < size; i7++) {
                                    int i8 = iArr[i7];
                                    if (!MessageDigest.isEqual((byte[]) map.get(Integer.valueOf(i8)), bArrG[i7])) {
                                        throw new SecurityException(b(i8).concat(" digest of contents did not verify"));
                                    }
                                }
                                return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
                            } catch (DigestException e2) {
                                throw new SecurityException("Failed to compute digest(s) of contents", e2);
                            }
                        } catch (IOException e3) {
                            throw new SecurityException("Failed to read list of signers", e3);
                        }
                    } catch (CertificateException e4) {
                        en3.a("Failed to obtain X.509 CertificateFactory", e4);
                        return null;
                    }
                }
                byteBufferSlice.position(iPosition2);
                i = 8;
            }
            throw new fe4("No APK Signature Scheme v2 block in APK Signing Block");
        } catch (Throwable th) {
            byteBuffer2.position(0);
            byteBuffer2.limit(iLimit);
            byteBuffer2.position(iPosition);
            throw th;
        }
    }

    public static X509Certificate[][] i(String str) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        try {
            X509Certificate[][] x509CertificateArrH = h(randomAccessFile);
            randomAccessFile.close();
            return x509CertificateArrH;
        } finally {
            try {
                randomAccessFile.close();
            } catch (IOException unused) {
            }
        }
    }

    public static int j(int i) {
        if (i == 513) {
            return 1;
        }
        if (i == 514) {
            return 2;
        }
        if (i == 769) {
            return 1;
        }
        switch (i) {
            case 257:
            case 259:
                return 1;
            case 258:
            case 260:
                return 2;
            default:
                on.a("Unknown signature algorithm: 0x", Long.toHexString(i));
                return 0;
        }
    }

    public static byte[] k(ByteBuffer byteBuffer) throws IOException {
        int i = byteBuffer.getInt();
        if (i < 0) {
            uq0.a("Negative length");
            return null;
        }
        if (i <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i];
            byteBuffer.get(bArr);
            return bArr;
        }
        throw new IOException("Underflow while reading length-prefixed value. Length: " + i + ", available: " + byteBuffer.remaining());
    }
}
