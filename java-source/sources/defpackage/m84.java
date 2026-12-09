package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class m84 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ p84 p;

    public /* synthetic */ m84(p84 p84Var, byte b) {
        this.o = b;
        this.p = p84Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        p84 p84Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return Boolean.valueOf(p84Var.B);
            default:
                zc1 zc1Var = p84Var.h0;
                if (!zc1Var.o.B) {
                    return null;
                }
                uc1 j1 = zc1Var.j1();
                int ordinal = j1.ordinal();
                if (ordinal != 0 && ordinal != 1 && ordinal != 2) {
                    if (ordinal == 3) {
                        return null;
                    }
                    kp.r();
                    return null;
                }
                if (j1.a()) {
                    return zc1Var.h1(null);
                }
                zc1 f = ((mc1) ((n6) x92.Y(zc1Var)).getFocusOwner()).f();
                if (f != null) {
                    return f.h1(x92.W(zc1Var));
                }
                return null;
        }
    }
}
