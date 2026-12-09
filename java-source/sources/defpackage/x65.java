package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x65 extends td2 implements bg1 {
    public final /* synthetic */ byte p;
    public final /* synthetic */ y65 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x65(y65 y65Var, byte b) {
        super(1);
        this.p = b;
        this.q = y65Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        long j;
        byte b = this.p;
        y65 y65Var = this.q;
        switch (b) {
            case u42.s /* 0 */:
                w15 w15Var = (w15) obj;
                d41 d41Var = d41.o;
                d41 d41Var2 = d41.p;
                if (w15Var.c(d41Var, d41Var2)) {
                    z15 z15Var = y65Var.D.a;
                    return o41.c;
                }
                if (!w15Var.c(d41Var2, d41.q)) {
                    return o41.c;
                }
                z15 z15Var2 = y65Var.E.a;
                return o41.c;
            default:
                int ordinal = ((d41) obj).ordinal();
                if (ordinal == 0) {
                    z15 z15Var3 = y65Var.D.a;
                    j = b80.k;
                } else if (ordinal == 1) {
                    z15 z15Var4 = y65Var.D.a;
                    z15 z15Var5 = y65Var.E.a;
                    j = b80.k;
                } else {
                    if (ordinal != 2) {
                        g24.c();
                        return null;
                    }
                    z15 z15Var6 = y65Var.E.a;
                    j = y65Var.F.e;
                }
                return new b80(j);
        }
    }
}
