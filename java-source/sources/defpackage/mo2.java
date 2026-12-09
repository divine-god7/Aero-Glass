package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class mo2 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ oo2 p;

    public /* synthetic */ mo2(oo2 oo2Var, byte b) {
        this.o = b;
        this.p = oo2Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        oo2 oo2Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                nn2 nn2Var = (nn2) oo2Var.C.a();
                int a = nn2Var.a();
                int i = 0;
                while (true) {
                    if (i >= a) {
                        i = -1;
                    } else if (!nn2Var.b(i).equals(obj)) {
                        i++;
                    }
                }
                return Integer.valueOf(i);
            default:
                int intValue = ((Integer) obj).intValue();
                nn2 nn2Var2 = (nn2) oo2Var.C.a();
                if (intValue < 0 || intValue >= nn2Var2.a()) {
                    k72.a("Can't scroll to index " + intValue + ", it is out of bounds [0, " + nn2Var2.a() + ")");
                }
                kp0.M(oo2Var.S0(), null, new py1(oo2Var, intValue, (ne0) null, (byte) 1), 3);
                return Boolean.TRUE;
        }
    }
}
