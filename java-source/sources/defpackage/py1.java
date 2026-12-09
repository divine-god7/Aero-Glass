package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class py1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ int u;
    public /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py1(zd5 zd5Var, boolean z, int i, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 0;
        this.v = zd5Var;
        this.t = z;
        this.u = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((py1) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
            case 1:
                return ((py1) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((py1) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                return ((py1) r((ne0) obj2, (gk2) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        int i = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new py1((zd5) this.v, this.t, i, ne0Var);
            case 1:
                return new py1(this.v, i, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new py1(this.v, i, ne0Var, (byte) 2);
            default:
                py1 py1Var = new py1(i, ne0Var);
                py1Var.v = obj;
                return py1Var;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        Object f;
        byte b = this.s;
        t45 t45Var = t45.a;
        int i = this.u;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                zd5 zd5Var = (zd5) this.v;
                if (!this.t) {
                    i = 0;
                }
                zd5Var.b(i);
                break;
            case 1:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    io2 io2Var = ((oo2) this.v).D;
                    this.t = true;
                    if (io2Var.d(i, this) == bi0Var) {
                        break;
                    }
                } else if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    tl3 tl3Var = (tl3) this.v;
                    this.t = true;
                    f = tl3Var.f(i, or4.c0(0.0f, 0.0f, null, 7), this);
                    if (f == bi0Var) {
                        break;
                    }
                } else if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                break;
            default:
                gk2 gk2Var = (gk2) this.v;
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    this.v = null;
                    this.t = true;
                    if (gk2Var.A(i, this) == bi0Var) {
                        break;
                    }
                } else if (!z3) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                break;
        }
        return bi0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py1(int i, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 3;
        this.u = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ py1(Object obj, int i, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
        this.u = i;
    }
}
