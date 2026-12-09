package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uw4 {
    public final String a;
    public final n32 b;
    public final Integer c;
    public final q1 d;

    public uw4(String str, n32 n32Var, Integer num, q1 q1Var) {
        n32Var.getClass();
        q1Var.getClass();
        this.a = str;
        this.b = n32Var;
        this.c = num;
        this.d = q1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uw4)) {
            return false;
        }
        uw4 uw4Var = (uw4) obj;
        return x92.j(this.a, uw4Var.a) && this.b == uw4Var.b && x92.j(this.c, uw4Var.c) && this.d == uw4Var.d;
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = (this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        Integer num = this.c;
        return this.d.hashCode() + ((hashCode + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ThemeLook(iconPack=" + this.a + ", appearance=" + this.b + ", tint=" + this.c + ", accent=" + this.d + ")";
    }
}
