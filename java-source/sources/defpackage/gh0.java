package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gh0 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ ct3 u;
    public final /* synthetic */ cu4 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gh0(ct3 ct3Var, cu4 cu4Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = ct3Var;
        this.v = cu4Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((gh0) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new gh0(this.u, this.v, ne0Var, (byte) 0);
            case 1:
                return new gh0(this.u, this.v, ne0Var, (byte) 1);
            default:
                return new gh0(this.u, this.v, ne0Var, (byte) 2);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        ct3 ct3Var = this.u;
        final cu4 cu4Var = this.v;
        bi0 bi0Var = bi0.o;
        t45 t45Var = t45.a;
        final byte b2 = 1;
        ne0 ne0Var = null;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    this.t = true;
                    Object o = n63.o(new ib(ct3Var, cu4Var, ne0Var, (byte) 9), this);
                    if (o != bi0Var) {
                        o = t45Var;
                    }
                    if (o == bi0Var) {
                    }
                } else if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                break;
            case 1:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    this.t = true;
                    Object b3 = jy6.b(ct3Var, new az0(cu4Var, ne0Var, (byte) 2), this);
                    if (b3 != bi0Var) {
                        b3 = t45Var;
                    }
                    if (b3 == bi0Var) {
                    }
                } else if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                break;
            default:
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    this.t = true;
                    final byte b4 = 0;
                    Object f = rz0.f(this.u, new i03(cu4Var, (byte) 0), new zf1() { // from class: j03
                        @Override // defpackage.zf1
                        public final Object a() {
                            byte b5 = b4;
                            t45 t45Var2 = t45.a;
                            cu4 cu4Var2 = cu4Var;
                            switch (b5) {
                                case u42.s /* 0 */:
                                    cu4Var2.a();
                                    break;
                                default:
                                    cu4Var2.onCancel();
                                    break;
                            }
                            return t45Var2;
                        }
                    }, new zf1() { // from class: j03
                        @Override // defpackage.zf1
                        public final Object a() {
                            byte b5 = b2;
                            t45 t45Var2 = t45.a;
                            cu4 cu4Var2 = cu4Var;
                            switch (b5) {
                                case u42.s /* 0 */:
                                    cu4Var2.a();
                                    break;
                                default:
                                    cu4Var2.onCancel();
                                    break;
                            }
                            return t45Var2;
                        }
                    }, new pw2(cu4Var, (byte) 15), this);
                    if (f != bi0Var) {
                        f = t45Var;
                    }
                    if (f == bi0Var) {
                    }
                } else if (!z3) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                break;
        }
        return t45Var;
    }
}
