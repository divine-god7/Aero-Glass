package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class gp4 {
    public final jp4 a;
    public ul2 b;
    public final dp4 c;
    public final dp4 d;
    public final dp4 e;

    /* JADX WARN: Type inference failed for: r2v1, types: [dp4] */
    /* JADX WARN: Type inference failed for: r2v2, types: [dp4] */
    /* JADX WARN: Type inference failed for: r2v3, types: [dp4] */
    public gp4(jp4 jp4Var) {
        this.a = jp4Var;
        final byte b = 0;
        this.c = new pg1(this) { // from class: dp4
            public final /* synthetic */ gp4 p;

            {
                this.p = this;
            }

            @Override // defpackage.pg1
            public final Object f(Object obj, Object obj2) {
                byte b2 = b;
                t45 t45Var = t45.a;
                gp4 gp4Var = this.p;
                switch (b2) {
                    case u42.s /* 0 */:
                        jp4 jp4Var2 = gp4Var.a;
                        gl2 gl2Var = (gl2) obj;
                        ul2 ul2Var = gl2Var.V;
                        if (ul2Var == null) {
                            ul2Var = new ul2(gl2Var, jp4Var2);
                            gl2Var.V = ul2Var;
                        }
                        gp4Var.b = ul2Var;
                        gp4Var.a().h();
                        ul2 a = gp4Var.a();
                        if (a.q != jp4Var2) {
                            a.q = jp4Var2;
                            a.i(false);
                            gl2.W(a.o, false, 7);
                            break;
                        }
                        break;
                    case 1:
                        gp4Var.a().p = (fc0) obj2;
                        break;
                    default:
                        ul2 a2 = gp4Var.a();
                        ((gl2) obj).d0(new rl2(a2, (pg1) obj2, a2.D));
                        break;
                }
                return t45Var;
            }
        };
        final byte b2 = 1;
        this.d = new pg1(this) { // from class: dp4
            public final /* synthetic */ gp4 p;

            {
                this.p = this;
            }

            @Override // defpackage.pg1
            public final Object f(Object obj, Object obj2) {
                byte b22 = b2;
                t45 t45Var = t45.a;
                gp4 gp4Var = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        jp4 jp4Var2 = gp4Var.a;
                        gl2 gl2Var = (gl2) obj;
                        ul2 ul2Var = gl2Var.V;
                        if (ul2Var == null) {
                            ul2Var = new ul2(gl2Var, jp4Var2);
                            gl2Var.V = ul2Var;
                        }
                        gp4Var.b = ul2Var;
                        gp4Var.a().h();
                        ul2 a = gp4Var.a();
                        if (a.q != jp4Var2) {
                            a.q = jp4Var2;
                            a.i(false);
                            gl2.W(a.o, false, 7);
                            break;
                        }
                        break;
                    case 1:
                        gp4Var.a().p = (fc0) obj2;
                        break;
                    default:
                        ul2 a2 = gp4Var.a();
                        ((gl2) obj).d0(new rl2(a2, (pg1) obj2, a2.D));
                        break;
                }
                return t45Var;
            }
        };
        final byte b3 = 2;
        this.e = new pg1(this) { // from class: dp4
            public final /* synthetic */ gp4 p;

            {
                this.p = this;
            }

            @Override // defpackage.pg1
            public final Object f(Object obj, Object obj2) {
                byte b22 = b3;
                t45 t45Var = t45.a;
                gp4 gp4Var = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        jp4 jp4Var2 = gp4Var.a;
                        gl2 gl2Var = (gl2) obj;
                        ul2 ul2Var = gl2Var.V;
                        if (ul2Var == null) {
                            ul2Var = new ul2(gl2Var, jp4Var2);
                            gl2Var.V = ul2Var;
                        }
                        gp4Var.b = ul2Var;
                        gp4Var.a().h();
                        ul2 a = gp4Var.a();
                        if (a.q != jp4Var2) {
                            a.q = jp4Var2;
                            a.i(false);
                            gl2.W(a.o, false, 7);
                            break;
                        }
                        break;
                    case 1:
                        gp4Var.a().p = (fc0) obj2;
                        break;
                    default:
                        ul2 a2 = gp4Var.a();
                        ((gl2) obj).d0(new rl2(a2, (pg1) obj2, a2.D));
                        break;
                }
                return t45Var;
            }
        };
    }

    public final ul2 a() {
        ul2 ul2Var = this.b;
        if (ul2Var != null) {
            return ul2Var;
        }
        kp.q("SubcomposeLayoutState is not attached to SubcomposeLayout");
        return null;
    }
}
