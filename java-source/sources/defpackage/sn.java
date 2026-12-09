package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sn {
    public final String a;
    public final uk b;
    public final String c;

    public sn(String str, uk ukVar, String str2) {
        str.getClass();
        ukVar.getClass();
        str2.getClass();
        this.a = str;
        this.b = ukVar;
        this.c = str2;
    }

    public final uk a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sn)) {
            return false;
        }
        sn snVar = (sn) obj;
        return x92.j(this.a, snVar.a) && x92.j(this.b, snVar.b) && x92.j(this.c, snVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppShortcut(id=");
        sb.append(this.a);
        sb.append(", app=");
        sb.append(this.b);
        sb.append(", label=");
        return ru3.q(sb, this.c, ")");
    }
}
