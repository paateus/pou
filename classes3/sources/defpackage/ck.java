package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ck extends il2 {
    public ck(int i) {
        super(i);
    }

    @Override // defpackage.il2
    public ArrayList b() {
        int iA = a();
        int i = iA % 1000;
        int i2 = 2;
        if (i != 100 && i != 150) {
            if (i == 200) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new fk(this, 201, "tennis"));
                return arrayList;
            }
            int i3 = 1;
            if (i != 300) {
                if (i != 400 && i != 480) {
                    if (i == 700) {
                        ArrayList arrayList2 = new ArrayList();
                        while (i3 <= 8) {
                            arrayList2.add(new fk(this, i3 + 700, "beach_ball-" + i3));
                            i3++;
                        }
                        return arrayList2;
                    }
                    if (i == 800) {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(new fk(this, 801, "1"));
                        arrayList3.add(new fk(this, 802, "2"));
                        arrayList3.add(new fk(this, 803, "3"));
                        arrayList3.add(new fk(this, 804, "4"));
                        arrayList3.add(new fk(this, 805, "5"));
                        arrayList3.add(new fk(this, 806, "6"));
                        arrayList3.add(new fk(this, 807, "7"));
                        arrayList3.add(new fk(this, 808, "8"));
                        arrayList3.add(new fk(this, 809, "9"));
                        arrayList3.add(new fk(this, 810, "10"));
                        arrayList3.add(new fk(this, 811, "11"));
                        arrayList3.add(new fk(this, 812, "12"));
                        arrayList3.add(new fk(this, 813, "13"));
                        arrayList3.add(new fk(this, 814, "14"));
                        arrayList3.add(new fk(this, 815, "15"));
                        return arrayList3;
                    }
                    switch (i) {
                        case 510:
                        case 511:
                        case 512:
                            ArrayList arrayList4 = new ArrayList();
                            if (iA == 511) {
                                i2 = 1;
                            } else if (iA != 512) {
                                i2 = 0;
                            }
                            Iterator it = w20.b(i2).iterator();
                            while (it.hasNext()) {
                                arrayList4.add(new fk(this, fk.n(501, ((Integer) it.next()).intValue()), null));
                            }
                            return arrayList4;
                        default:
                            switch (i) {
                                case 600:
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.add(new fk(this, 605, "AC Milan"));
                                    arrayList5.add(new fk(this, 606, "Ajax"));
                                    arrayList5.add(new fk(this, 645, "Al Ahly SC"));
                                    arrayList5.add(new fk(this, 683, "Al-Hilal"));
                                    arrayList5.add(new fk(this, 665, "Al-Nassr"));
                                    arrayList5.add(new fk(this, 602, "Arsenal"));
                                    arrayList5.add(new fk(this, 661, "AS Roma"));
                                    arrayList5.add(new fk(this, 629, "Athletic Club"));
                                    arrayList5.add(new fk(this, 620, "Atl\u00e9tico Madrid"));
                                    arrayList5.add(new fk(this, 668, "Atl\u00e9tico Nacional"));
                                    arrayList5.add(new fk(this, 607, "Barcelona"));
                                    arrayList5.add(new fk(this, 673, "Bayern Leverkusen"));
                                    arrayList5.add(new fk(this, 608, "Bayern Munich"));
                                    arrayList5.add(new fk(this, 637, "Besiktas"));
                                    arrayList5.add(new fk(this, 619, "Borussia M"));
                                    arrayList5.add(new fk(this, 681, "CA Boca Juniors"));
                                    arrayList5.add(new fk(this, 678, "CA Independiente"));
                                    arrayList5.add(new fk(this, 651, "CA River Plate"));
                                    arrayList5.add(new fk(this, 650, "Celtic FC"));
                                    arrayList5.add(new fk(this, 603, "Chelsea"));
                                    arrayList5.add(new fk(this, 662, "Club America"));
                                    arrayList5.add(new fk(this, 667, "Club Bol\u00edvar"));
                                    arrayList5.add(new fk(this, 653, "Club Guadalajara"));
                                    arrayList5.add(new fk(this, 666, "Club Olimpia"));
                                    arrayList5.add(new fk(this, 680, "Corinthians"));
                                    arrayList5.add(new fk(this, 648, "Debreceni VSC"));
                                    arrayList5.add(new fk(this, 609, "Dortmund"));
                                    arrayList5.add(new fk(this, 623, "Dynamo Dresden"));
                                    arrayList5.add(new fk(this, 670, "Dynamo Kiev"));
                                    return arrayList5;
                                case 601:
                                    ArrayList arrayList6 = new ArrayList();
                                    arrayList6.add(new fk(this, 641, "Eintracht Braunschweig"));
                                    arrayList6.add(new fk(this, 632, "Eintracht Frankfurt"));
                                    arrayList6.add(new fk(this, 643, "Everton FC"));
                                    arrayList6.add(new fk(this, 639, "FC Energie Cottbus"));
                                    arrayList6.add(new fk(this, 656, "FC Porto"));
                                    arrayList6.add(new fk(this, 642, "FC St. Pauli"));
                                    arrayList6.add(new fk(this, 628, "FC Twente"));
                                    arrayList6.add(new fk(this, 638, "FC Union Berlin"));
                                    arrayList6.add(new fk(this, 626, "Fenerbahce SK"));
                                    arrayList6.add(new fk(this, 625, "Feyenoord"));
                                    arrayList6.add(new fk(this, 679, "Fiorentina"));
                                    arrayList6.add(new fk(this, 684, "Flamengo"));
                                    arrayList6.add(new fk(this, 646, "FSV Mainz 05"));
                                    arrayList6.add(new fk(this, 636, "Galatasaray"));
                                    arrayList6.add(new fk(this, 671, "Gr\u00eamio"));
                                    arrayList6.add(new fk(this, 621, "Hamburger SV"));
                                    arrayList6.add(new fk(this, 633, "Hannover 96"));
                                    arrayList6.add(new fk(this, 640, "Hertha BSC Berlin"));
                                    arrayList6.add(new fk(this, 682, "Independiente del Valle"));
                                    arrayList6.add(new fk(this, 669, "Inter Miami CF"));
                                    arrayList6.add(new fk(this, 610, "Inter Milan"));
                                    arrayList6.add(new fk(this, 604, "Juventus"));
                                    arrayList6.add(new fk(this, 611, "Liverpool"));
                                    arrayList6.add(new fk(this, 624, "Malaga CF"));
                                    arrayList6.add(new fk(this, 616, "Manchester City"));
                                    arrayList6.add(new fk(this, 601, "Manchester United"));
                                    arrayList6.add(new fk(this, 612, "Marseille"));
                                    arrayList6.add(new fk(this, 634, "MSV Duisburg"));
                                    return arrayList6;
                                case 602:
                                    ArrayList arrayList7 = new ArrayList();
                                    arrayList7.add(new fk(this, 631, "Napoli"));
                                    arrayList7.add(new fk(this, 675, "Newcastle United"));
                                    arrayList7.add(new fk(this, 672, "Olympiacos FC"));
                                    arrayList7.add(new fk(this, 654, "Olympique Lyonnais"));
                                    arrayList7.add(new fk(this, 660, "Palmeiras"));
                                    arrayList7.add(new fk(this, 613, "Paris SG"));
                                    arrayList7.add(new fk(this, 676, "Pe\u00f1arol"));
                                    arrayList7.add(new fk(this, 635, "PSV Eindhoven"));
                                    arrayList7.add(new fk(this, 677, "Racing Club"));
                                    arrayList7.add(new fk(this, 658, "Rangers FC"));
                                    arrayList7.add(new fk(this, 647, "Real Betis"));
                                    arrayList7.add(new fk(this, 614, "Real Madrid"));
                                    arrayList7.add(new fk(this, 659, "Santos"));
                                    arrayList7.add(new fk(this, 652, "S\u00e3o Paulo FC"));
                                    arrayList7.add(new fk(this, 644, "SC Freiburg"));
                                    arrayList7.add(new fk(this, 615, "Schalke"));
                                    arrayList7.add(new fk(this, 630, "Sevilla FC"));
                                    arrayList7.add(new fk(this, 655, "SL Benfica"));
                                    arrayList7.add(new fk(this, 664, "Spartak Moscow"));
                                    arrayList7.add(new fk(this, 622, "Tottenham Hotspur"));
                                    arrayList7.add(new fk(this, 627, "Trabzonspor"));
                                    arrayList7.add(new fk(this, 618, "Valencia CF"));
                                    arrayList7.add(new fk(this, 674, "Vasco da Gama"));
                                    arrayList7.add(new fk(this, 657, "VfB Stuttgart"));
                                    arrayList7.add(new fk(this, 649, "Videoton FC"));
                                    arrayList7.add(new fk(this, 617, "Werder Bremen"));
                                    arrayList7.add(new fk(this, 663, "Zenit St Petersburg"));
                                    return arrayList7;
                            }
                    }
                }
            } else if (iA / 1000 > 0) {
                ArrayList arrayList8 = new ArrayList();
                while (i3 <= 20) {
                    arrayList8.add(new fk(this, (100000 * i3) + iA, null));
                    i3++;
                }
                return arrayList8;
            }
            return null;
        }
        ArrayList arrayList9 = new ArrayList();
        arrayList9.add(new fk(this, iA + 18, null));
        while (i2 <= 20) {
            if (i2 != 18) {
                arrayList9.add(new fk(this, iA + i2, null));
            }
            i2++;
        }
        return arrayList9;
    }

    @Override // defpackage.il2
    public ArrayList c() {
        int iA = a();
        if (iA == 300) {
            ArrayList arrayList = new ArrayList();
            for (int i = 1; i <= 20; i++) {
                arrayList.add(new ck((i * 1000) + iA));
            }
            return arrayList;
        }
        if (iA != 500) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new ck(480));
        arrayList2.add(new ck(510));
        arrayList2.add(new ck(511));
        arrayList2.add(new ck(512));
        arrayList2.add(new ck(600));
        arrayList2.add(new ck(601));
        arrayList2.add(new ck(602));
        return arrayList2;
    }

    public final int e() {
        int iA = a();
        int i = iA % 1000;
        if (i == 150) {
            return 155;
        }
        if (i == 200) {
            return 201;
        }
        if (i == 300) {
            int i2 = (iA / 1000) % 100;
            if (i2 == 0) {
                return 505300;
            }
            return (100000 * i2) + (i2 * 1000) + 300;
        }
        if (i == 400) {
            return 418;
        }
        if (i == 480) {
            return 494;
        }
        if (i == 500) {
            return 498;
        }
        if (i == 700) {
            return 704;
        }
        if (i == 800) {
            return 808;
        }
        switch (i) {
            case 510:
                return fk.n(501, 7);
            case 511:
                return fk.n(501, 6);
            case 512:
                return fk.n(501, 2);
            default:
                switch (i) {
                    case 600:
                        return 607;
                    case 601:
                        return 601;
                    case 602:
                        return 614;
                    default:
                        return 118;
                }
        }
    }

    public final String f() {
        String strG = g();
        if (!strG.contains(" ")) {
            return App.Y1(strG);
        }
        String[] strArrSplit = strG.split(" ");
        String[] strArr = new String[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            strArr[i] = App.Y1(strArrSplit[i]);
        }
        return TextUtils.join(" ", strArr);
    }

    public final String g() {
        int iA = a();
        if (iA == 100) {
            return "ping_pong";
        }
        if (iA == 150) {
            return "bowling";
        }
        if (iA == 200) {
            return "tennis";
        }
        if (iA == 300) {
            return "basketball";
        }
        if (iA == 400) {
            return "volleyball";
        }
        if (iA == 480) {
            return "colors";
        }
        if (iA == 500) {
            return "football";
        }
        if (iA == 700) {
            return "beach_balls";
        }
        if (iA == 800) {
            return "pool_balls";
        }
        switch (iA) {
            case 510:
                return "countries 1";
            case 511:
                return "countries 2";
            case 512:
                return "countries 3";
            default:
                switch (iA) {
                    case 600:
                        return "teams 1";
                    case 601:
                        return "teams 2";
                    case 602:
                        return "teams 3";
                    default:
                        int i = iA / 1000;
                        return i > 0 ? mw.f(i) : "";
                }
        }
    }
}
