package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.profileinstaller.c;
import defpackage.dy1;
import defpackage.ey1;
import defpackage.h60;
import defpackage.zb0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class b {
    public final AssetManager a;
    public final Executor b;
    public final c.InterfaceC0023c c;
    public final File e;
    public final String f;
    public final String g;
    public final String h;
    public h60[] j;
    public byte[] k;
    public boolean i = false;
    public final byte[] d = d();

    public b(AssetManager assetManager, Executor executor, c.InterfaceC0023c interfaceC0023c, String str, String str2, String str3, File file) {
        this.a = assetManager;
        this.b = executor;
        this.c = interfaceC0023c;
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.e = file;
    }

    public static byte[] d() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            return ey1.a;
        }
        switch (i) {
            case 24:
            case 25:
                return ey1.e;
            case 26:
                return ey1.d;
            case 27:
                return ey1.c;
            case 28:
            case 29:
            case 30:
                return ey1.b;
            default:
                return null;
        }
    }

    public static boolean j() {
        int i = Build.VERSION.SDK_INT;
        return i >= 31 || i == 24 || i == 25;
    }

    public final b b(h60[] h60VarArr, byte[] bArr) throws IOException {
        InputStream inputStreamG;
        try {
            inputStreamG = g(this.a, this.h);
        } catch (FileNotFoundException e) {
            this.c.b(9, e);
        } catch (IOException e2) {
            this.c.b(7, e2);
        } catch (IllegalStateException e3) {
            this.j = null;
            this.c.b(8, e3);
        }
        if (inputStreamG == null) {
            if (inputStreamG != null) {
                inputStreamG.close();
            }
            return null;
        }
        try {
            this.j = dy1.r(inputStreamG, dy1.p(inputStreamG, dy1.b), bArr, h60VarArr);
            inputStreamG.close();
            return this;
        } catch (Throwable th) {
            try {
                inputStreamG.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void c() {
        if (this.i) {
            return;
        }
        t72.a("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
    }

    public boolean e() {
        if (this.d == null) {
            k(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        boolean zExists = this.e.exists();
        File file = this.e;
        if (!zExists) {
            try {
                if (!file.createNewFile()) {
                    k(4, null);
                    return false;
                }
            } catch (IOException unused) {
                k(4, null);
                return false;
            }
        } else if (!file.canWrite()) {
            k(4, null);
            return false;
        }
        this.i = true;
        return true;
    }

    public final InputStream f(AssetManager assetManager) {
        try {
            return g(assetManager, this.g);
        } catch (FileNotFoundException e) {
            this.c.b(6, e);
            return null;
        } catch (IOException e2) {
            this.c.b(7, e2);
            return null;
        }
    }

    public final InputStream g(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.c.a(5, null);
            }
            return null;
        }
    }

    public b h() {
        b bVarB;
        c();
        if (this.d != null) {
            InputStream inputStreamF = f(this.a);
            if (inputStreamF != null) {
                this.j = i(inputStreamF);
            }
            h60[] h60VarArr = this.j;
            if (h60VarArr != null && j() && (bVarB = b(h60VarArr, this.d)) != null) {
                return bVarB;
            }
        }
        return this;
    }

    public final h60[] i(InputStream inputStream) throws IOException {
        try {
            try {
                try {
                    h60[] h60VarArrX = dy1.x(inputStream, dy1.p(inputStream, dy1.a), this.f);
                    try {
                        inputStream.close();
                        return h60VarArrX;
                    } catch (IOException e) {
                        this.c.b(7, e);
                        return h60VarArrX;
                    }
                } catch (IllegalStateException e2) {
                    this.c.b(8, e2);
                    return null;
                }
            } catch (IOException e3) {
                this.c.b(7, e3);
                return null;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException e4) {
                this.c.b(7, e4);
            }
        }
    }

    public final void k(final int i, final Object obj) {
        this.b.execute(new Runnable() { // from class: f60
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c.b(i, obj);
            }
        });
    }

    public b l() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        h60[] h60VarArr = this.j;
        byte[] bArr = this.d;
        if (h60VarArr != null && bArr != null) {
            c();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    dy1.F(byteArrayOutputStream, bArr);
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                this.c.b(7, e);
            } catch (IllegalStateException e2) {
                this.c.b(8, e2);
            }
            if (!dy1.C(byteArrayOutputStream, bArr, h60VarArr)) {
                this.c.b(5, null);
                this.j = null;
                byteArrayOutputStream.close();
                return this;
            }
            this.k = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            this.j = null;
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean m() {
        byte[] bArr = this.k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.e);
                    try {
                        FileChannel channel = fileOutputStream.getChannel();
                        try {
                            FileLock fileLockTryLock = channel.tryLock();
                            try {
                                zb0.l(byteArrayInputStream, fileOutputStream, fileLockTryLock);
                                k(1, null);
                                if (fileLockTryLock != null) {
                                    fileLockTryLock.close();
                                }
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                return true;
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException e) {
                k(6, e);
                return false;
            } catch (IOException e2) {
                k(7, e2);
                return false;
            }
        } finally {
            this.k = null;
            this.j = null;
        }
    }
}
