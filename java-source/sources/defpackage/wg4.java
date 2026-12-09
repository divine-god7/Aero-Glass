package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class wg4 implements ne2 {
    public final long a;
    public final xg4 b;
    public final String c;

    public wg4(long j, xg4 xg4Var, String str) {
        str.getClass();
        this.a = j;
        this.b = xg4Var;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wg4)) {
            return false;
        }
        wg4 wg4Var = (wg4) obj;
        return this.a == wg4Var.a && this.b.equals(wg4Var.b) && x92.j(this.c, wg4Var.c);
    }

    @Override // defpackage.gz1
    public final long getId() {
        return this.a;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShortcutItem(id=");
        sb.append(this.a);
        sb.append(", shortcut=");
        sb.append(this.b);
        return yk2.f(sb, ", label=", this.c, ")");
    }
}
