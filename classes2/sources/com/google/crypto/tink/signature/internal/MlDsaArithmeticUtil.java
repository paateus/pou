package com.google.crypto.tink.signature.internal;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class MlDsaArithmeticUtil {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class MatrixTq {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class PolyRq {
        public final RingZq[] a = new RingZq[256];

        public PolyRq() {
            for (int i = 0; i < 256; i++) {
                this.a[i] = new RingZq(0);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PolyRq) {
                return Arrays.equals(this.a, ((PolyRq) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.a);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class PolyRqPair {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class RingTq {
        public final RingZq[] a = new RingZq[256];

        public RingTq() {
            for (int i = 0; i < 256; i++) {
                this.a[i] = new RingZq(0);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof RingTq) {
                return Arrays.equals(this.a, ((RingTq) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.a);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class RingZq {
        public static final RingZq b = new RingZq(-1);
        public final int a;

        public RingZq(int i) {
            RingZq ringZq;
            if ((i < 0 || i >= 8380417) && (ringZq = b) != null) {
                this.a = ringZq.a;
            } else {
                this.a = i;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RingZq) && this.a == ((RingZq) obj).a;
        }

        public int hashCode() {
            return Integer.hashCode(this.a);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class RingZqPair {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class VectorRq {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class VectorRqPair {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class VectorTq {
    }

    private MlDsaArithmeticUtil() {
    }
}
