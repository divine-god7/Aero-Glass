package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class og3 {
    public final md1 a;
    public final vy3 b;
    public final boolean c;

    public og3(md1 md1Var, vy3 vy3Var, boolean z) {
        this.a = md1Var;
        this.b = vy3Var;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof og3)) {
            return false;
        }
        og3 og3Var = (og3) obj;
        return this.a.equals(og3Var.a) && this.b.equals(og3Var.b) && this.c == og3Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpenFolderView(folder=");
        sb.append(this.a);
        sb.append(", from=");
        sb.append(this.b);
        sb.append(", renaming=");
        return yk2.g(sb, this.c, ")");
    }
}
