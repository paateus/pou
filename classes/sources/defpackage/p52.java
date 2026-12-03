package defpackage;

import android.content.Context;
import android.util.Log;
import androidx.room.a;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class p52 implements ht2 {
    public final Context a;
    public final String b;
    public final File c;
    public final int d;
    public final ht2 e;
    public a f;
    public boolean g;

    public p52(Context context, String str, File file, int i, ht2 ht2Var) {
        this.a = context;
        this.b = str;
        this.c = file;
        this.d = i;
        this.e = ht2Var;
    }

    public final void a(File file) throws IOException {
        ReadableByteChannel channel;
        if (this.b != null) {
            channel = Channels.newChannel(this.a.getAssets().open(this.b));
        } else {
            if (this.c == null) {
                t72.a("copyFromAssetPath and copyFromFile == null!");
                return;
            }
            channel = new FileInputStream(this.c).getChannel();
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.a.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        hg0.a(channel, new FileOutputStream(fileCreateTempFile).getChannel());
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            o52.a("Failed to create directories for ", file.getAbsolutePath());
            return;
        }
        if (fileCreateTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + fileCreateTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    public void b(a aVar) {
        this.f = aVar;
    }

    public final void c() throws IOException {
        String databaseName = getDatabaseName();
        File databasePath = this.a.getDatabasePath(databaseName);
        a aVar = this.f;
        x10 x10Var = new x10(databaseName, this.a.getFilesDir(), aVar == null || aVar.j);
        try {
            x10Var.b();
            if (!databasePath.exists()) {
                try {
                    a(databasePath);
                    x10Var.c();
                    return;
                } catch (IOException e) {
                    throw new RuntimeException("Unable to copy database file.", e);
                }
            }
            if (this.f == null) {
                x10Var.c();
                return;
            }
            try {
                int iC = i40.c(databasePath);
                int i = this.d;
                if (iC == i) {
                    x10Var.c();
                    return;
                }
                if (this.f.a(iC, i)) {
                    x10Var.c();
                    return;
                }
                if (this.a.deleteDatabase(databaseName)) {
                    try {
                        a(databasePath);
                    } catch (IOException e2) {
                        Log.w("ROOM", "Unable to copy database file.", e2);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                x10Var.c();
                return;
            } catch (IOException e3) {
                Log.w("ROOM", "Unable to read database version.", e3);
                x10Var.c();
                return;
            }
        } catch (Throwable th) {
            x10Var.c();
            throw th;
        }
        x10Var.c();
        throw th;
    }

    @Override // defpackage.ht2, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.e.close();
        this.g = false;
    }

    @Override // defpackage.ht2
    public synchronized gt2 f0() {
        try {
            if (!this.g) {
                c();
                this.g = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.e.f0();
    }

    @Override // defpackage.ht2
    public String getDatabaseName() {
        return this.e.getDatabaseName();
    }

    @Override // defpackage.ht2
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.e.setWriteAheadLoggingEnabled(z);
    }
}
