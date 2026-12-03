package defpackage;

import android.graphics.Bitmap;
import com.vungle.ads.internal.protos.Sdk;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class dj0 extends jl2 {
    public dj0(il2 il2Var, int i) {
        super(il2Var, i);
    }

    public int j() {
        return 8;
    }

    public int k(j2 j2Var) {
        switch (((jl2) this).a.a()) {
            case 100:
                switch (f()) {
                    case 101:
                    case API_RESPONSE_DATA_ERROR_VALUE:
                    case API_RESPONSE_DECODE_ERROR_VALUE:
                    case API_FAILED_STATUS_CODE_VALUE:
                    case INVALID_TEMPLATE_URL_VALUE:
                    case INVALID_REQUEST_BUILDER_ERROR_VALUE:
                        return 3;
                    case 107:
                    case 108:
                        return 6;
                    default:
                        return 0;
                }
            case 120:
                switch (f()) {
                    case TPAT_ERROR_VALUE:
                    case INVALID_ADS_ENDPOINT_VALUE:
                    case INVALID_RI_ENDPOINT_VALUE:
                        return 3;
                    case MRAID_JS_WRITE_FAILED_VALUE:
                    case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                    case OMSDK_JS_WRITE_FAILED_VALUE:
                        return 6;
                    case 141:
                    case 142:
                    case 143:
                        return 10;
                    case 145:
                    case 146:
                    case 147:
                        return 8;
                    default:
                        return 0;
                }
            case 150:
                switch (f()) {
                    case 151:
                    case 152:
                    case 153:
                        return 3;
                    case 154:
                    case 155:
                        return 6;
                    case 156:
                    case 157:
                        return 8;
                    default:
                        return 0;
                }
            case 200:
                int iF = f();
                if (iF != 201) {
                    if (iF == 202) {
                        return 3;
                    }
                    if (iF != 204) {
                        return (iF == 211 || iF == 221 || iF == 231 || iF == 241 || iF == 251) ? 8 : 0;
                    }
                }
                return 6;
            case 300:
                switch (f()) {
                    case MRAID_ERROR_VALUE:
                    case 303:
                    case MRAID_JS_CALL_EMPTY_VALUE:
                    case DEEPLINK_OPEN_FAILED_VALUE:
                        return 8;
                    case INVALID_IFA_STATUS_VALUE:
                    case MRAID_BRIDGE_ERROR_VALUE:
                    case AD_HTML_FAILED_TO_LOAD_VALUE:
                    case EVALUATE_JAVASCRIPT_FAILED_VALUE:
                        return 6;
                    case AD_EXPIRED_VALUE:
                    case AD_WIN_NOTIFICATION_ERROR_VALUE:
                    case ASSET_FAILED_TO_DELETE_VALUE:
                        return 4;
                    case 306:
                    case AD_EXPIRED_ON_PLAY_VALUE:
                        return 12;
                    default:
                        return 0;
                }
            case 350:
                switch (f()) {
                    case 351:
                    case 355:
                    case 356:
                        return 6;
                    case 352:
                    case 353:
                    case 354:
                        return 4;
                    case 357:
                    case 358:
                        return 8;
                    default:
                        return 0;
                }
            case 400:
                int iF2 = f();
                switch (iF2) {
                    case 401:
                    case 402:
                    case 403:
                        return 15;
                    default:
                        switch (iF2) {
                            case 411:
                            case 412:
                            case 413:
                            case 414:
                                return 23;
                            default:
                                switch (iF2) {
                                    case 421:
                                        return 30;
                                    case 422:
                                        return 35;
                                    case 423:
                                        return 40;
                                    default:
                                        return 0;
                                }
                        }
                }
            case 450:
                switch (f()) {
                    case 451:
                    case 452:
                        return 8;
                    case 453:
                    case 454:
                        return 15;
                    case 455:
                    case 456:
                        return 23;
                    case 457:
                        return 60;
                    default:
                        return 0;
                }
            case 500:
                switch (f()) {
                    case 501:
                    case 502:
                    case 503:
                        return 3;
                    case 504:
                    case 505:
                        return 4;
                    case 506:
                    case 507:
                    case 508:
                        return 6;
                    case 509:
                        return 8;
                    case 510:
                    case 511:
                    case 512:
                        return 10;
                    default:
                        return 0;
                }
            case NATIVE_ASSET_ERROR_VALUE:
                switch (f()) {
                    case NATIVE_VIDEO_PLAYBACK_ERROR_VALUE:
                    case 602:
                        return 3;
                    case 603:
                    case 604:
                    case 607:
                    case 608:
                    case 609:
                    case 610:
                    case 611:
                        return 6;
                    case 605:
                    case 606:
                    case 612:
                    case 613:
                    case 614:
                        return 8;
                    default:
                        return 0;
                }
            case DNS_OVER_HTTP_FAILED_VALUE:
                switch (f()) {
                    case DOH_FETCH_FAILED_VALUE:
                    case 702:
                        return 8;
                    case 703:
                    case 704:
                    case 705:
                        return 15;
                    default:
                        return 0;
                }
            default:
                return 0;
        }
    }

    public int l(j2 j2Var) {
        switch (((jl2) this).a.a()) {
            case 100:
                switch (f()) {
                    case 101:
                    case API_RESPONSE_DATA_ERROR_VALUE:
                    case API_RESPONSE_DECODE_ERROR_VALUE:
                        return 1;
                    case API_FAILED_STATUS_CODE_VALUE:
                    case INVALID_TEMPLATE_URL_VALUE:
                    case INVALID_REQUEST_BUILDER_ERROR_VALUE:
                        return 5;
                    case 107:
                    case 108:
                        return 10;
                    default:
                        return 0;
                }
            case 120:
                switch (f()) {
                    case TPAT_ERROR_VALUE:
                    case INVALID_ADS_ENDPOINT_VALUE:
                    case INVALID_RI_ENDPOINT_VALUE:
                        return 1;
                    case MRAID_JS_WRITE_FAILED_VALUE:
                    case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                    case OMSDK_JS_WRITE_FAILED_VALUE:
                        return 10;
                    case 141:
                    case 142:
                    case 143:
                        return 30;
                    case 145:
                    case 146:
                    case 147:
                        return 20;
                    default:
                        return 0;
                }
            case 150:
                switch (f()) {
                    case 151:
                        return 1;
                    case 152:
                    case 153:
                        return 10;
                    case 154:
                    case 155:
                        return 20;
                    case 156:
                    case 157:
                        return 30;
                    default:
                        return 0;
                }
            case 200:
                int iF = f();
                if (iF == 201 || iF == 202 || iF == 204) {
                    return 1;
                }
                return (iF == 211 || iF == 221 || iF == 231 || iF == 241 || iF == 251) ? 10 : 0;
            case 300:
                switch (f()) {
                    case MRAID_ERROR_VALUE:
                    case 303:
                    case MRAID_BRIDGE_ERROR_VALUE:
                    case AD_HTML_FAILED_TO_LOAD_VALUE:
                        return 10;
                    case INVALID_IFA_STATUS_VALUE:
                    case EVALUATE_JAVASCRIPT_FAILED_VALUE:
                        return 5;
                    case AD_EXPIRED_VALUE:
                    case AD_WIN_NOTIFICATION_ERROR_VALUE:
                    case ASSET_FAILED_TO_DELETE_VALUE:
                        return 1;
                    case 306:
                    case AD_EXPIRED_ON_PLAY_VALUE:
                        return 20;
                    case MRAID_JS_CALL_EMPTY_VALUE:
                    case DEEPLINK_OPEN_FAILED_VALUE:
                        return 15;
                    default:
                        return 0;
                }
            case 350:
                switch (f()) {
                    case 351:
                    case 355:
                    case 356:
                        return 5;
                    case 352:
                    case 353:
                    case 354:
                        return 1;
                    case 357:
                    case 358:
                        return 10;
                    default:
                        return 0;
                }
            case 400:
                int iF2 = f();
                switch (iF2) {
                    case 401:
                    case 402:
                    case 403:
                        return 1;
                    default:
                        switch (iF2) {
                            case 411:
                            case 412:
                            case 413:
                            case 414:
                                return 20;
                            default:
                                switch (iF2) {
                                    case 421:
                                    case 422:
                                    case 423:
                                        return zp2.w0.d() + 1;
                                    default:
                                        return 0;
                                }
                        }
                }
            case 450:
                switch (f()) {
                    case 451:
                    case 452:
                        return 10;
                    case 453:
                    case 454:
                        return 15;
                    case 455:
                    case 456:
                        return 20;
                    case 457:
                        return 30;
                    default:
                        return 0;
                }
            case 500:
                switch (f()) {
                    case 501:
                    case 502:
                        return 1;
                    case 503:
                    case 504:
                    case 505:
                        return 5;
                    case 506:
                    case 507:
                    case 508:
                    case 509:
                        return 10;
                    case 510:
                    case 511:
                    case 512:
                        return 15;
                    default:
                        return 0;
                }
            case NATIVE_ASSET_ERROR_VALUE:
                switch (f()) {
                    case NATIVE_VIDEO_PLAYBACK_ERROR_VALUE:
                    case 602:
                        return 1;
                    case 603:
                    case 604:
                    case 607:
                    case 608:
                    case 610:
                    case 611:
                        return 10;
                    case 605:
                    case 606:
                    case 612:
                    case 613:
                    case 614:
                        return 20;
                    case 609:
                        return 5;
                    default:
                        return 0;
                }
            case DNS_OVER_HTTP_FAILED_VALUE:
                switch (f()) {
                    case DOH_FETCH_FAILED_VALUE:
                        return 1;
                    case 702:
                        return 5;
                    case 703:
                        return 10;
                    case 704:
                        return 15;
                    case 705:
                        return 20;
                    default:
                        return 0;
                }
            default:
                return 0;
        }
    }

    public int n() {
        switch (((jl2) this).a.a()) {
            case 100:
                return 170;
            case 120:
                return 175;
            case 150:
                return 180;
            case 200:
                return Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE;
            case 300:
                return 120;
            case 350:
                return Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
            case 400:
                return 140;
            case 450:
                return 145;
            case 500:
                return 150;
            case NATIVE_ASSET_ERROR_VALUE:
                return 160;
            case DNS_OVER_HTTP_FAILED_VALUE:
                return 190;
            default:
                return 0;
        }
    }

    public Bitmap o() {
        return n23.t("food/" + t() + ".png");
    }

    public int p() {
        switch (((jl2) this).a.a()) {
            case 100:
                switch (f()) {
                    case 101:
                    case API_RESPONSE_DATA_ERROR_VALUE:
                    case API_RESPONSE_DECODE_ERROR_VALUE:
                    case API_FAILED_STATUS_CODE_VALUE:
                    case INVALID_TEMPLATE_URL_VALUE:
                    case INVALID_REQUEST_BUILDER_ERROR_VALUE:
                        return 10;
                    case 107:
                    case 108:
                        return 23;
                    default:
                        return 0;
                }
            case 120:
                switch (f()) {
                    case TPAT_ERROR_VALUE:
                    case INVALID_ADS_ENDPOINT_VALUE:
                    case INVALID_RI_ENDPOINT_VALUE:
                        return 10;
                    case MRAID_JS_WRITE_FAILED_VALUE:
                    case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                    case OMSDK_JS_WRITE_FAILED_VALUE:
                    case 145:
                    case 146:
                    case 147:
                        return 23;
                    case 141:
                    case 142:
                    case 143:
                        return 35;
                    default:
                        return 0;
                }
            case 150:
                switch (f()) {
                    case 151:
                    case 152:
                    case 153:
                    case 154:
                    case 155:
                        return 10;
                    case 156:
                    case 157:
                        return 23;
                    default:
                        return 0;
                }
            case 200:
                int iF = f();
                if (iF != 201) {
                    if (iF == 202) {
                        return 10;
                    }
                    if (iF != 204) {
                        return (iF == 211 || iF == 221 || iF == 231 || iF == 241 || iF == 251) ? 35 : 0;
                    }
                }
                return 23;
            case 300:
                switch (f()) {
                    case MRAID_ERROR_VALUE:
                    case 303:
                    case MRAID_JS_CALL_EMPTY_VALUE:
                    case DEEPLINK_OPEN_FAILED_VALUE:
                        return 35;
                    case INVALID_IFA_STATUS_VALUE:
                    case MRAID_BRIDGE_ERROR_VALUE:
                    case AD_HTML_FAILED_TO_LOAD_VALUE:
                    case EVALUATE_JAVASCRIPT_FAILED_VALUE:
                        return 23;
                    case AD_EXPIRED_VALUE:
                    case AD_WIN_NOTIFICATION_ERROR_VALUE:
                    case ASSET_FAILED_TO_DELETE_VALUE:
                        return 15;
                    case 306:
                    case AD_EXPIRED_ON_PLAY_VALUE:
                        return 40;
                    default:
                        return 0;
                }
            case 350:
                switch (f()) {
                    case 351:
                    case 355:
                    case 356:
                        return 23;
                    case 352:
                    case 353:
                    case 354:
                        return 15;
                    case 357:
                    case 358:
                        return 35;
                    default:
                        return 0;
                }
            case 400:
                int iF2 = f();
                switch (iF2) {
                    case 401:
                    case 402:
                    case 403:
                        return 15;
                    default:
                        switch (iF2) {
                            case 411:
                            case 412:
                            case 413:
                            case 414:
                                return 25;
                            default:
                                switch (iF2) {
                                    case 421:
                                    case 422:
                                    case 423:
                                        return 30;
                                    default:
                                        return 0;
                                }
                        }
                }
            case 450:
                switch (f()) {
                    case 451:
                    case 452:
                        return 15;
                    case 453:
                    case 454:
                        return 25;
                    case 455:
                    case 456:
                        return 30;
                    case 457:
                        return 50;
                    default:
                        return 0;
                }
            case 500:
                switch (f()) {
                    case 501:
                    case 502:
                    case 503:
                        return 10;
                    case 504:
                    case 505:
                        return 15;
                    case 506:
                    case 507:
                    case 508:
                        return 20;
                    case 509:
                        return 25;
                    case 510:
                    case 511:
                    case 512:
                        return 30;
                    default:
                        return 0;
                }
            case NATIVE_ASSET_ERROR_VALUE:
                switch (f()) {
                    case NATIVE_VIDEO_PLAYBACK_ERROR_VALUE:
                    case 602:
                        return 10;
                    case 603:
                    case 604:
                    case 607:
                    case 608:
                    case 609:
                    case 610:
                    case 611:
                        return 23;
                    case 605:
                    case 606:
                    case 612:
                    case 613:
                    case 614:
                        return 35;
                    default:
                        return 0;
                }
            case DNS_OVER_HTTP_FAILED_VALUE:
                switch (f()) {
                    case DOH_FETCH_FAILED_VALUE:
                    case 702:
                        return 35;
                    case 703:
                    case 704:
                    case 705:
                        return 50;
                    default:
                        return 0;
                }
            default:
                return 0;
        }
    }

    public int q() {
        int iA = ((jl2) this).a.a();
        return (iA == 100 || iA == 120 || iA == 150) ? 5 : 0;
    }

    public int r() {
        int iA = ((jl2) this).a.a();
        if (iA != 300) {
            if (iA != 350) {
                if (iA != 700) {
                    return 0;
                }
                int iF = f();
                return (iF == 701 || iF == 702) ? 1 : 0;
            }
            if (f() == 358) {
                return -30;
            }
        }
        return 1;
    }

    public String s() {
        return App.Y1(t());
    }

    public final String t() {
        switch (((jl2) this).a.a()) {
            case 100:
                switch (f()) {
                    case 101:
                        return "jelly_beans";
                    case API_RESPONSE_DATA_ERROR_VALUE:
                        return "gummy_bears";
                    case API_RESPONSE_DECODE_ERROR_VALUE:
                        return "candy_stick";
                    case API_FAILED_STATUS_CODE_VALUE:
                        return "chocolate_balls";
                    case INVALID_TEMPLATE_URL_VALUE:
                        return "chocolate_bar";
                    case INVALID_REQUEST_BUILDER_ERROR_VALUE:
                        return "marshmallow";
                    case 107:
                        return "candy_cane";
                    case 108:
                        return "lollipop";
                    default:
                        return "";
                }
            case 120:
                switch (f()) {
                    case TPAT_ERROR_VALUE:
                        return "chocolate_icecream";
                    case INVALID_ADS_ENDPOINT_VALUE:
                        return "vanilla_icecream";
                    case INVALID_RI_ENDPOINT_VALUE:
                        return "strawberry_icecream";
                    case MRAID_JS_WRITE_FAILED_VALUE:
                        return "chocolate_donut";
                    case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                        return "strawberry_donut";
                    case OMSDK_JS_WRITE_FAILED_VALUE:
                        return "banana_donut";
                    case 141:
                        return "chocolate_cake";
                    case 142:
                        return "strawberry_cake";
                    case 143:
                        return "cheese_cake";
                    case 145:
                        return "chocolate_cupcake";
                    case 146:
                        return "strawberry_cupcake";
                    case 147:
                        return "lemon_cupcake";
                    default:
                        return "";
                }
            case 150:
                switch (f()) {
                    case 151:
                        return "pretzel";
                    case 152:
                        return "salty_cracker";
                    case 153:
                        return "honey_cracker";
                    case 154:
                        return "potato_chips";
                    case 155:
                        return "tortilla_chips";
                    case 156:
                        return "cookie";
                    case 157:
                        return "gingerbread";
                    default:
                        return "";
                }
            case 200:
                int iF = f();
                return iF != 201 ? iF != 202 ? iF != 204 ? iF != 211 ? iF != 221 ? iF != 231 ? iF != 241 ? iF != 251 ? "" : "noodles" : "hotdog" : "pizza" : "chicken_leg" : "burger" : "onion_rings" : "dumpling" : "fries";
            case 300:
                switch (f()) {
                    case MRAID_ERROR_VALUE:
                        return "apple";
                    case INVALID_IFA_STATUS_VALUE:
                        return "apricot";
                    case 303:
                        return "pear";
                    case AD_EXPIRED_VALUE:
                        return "cherries";
                    case MRAID_BRIDGE_ERROR_VALUE:
                        return "orange_fruit";
                    case 306:
                        return "pineapple";
                    case AD_EXPIRED_ON_PLAY_VALUE:
                        return "watermelon";
                    case AD_WIN_NOTIFICATION_ERROR_VALUE:
                        return "strawberry";
                    case ASSET_FAILED_TO_DELETE_VALUE:
                        return "raspberry";
                    case AD_HTML_FAILED_TO_LOAD_VALUE:
                        return "kiwi";
                    case MRAID_JS_CALL_EMPTY_VALUE:
                        return "mango";
                    case DEEPLINK_OPEN_FAILED_VALUE:
                        return "banana";
                    case EVALUATE_JAVASCRIPT_FAILED_VALUE:
                        return "fig";
                    default:
                        return "";
                }
            case 350:
                switch (f()) {
                    case 351:
                        return "broccoli";
                    case 352:
                        return "cabbage";
                    case 353:
                        return "tomato";
                    case 354:
                        return "cucumber";
                    case 355:
                        return "corn";
                    case 356:
                        return "carrot";
                    case 357:
                        return "artichoke";
                    case 358:
                        return "chili_pepper";
                    default:
                        return "";
                }
            case 400:
                int iF2 = f();
                switch (iF2) {
                    case 401:
                        return "avocado_maki";
                    case 402:
                        return "salmon_maki";
                    case 403:
                        return "tuna_maki";
                    default:
                        switch (iF2) {
                            case 411:
                                return "octopus_sushi";
                            case 412:
                                return "shrimp_sushi";
                            case 413:
                                return "salmon_sushi";
                            case 414:
                                return "tuna_sushi";
                            default:
                                switch (iF2) {
                                    case 421:
                                        return "california_temaki";
                                    case 422:
                                        return "salmon_temaki";
                                    case 423:
                                        return "eel_temaki";
                                    default:
                                        return "";
                                }
                        }
                }
            case 450:
                switch (f()) {
                    case 451:
                        return "sardine";
                    case 452:
                        return "shrimp";
                    case 453:
                        return "mussel";
                    case 454:
                        return "scallop";
                    case 455:
                        return "squid";
                    case 456:
                        return "octopus";
                    case 457:
                        return "lobster";
                    default:
                        return "";
                }
            case 500:
                switch (f()) {
                    case 501:
                        return "water";
                    case 502:
                        return "milk";
                    case 503:
                        return "milkshake";
                    case 504:
                        return "apple_juice";
                    case 505:
                        return "orange_juice";
                    case 506:
                        return "strawberry_juice";
                    case 507:
                        return "raspberry_juice";
                    case 508:
                        return "blackberry_juice";
                    case 509:
                        return "lemonade";
                    case 510:
                        return "iced_tea";
                    case 511:
                        return "soda";
                    case 512:
                        return "coke";
                    default:
                        return "";
                }
            case NATIVE_ASSET_ERROR_VALUE:
                switch (f()) {
                    case NATIVE_VIDEO_PLAYBACK_ERROR_VALUE:
                        return "bacon";
                    case 602:
                        return "egg";
                    case 603:
                        return "cheese_croissant";
                    case 604:
                        return "chocolate_croissant";
                    case 605:
                        return "waffles";
                    case 606:
                        return "pancakes";
                    case 607:
                        return "strawberry_jam";
                    case 608:
                        return "peach_jam";
                    case 609:
                        return "sausages";
                    case 610:
                        return "peanut_butter";
                    case 611:
                        return "chocolate_spread";
                    case 612:
                        return "sugar_cereal";
                    case 613:
                        return "chocolate_cereal";
                    case 614:
                        return "fruit_cereal";
                    default:
                        return "";
                }
            case DNS_OVER_HTTP_FAILED_VALUE:
                switch (f()) {
                    case DOH_FETCH_FAILED_VALUE:
                        return "vegetable_soup";
                    case 702:
                        return "pumpkin_soup";
                    case 703:
                        return "chicken_soup";
                    case 704:
                        return "wonton_soup";
                    case 705:
                        return "ramen_soup";
                    default:
                        return "";
                }
            default:
                return "";
        }
    }

    public boolean u() {
        return ((jl2) this).a.a() == 500;
    }
}
