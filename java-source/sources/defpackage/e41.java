package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class e41 extends m53 {
    public final a25 a;
    public final v15 b;
    public final v15 c;
    public final v15 d;
    public final t41 e;
    public final u51 f;
    public final dg4 g;
    public final zf1 h;
    public final f41 i;

    public e41(a25 a25Var, v15 v15Var, v15 v15Var2, v15 v15Var3, t41 t41Var, u51 u51Var, dg4 dg4Var, zf1 zf1Var, f41 f41Var) {
        this.a = a25Var;
        this.b = v15Var;
        this.c = v15Var2;
        this.d = v15Var3;
        this.e = t41Var;
        this.f = u51Var;
        this.g = dg4Var;
        this.h = zf1Var;
        this.i = f41Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e41)) {
            return false;
        }
        e41 e41Var = (e41) obj;
        return x92.j(e41Var.a, this.a) && x92.j(e41Var.b, this.b) && x92.j(e41Var.c, this.c) && x92.j(e41Var.d, this.d) && e41Var.e.equals(this.e) && x92.j(e41Var.f, this.f) && e41Var.g == this.g && e41Var.h == this.h && x92.j(e41Var.i, this.i);
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new s41(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        v15 v15Var = this.b;
        int hashCode2 = (hashCode + (v15Var != null ? v15Var.hashCode() : 0)) * 31;
        v15 v15Var2 = this.c;
        int hashCode3 = (hashCode2 + (v15Var2 != null ? v15Var2.hashCode() : 0)) * 31;
        v15 v15Var3 = this.d;
        return this.g.hashCode() + (this.i.hashCode() * 31) + ((this.h.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((hashCode3 + (v15Var3 != null ? v15Var3.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        s41 s41Var = (s41) f53Var;
        s41Var.D = this.a;
        s41Var.E = this.b;
        s41Var.F = this.c;
        s41Var.G = this.d;
        s41Var.H = this.e;
        s41Var.I = this.f;
        s41Var.J = this.g;
        s41Var.K = this.h;
        s41Var.L = this.i;
    }
}
