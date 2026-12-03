package defpackage;

import androidx.lifecycle.p;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class la1 extends ka1 {
    public final e91 a;
    public final a b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a extends p33 {
        public static final p.b f = new C0056a();
        public ep2 d = new ep2();
        public boolean e = false;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: la1$a$a, reason: collision with other inner class name */
        public static class C0056a implements p.b {
            @Override // androidx.lifecycle.p.b
            public p33 a(Class cls) {
                return new a();
            }
        }

        public static a g(s33 s33Var) {
            return (a) new p(s33Var, f).a(a.class);
        }

        @Override // defpackage.p33
        public void d() {
            super.d();
            int i = this.d.i();
            ep2 ep2Var = this.d;
            if (i <= 0) {
                ep2Var.c();
            } else {
                ae3.a(ep2Var.j(0));
                throw null;
            }
        }

        public void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.d.i() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("    ");
                if (this.d.i() <= 0) {
                    return;
                }
                ae3.a(this.d.j(0));
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(this.d.g(0));
                printWriter.print(": ");
                throw null;
            }
        }

        public void h() {
            if (this.d.i() <= 0) {
                return;
            }
            ae3.a(this.d.j(0));
            throw null;
        }
    }

    public la1(e91 e91Var, s33 s33Var) {
        this.a = e91Var;
        this.b = a.g(s33Var);
    }

    @Override // defpackage.ka1
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.b.f(str, fileDescriptor, printWriter, strArr);
    }

    @Override // defpackage.ka1
    public void c() {
        this.b.h();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        v40.a(this.a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
