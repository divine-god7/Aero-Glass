package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class i61 {
    public final String a;
    public final String b;
    public final String c;

    public i61(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i61)) {
            return false;
        }
        i61 i61Var = (i61) obj;
        return this.a.equals(i61Var.a) && this.b.equals(i61Var.b) && x92.j(this.c, i61Var.c);
    }

    public final int hashCode() {
        int a = nt4.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return a + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return ru3.q(ru3.t("FavoriteContact(name=", this.a, ", lookupUri=", this.b, ", photoUri="), this.c, ")");
    }
}
