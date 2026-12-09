package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sd4 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ ud4 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sd4(ud4 ud4Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = ud4Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((sd4) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        ud4 ud4Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new sd4(ud4Var, ne0Var, (byte) 0);
            default:
                return new sd4(ud4Var, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        ud4 ud4Var = this.u;
        bi0 bi0Var = bi0.o;
        byte b2 = 1;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    ha1 b3 = ud4Var.b.b();
                    re2 re2Var = new re2(ud4Var.c, b2);
                    this.t = true;
                    if (b3.b(re2Var, this) == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                return t45.a;
            default:
                boolean z2 = this.t;
                if (z2) {
                    if (z2) {
                        u42.R(obj);
                        return obj;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                ha1 b4 = ud4Var.b.b();
                this.t = true;
                Object A = e44.A(b4, this);
                return A == bi0Var ? bi0Var : A;
        }
    }
}
