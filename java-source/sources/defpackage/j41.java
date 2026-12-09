package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class j41 extends td2 implements bg1 {
    public final /* synthetic */ byte p = 0;
    public final /* synthetic */ dg4 q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j41(dg4 dg4Var, u15 u15Var, u15 u15Var2, u15 u15Var3) {
        super(1);
        this.q = dg4Var;
        this.r = u15Var;
        this.s = u15Var2;
        this.t = u15Var3;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.p;
        Object obj2 = this.s;
        Object obj3 = this.r;
        dg4 dg4Var = this.q;
        Object obj4 = this.t;
        switch (b) {
            case u42.s /* 0 */:
                t24 t24Var = (t24) obj;
                hn4 hn4Var = (hn4) obj3;
                float floatValue = hn4Var != null ? ((Number) hn4Var.getValue()).floatValue() : 1.0f;
                fi fiVar = dg4Var.c;
                pm3 pm3Var = (pm3) fiVar.e;
                float h = floatValue * ((dg4Var.f() && ((Boolean) ((tm3) fiVar.b).getValue()).booleanValue()) ? ((pm3) fiVar.c).h() : 1.0f);
                if (dg4Var.f()) {
                    dg4Var.f = h;
                }
                t24Var.c(h);
                hn4 hn4Var2 = (hn4) obj2;
                float floatValue2 = hn4Var2 != null ? ((Number) hn4Var2.getValue()).floatValue() : 1.0f;
                boolean z = dg4Var.f() && ((Boolean) ((tm3) fiVar.d).getValue()).booleanValue();
                float h2 = floatValue2 * (z ? pm3Var.h() : 1.0f);
                if (dg4Var.f()) {
                    dg4Var.g = h2;
                    if (z) {
                        pm3Var.h();
                    }
                    if (z) {
                        b75 b75Var = dg4Var.j;
                        if (b75Var == null) {
                            b75Var = new b75(false);
                            dg4Var.j = b75Var;
                        }
                        long j = dg4Var.d;
                        long g = (1 | (j - 1)) == Long.MAX_VALUE ? q11.g(d7.B(j)) : d7.K(q53.a(), j);
                        b75Var.a(h2, ((((int) g) & 1) != 1 || q11.d(g)) ? q11.f(g, s11.MILLISECONDS) : g >> 1);
                    }
                }
                t24Var.p(h2);
                t24Var.q(h2);
                hn4 hn4Var3 = (hn4) obj4;
                long j2 = hn4Var3 != null ? ((o15) hn4Var3.getValue()).a : o15.b;
                if (dg4Var.f() && ((Boolean) ((tm3) fiVar.f).getValue()).booleanValue()) {
                    j2 = ((o15) ((tm3) fiVar.g).getValue()).a;
                }
                if (dg4Var.f()) {
                    dg4Var.h = j2;
                }
                t24Var.F(j2);
                return t45.a;
            default:
                u51 u51Var = (u51) obj4;
                int ordinal = ((d41) obj).ordinal();
                o15 o15Var = null;
                if (ordinal == 0) {
                    s64 s64Var = ((t41) obj2).a.d;
                    if (s64Var != null) {
                        o15Var = new o15(s64Var.b);
                    } else {
                        s64 s64Var2 = u51Var.a.d;
                        if (s64Var2 != null) {
                            o15Var = new o15(s64Var2.b);
                        }
                    }
                } else if (ordinal == 1) {
                    o15Var = (o15) obj3;
                } else {
                    if (ordinal != 2) {
                        g24.c();
                        return null;
                    }
                    s64 s64Var3 = u51Var.a.d;
                    o15Var = new o15(s64Var3 != null ? s64Var3.b : dg4Var.h);
                }
                return new o15(o15Var != null ? o15Var.a : o15.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j41(o15 o15Var, t41 t41Var, u51 u51Var, dg4 dg4Var) {
        super(1);
        this.r = o15Var;
        this.s = t41Var;
        this.t = u51Var;
        this.q = dg4Var;
    }
}
