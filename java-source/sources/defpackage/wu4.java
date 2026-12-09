package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class wu4 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ tu0 p;
    public final /* synthetic */ w83 q;

    public /* synthetic */ wu4(tu0 tu0Var, w83 w83Var, byte b) {
        this.o = b;
        this.p = tu0Var;
        this.q = w83Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.q;
        tu0 tu0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                t57 t57Var = t57.w;
                eg3 eg3Var = new eg3((zf1) obj, (byte) 10);
                wu4 wu4Var = new wu4(tu0Var, w83Var, (byte) 1);
                gb4 gb4Var = h13.a;
                break;
            case 1:
                w83Var.setValue(new b92((tu0Var.d0(iy0.a(r13.a)) & 4294967295L) | (tu0Var.d0(iy0.b(((iy0) obj).a)) << 32)));
                break;
            default:
                ok2 ok2Var = (ok2) obj;
                ok2Var.getClass();
                float D = tu0Var.D(fl5.b);
                long j = ok2Var.j(0L);
                int i = (int) (j >> 32);
                int i2 = (int) (j & 4294967295L);
                w83Var.setValue(new vy3(Float.intBitsToFloat(i) + D, Float.intBitsToFloat(i2) + D, (Float.intBitsToFloat(i) + ((int) (ok2Var.S() >> 32))) - D, Float.intBitsToFloat(i2) + ((int) (4294967295L & ok2Var.S()))));
                break;
        }
        return t45Var;
    }
}
