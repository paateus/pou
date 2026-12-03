package com.google.common.io;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class FileBackedOutputStream extends OutputStream {
    public final int a;
    public final boolean b;
    public OutputStream c;
    public MemoryOutput d;
    public File e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.io.FileBackedOutputStream$1, reason: invalid class name */
    class AnonymousClass1 extends ByteSource {
        public final /* synthetic */ FileBackedOutputStream a;

        @Override // com.google.common.io.ByteSource
        public InputStream a() {
            return this.a.b();
        }

        public void finalize() {
            try {
                this.a.c();
            } catch (Throwable th) {
                th.printStackTrace(System.err);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.io.FileBackedOutputStream$2, reason: invalid class name */
    class AnonymousClass2 extends ByteSource {
        public final /* synthetic */ FileBackedOutputStream a;

        @Override // com.google.common.io.ByteSource
        public InputStream a() {
            return this.a.b();
        }
    }

    public final synchronized InputStream b() {
        if (this.e != null) {
            return new FileInputStream(this.e);
        }
        Objects.requireNonNull(this.d);
        return new ByteArrayInputStream(this.d.a(), 0, this.d.getCount());
    }

    public synchronized void c() {
        AnonymousClass1 anonymousClass1 = null;
        try {
            close();
            MemoryOutput memoryOutput = this.d;
            if (memoryOutput == null) {
                this.d = new MemoryOutput(anonymousClass1);
            } else {
                memoryOutput.reset();
            }
            this.c = this.d;
            File file = this.e;
            if (file != null) {
                this.e = null;
                if (!file.delete()) {
                    throw new IOException("Could not delete: " + file);
                }
            }
        } catch (Throwable th) {
            if (this.d == null) {
                this.d = new MemoryOutput(anonymousClass1);
            } else {
                this.d.reset();
            }
            this.c = this.d;
            File file2 = this.e;
            if (file2 != null) {
                this.e = null;
                if (!file2.delete()) {
                    throw new IOException("Could not delete: " + file2);
                }
            }
            throw th;
        } finally {
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.c.close();
    }

    public final void d(int i) throws IOException {
        MemoryOutput memoryOutput = this.d;
        if (memoryOutput == null || memoryOutput.getCount() + i <= this.a) {
            return;
        }
        File fileA = TempFileCreator.a.a("FileBackedOutputStream");
        if (this.b) {
            fileA.deleteOnExit();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileA);
            fileOutputStream.write(this.d.a(), 0, this.d.getCount());
            fileOutputStream.flush();
            this.c = fileOutputStream;
            this.e = fileA;
            this.d = null;
        } catch (IOException e) {
            fileA.delete();
            throw e;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public synchronized void flush() {
        this.c.flush();
    }

    @Override // java.io.OutputStream
    public synchronized void write(int i) {
        d(1);
        this.c.write(i);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class MemoryOutput extends ByteArrayOutputStream {
        private MemoryOutput() {
        }

        public byte[] a() {
            return ((ByteArrayOutputStream) this).buf;
        }

        public int getCount() {
            return ((ByteArrayOutputStream) this).count;
        }

        public /* synthetic */ MemoryOutput(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr, int i, int i2) {
        d(i2);
        this.c.write(bArr, i, i2);
    }
}
