package defpackage;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vw4 {
    public final String a;
    public final String b;
    public final LinkedHashMap c;
    public final n32 d;
    public final Integer e;
    public final q1 f;

    public vw4(String str, String str2, LinkedHashMap linkedHashMap, n32 n32Var, Integer num, q1 q1Var) {
        this.a = str;
        this.b = str2;
        this.c = linkedHashMap;
        this.d = n32Var;
        this.e = num;
        this.f = q1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vw4)) {
            return false;
        }
        vw4 vw4Var = (vw4) obj;
        return this.a.equals(vw4Var.a) && x92.j(this.b, vw4Var.b) && this.c.equals(vw4Var.c) && this.d == vw4Var.d && x92.j(this.e, vw4Var.e) && this.f == vw4Var.f;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (this.d.hashCode() + ((this.c.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31;
        Integer num = this.e;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        q1 q1Var = this.f;
        return hashCode3 + (q1Var != null ? q1Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder t = ru3.t("ThemeManifest(home=", this.a, ", lock=", this.b, ", icons=");
        t.append(this.c);
        t.append(", rest=");
        t.append(this.d);
        t.append(", restTint=");
        t.append(this.e);
        t.append(", accent=");
        t.append(this.f);
        t.append(")");
        return t.toString();
    }
}
