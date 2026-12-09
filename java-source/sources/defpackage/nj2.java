package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nj2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public /* synthetic */ Object t;
    public boolean u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nj2(boolean z, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = z;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((nj2) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case 1:
                ((nj2) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((nj2) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((nj2) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            default:
                return ((nj2) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                nj2 nj2Var = new nj2(this.u, ne0Var, (byte) 0);
                nj2Var.t = obj;
                return nj2Var;
            case 1:
                nj2 nj2Var2 = new nj2(this.u, ne0Var, (byte) 1);
                nj2Var2.t = obj;
                return nj2Var2;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                nj2 nj2Var3 = new nj2(this.u, ne0Var, (byte) 2);
                nj2Var3.t = obj;
                return nj2Var3;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                nj2 nj2Var4 = new nj2(this.u, ne0Var, (byte) 3);
                nj2Var4.t = obj;
                return nj2Var4;
            default:
                nj2 nj2Var5 = new nj2(2, ne0Var);
                nj2Var5.t = obj;
                return nj2Var5;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        ai0 ai0Var;
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                m83 m83Var = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var = gk2.g;
                m83Var.e(gk2.e0, Boolean.valueOf(this.u));
                return t45Var;
            case 1:
                m83 m83Var2 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var2 = gk2.g;
                iu3 iu3Var3 = gk2.a0;
                boolean z = this.u;
                m83Var2.e(iu3Var3, Boolean.valueOf(z));
                if (!z) {
                    m83Var2.e(gk2.e0, Boolean.FALSE);
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                m83 m83Var3 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var4 = gk2.g;
                m83Var3.e(gk2.u0, Boolean.valueOf(this.u));
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                m83 m83Var4 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var5 = gk2.g;
                m83Var4.e(gk2.p, Boolean.valueOf(this.u));
                return t45Var;
            default:
                boolean z2 = this.u;
                if (!z2) {
                    u42.R(obj);
                    ai0Var = (ai0) this.t;
                } else {
                    if (!z2) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ai0Var = (ai0) this.t;
                    u42.R(obj);
                }
                while (or4.G(ai0Var.j())) {
                    ku2 ku2Var = new ku2((byte) 27);
                    this.t = ai0Var;
                    this.u = true;
                    rh0 rh0Var = this.p;
                    rh0Var.getClass();
                    Object a = n63.x(rh0Var).a(this, ku2Var);
                    bi0 bi0Var = bi0.o;
                    if (a == bi0Var) {
                        return bi0Var;
                    }
                }
                return t45Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nj2(int i, ne0 ne0Var) {
        super(i, ne0Var);
        this.s = (byte) 4;
    }
}
