package com.google.common.net;

import com.google.common.base.Ascii;
import com.google.common.base.CharMatcher;
import com.google.common.base.Charsets;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Objects;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimaps;
import com.google.common.net.MediaType;
import com.google.errorprone.annotations.Immutable;
import com.unity3d.services.core.device.MimeTypes;
import java.util.Collection;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class MediaType {
    public final String a;
    public final String b;
    public final ImmutableListMultimap c;
    public String d;
    public int e;
    public Optional f;
    public static final ImmutableListMultimap g = ImmutableListMultimap.C("charset", Ascii.d(Charsets.c.name()));
    public static final CharMatcher h = CharMatcher.f().b(CharMatcher.n().r()).b(CharMatcher.m(' ')).b(CharMatcher.t("()<>@,;:\\\"/[]?="));
    public static final CharMatcher i = CharMatcher.f().b(CharMatcher.t("\"\\\r"));
    public static final CharMatcher j = CharMatcher.d(" \t\r\n");
    public static final Map k = Maps.A();
    public static final MediaType l = d("*", "*");
    public static final MediaType m = d("text", "*");
    public static final MediaType n = d("image", "*");
    public static final MediaType o = d(MimeTypes.BASE_TYPE_AUDIO, "*");
    public static final MediaType p = d(MimeTypes.BASE_TYPE_VIDEO, "*");
    public static final MediaType q = d("application", "*");
    public static final MediaType r = d("font", "*");
    public static final MediaType s = e("text", "cache-manifest");
    public static final MediaType t = e("text", "css");
    public static final MediaType u = e("text", "csv");
    public static final MediaType v = e("text", "html");
    public static final MediaType w = e("text", "calendar");
    public static final MediaType x = e("text", "plain");
    public static final MediaType y = e("text", "javascript");
    public static final MediaType z = e("text", "tab-separated-values");
    public static final MediaType A = e("text", "vcard");
    public static final MediaType B = e("text", "vnd.wap.wml");
    public static final MediaType C = e("text", "xml");
    public static final MediaType D = e("text", "vtt");
    public static final MediaType E = d("image", "bmp");
    public static final MediaType F = d("image", "x-canon-crw");
    public static final MediaType G = d("image", "gif");
    public static final MediaType H = d("image", "vnd.microsoft.icon");
    public static final MediaType I = d("image", "jpeg");
    public static final MediaType J = d("image", "png");
    public static final MediaType K = d("image", "vnd.adobe.photoshop");
    public static final MediaType L = e("image", "svg+xml");
    public static final MediaType M = d("image", "tiff");
    public static final MediaType N = d("image", "webp");
    public static final MediaType O = d("image", "heif");
    public static final MediaType P = d("image", "jp2");
    public static final MediaType Q = d(MimeTypes.BASE_TYPE_AUDIO, "mp4");
    public static final MediaType R = d(MimeTypes.BASE_TYPE_AUDIO, "mpeg");
    public static final MediaType S = d(MimeTypes.BASE_TYPE_AUDIO, "ogg");
    public static final MediaType T = d(MimeTypes.BASE_TYPE_AUDIO, "webm");
    public static final MediaType U = d(MimeTypes.BASE_TYPE_AUDIO, "l16");
    public static final MediaType V = d(MimeTypes.BASE_TYPE_AUDIO, "l24");
    public static final MediaType W = d(MimeTypes.BASE_TYPE_AUDIO, "basic");
    public static final MediaType X = d(MimeTypes.BASE_TYPE_AUDIO, "aac");
    public static final MediaType Y = d(MimeTypes.BASE_TYPE_AUDIO, "vorbis");
    public static final MediaType Z = d(MimeTypes.BASE_TYPE_AUDIO, "x-ms-wma");
    public static final MediaType a0 = d(MimeTypes.BASE_TYPE_AUDIO, "x-ms-wax");
    public static final MediaType b0 = d(MimeTypes.BASE_TYPE_AUDIO, "vnd.rn-realaudio");
    public static final MediaType c0 = d(MimeTypes.BASE_TYPE_AUDIO, "vnd.wave");
    public static final MediaType d0 = d(MimeTypes.BASE_TYPE_VIDEO, "mp4");
    public static final MediaType e0 = d(MimeTypes.BASE_TYPE_VIDEO, "mpeg");
    public static final MediaType f0 = d(MimeTypes.BASE_TYPE_VIDEO, "ogg");
    public static final MediaType g0 = d(MimeTypes.BASE_TYPE_VIDEO, "quicktime");
    public static final MediaType h0 = d(MimeTypes.BASE_TYPE_VIDEO, "webm");
    public static final MediaType i0 = d(MimeTypes.BASE_TYPE_VIDEO, "x-ms-wmv");
    public static final MediaType j0 = d(MimeTypes.BASE_TYPE_VIDEO, "x-flv");
    public static final MediaType k0 = d(MimeTypes.BASE_TYPE_VIDEO, "3gpp");
    public static final MediaType l0 = d(MimeTypes.BASE_TYPE_VIDEO, "3gpp2");
    public static final MediaType m0 = e("application", "xml");
    public static final MediaType n0 = e("application", "atom+xml");
    public static final MediaType o0 = d("application", "x-bzip2");
    public static final MediaType p0 = e("application", "dart");
    public static final MediaType q0 = d("application", "vnd.apple.pkpass");
    public static final MediaType r0 = d("application", "vnd.ms-fontobject");
    public static final MediaType s0 = d("application", "epub+zip");
    public static final MediaType t0 = d("application", "x-www-form-urlencoded");
    public static final MediaType u0 = d("application", "pkcs12");
    public static final MediaType v0 = d("application", "binary");
    public static final MediaType w0 = d("application", "geo+json");
    public static final MediaType x0 = d("application", "x-gzip");
    public static final MediaType y0 = d("application", "hal+json");
    public static final MediaType z0 = e("application", "javascript");
    public static final MediaType A0 = d("application", "jose");
    public static final MediaType B0 = d("application", "jose+json");
    public static final MediaType C0 = e("application", "json");
    public static final MediaType D0 = d("application", "jwt");
    public static final MediaType E0 = e("application", "manifest+json");
    public static final MediaType F0 = d("application", "vnd.google-earth.kml+xml");
    public static final MediaType G0 = d("application", "vnd.google-earth.kmz");
    public static final MediaType H0 = d("application", "mbox");
    public static final MediaType I0 = d("application", "x-apple-aspen-config");
    public static final MediaType J0 = d("application", "vnd.ms-excel");
    public static final MediaType K0 = d("application", "vnd.ms-outlook");
    public static final MediaType L0 = d("application", "vnd.ms-powerpoint");
    public static final MediaType M0 = d("application", "msword");
    public static final MediaType N0 = d("application", "dash+xml");
    public static final MediaType O0 = d("application", "wasm");
    public static final MediaType P0 = d("application", "x-nacl");
    public static final MediaType Q0 = d("application", "x-pnacl");
    public static final MediaType R0 = d("application", "octet-stream");
    public static final MediaType S0 = d("application", "ogg");
    public static final MediaType T0 = d("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");
    public static final MediaType U0 = d("application", "vnd.openxmlformats-officedocument.presentationml.presentation");
    public static final MediaType V0 = d("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    public static final MediaType W0 = d("application", "vnd.oasis.opendocument.graphics");
    public static final MediaType X0 = d("application", "vnd.oasis.opendocument.presentation");
    public static final MediaType Y0 = d("application", "vnd.oasis.opendocument.spreadsheet");
    public static final MediaType Z0 = d("application", "vnd.oasis.opendocument.text");
    public static final MediaType a1 = e("application", "opensearchdescription+xml");
    public static final MediaType b1 = d("application", "pdf");
    public static final MediaType c1 = d("application", "postscript");
    public static final MediaType d1 = d("application", "protobuf");
    public static final MediaType e1 = e("application", "rdf+xml");
    public static final MediaType f1 = e("application", "rtf");
    public static final MediaType g1 = d("application", "font-sfnt");
    public static final MediaType h1 = d("application", "x-shockwave-flash");
    public static final MediaType i1 = d("application", "vnd.sketchup.skp");
    public static final MediaType j1 = e("application", "soap+xml");
    public static final MediaType k1 = d("application", "x-tar");
    public static final MediaType l1 = d("application", "font-woff");
    public static final MediaType m1 = d("application", "font-woff2");
    public static final MediaType n1 = e("application", "xhtml+xml");
    public static final MediaType o1 = e("application", "xrd+xml");
    public static final MediaType p1 = d("application", "zip");
    public static final MediaType q1 = d("font", "collection");
    public static final MediaType r1 = d("font", "otf");
    public static final MediaType s1 = d("font", "sfnt");
    public static final MediaType t1 = d("font", "ttf");
    public static final MediaType u1 = d("font", "woff");
    public static final MediaType v1 = d("font", "woff2");
    public static final Joiner.MapJoiner w1 = Joiner.i("; ").l("=");

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Tokenizer {
    }

    public MediaType(String str, String str2, ImmutableListMultimap immutableListMultimap) {
        this.a = str;
        this.b = str2;
        this.c = immutableListMultimap;
    }

    public static /* synthetic */ String a(String str) {
        return (!h.p(str) || str.isEmpty()) ? f(str) : str;
    }

    public static MediaType b(MediaType mediaType) {
        k.put(mediaType, mediaType);
        return mediaType;
    }

    public static MediaType d(String str, String str2) {
        MediaType mediaTypeB = b(new MediaType(str, str2, ImmutableListMultimap.B()));
        mediaTypeB.f = Optional.a();
        return mediaTypeB;
    }

    public static MediaType e(String str, String str2) {
        MediaType mediaTypeB = b(new MediaType(str, str2, g));
        mediaTypeB.f = Optional.d(Charsets.c);
        return mediaTypeB;
    }

    public static String f(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 16);
        sb.append('\"');
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\r' || cCharAt == '\\' || cCharAt == '\"') {
                sb.append('\\');
            }
            sb.append(cCharAt);
        }
        sb.append('\"');
        return sb.toString();
    }

    public final String c() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('/');
        sb.append(this.b);
        if (!this.c.isEmpty()) {
            sb.append("; ");
            w1.b(sb, Multimaps.e(this.c, new Function() { // from class: ld1
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return MediaType.a((String) obj);
                }
            }).d());
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof MediaType) {
            MediaType mediaType = (MediaType) obj;
            if (this.a.equals(mediaType.a) && this.b.equals(mediaType.b) && g().equals(mediaType.g())) {
                return true;
            }
        }
        return false;
    }

    public final Map g() {
        return Maps.R(this.c.z0(), new Function() { // from class: md1
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return ImmutableMultiset.k((Collection) obj);
            }
        });
    }

    public int hashCode() {
        int i2 = this.e;
        if (i2 != 0) {
            return i2;
        }
        int iB = Objects.b(this.a, this.b, g());
        this.e = iB;
        return iB;
    }

    public String toString() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        String strC = c();
        this.d = strC;
        return strC;
    }
}
