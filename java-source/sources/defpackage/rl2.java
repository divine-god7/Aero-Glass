package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class rl2 extends dl2 {
    public final /* synthetic */ ul2 b;
    public final /* synthetic */ pg1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rl2(ul2 ul2Var, pg1 pg1Var, String str) {
        super(str);
        this.b = ul2Var;
        this.c = pg1Var;
    }

    @Override // defpackage.i33
    public final j33 c(k33 k33Var, List list, long j) {
        ul2 ul2Var = this.b;
        ol2 ol2Var = ul2Var.v;
        ol2Var.o = k33Var.getLayoutDirection();
        ol2Var.p = k33Var.b();
        ol2Var.q = k33Var.n();
        boolean v = k33Var.v();
        pg1 pg1Var = this.c;
        if (v || ul2Var.o.v == null) {
            ul2Var.r = 0;
            j33 j33Var = (j33) pg1Var.f(ol2Var, new od0(j));
            return new ql2(j33Var, ul2Var, ul2Var.r, j33Var);
        }
        ul2Var.s = 0;
        j33 j33Var2 = (j33) pg1Var.f(ul2Var.w, new od0(j));
        return new pl2(j33Var2, ul2Var, ul2Var.s, j33Var2);
    }
}
