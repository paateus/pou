package defpackage;

import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class gg0 implements p82 {
    public final File a;
    public final ig0 b;
    public final nm0 c;
    public final nm0 d;
    public final bn0 e;
    public final int f;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class a extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(File file) {
            super(file);
            file.getClass();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class b extends o {
        public final ArrayDeque c;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public final class a extends a {
            public boolean b;
            public File[] c;
            public int d;
            public boolean e;
            public final /* synthetic */ b f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, File file) {
                super(file);
                file.getClass();
                this.f = bVar;
            }

            @Override // gg0.c
            public File b() {
                if (!this.e && this.c == null) {
                    nm0 nm0Var = gg0.this.c;
                    if (nm0Var != null && !((Boolean) nm0Var.invoke(a())).booleanValue()) {
                        return null;
                    }
                    File[] fileArrListFiles = a().listFiles();
                    this.c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        bn0 bn0Var = gg0.this.e;
                        if (bn0Var != null) {
                            bn0Var.invoke(a(), new q0(a(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.e = true;
                    }
                }
                File[] fileArr = this.c;
                if (fileArr != null) {
                    int i = this.d;
                    fileArr.getClass();
                    if (i < fileArr.length) {
                        File[] fileArr2 = this.c;
                        fileArr2.getClass();
                        int i2 = this.d;
                        this.d = i2 + 1;
                        return fileArr2[i2];
                    }
                }
                if (!this.b) {
                    this.b = true;
                    return a();
                }
                nm0 nm0Var2 = gg0.this.d;
                if (nm0Var2 != null) {
                    nm0Var2.invoke(a());
                }
                return null;
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: gg0$b$b, reason: collision with other inner class name */
        public final class C0025b extends c {
            public boolean b;
            public final /* synthetic */ b c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0025b(b bVar, File file) {
                super(file);
                file.getClass();
                this.c = bVar;
            }

            @Override // gg0.c
            public File b() {
                if (this.b) {
                    return null;
                }
                this.b = true;
                return a();
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public final class c extends a {
            public boolean b;
            public File[] c;
            public int d;
            public final /* synthetic */ b e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(b bVar, File file) {
                super(file);
                file.getClass();
                this.e = bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
            
                if (r0.length == 0) goto L31;
             */
            @Override // gg0.c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public File b() {
                bn0 bn0Var;
                if (!this.b) {
                    nm0 nm0Var = gg0.this.c;
                    if (nm0Var != null && !((Boolean) nm0Var.invoke(a())).booleanValue()) {
                        return null;
                    }
                    this.b = true;
                    return a();
                }
                File[] fileArr = this.c;
                if (fileArr != null) {
                    int i = this.d;
                    fileArr.getClass();
                    if (i >= fileArr.length) {
                        nm0 nm0Var2 = gg0.this.d;
                        if (nm0Var2 != null) {
                            nm0Var2.invoke(a());
                        }
                        return null;
                    }
                }
                if (this.c == null) {
                    File[] fileArrListFiles = a().listFiles();
                    this.c = fileArrListFiles;
                    if (fileArrListFiles == null && (bn0Var = gg0.this.e) != null) {
                        bn0Var.invoke(a(), new q0(a(), null, "Cannot list files in a directory", 2, null));
                    }
                    File[] fileArr2 = this.c;
                    if (fileArr2 != null) {
                        fileArr2.getClass();
                    }
                    nm0 nm0Var3 = gg0.this.d;
                    if (nm0Var3 != null) {
                        nm0Var3.invoke(a());
                    }
                    return null;
                }
                File[] fileArr3 = this.c;
                fileArr3.getClass();
                int i2 = this.d;
                this.d = i2 + 1;
                return fileArr3[i2];
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final /* synthetic */ class d {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[ig0.values().length];
                try {
                    iArr[ig0.a.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ig0.b.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        public b() {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.c = arrayDeque;
            if (gg0.this.a.isDirectory()) {
                arrayDeque.push(g(gg0.this.a));
            } else if (gg0.this.a.isFile()) {
                arrayDeque.push(new C0025b(this, gg0.this.a));
            } else {
                d();
            }
        }

        @Override // defpackage.o
        public void b() {
            File fileH = h();
            if (fileH != null) {
                e(fileH);
            } else {
                d();
            }
        }

        public final a g(File file) {
            int i = d.a[gg0.this.b.ordinal()];
            if (i == 1) {
                return new c(this, file);
            }
            if (i == 2) {
                return new a(this, file);
            }
            iq3.a();
            return null;
        }

        public final File h() {
            File fileB;
            while (true) {
                c cVar = (c) this.c.peek();
                if (cVar == null) {
                    return null;
                }
                fileB = cVar.b();
                if (fileB == null) {
                    this.c.pop();
                } else {
                    if (vz0.a(fileB, cVar.a()) || !fileB.isDirectory() || this.c.size() >= gg0.this.f) {
                        break;
                    }
                    this.c.push(g(fileB));
                }
            }
            return fileB;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class c {
        public final File a;

        public c(File file) {
            file.getClass();
            this.a = file;
        }

        public final File a() {
            return this.a;
        }

        public abstract File b();
    }

    public /* synthetic */ gg0(File file, ig0 ig0Var, nm0 nm0Var, nm0 nm0Var2, bn0 bn0Var, int i, int i2, d50 d50Var) {
        this(file, (i2 & 2) != 0 ? ig0.a : ig0Var, nm0Var, nm0Var2, bn0Var, (i2 & 32) != 0 ? Integer.MAX_VALUE : i);
    }

    @Override // defpackage.p82
    public Iterator iterator() {
        return new b();
    }

    public gg0(File file, ig0 ig0Var, nm0 nm0Var, nm0 nm0Var2, bn0 bn0Var, int i) {
        this.a = file;
        this.b = ig0Var;
        this.c = nm0Var;
        this.d = nm0Var2;
        this.e = bn0Var;
        this.f = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public gg0(File file, ig0 ig0Var) {
        this(file, ig0Var, null, null, null, 0, 32, null);
        file.getClass();
        ig0Var.getClass();
    }
}
