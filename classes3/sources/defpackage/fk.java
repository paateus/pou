package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class fk extends jl2 {
    public String c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ fk d;

        public a(fk fkVar, Bitmap bitmap, int i, int i2) {
            this.a = bitmap;
            this.b = i;
            this.c = i2;
            this.d = fkVar;
        }

        public void a(Canvas canvas) {
            new ez2(this.a).f(canvas);
            new ez2(this.d.p(2, this.b, this.c)).f(canvas);
        }
    }

    public fk(il2 il2Var, int i, String str) {
        super(il2Var, i);
        this.c = str;
    }

    public static final int n(int i, int i2) {
        return (i2 * 1000) + i;
    }

    @Override // defpackage.jl2
    public int j() {
        return 1;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        int iA = this.a.a() % 1000;
        if (iA == 100) {
            return 99;
        }
        if (iA == 150) {
            return 649;
        }
        if (iA == 200) {
            return 299;
        }
        if (iA == 300) {
            return 799;
        }
        if (iA == 400) {
            int iF = f() - 400;
            if (iF != 4) {
                return iF != 18 ? 549 : 499;
            }
            return 599;
        }
        if (iA == 480) {
            return f() - 480 == 18 ? 799 : 999;
        }
        if (iA == 700) {
            switch (f()) {
                case 701:
                case 702:
                    return 999;
                case 703:
                case 704:
                    return 1499;
                case 705:
                case 706:
                    return 1999;
                case 707:
                case 708:
                    return 2499;
                default:
                    return 0;
            }
        }
        if (iA == 800) {
            return 299;
        }
        switch (iA) {
            case 510:
            case 511:
            case 512:
                return 1499;
            default:
                switch (iA) {
                    case 600:
                    case 601:
                    case 602:
                        return 1999;
                    default:
                        return 0;
                }
        }
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        int iA = this.a.a() % 1000;
        if (iA == 100) {
            return 5;
        }
        if (iA != 150) {
            if (iA == 200) {
                return 10;
            }
            if (iA != 300) {
                if (iA == 400) {
                    return 20;
                }
                if (iA == 480) {
                    return f() - 480 == 18 ? 20 : 40;
                }
                if (iA == 700) {
                    switch (f()) {
                        case 701:
                        case 702:
                            return 30;
                        case 703:
                        case 704:
                            return 50;
                        case 705:
                        case 706:
                            return 70;
                        case 707:
                        case 708:
                            return 90;
                        default:
                            return 0;
                    }
                }
                if (iA == 800) {
                    return 10;
                }
                switch (iA) {
                    case 510:
                    case 511:
                    case 512:
                        return 50;
                    default:
                        switch (iA) {
                            case 600:
                            case 601:
                            case 602:
                                return 60;
                            default:
                                return 0;
                        }
                }
            }
        }
        return 30;
    }

    public Bitmap o() {
        int iF = f();
        int iA = this.a.a() % 1000;
        String str = "" + iF;
        if (iA != 100 && iA != 150) {
            if (iA == 300) {
                Bitmap bitmapW1 = App.W1("balls", str);
                if (bitmapW1 != null) {
                    return bitmapW1;
                }
                int i = (iF / 1000) % 100;
                int i2 = iF / 100000;
                Bitmap bitmapP = p(1, iA, i);
                if (bitmapP != null) {
                    bitmapW1 = n23.j(bitmapP.getWidth(), bitmapP.getHeight(), new a(this, bitmapP, iA, i2));
                }
                App.C3(bitmapW1, "balls", str);
                return bitmapW1;
            }
            if (iA != 400 && iA != 480) {
                switch (iA) {
                    case 510:
                    case 511:
                    case 512:
                        Bitmap bitmapW12 = App.W1("balls", str);
                        if (bitmapW12 != null) {
                            return bitmapW12;
                        }
                        Bitmap bitmapZ = n23.z(n23.t("balls/480/white.png"), n23.t("balls/501/" + w20.f(iF / 1000) + ".png"));
                        App.C3(bitmapZ, "balls", str);
                        return bitmapZ;
                    default:
                        switch (iA) {
                            case 600:
                            case 601:
                            case 602:
                                Bitmap bitmapW13 = App.W1("balls", str);
                                if (bitmapW13 != null) {
                                    return bitmapW13;
                                }
                                Bitmap bitmapZ2 = n23.z(n23.t("balls/480/white.png"), n23.t("balls/" + iA + "/" + this.c + ".png"));
                                App.C3(bitmapZ2, "balls", str);
                                return bitmapZ2;
                            default:
                                return n23.t("balls/" + iA + "/" + this.c + ".png");
                        }
                }
            }
        }
        int i3 = iF - iA;
        if (i3 == 6 || iF - 400 == 4 || iF - 480 == 18) {
            return n23.t("balls/" + iA + "/" + mw.f(i3) + ".png");
        }
        Bitmap bitmapW14 = App.W1("balls", str);
        if (bitmapW14 != null) {
            return bitmapW14;
        }
        Bitmap bitmapA = mw.a(n23.t("balls/" + iA + "/red.png"), i3);
        if (bitmapA != null) {
            App.C3(bitmapA, "balls", str);
        }
        return bitmapA;
    }

    public Bitmap p(int i, int i2, int i3) {
        if (i3 == 6) {
            return n23.t("balls/" + i2 + "/l" + i + ".png");
        }
        String str = i2 + "_l" + i + "_" + i3;
        Bitmap bitmapW1 = App.W1("balls", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapA = mw.a(n23.t("balls/" + i2 + "/l" + i + ".png"), i3);
        App.C3(bitmapA, "balls", str);
        return bitmapA;
    }

    public String q() {
        String str = this.c;
        if (str != null) {
            boolean zContains = str.contains("-");
            String str2 = this.c;
            if (!zContains) {
                return App.Y1(str2);
            }
            String[] strArrSplit = str2.split("-");
            String[] strArr = new String[strArrSplit.length];
            for (int i = 0; i < strArrSplit.length; i++) {
                strArr[i] = App.Y1(strArrSplit[i]);
            }
            return TextUtils.join(" ", strArr);
        }
        int iF = f();
        int iA = this.a.a();
        int i2 = iA % 1000;
        if (i2 != 100 && i2 != 150) {
            if (i2 == 300) {
                return mw.e((iF / 1000) % 100) + "-" + mw.e(iF / 100000);
            }
            if (i2 != 400 && i2 != 480) {
                switch (i2) {
                    case 510:
                    case 511:
                    case 512:
                        return w20.e(iF / 1000);
                    default:
                        return "";
                }
            }
        }
        return mw.e(iF - iA);
    }

    public int r() {
        return this.a.a() == 700 ? ap2.w : ap2.v;
    }

    public float s() {
        int iA = this.a.a() % 1000;
        if (iA == 100) {
            return 1.5f;
        }
        if (iA == 200) {
            return 1.25f;
        }
        if (iA == 300 || iA == 400) {
            return 0.75f;
        }
        return iA != 800 ? 1.0f : 1.25f;
    }
}
