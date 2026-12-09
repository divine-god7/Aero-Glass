package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class od2 {
    public static final od2 e = new od2(0, null, 127);
    public final int a;
    public final Boolean b;
    public final int c;
    public final Boolean d;

    public od2(int i, Boolean bool, int i2) {
        Boolean bool2 = Boolean.FALSE;
        int i3 = (i2 & 1) != 0 ? -1 : 3;
        bool2 = (i2 & 2) != 0 ? null : bool2;
        i = (i2 & 8) != 0 ? -1 : i;
        bool = (i2 & 32) != 0 ? null : bool;
        this.a = i3;
        this.b = bool2;
        this.c = i;
        this.d = bool;
    }

    public final j52 a(boolean z) {
        int i = this.a;
        nd2 nd2Var = new nd2(i);
        if (i == -1) {
            nd2Var = null;
        }
        int i2 = nd2Var != null ? nd2Var.a : 0;
        Boolean bool = this.b;
        boolean booleanValue = bool != null ? bool.booleanValue() : true;
        int i3 = this.c;
        h52 h52Var = i3 != -1 ? new h52(i3) : null;
        return new j52(z, i2, booleanValue, 1, h52Var != null ? h52Var.a : 1, du2.q);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof od2)) {
            return false;
        }
        od2 od2Var = (od2) obj;
        return this.a == od2Var.a && x92.j(this.b, od2Var.b) && this.c == od2Var.c && x92.j(this.d, od2Var.d);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.a) * 31;
        Boolean bool = this.b;
        int c = ru3.c(this.c, ru3.c(0, (hashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 961);
        Boolean bool2 = this.d;
        return (c + (bool2 != null ? bool2.hashCode() : 0)) * 31;
    }

    public final String toString() {
        String a = nd2.a(this.a);
        String M = d7.M(0);
        String a2 = h52.a(this.c);
        StringBuilder sb = new StringBuilder("KeyboardOptions(capitalization=");
        sb.append(a);
        sb.append(", autoCorrectEnabled=");
        sb.append(this.b);
        sb.append(", keyboardType=");
        ru3.y(sb, M, ", imeAction=", a2, ", platformImeOptions=nullshowKeyboardOnFocus=");
        sb.append(this.d);
        sb.append(", hintLocales=null)");
        return sb.toString();
    }
}
