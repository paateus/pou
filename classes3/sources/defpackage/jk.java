package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class jk extends fl2 {
    public jk() {
        super(1);
    }

    @Override // defpackage.fl2
    public int a(int i, int i2, int i3) {
        if (i3 < 175) {
            int i4 = 18;
            if (i > 100 && i < 120) {
                switch (i) {
                    case 101:
                        break;
                    case 102:
                        i4 = 3;
                        break;
                    case 103:
                        i4 = 12;
                        break;
                    case 104:
                        i4 = 16;
                        break;
                    case 105:
                        i4 = 5;
                        break;
                    case 106:
                        i4 = 6;
                        break;
                    case 107:
                        i4 = 19;
                        break;
                    default:
                        i4 = 0;
                        break;
                }
                i = i4 + 100;
            } else if (i > 400 && i < 420) {
                if (i != 411) {
                    switch (i) {
                        case 401:
                            break;
                        case 402:
                            i4 = 12;
                            break;
                        case 403:
                            i4 = 16;
                            break;
                        case 404:
                            i4 = 3;
                            break;
                        case 405:
                            i4 = 5;
                            break;
                        case 406:
                            i4 = 6;
                            break;
                        case 407:
                            i4 = 7;
                            break;
                        case 408:
                            i4 = 10;
                            break;
                        default:
                            i4 = 0;
                            break;
                    }
                } else {
                    i4 = 4;
                }
                i = i4 + 400;
            } else if (i == 501) {
                i = 498;
            }
        }
        if (i3 < 177 && i == 301) {
            i = 505300;
        }
        return (i3 >= 188 || i < 511 || i > 584) ? i : ((i - 510) * 1000) + 501;
    }

    @Override // defpackage.fl2
    public String g(int i, int i2) {
        return j();
    }

    @Override // defpackage.fl2
    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ck(100));
        arrayList.add(new ck(800));
        arrayList.add(new ck(200));
        arrayList.add(new ck(400));
        arrayList.add(new ck(150));
        arrayList.add(new ck(300));
        arrayList.add(new ck(500));
        arrayList.add(new ck(700));
        return arrayList;
    }

    @Override // defpackage.fl2
    public ArrayList i() {
        return null;
    }

    @Override // defpackage.fl2
    public String j() {
        return "balls";
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0057  */
    @Override // defpackage.fl2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public il2 m(int i) {
        int i2;
        int i3 = i % 1000;
        int i4 = 800;
        if (i3 <= 800) {
            i4 = 700;
            if (i3 <= 700) {
                i4 = 600;
                if (i3 > 600) {
                    switch (i) {
                        case 601:
                        case 604:
                        case 610:
                        case 611:
                        case 612:
                        case 616:
                        case 621:
                        case 624:
                        case 625:
                        case 626:
                        case 628:
                        case 632:
                        case 633:
                        case 634:
                        case 636:
                        case 638:
                        case 639:
                        case 640:
                        case 641:
                        case 642:
                        case 643:
                        case 646:
                        case 656:
                        case 669:
                        case 671:
                        case 679:
                        case 682:
                        case 684:
                            i2 = 601;
                            i4 = i2;
                            break;
                        case 602:
                        case 603:
                        case 605:
                        case 606:
                        case 607:
                        case 608:
                        case 609:
                        case 619:
                        case 620:
                        case 623:
                        case 629:
                        case 637:
                        case 645:
                        case 648:
                        case 650:
                        case 651:
                        case 653:
                        case 661:
                        case 662:
                        case 665:
                        case 666:
                        case 667:
                        case 668:
                        case 670:
                        case 673:
                        case 678:
                        case 680:
                        case 681:
                        case 683:
                            break;
                        case 613:
                        case 614:
                        case 615:
                        case 617:
                        case 618:
                        case 622:
                        case 627:
                        case 630:
                        case 631:
                        case 635:
                        case 644:
                        case 647:
                        case 649:
                        case 652:
                        case 654:
                        case 655:
                        case 657:
                        case 658:
                        case 659:
                        case 660:
                        case 663:
                        case 664:
                        case 672:
                        case 674:
                        case 675:
                        case 676:
                        case 677:
                            i2 = 602;
                            i4 = i2;
                            break;
                        default:
                            i4 = 0;
                            break;
                    }
                } else if (i3 == 501) {
                    int iC = w20.c(i / 1000);
                    i4 = iC != 0 ? iC != 1 ? 512 : 511 : 510;
                } else {
                    i4 = 480;
                    if (i3 <= 480) {
                        i4 = 400;
                        if (i3 <= 400) {
                            if (i3 >= 300) {
                                i4 = i % 100000;
                            } else {
                                i4 = 200;
                                if (i3 <= 200) {
                                    i4 = 150;
                                    if (i3 <= 150) {
                                        i4 = 100;
                                        if (i3 <= 100) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return new ck(i4);
    }

    @Override // defpackage.fl2
    public boolean q(int i, int i2) {
        return i2 >= 175;
    }

    @Override // defpackage.fl2
    public boolean r() {
        return true;
    }
}
