package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class PersonallyIdentifiableInformation {

    @SerializedName("pvid")
    public String a;

    @SerializedName("pvid_s")
    public Integer b;

    @SerializedName("paidv1_id_android")
    public String c;

    @SerializedName("paidv1_creation_time_android")
    public Long d;

    @SerializedName("paidv1_creation_time_android_seconds")
    public Long e;

    @SerializedName("paidv2_id_android")
    public String f;

    @SerializedName("paidv2_creation_time_android")
    public Long g;

    @SerializedName("paidv2_user_option_android")
    public Boolean h;

    @SerializedName("paidv2_pub_option_android")
    public Boolean i;

    @SerializedName("rdid")
    public String j;

    @SerializedName("is_lat")
    public Boolean k;

    @SerializedName("idtype")
    public String l;

    @SerializedName("adsid")
    public String m;

    @SerializedName("afai")
    public String n;

    @SerializedName("is_afai_lat")
    public Boolean o;

    public PersonallyIdentifiableInformation(String str, Integer num, String str2, Long l, Long l2, String str3, Long l3, Boolean bool, Boolean bool2, String str4, Boolean bool3, String str5, String str6, String str7, Boolean bool4) {
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = l;
        this.e = l2;
        this.f = str3;
        this.g = l3;
        this.h = bool;
        this.i = bool2;
        this.j = str4;
        this.k = bool3;
        this.l = str5;
        this.m = str6;
        this.n = str7;
        this.o = bool4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PersonallyIdentifiableInformation)) {
            return false;
        }
        PersonallyIdentifiableInformation personallyIdentifiableInformation = (PersonallyIdentifiableInformation) obj;
        return vz0.a(this.a, personallyIdentifiableInformation.a) && vz0.a(this.b, personallyIdentifiableInformation.b) && vz0.a(this.c, personallyIdentifiableInformation.c) && vz0.a(this.d, personallyIdentifiableInformation.d) && vz0.a(this.e, personallyIdentifiableInformation.e) && vz0.a(this.f, personallyIdentifiableInformation.f) && vz0.a(this.g, personallyIdentifiableInformation.g) && vz0.a(this.h, personallyIdentifiableInformation.h) && vz0.a(this.i, personallyIdentifiableInformation.i) && vz0.a(this.j, personallyIdentifiableInformation.j) && vz0.a(this.k, personallyIdentifiableInformation.k) && vz0.a(this.l, personallyIdentifiableInformation.l) && vz0.a(this.m, personallyIdentifiableInformation.m) && vz0.a(this.n, personallyIdentifiableInformation.n) && vz0.a(this.o, personallyIdentifiableInformation.o);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.d;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.e;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l3 = this.g;
        int iHashCode7 = (iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Boolean bool = this.h;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.i;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool3 = this.k;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str5 = this.l;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.m;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.n;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool4 = this.o;
        return iHashCode14 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        return "PersonallyIdentifiableInformation(appSetId=" + this.a + ", appSetIdScope=" + this.b + ", perAppIdV1=" + this.c + ", paidV1CreationTimeMilliseconds=" + this.d + ", paidV1CreationTimeSeconds=" + this.e + ", perAppIdV2=" + this.f + ", paidV2CreationTimeMilliseconds=" + this.g + ", paidV2UserOption=" + this.h + ", paidV2PubOption=" + this.i + ", adId=" + this.j + ", isLimitedAdTracking=" + this.k + ", idTypeParameter=" + this.l + ", adsId=" + this.m + ", amazonFireAdId=" + this.n + ", isAmazonFireAdIdLimitAdTracking=" + this.o + ")";
    }

    public PersonallyIdentifiableInformation() {
        this(0);
    }

    public /* synthetic */ PersonallyIdentifiableInformation(int i) {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
