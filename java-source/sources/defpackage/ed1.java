package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class ed1 extends ah1 implements pg1 {
    public final /* synthetic */ byte v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ed1(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.v = b;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        boolean a;
        byte b = this.v;
        Object obj3 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                uc1 uc1Var = (uc1) obj;
                uc1 uc1Var2 = (uc1) obj2;
                fd1 fd1Var = (fd1) obj3;
                if (fd1Var.B && (a = uc1Var2.a()) != uc1Var.a()) {
                    bg1 bg1Var = fd1Var.F;
                    if (bg1Var != null) {
                        bg1Var.k(Boolean.valueOf(a));
                    }
                    ne0 ne0Var = null;
                    if (a) {
                        kp0.M(fd1Var.S0(), null, new ej((Object) fd1Var, ne0Var, (byte) 3), 1);
                        ez3 ez3Var = new ez3();
                        d7.E(fd1Var, new v5(ez3Var, fd1Var, (byte) 28));
                        zn2 zn2Var = (zn2) ez3Var.o;
                        if (zn2Var != null) {
                            zn2Var.a();
                        } else {
                            zn2Var = null;
                        }
                        fd1Var.H = zn2Var;
                        cb3 cb3Var = fd1Var.I;
                        if (cb3Var != null && cb3Var.k1().B) {
                            fd1Var.i1();
                        }
                    } else {
                        zn2 zn2Var2 = fd1Var.H;
                        if (zn2Var2 != null) {
                            zn2Var2.b();
                        }
                        fd1Var.H = null;
                        fd1Var.i1();
                    }
                    b33.M(fd1Var);
                    u73 u73Var = fd1Var.E;
                    if (u73Var != null) {
                        fc1 fc1Var = fd1Var.G;
                        if (a) {
                            if (fc1Var != null) {
                                fd1Var.h1(u73Var, new gc1(fc1Var));
                                fd1Var.G = null;
                            }
                            fc1 fc1Var2 = new fc1();
                            fd1Var.h1(u73Var, fc1Var2);
                            fd1Var.G = fc1Var2;
                        } else if (fc1Var != null) {
                            fd1Var.h1(u73Var, new gc1(fc1Var));
                            fd1Var.G = null;
                        }
                    }
                }
                return t45.a;
            default:
                return e44.t((ne0) obj2, (bg1) obj, (c44) obj3);
        }
    }
}
