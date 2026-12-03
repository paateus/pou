package defpackage;

/* loaded from: /content/classes2.dex */
public enum sz0 {
    CLICK("click"),
    INVITATION_ACCEPTED("invitationAccept");

    public String a;

    sz0(String str) {
        this.a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.a;
    }
}
