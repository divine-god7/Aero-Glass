package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class ky extends m53 {
    public final bg1 a;

    public ky(bg1 bg1Var) {
        this.a = bg1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ky) {
            return this.a == ((ky) obj).a;
        }
        return false;
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new ly(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        cb3 cb3Var;
        ly lyVar = (ly) f53Var;
        bg1 bg1Var = this.a;
        lyVar.C = bg1Var;
        if (lyVar.o.B && (cb3Var = x92.U(lyVar, 2).J) != null) {
            cb3Var.K1(bg1Var, true);
        }
    }
}
