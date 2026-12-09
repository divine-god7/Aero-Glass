package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class h41 extends td2 implements bg1 {
    public final /* synthetic */ byte p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h41(Object obj, Object obj2, byte b) {
        super(1);
        this.p = b;
        this.q = obj;
        this.r = obj2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        j81 j81Var;
        j81 j81Var2;
        j81 j81Var3;
        j81 j81Var4;
        byte b = this.p;
        d41 d41Var = d41.q;
        d41 d41Var2 = d41.p;
        d41 d41Var3 = d41.o;
        Object obj2 = this.q;
        Object obj3 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                w15 w15Var = (w15) obj;
                if (w15Var.c(d41Var3, d41Var2)) {
                    d61 d61Var = ((t41) obj2).a.a;
                    return (d61Var == null || (j81Var2 = d61Var.b) == null) ? o41.b : j81Var2;
                }
                if (!w15Var.c(d41Var2, d41Var)) {
                    return o41.b;
                }
                d61 d61Var2 = ((u51) obj3).a.a;
                return (d61Var2 == null || (j81Var = d61Var2.b) == null) ? o41.b : j81Var;
            case 1:
                w15 w15Var2 = (w15) obj;
                if (w15Var2.c(d41Var3, d41Var2)) {
                    s64 s64Var = ((t41) obj2).a.d;
                    return (s64Var == null || (j81Var4 = s64Var.c) == null) ? o41.b : j81Var4;
                }
                if (!w15Var2.c(d41Var2, d41Var)) {
                    return o41.b;
                }
                s64 s64Var2 = ((u51) obj3).a.d;
                return (s64Var2 == null || (j81Var3 = s64Var2.c) == null) ? o41.b : j81Var3;
            default:
                ar3 ar3Var = (ar3) obj2;
                float f = ((wl5) obj3).C;
                ((zq3) obj).h(ar3Var);
                ar3Var.u0(t82.c(0L, ar3Var.s), f, null);
                return t45.a;
        }
    }
}
