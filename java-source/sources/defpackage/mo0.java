package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class mo0 extends rq4 implements qg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo0(ep0 ep0Var, ne0 ne0Var) {
        super(3, ne0Var);
        this.s = (byte) 0;
        this.u = ep0Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.s;
        int i = 3;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return new mo0((ep0) this.u, (ne0) obj3).t(t45Var);
            case 1:
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                mo0 mo0Var = new mo0(i, (ne0) obj3, (byte) 1);
                mo0Var.u = (nh) obj;
                mo0Var.t = booleanValue;
                return mo0Var.t(t45Var);
            default:
                ((Boolean) obj2).getClass();
                mo0 mo0Var2 = new mo0(i, (ne0) obj3, (byte) 2);
                mo0Var2.u = (j71) obj;
                return mo0Var2.t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    ep0 ep0Var = (ep0) this.u;
                    this.t = true;
                    if (ep0Var.c(this) == bi0Var) {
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
            case 1:
                nh nhVar = (nh) this.u;
                boolean z2 = this.t;
                u42.R(obj);
                return new dm3(nhVar, Boolean.valueOf(z2));
            default:
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    j71 j71Var = (j71) this.u;
                    this.t = true;
                    if (!j71Var.c.get()) {
                        Object G = ux5.G(j71Var.a, new i71(j71Var, null), this);
                        return G == bi0Var ? bi0Var : G;
                    }
                    kp.w("This scope has already been closed.");
                } else {
                    if (z3) {
                        u42.R(obj);
                        return obj;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mo0(int i, ne0 ne0Var, byte b) {
        super(i, ne0Var);
        this.s = b;
    }
}
