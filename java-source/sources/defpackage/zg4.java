package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class zg4 implements p12 {
    public final long a;
    public final xg4 b;
    public final String c;
    public final bk d;

    public zg4(long j, xg4 xg4Var, String str, bk bkVar) {
        str.getClass();
        this.a = j;
        this.b = xg4Var;
        this.c = str;
        this.d = bkVar;
    }

    @Override // defpackage.p12
    public final String a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zg4)) {
            return false;
        }
        zg4 zg4Var = (zg4) obj;
        return this.a == zg4Var.a && this.b.equals(zg4Var.b) && x92.j(this.c, zg4Var.c) && x92.j(this.d, zg4Var.d);
    }

    @Override // defpackage.p12
    public final long getId() {
        return this.a;
    }

    public final int hashCode() {
        int a = nt4.a((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31, this.c);
        bk bkVar = this.d;
        return a + (bkVar == null ? 0 : bkVar.hashCode());
    }

    public final String toString() {
        return "ShortcutTile(id=" + this.a + ", shortcut=" + this.b + ", label=" + this.c + ", app=" + this.d + ")";
    }
}
