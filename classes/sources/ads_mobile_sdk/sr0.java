package ads_mobile_sdk;

import com.google.common.io.ByteStreams;
import defpackage.hb4;
import defpackage.y84;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sr0 implements hb4 {
    public final byte[] a;

    public sr0(byte[] bArr) {
        this.a = bArr;
    }

    @Override // defpackage.hb4
    public final Object a(FileInputStream fileInputStream) {
        try {
            return ByteStreams.j(fileInputStream);
        } catch (IOException e) {
            throw new y84("Cannot read bytes.", e);
        }
    }

    @Override // defpackage.hb4
    public final Object a() {
        return this.a;
    }

    @Override // defpackage.hb4
    public final void a(Object obj, FileOutputStream fileOutputStream) throws IOException {
        fileOutputStream.write((byte[]) obj);
    }
}
