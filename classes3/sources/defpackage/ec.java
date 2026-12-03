package defpackage;

import android.net.http.UploadDataProvider;
import android.net.http.UploadDataSink;
import java.nio.ByteBuffer;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ec extends UploadDataProvider {
    public final org.chromium.net.UploadDataProvider a;

    public ec(org.chromium.net.UploadDataProvider uploadDataProvider) {
        Objects.requireNonNull(uploadDataProvider, "Invalid UploadDataProvider.");
        this.a = uploadDataProvider;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    public long getLength() {
        return this.a.getLength();
    }

    public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) {
        this.a.read(new jc(uploadDataSink), byteBuffer);
    }

    public void rewind(UploadDataSink uploadDataSink) {
        this.a.rewind(new jc(uploadDataSink));
    }
}
