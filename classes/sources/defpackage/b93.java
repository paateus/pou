package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b93 {
    public final g a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a extends g {
        public final Window a;
        public final ro2 b;

        public a(Window window, ro2 ro2Var) {
            this.a = window;
            this.b = ro2Var;
        }

        @Override // b93.g
        public void a(int i) {
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    c(i2);
                }
            }
        }

        @Override // b93.g
        public void b(int i) {
            this.a.getDecorView().setTag(356039078, Integer.valueOf(i));
            if (i == 0) {
                e(6144);
                return;
            }
            if (i == 1) {
                e(4096);
                d(2048);
            } else {
                if (i != 2) {
                    return;
                }
                e(2048);
                d(4096);
            }
        }

        public final void c(int i) {
            if (i == 1) {
                d(4);
            } else if (i == 2) {
                d(2);
            } else {
                if (i != 8) {
                    return;
                }
                this.b.a();
            }
        }

        public void d(int i) {
            View decorView = this.a.getDecorView();
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
        }

        public void e(int i) {
            View decorView = this.a.getDecorView();
            decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b extends a {
        public b(Window window, ro2 ro2Var) {
            super(window, ro2Var);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class c extends b {
        public c(Window window, ro2 ro2Var) {
            super(window, ro2Var);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class e extends d {
        public e(Window window, b93 b93Var, ro2 ro2Var) {
            super(window, b93Var, ro2Var);
        }

        @Override // b93.d, b93.g
        public void b(int i) {
            this.b.setSystemBarsBehavior(i);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class f extends e {
        public f(Window window, b93 b93Var, ro2 ro2Var) {
            super(window, b93Var, ro2Var);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class g {
        public abstract void a(int i);

        public abstract void b(int i);
    }

    public b93(Window window, View view) {
        ro2 ro2Var = new ro2(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.a = new f(window, this, ro2Var);
            return;
        }
        if (i >= 30) {
            this.a = new d(window, this, ro2Var);
        } else if (i >= 26) {
            this.a = new c(window, ro2Var);
        } else {
            this.a = new b(window, ro2Var);
        }
    }

    public void a(int i) {
        this.a.a(i);
    }

    public void b(int i) {
        this.a.b(i);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class d extends g {
        public final b93 a;
        public final WindowInsetsController b;
        public final ro2 c;
        public final gm2 d;
        public Window e;

        public d(WindowInsetsController windowInsetsController, b93 b93Var, ro2 ro2Var) {
            this.d = new gm2();
            this.b = windowInsetsController;
            this.a = b93Var;
            this.c = ro2Var;
        }

        @Override // b93.g
        public void a(int i) {
            if ((i & 8) != 0) {
                this.c.a();
            }
            this.b.hide(i & (-9));
        }

        @Override // b93.g
        public void b(int i) {
            Window window = this.e;
            if (window == null) {
                this.b.setSystemBarsBehavior(i);
                return;
            }
            window.getDecorView().setTag(356039078, Integer.valueOf(i));
            if (i == 0) {
                d(6144);
                return;
            }
            if (i == 1) {
                d(4096);
                c(2048);
            } else {
                if (i != 2) {
                    return;
                }
                d(2048);
                c(4096);
            }
        }

        public void c(int i) {
            View decorView = this.e.getDecorView();
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
        }

        public void d(int i) {
            View decorView = this.e.getDecorView();
            decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
        }

        public d(Window window, b93 b93Var, ro2 ro2Var) {
            this(window.getInsetsController(), b93Var, ro2Var);
            this.e = window;
        }
    }
}
