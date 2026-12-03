package defpackage;

/* loaded from: /content/classes2.dex */
public class so1 {
    public final String a;
    public final String b;

    public so1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static so1 a(String str, String str2) {
        cp3.f(str, "Name is null or empty");
        cp3.f(str2, "Version is null or empty");
        return new so1(str, str2);
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.b;
    }
}
