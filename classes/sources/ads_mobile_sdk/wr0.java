package ads_mobile_sdk;

import com.google.common.base.Function;
import com.google.common.io.Files;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.hb4;
import defpackage.y84;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wr0 extends xl3 {
    public final ExecutorService b;
    public final hb4 c;
    public final Function d;

    public wr0(File file, ExecutorService executorService, hb4 hb4Var, Function function) {
        super(file);
        this.b = executorService;
        this.c = hb4Var;
        this.d = function;
    }

    @Override // ads_mobile_sdk.xl3
    public final ListenableFuture a() {
        return Futures.m(new Callable() { // from class: kc4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.b();
            }
        }, this.b);
    }

    public final /* synthetic */ Void b(Object obj) {
        synchronized (this) {
            Files.b(this.a);
            File file = new File(this.a.getParent(), this.a.getName() + ".temp");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    this.c.a(obj, fileOutputStream);
                    fileOutputStream.close();
                    if (!file.renameTo(this.a)) {
                        throw new IOException("Failed to rename file.");
                    }
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                file.delete();
                throw e;
            }
        }
        return null;
    }

    @Override // ads_mobile_sdk.xl3
    public final ListenableFuture a(final Object obj) {
        return Futures.m(new Callable() { // from class: jc4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.b(obj);
            }
        }, this.b);
    }

    public final /* synthetic */ Object b() {
        Object objA;
        synchronized (this) {
            try {
                try {
                    FileInputStream fileInputStream = new FileInputStream(this.a);
                    try {
                        objA = this.c.a(fileInputStream);
                        fileInputStream.close();
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (FileNotFoundException unused) {
                    return this.c.a();
                }
            } catch (IOException e) {
                return this.d.apply(new y84(e));
            } catch (y84 e2) {
                return this.d.apply(e2);
            }
        }
        return objA;
    }
}
