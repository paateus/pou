package ads_mobile_sdk;

import com.google.android.gms.common.util.IOUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class uu2 {
    public final jv2 a;
    public final File b;
    public final File c;
    public final File d;
    public byte[] e;

    public uu2(jv2 jv2Var, File file, File file2, File file3) {
        this.a = jv2Var;
        this.b = file;
        this.c = file3;
        this.d = file2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] a() throws Throwable {
        byte[] bArr;
        FileInputStream fileInputStream;
        byte[] bArrI;
        FileInputStream fileInputStream2 = null;
        if (this.e == null) {
            try {
                fileInputStream = new FileInputStream(this.d);
                try {
                    bArrI = du.a(fileInputStream).i();
                    IOUtils.a(fileInputStream);
                } catch (IOException unused) {
                    IOUtils.a(fileInputStream);
                    bArrI = null;
                    this.e = bArrI;
                    bArr = this.e;
                    if (bArr != null) {
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    IOUtils.a(fileInputStream2);
                    throw th;
                }
            } catch (IOException unused2) {
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
            }
            this.e = bArrI;
        }
        bArr = this.e;
        if (bArr != null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }
}
