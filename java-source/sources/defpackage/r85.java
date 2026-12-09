package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r85 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public byte t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r85(Object obj, int i, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
        this.u = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((r85) r(ne0Var, ai0Var)).t(t45Var);
                return bi0.o;
            default:
                return ((r85) r(ne0Var, ai0Var)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new r85((s85) this.v, this.u, ne0Var, (byte) 0);
            default:
                return new r85((tl3) this.v, this.u, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        int i;
        Object f;
        byte b = this.s;
        int i2 = this.u;
        byte b2 = 5;
        bi0 bi0Var = bi0.o;
        int i3 = 2;
        Object obj2 = this.v;
        ne0 ne0Var = null;
        switch (b) {
            case u42.s /* 0 */:
                byte b3 = this.t;
                if (b3 == 0) {
                    u42.R(obj);
                    this.t = (byte) 1;
                    if (w70.y(400L, this) == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (b3 != 1 && b3 != 2) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                do {
                    s85 s85Var = (s85) obj2;
                    s85Var.getClass();
                    if (i2 != 24) {
                        if (i2 == 25) {
                            i = -1;
                        }
                        this.t = (byte) 2;
                    } else {
                        i = 1;
                    }
                    c23 c23Var = s85Var.a;
                    if (c23Var != null) {
                        s85Var.b(new oq1(s85Var, c23Var, i, (byte) 5));
                    }
                    this.t = (byte) 2;
                } while (w70.y(110L, this) != bi0Var);
                return bi0Var;
            default:
                tl3 tl3Var = (tl3) obj2;
                byte b4 = this.t;
                if (b4 == 0) {
                    u42.R(obj);
                    po0 W = o35.W(new sz4(tl3Var, (byte) 3));
                    iw1 iw1Var = new iw1(i3, ne0Var, b2);
                    this.t = (byte) 1;
                    if (e44.B(W, iw1Var, this) == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (b4 != 1) {
                        if (b4 == 2) {
                            u42.R(obj);
                            return t45.a;
                        }
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                this.t = (byte) 2;
                f = tl3Var.f(i2, or4.c0(0.0f, 0.0f, null, 7), this);
                if (f == bi0Var) {
                    return bi0Var;
                }
                return t45.a;
        }
    }
}
