package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class oo2 extends f53 implements wa4 {
    public zf1 C;
    public io2 D;
    public li3 E;
    public boolean F;
    public p74 G;
    public final mo2 H = new mo2(this, 0);
    public mo2 I;

    public oo2(zf1 zf1Var, io2 io2Var, li3 li3Var, boolean z) {
        this.C = zf1Var;
        this.D = io2Var;
        this.E = li3Var;
        this.F = z;
        e1();
    }

    @Override // defpackage.f53
    public final boolean T0() {
        return false;
    }

    public final void e1() {
        this.G = new p74(new no2(this, (byte) 0), new no2(this, (byte) 1));
        this.I = this.F ? new mo2(this, (byte) 1) : null;
    }

    @Override // defpackage.wa4
    public final void w0(hb4 hb4Var) {
        ad2[] ad2VarArr = eb4.a;
        gb4 gb4Var = db4.m;
        ad2[] ad2VarArr2 = eb4.a;
        ad2 ad2Var = ad2VarArr2[6];
        Object obj = Boolean.TRUE;
        gb4Var.getClass();
        hb4Var.b(gb4Var, obj);
        hb4Var.b(db4.N, this.H);
        li3 li3Var = this.E;
        p74 p74Var = this.G;
        if (li3Var == li3.o) {
            if (p74Var == null) {
                x92.g0("scrollAxisRange");
                throw null;
            }
            eb4.o(hb4Var, p74Var);
        } else {
            if (p74Var == null) {
                x92.g0("scrollAxisRange");
                throw null;
            }
            gb4 gb4Var2 = db4.u;
            ad2 ad2Var2 = ad2VarArr2[12];
            gb4Var2.getClass();
            hb4Var.b(gb4Var2, p74Var);
        }
        mo2 mo2Var = this.I;
        if (mo2Var != null) {
            hb4Var.b(sa4.f, new r1(null, mo2Var));
        }
        hb4Var.b(sa4.C, new r1(null, new e6(new no2(this, (byte) 2), (byte) 25)));
        Object c = this.D.c();
        gb4 gb4Var3 = db4.f;
        ad2 ad2Var3 = ad2VarArr2[24];
        gb4Var3.getClass();
        hb4Var.b(gb4Var3, c);
    }
}
