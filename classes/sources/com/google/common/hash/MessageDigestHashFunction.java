package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class MessageDigestHashFunction extends AbstractHashFunction implements Serializable {
    public final MessageDigest a;
    public final int b;
    public final boolean c;
    public final String d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class MessageDigestHasher extends AbstractByteHasher {
        public final MessageDigest b;
        public final int c;
        public boolean d;

        public MessageDigestHasher(MessageDigest messageDigest, int i) {
            this.b = messageDigest;
            this.c = i;
        }

        private void o() {
            Preconditions.y(!this.d, "Cannot re-use a Hasher after calling hash() on it");
        }

        @Override // com.google.common.hash.Hasher
        public HashCode i() {
            o();
            this.d = true;
            int i = this.c;
            int digestLength = this.b.getDigestLength();
            MessageDigest messageDigest = this.b;
            return i == digestLength ? HashCode.f(messageDigest.digest()) : HashCode.f(Arrays.copyOf(messageDigest.digest(), this.c));
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public void l(byte b) {
            o();
            this.b.update(b);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public void n(byte[] bArr, int i, int i2) {
            o();
            this.b.update(bArr, i, i2);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        public final String a;
        public final int b;
        public final String c;

        public SerializedForm(String str, int i, String str2) {
            this.a = str;
            this.b = i;
            this.c = str2;
        }

        private Object readResolve() {
            return new MessageDigestHashFunction(this.a, this.b, this.c);
        }
    }

    public MessageDigestHashFunction(String str, int i, String str2) {
        this.d = (String) Preconditions.r(str2);
        MessageDigest messageDigestD = d(str);
        this.a = messageDigestD;
        int digestLength = messageDigestD.getDigestLength();
        Preconditions.h(i >= 4 && i <= digestLength, "bytes (%s) must be >= 4 and < %s", i, digestLength);
        this.b = i;
        this.c = e(messageDigestD);
    }

    public static MessageDigest d(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e) {
            mn.a(e);
            return null;
        }
    }

    public static boolean e(MessageDigest messageDigest) throws CloneNotSupportedException {
        try {
            messageDigest.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher a() {
        if (this.c) {
            try {
                return new MessageDigestHasher((MessageDigest) this.a.clone(), this.b);
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new MessageDigestHasher(d(this.a.getAlgorithm()), this.b);
    }

    @Override // com.google.common.hash.HashFunction
    public int c() {
        return this.b * 8;
    }

    public String toString() {
        return this.d;
    }

    public Object writeReplace() {
        return new SerializedForm(this.a.getAlgorithm(), this.b, this.d);
    }

    public MessageDigestHashFunction(String str, String str2) {
        MessageDigest messageDigestD = d(str);
        this.a = messageDigestD;
        this.b = messageDigestD.getDigestLength();
        this.d = (String) Preconditions.r(str2);
        this.c = e(messageDigestD);
    }
}
