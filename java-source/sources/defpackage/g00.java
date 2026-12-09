package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class g00 extends m53 {
    public final td a;

    public g00(td tdVar) {
        this.a = tdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g00) {
            return this.a == ((g00) obj).a;
        }
        return false;
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new i00(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        i00 i00Var = (i00) f53Var;
        td tdVar = this.a;
        i00Var.C = tdVar;
        if (i00Var.B) {
            tdVar.k(i00Var.D);
        }
    }
}
