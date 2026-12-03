package com.google.thirdparty.publicsuffix;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public enum PublicSuffixType {
    PRIVATE(':', ','),
    REGISTRY('!', '?');

    public final char a;
    public final char b;

    PublicSuffixType(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    public static PublicSuffixType e(char c) {
        for (PublicSuffixType publicSuffixType : values()) {
            if (publicSuffixType.f() == c || publicSuffixType.i() == c) {
                return publicSuffixType;
            }
        }
        yb3.a("No enum corresponding to given code: ", c);
        return null;
    }

    public char f() {
        return this.a;
    }

    public char i() {
        return this.b;
    }
}
