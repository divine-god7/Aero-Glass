package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class w72 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ x72 p;

    public /* synthetic */ w72(x72 x72Var, byte b) {
        this.o = b;
        this.p = x72Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        x72 x72Var = this.p;
        l25 l25Var = (l25) obj;
        switch (b) {
            case u42.s /* 0 */:
                l25Var.getClass();
                x72 x72Var2 = (x72) l25Var;
                de5 de5Var = x72Var.D;
                if (!x92.j(x72Var2.C, de5Var)) {
                    x72Var2.C = de5Var;
                    x72Var2.f1();
                }
                return k25.p;
            default:
                l25Var.getClass();
                x72Var.C = ((x72) l25Var).D;
                return Boolean.FALSE;
        }
    }
}
