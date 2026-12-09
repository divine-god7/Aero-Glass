package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class bk {
    public final uk a;
    public final String b;
    public final un c;
    public final float d;
    public final long e;
    public final ph f;
    public final long g;
    public final String h;
    public final boolean i;
    public final String j;

    public /* synthetic */ bk(uk ukVar, String str, un unVar, float f, long j, ph phVar, long j2, int i) {
        this(ukVar, str, (i & 4) != 0 ? un.o : unVar, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? 0L : j, (i & 32) != 0 ? null : phVar, (i & 64) != 0 ? 0L : j2, null, false, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bk)) {
            return false;
        }
        bk bkVar = (bk) obj;
        return x92.j(this.a, bkVar.a) && x92.j(this.b, bkVar.b) && this.c == bkVar.c && Float.compare(this.d, bkVar.d) == 0 && this.e == bkVar.e && this.f == bkVar.f && this.g == bkVar.g && x92.j(this.h, bkVar.h) && this.i == bkVar.i && x92.j(this.j, bkVar.j);
    }

    public final int hashCode() {
        int b = yk2.b(ge.c(this.d, (this.c.hashCode() + nt4.a(this.a.hashCode() * 31, 31, this.b)) * 31, 31), 31, this.e);
        ph phVar = this.f;
        int b2 = yk2.b((b + (phVar == null ? 0 : phVar.hashCode())) * 31, 31, this.g);
        String str = this.h;
        int c = yk2.c((b2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.i);
        String str2 = this.j;
        return c + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppEntry(key=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", state=");
        sb.append(this.c);
        sb.append(", loadingProgress=");
        sb.append(this.d);
        sb.append(", lastUpdated=");
        sb.append(this.e);
        sb.append(", category=");
        sb.append(this.f);
        sb.append(", installed=");
        sb.append(this.g);
        sb.append(", originalLabel=");
        sb.append(this.h);
        sb.append(", hidden=");
        sb.append(this.i);
        sb.append(", icon=");
        return ru3.q(sb, this.j, ")");
    }

    public bk(uk ukVar, String str, un unVar, float f, long j, ph phVar, long j2, String str2, boolean z, String str3) {
        ukVar.getClass();
        str.getClass();
        unVar.getClass();
        this.a = ukVar;
        this.b = str;
        this.c = unVar;
        this.d = f;
        this.e = j;
        this.f = phVar;
        this.g = j2;
        this.h = str2;
        this.i = z;
        this.j = str3;
    }
}
