package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yg2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public /* synthetic */ Object t;
    public boolean u;
    public final /* synthetic */ String v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yg2(boolean z, String str, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = z;
        this.v = str;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((yg2) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case 1:
                ((yg2) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            default:
                return ((yg2) r((ne0) obj2, (gk2) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                yg2 yg2Var = new yg2(this.u, this.v, ne0Var, (byte) 0);
                yg2Var.t = obj;
                return yg2Var;
            case 1:
                yg2 yg2Var2 = new yg2(this.u, this.v, ne0Var, (byte) 1);
                yg2Var2.t = obj;
                return yg2Var2;
            default:
                yg2 yg2Var3 = new yg2(this.v, ne0Var);
                yg2Var3.t = obj;
                return yg2Var3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.Set] */
    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        x31 x31Var = x31.o;
        t45 t45Var = t45.a;
        String str = this.v;
        switch (b) {
            case u42.s /* 0 */:
                m83 m83Var = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var = gk2.D0;
                ?? r4 = (Set) m83Var.c(iu3Var);
                if (r4 != 0) {
                    x31Var = r4;
                }
                m83Var.f(iu3Var, this.u ? ld4.P(str, x31Var) : ld4.N(str, x31Var));
                return t45Var;
            case 1:
                m83 m83Var2 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var2 = gk2.I0;
                ?? r42 = (Set) m83Var2.c(iu3Var2);
                if (r42 != 0) {
                    x31Var = r42;
                }
                m83Var2.f(iu3Var2, this.u ? ld4.P(str, x31Var) : ld4.N(str, x31Var));
                return t45Var;
            default:
                gk2 gk2Var = (gk2) this.t;
                boolean z = this.u;
                if (z) {
                    if (z) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                this.t = null;
                this.u = true;
                Object U = gk2Var.U(str, this);
                bi0 bi0Var = bi0.o;
                return U == bi0Var ? bi0Var : t45Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg2(String str, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 2;
        this.v = str;
    }
}
