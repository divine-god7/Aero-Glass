package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k90 implements g21 {
    public final rg a;
    public final int b;

    public k90(int i, String str) {
        this(new rg(str), i);
    }

    @Override // defpackage.g21
    public final void a(j21 j21Var) {
        int i = j21Var.d;
        rg rgVar = this.a;
        if (i != -1) {
            j21Var.d(i, j21Var.e, rgVar.p);
        } else {
            j21Var.d(j21Var.b, j21Var.c, rgVar.p);
        }
        int i2 = j21Var.b;
        int i3 = j21Var.c;
        int i4 = i2 == i3 ? i3 : -1;
        int i5 = this.b;
        int y = b33.y(i5 > 0 ? (i4 + i5) - 1 : (i4 + i5) - rgVar.p.length(), 0, j21Var.a.e());
        j21Var.f(y, y);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k90)) {
            return false;
        }
        k90 k90Var = (k90) obj;
        return x92.j(this.a.p, k90Var.a.p) && this.b == k90Var.b;
    }

    public final int hashCode() {
        return (this.a.p.hashCode() * 31) + this.b;
    }

    public final String toString() {
        return "CommitTextCommand(text='" + this.a.p + "', newCursorPosition=" + this.b + ")";
    }

    public k90(rg rgVar, int i) {
        this.a = rgVar;
        this.b = i;
    }
}
