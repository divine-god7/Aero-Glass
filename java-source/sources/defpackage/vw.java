package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vw {
    public final jz1 a;
    public final xf2 b;
    public final i95 c;
    public final boolean d;
    public final i95 e;

    public vw(jz1 jz1Var, xf2 xf2Var, i95 i95Var, boolean z, i95 i95Var2) {
        this.a = jz1Var;
        this.b = xf2Var;
        this.c = i95Var;
        this.d = z;
        this.e = i95Var2;
    }

    public final boolean a() {
        return this.d;
    }

    public final i95 b() {
        return this.e;
    }

    public final xf2 c() {
        return this.b;
    }

    public final i95 d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vw)) {
            return false;
        }
        vw vwVar = (vw) obj;
        return this.a.equals(vwVar.a) && this.b.equals(vwVar.b) && x92.j(this.c, vwVar.c) && this.d == vwVar.d && x92.j(this.e, vwVar.e);
    }

    public final int hashCode() {
        int hashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        i95 i95Var = this.c;
        int c = yk2.c((hashCode + (i95Var == null ? 0 : i95Var.hashCode())) * 31, 31, this.d);
        i95 i95Var2 = this.e;
        return c + (i95Var2 != null ? i95Var2.hashCode() : 0);
    }

    public final String toString() {
        return "Backup(layout=" + this.a + ", settings=" + this.b + ", wallpaper=" + this.c + ", lock=" + this.d + ", lockWallpaper=" + this.e + ")";
    }
}
