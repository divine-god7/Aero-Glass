package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lg0 {
    public final int a;
    public final boolean b;
    public final Integer c;
    public final Integer d;
    public final String e;
    public final boolean f;

    public lg0(int i, boolean z, Integer num, Integer num2, String str, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = num;
        this.d = num2;
        this.e = str;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lg0)) {
            return false;
        }
        lg0 lg0Var = (lg0) obj;
        return this.a == lg0Var.a && this.b == lg0Var.b && x92.j(this.c, lg0Var.c) && x92.j(this.d, lg0Var.d) && x92.j(this.e, lg0Var.e) && this.f == lg0Var.f;
    }

    public final int hashCode() {
        int c = yk2.c(Integer.hashCode(this.a) * 31, 31, this.b);
        Integer num = this.c;
        int hashCode = (c + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.e;
        return Boolean.hashCode(this.f) + ((hashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ControlCenterStatus(battery=" + this.a + ", charging=" + this.b + ", signal=" + this.c + ", wifi=" + this.d + ", carrier=" + this.e + ", alarm=" + this.f + ")";
    }
}
