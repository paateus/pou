package org.chromium.net;

import android.os.ParcelFileDescriptor;
import defpackage.j13;
import java.io.File;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Deprecated
/* loaded from: /content/classes3.dex */
public final class UploadDataProviders {
    private UploadDataProviders() {
    }

    public static UploadDataProvider create(File file) {
        return j13.b(file);
    }

    public static UploadDataProvider create(ParcelFileDescriptor parcelFileDescriptor) {
        return j13.a(parcelFileDescriptor);
    }

    public static UploadDataProvider create(ByteBuffer byteBuffer) {
        return j13.c(byteBuffer);
    }

    public static UploadDataProvider create(byte[] bArr, int i, int i2) {
        return j13.e(bArr, i, i2);
    }

    public static UploadDataProvider create(byte[] bArr) {
        return j13.d(bArr);
    }
}
