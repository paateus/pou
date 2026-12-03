package defpackage;

import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class k53 implements WebMessagePayloadBoundaryInterface {
    public final int a;
    public final String b;
    public final byte[] c;

    public k53(String str) {
        this.a = 0;
        this.b = str;
        this.c = null;
    }

    public final void a(int i) {
        if (this.a == i) {
            return;
        }
        throw new IllegalStateException("Expected " + i + ", but type is " + this.a);
    }

    @Override // org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface
    public byte[] getAsArrayBuffer() {
        a(1);
        byte[] bArr = this.c;
        Objects.requireNonNull(bArr);
        return bArr;
    }

    @Override // org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface
    public String getAsString() {
        a(0);
        return this.b;
    }

    public String[] getSupportedFeatures() {
        return new String[0];
    }

    @Override // org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface
    public int getType() {
        return this.a;
    }

    public k53(byte[] bArr) {
        this.a = 1;
        this.b = null;
        this.c = bArr;
    }
}
