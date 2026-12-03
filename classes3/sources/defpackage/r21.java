package defpackage;

import org.chromium.net.NetworkException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class r21 {
    public final u21 a;
    public t21 d;
    public t21 e;
    public km f;
    public km g;
    public boolean i;
    public Object j;
    public vx0 k;
    public r21 b = null;
    public r21 c = null;
    public boolean h = false;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[u21.values().length];
            a = iArr;
            try {
                iArr[u21.MOUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[u21.DISTANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[u21.PRISMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[u21.REVOLUTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[u21.WELD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[u21.FRICTION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[u21.WHEEL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[u21.GEAR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[u21.PULLEY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[u21.CONSTANT_VOLUME.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[u21.ROPE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[u21.UNKNOWN.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public r21(vx0 vx0Var, s21 s21Var) {
        this.k = vx0Var;
        this.a = s21Var.a;
        this.f = s21Var.c;
        this.g = s21Var.d;
        this.i = s21Var.e;
        this.j = s21Var.b;
        t21 t21Var = new t21();
        this.d = t21Var;
        t21Var.b = null;
        t21Var.a = null;
        t21Var.c = null;
        t21Var.d = null;
        t21 t21Var2 = new t21();
        this.e = t21Var2;
        t21Var2.b = null;
        t21Var2.a = null;
        t21Var2.c = null;
        t21Var2.d = null;
    }

    public static r21 a(ua3 ua3Var, s21 s21Var) {
        switch (a.a[s21Var.a.ordinal()]) {
            case 1:
                vx0 vx0VarG = ua3Var.g();
                ae3.a(s21Var);
                return new xe1(vx0VarG, null);
            case 2:
                return new m70(ua3Var.g(), (n70) s21Var);
            case 3:
                vx0 vx0VarG2 = ua3Var.g();
                ae3.a(s21Var);
                return new ix1(vx0VarG2, null);
            case 4:
                return new u32(ua3Var.g(), (v32) s21Var);
            case 5:
                vx0 vx0VarG3 = ua3Var.g();
                ae3.a(s21Var);
                return new c73(vx0VarG3, null);
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                vx0 vx0VarG4 = ua3Var.g();
                ae3.a(s21Var);
                return new ol0(vx0VarG4, null);
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
                return new e73(ua3Var.g(), (f73) s21Var);
            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
                vx0 vx0VarG5 = ua3Var.g();
                ae3.a(s21Var);
                return new ep0(vx0VarG5, null);
            case NetworkException.ERROR_ADDRESS_UNREACHABLE /* 9 */:
                vx0 vx0VarG6 = ua3Var.g();
                ae3.a(s21Var);
                return new sy1(vx0VarG6, null);
            case NetworkException.ERROR_QUIC_PROTOCOL_FAILED /* 10 */:
                ae3.a(s21Var);
                return new hz(ua3Var, null);
            case NetworkException.ERROR_OTHER /* 11 */:
                vx0 vx0VarG7 = ua3Var.g();
                ae3.a(s21Var);
                return new n42(vx0VarG7, null);
            default:
                return null;
        }
    }

    public static void b(r21 r21Var) {
        r21Var.c();
    }

    public final km d() {
        return this.f;
    }

    public final km e() {
        return this.g;
    }

    public final boolean f() {
        return this.i;
    }

    public abstract void g(yo2 yo2Var);

    public abstract boolean h(yo2 yo2Var);

    public abstract void i(yo2 yo2Var);

    public void c() {
    }
}
