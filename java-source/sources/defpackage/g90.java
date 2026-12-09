package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class g90 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ h90 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g90(h90 h90Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = h90Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((g90) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        h90 h90Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new g90(h90Var, ne0Var, (byte) 0);
            case 1:
                return new g90(h90Var, ne0Var, (byte) 1);
            default:
                return new g90(h90Var, ne0Var, (byte) 2);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        h90 h90Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    long d = ((x75) x92.s(h90Var, qc0.t)).d();
                    this.t = true;
                    if (w70.y(d, this) == bi0Var) {
                        break;
                    }
                } else if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                zf1 zf1Var = h90Var.X;
                if (zf1Var != null) {
                    zf1Var.a();
                }
                if (h90Var.Y) {
                    ((vu1) x92.s(h90Var, qc0.l)).a(0);
                }
                h90Var.f0 = true;
                zm4 zm4Var = h90Var.d0;
                if (zm4Var != null) {
                    zm4Var.e(null);
                }
                h90Var.d0 = null;
                h90Var.c0 = null;
                break;
            case 1:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    long d2 = ((x75) x92.s(h90Var, qc0.t)).d();
                    this.t = true;
                    if (w70.y(d2, this) == bi0Var) {
                        break;
                    }
                } else if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                zf1 zf1Var2 = h90Var.X;
                if (zf1Var2 != null) {
                    zf1Var2.a();
                }
                if (h90Var.Y) {
                    ((vu1) x92.s(h90Var, qc0.l)).a(0);
                }
                h90Var.m0 = true;
                zm4 zm4Var2 = h90Var.k0;
                if (zm4Var2 != null) {
                    zm4Var2.e(null);
                }
                h90Var.k0 = null;
                h90Var.j0 = null;
                break;
            default:
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    long d3 = ((x75) x92.s(h90Var, qc0.t)).d();
                    this.t = true;
                    if (w70.y(d3, this) == bi0Var) {
                        break;
                    }
                } else if (!z3) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                zf1 zf1Var3 = h90Var.X;
                if (zf1Var3 != null) {
                    zf1Var3.a();
                    break;
                }
                break;
        }
        return t45Var;
    }
}
