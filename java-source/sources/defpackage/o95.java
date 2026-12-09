package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o95 {
    public final float a;
    public final float b;
    public final float c;
    public final jb5 d;

    public o95(float f, float f2, float f3, jb5 jb5Var) {
        jb5Var.getClass();
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = jb5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o95)) {
            return false;
        }
        o95 o95Var = (o95) obj;
        return Float.compare(this.a, o95Var.a) == 0 && Float.compare(this.b, o95Var.b) == 0 && Float.compare(this.c, o95Var.c) == 0 && this.d == o95Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ge.c(this.c, ge.c(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder r = ru3.r("WallpaperEdit(zoom=", this.a, ", centerX=", this.b, ", centerY=");
        r.append(this.c);
        r.append(", style=");
        r.append(this.d);
        r.append(")");
        return r.toString();
    }

    public /* synthetic */ o95() {
        this(1.0f, 0.5f, 0.5f, jb5.q);
    }
}
