package defpackage;

import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class fg0 extends IOException {
    public final File a;
    public final File b;
    public final String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg0(File file, File file2, String str) {
        super(wc0.b(file, file2, str));
        file.getClass();
        this.a = file;
        this.b = file2;
        this.c = str;
    }
}
