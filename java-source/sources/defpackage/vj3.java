package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class vj3 {
    public final String a;
    public final bb5 b;
    public final long c;
    public final int d;

    public vj3(String str, bb5 bb5Var, long j, int i) {
        this.a = str;
        this.b = bb5Var;
        this.c = j;
        this.d = i;
    }

    public static vj3 a(vj3 vj3Var, int i) {
        String str = vj3Var.a;
        bb5 bb5Var = vj3Var.b;
        long j = vj3Var.c;
        vj3Var.getClass();
        return new vj3(str, bb5Var, j, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vj3)) {
            return false;
        }
        vj3 vj3Var = (vj3) obj;
        return this.a.equals(vj3Var.a) && this.b.equals(vj3Var.b) && b92.a(this.c, vj3Var.c) && this.d == vj3Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + yk2.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "OwnedWallpaper(contentId=" + this.a + ", source=" + this.b + ", size=" + b92.b(this.c) + ", systemId=" + this.d + ")";
    }
}
