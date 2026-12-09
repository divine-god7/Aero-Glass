package defpackage;

import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class u47 {
    public final boolean a;
    public final List b;
    public final ir5 c;
    public final String d;
    public final String e;
    public final List f;
    public final List g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final c07 k;

    public u47(boolean z, t52 t52Var, ir5 ir5Var, String str, String str2, t52 t52Var2, t52 t52Var3, boolean z2, boolean z3, boolean z4, c07 c07Var) {
        t52Var.getClass();
        ir5Var.getClass();
        str.getClass();
        str2.getClass();
        t52Var2.getClass();
        t52Var3.getClass();
        c07Var.getClass();
        this.a = z;
        this.b = t52Var;
        this.c = ir5Var;
        this.d = str;
        this.e = str2;
        this.f = t52Var2;
        this.g = t52Var3;
        this.h = z2;
        this.i = z3;
        this.j = z4;
        this.k = c07Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u47)) {
            return false;
        }
        u47 u47Var = (u47) obj;
        return this.a == u47Var.a && this.b.equals(u47Var.b) && x92.j(this.c, u47Var.c) && x92.j(this.d, u47Var.d) && x92.j(this.e, u47Var.e) && this.f.equals(u47Var.f) && this.g.equals(u47Var.g) && this.h == u47Var.h && this.i == u47Var.i && this.j == u47Var.j && x92.j(this.k, u47Var.k);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c, this.d, this.e, this.f, this.g, Boolean.valueOf(this.h), Boolean.valueOf(this.i), Boolean.valueOf(this.j));
    }

    public final String toString() {
        boolean z = this.a;
        int length = String.valueOf(z).length();
        List list = this.b;
        int length2 = String.valueOf(list).length();
        ir5 ir5Var = this.c;
        int length3 = String.valueOf(ir5Var).length();
        String str = this.d;
        int length4 = String.valueOf(str).length();
        String str2 = this.e;
        int length5 = String.valueOf(str2).length();
        List list2 = this.f;
        int length6 = String.valueOf(list2).length();
        List list3 = this.g;
        int length7 = String.valueOf(list3).length();
        boolean z2 = this.h;
        int length8 = String.valueOf(z2).length();
        boolean z3 = this.i;
        int length9 = String.valueOf(z3).length();
        boolean z4 = this.j;
        int length10 = String.valueOf(z4).length();
        c07 c07Var = this.k;
        StringBuilder sb = new StringBuilder(length + 59 + length2 + 9 + length3 + 10 + length4 + 17 + length5 + 30 + length6 + 30 + length7 + 24 + length8 + 26 + length9 + 20 + length10 + 14 + String.valueOf(c07Var).length() + 1);
        sb.append("SharedStorageInfo(shouldUseSharedStorage=");
        sb.append(z);
        sb.append(", enabledBackings=");
        sb.append(list);
        sb.append(", secret=");
        sb.append(ir5Var);
        sb.append(", dirPath=");
        sb.append(str);
        sb.append(", gmsCoreDirPath=");
        sb.append(str2);
        sb.append(", includeStaticConfigPackages=");
        sb.append(list2);
        sb.append(", excludeStaticConfigPackages=");
        sb.append(list3);
        sb.append(", hasStorageInfoFromGms=");
        sb.append(z2);
        sb.append(", allowEmptySnapshotToken=");
        sb.append(z3);
        sb.append(", enableCommitV2Api=");
        sb.append(z4);
        sb.append(", clientFlags=");
        sb.append(c07Var);
        sb.append(')');
        return sb.toString();
    }
}
