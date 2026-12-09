package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r41 extends td2 implements bg1 {
    public final /* synthetic */ byte p;
    public final /* synthetic */ s41 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r41(s41 s41Var, byte b) {
        super(1);
        this.p = b;
        this.q = s41Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.p;
        d41 d41Var = d41.q;
        d41 d41Var2 = d41.p;
        d41 d41Var3 = d41.o;
        s41 s41Var = this.q;
        switch (b) {
            case u42.s /* 0 */:
                w15 w15Var = (w15) obj;
                boolean c = w15Var.c(d41Var3, d41Var2);
                lm4 lm4Var = null;
                if (c) {
                    t40 t40Var = s41Var.H.a.c;
                    if (t40Var != null) {
                        lm4Var = t40Var.b;
                    }
                } else if (w15Var.c(d41Var2, d41Var)) {
                    t40 t40Var2 = s41Var.I.a.c;
                    if (t40Var2 != null) {
                        lm4Var = t40Var2.b;
                    }
                } else {
                    lm4Var = o41.e;
                }
                return lm4Var == null ? o41.e : lm4Var;
            default:
                w15 w15Var2 = (w15) obj;
                if (w15Var2.c(d41Var3, d41Var2)) {
                    yh4 yh4Var = s41Var.H.a.b;
                    return yh4Var != null ? yh4Var.b : o41.d;
                }
                if (!w15Var2.c(d41Var2, d41Var)) {
                    return o41.d;
                }
                yh4 yh4Var2 = s41Var.I.a.b;
                return yh4Var2 != null ? yh4Var2.b : o41.d;
        }
    }
}
