package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cf4 implements ef4 {
    public final d20 a;

    public cf4(d20 d20Var) {
        d20Var.getClass();
        this.a = d20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cf4) && this.a == ((cf4) obj).a;
    }

    @Override // defpackage.ef4
    public final String getKey() {
        return this.a.name();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Bundled(wallpaper=" + this.a + ")";
    }
}
