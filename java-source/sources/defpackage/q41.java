package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class q41 extends td2 implements bg1 {
    public final /* synthetic */ byte p;
    public final /* synthetic */ t92 q;
    public final /* synthetic */ long r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q41(t92 t92Var, long j, byte b) {
        super(1);
        this.p = b;
        this.q = t92Var;
        this.r = j;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        bg1 bg1Var;
        bg1 bg1Var2;
        bg1 bg1Var3;
        bg1 bg1Var4;
        int ordinal;
        byte b = this.p;
        long j = 0;
        long j2 = this.r;
        t92 t92Var = this.q;
        switch (b) {
            case u42.s /* 0 */:
                s41 s41Var = (s41) t92Var;
                int ordinal2 = ((d41) obj).ordinal();
                if (ordinal2 == 0) {
                    t40 t40Var = s41Var.H.a.c;
                    if (t40Var != null && (bg1Var = t40Var.a) != null) {
                        j2 = ((b92) bg1Var.k(new b92(j2))).a;
                    }
                } else if (ordinal2 != 1) {
                    if (ordinal2 != 2) {
                        g24.c();
                        return null;
                    }
                    t40 t40Var2 = s41Var.I.a.c;
                    if (t40Var2 != null && (bg1Var2 = t40Var2.a) != null) {
                        j2 = ((b92) bg1Var2.k(new b92(j2))).a;
                    }
                }
                return new b92(j2);
            case 1:
                d41 d41Var = (d41) obj;
                s41 s41Var2 = (s41) t92Var;
                if (d41Var == d41.q && s41Var2.I.a.b == null) {
                    j = s41Var2.J.i;
                } else {
                    yh4 yh4Var = s41Var2.H.a.b;
                    long j3 = (yh4Var == null || (bg1Var4 = yh4Var.a) == null) ? 0L : ((t82) bg1Var4.k(new b92(j2))).a;
                    yh4 yh4Var2 = s41Var2.I.a.b;
                    long j4 = (yh4Var2 == null || (bg1Var3 = yh4Var2.a) == null) ? 0L : ((t82) bg1Var3.k(new b92(j2))).a;
                    int ordinal3 = d41Var.ordinal();
                    if (ordinal3 == 0) {
                        j = j3;
                    } else if (ordinal3 != 1) {
                        if (ordinal3 != 2) {
                            g24.c();
                            return null;
                        }
                        j = j4;
                    }
                }
                return new t82(j);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                d41 d41Var2 = (d41) obj;
                s41 s41Var3 = (s41) t92Var;
                if (s41Var3.N != null && s41Var3.g1() != null && !x92.j(s41Var3.N, s41Var3.g1()) && (ordinal = d41Var2.ordinal()) != 0 && ordinal != 1) {
                    if (ordinal != 2) {
                        g24.c();
                        return null;
                    }
                    t40 t40Var3 = s41Var3.I.a.c;
                    if (t40Var3 != null) {
                        bg1 bg1Var5 = t40Var3.a;
                        long j5 = this.r;
                        long j6 = ((b92) bg1Var5.k(new b92(j5))).a;
                        h4 g1 = s41Var3.g1();
                        g1.getClass();
                        pk2 pk2Var = pk2.o;
                        long a = ((hy) g1).a(j5, j6, pk2Var);
                        h4 h4Var = s41Var3.N;
                        h4Var.getClass();
                        j = t82.b(a, h4Var.a(j5, j6, pk2Var));
                    }
                }
                return new t82(j);
            default:
                lf lfVar = (lf) t92Var;
                if (x92.j(obj, lfVar.F.b())) {
                    j = b92.a(lfVar.M, -9223372034707292160L) ? j2 : lfVar.M;
                } else {
                    hn4 hn4Var = (hn4) lfVar.F.c.g(obj);
                    if (hn4Var != null) {
                        j = ((b92) hn4Var.getValue()).a;
                    }
                }
                return new b92(j);
        }
    }
}
