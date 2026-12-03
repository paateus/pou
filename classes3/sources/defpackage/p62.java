package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class p62 extends gl2 {
    public p62(int i, int i2, int i3, int i4) {
        super(22, i2, i, i3, i4);
    }

    public static String m(int i) {
        if (i != 2) {
            return "scenes";
        }
        return App.Y1("scenes") + " 2";
    }

    public Bitmap k(App app) {
        return n23.t("scenes/" + l() + ".png");
    }

    public String l() {
        String strQ = q();
        int i = this.c;
        if (i == 502) {
            return strQ + "2";
        }
        switch (i) {
            case 101:
                return strQ + "_1";
            case 102:
                return strQ + "_2";
            case 103:
                return strQ + "_2_fall";
            default:
                return strQ;
        }
    }

    public int n() {
        int i = this.c;
        if (i == 502) {
            return 9190583;
        }
        if (i != 703) {
            return i != 704 ? -1 : 12743760;
        }
        return 16100230;
    }

    public int o() {
        int i = this.c;
        if (i == 201) {
            return 16760832;
        }
        if (i == 301 || i == 401) {
            return 16777215;
        }
        if (i == 502) {
            return 1966153;
        }
        switch (i) {
            case 101:
                return 45056;
            case 102:
                return 49408;
            case 103:
                return 12221440;
            default:
                switch (i) {
                    case 601:
                        return 16777215;
                    case 602:
                    case 603:
                        return 54051;
                    case 604:
                        return 5879296;
                    default:
                        switch (i) {
                            case 701:
                                return 16777215;
                            case 702:
                                return 13469505;
                            case 703:
                                return 16733440;
                            case 704:
                                return 5385240;
                            case 705:
                                return 5614110;
                            default:
                                return 0;
                        }
                }
        }
    }

    public String p() {
        String strY1 = App.Y1(q());
        int i = this.c;
        if (i != 501) {
            if (i != 502) {
                switch (i) {
                    case 101:
                        break;
                    case 102:
                        break;
                    case 103:
                        return strY1 + " 2 " + App.X1(xz1.p5);
                    default:
                        return strY1;
                }
            }
            return strY1 + " 2";
        }
        return strY1 + " 1";
    }

    public String q() {
        int i = this.c;
        if (i == 201) {
            return "beach";
        }
        if (i == 301) {
            return "snow";
        }
        if (i == 401) {
            return "candy";
        }
        if (i == 501 || i == 502) {
            return "halloween";
        }
        switch (i) {
            case 101:
            case 102:
            case 103:
                return "forest";
            default:
                switch (i) {
                    case 601:
                        return "christmas";
                    case 602:
                        return "spring";
                    case 603:
                        return "easter";
                    case 604:
                        return "football";
                    default:
                        switch (i) {
                            case 701:
                                return "ice";
                            case 702:
                                return "desert";
                            case 703:
                                return "volcano";
                            case 704:
                                return "chocolate";
                            case 705:
                                return "jurassic";
                            default:
                                return "";
                        }
                }
        }
    }

    public Bitmap r(App app) {
        switch (this.c) {
            case 602:
            case 603:
            case 604:
                return n23.t("scenes/" + l() + "_opt.png");
            default:
                return k(app);
        }
    }

    public float s() {
        int i = this.c;
        if (i == 102 || i == 103) {
            return 60.0f;
        }
        if (i == 301) {
            return 47.0f;
        }
        if (i == 401) {
            return 60.0f;
        }
        if (i == 601 || i == 705 || i == 501 || i == 502) {
            return 50.0f;
        }
        return (i == 603 || i == 604) ? 60.0f : 0.0f;
    }
}
