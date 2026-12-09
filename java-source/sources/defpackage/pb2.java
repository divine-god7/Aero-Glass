package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pb2 {
    public final String a;
    public final int b;
    public final boolean c;
    public final Integer d;
    public final Integer e;

    public pb2(String str, int i, boolean z, Integer num, Integer num2) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = num;
        this.e = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pb2)) {
            return false;
        }
        pb2 pb2Var = (pb2) obj;
        return x92.j(this.a, pb2Var.a) && this.b == pb2Var.b && this.c == pb2Var.c && x92.j(this.d, pb2Var.d) && x92.j(this.e, pb2Var.e);
    }

    public final int hashCode() {
        int c = yk2.c(ru3.c(this.b, this.a.hashCode() * 31, 31), 31, this.c);
        Integer num = this.d;
        int hashCode = (c + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        return hashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "IslandStatus(time=" + this.a + ", battery=" + this.b + ", charging=" + this.c + ", signal=" + this.d + ", wifi=" + this.e + ")";
    }
}
