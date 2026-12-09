package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class md2 {
    public static final md2 c = new md2(null, null, 63);
    public final bg1 a;
    public final bg1 b;

    public md2(bg1 bg1Var, bg1 bg1Var2, int i) {
        bg1Var = (i & 1) != 0 ? null : bg1Var;
        bg1Var2 = (i & 16) != 0 ? null : bg1Var2;
        this.a = bg1Var;
        this.b = bg1Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof md2)) {
            return false;
        }
        md2 md2Var = (md2) obj;
        return this.a == md2Var.a && this.b == md2Var.b;
    }

    public final int hashCode() {
        bg1 bg1Var = this.a;
        int hashCode = (bg1Var != null ? bg1Var.hashCode() : 0) * 923521;
        bg1 bg1Var2 = this.b;
        return (hashCode + (bg1Var2 != null ? bg1Var2.hashCode() : 0)) * 31;
    }
}
