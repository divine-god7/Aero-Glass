package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class g95 implements i95 {
    public final d20 a;

    public g95(d20 d20Var) {
        d20Var.getClass();
        this.a = d20Var;
    }

    public final d20 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g95) && this.a == ((g95) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Bundled(wallpaper=" + this.a + ")";
    }
}
