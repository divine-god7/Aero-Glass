package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ee2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 0;
    public long t;
    public byte u;
    public /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee2(le2 le2Var, String str, long j, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = le2Var;
        this.w = str;
        this.t = j;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                return ((ee2) r(ne0Var, ai0Var)).t(t45Var);
            default:
                ((ee2) r(ne0Var, ai0Var)).t(t45Var);
                return bi0.o;
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.w;
        switch (b) {
            case u42.s /* 0 */:
                return new ee2((le2) this.v, (String) obj2, this.t, ne0Var);
            default:
                ee2 ee2Var = new ee2((ym4) obj2, ne0Var);
                ee2Var.v = obj;
                return ee2Var;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        Object a;
        long longValue;
        cs0 cs0Var;
        byte b = this.s;
        byte b2 = 9;
        bi0 bi0Var = bi0.o;
        Object obj2 = this.w;
        ne0 ne0Var = null;
        byte b3 = 2;
        switch (b) {
            case u42.s /* 0 */:
                be2 be2Var = ((le2) this.v).a;
                byte b4 = this.u;
                t45 t45Var = t45.a;
                if (b4 == 0) {
                    u42.R(obj);
                    ce2 ce2Var = new ce2(0L, this.t, (String) obj2);
                    this.u = (byte) 1;
                    Object N = or4.N(this, new ow1(be2Var, ce2Var, (byte) 12), be2Var.a, false, true);
                    if (N != bi0Var) {
                        N = t45Var;
                    }
                    if (N == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (b4 != 1) {
                        if (b4 == 2) {
                            u42.R(obj);
                            return t45Var;
                        }
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                long j = this.t - 7776000000L;
                this.u = (byte) 2;
                Object N2 = or4.N(this, new q7(j, b2), be2Var.a, false, true);
                if (N2 != bi0Var) {
                    N2 = t45Var;
                }
                if (N2 == bi0Var) {
                    return bi0Var;
                }
                return t45Var;
            default:
                ym4 ym4Var = (ym4) obj2;
                ai0 ai0Var = (ai0) this.v;
                byte b5 = this.u;
                if (b5 == 0) {
                    u42.R(obj);
                    kp0.M(ai0Var, null, new cf3(ym4Var, ne0Var, b3), 3);
                    zd3 zd3Var = new zd3((byte) 10);
                    this.v = null;
                    this.u = (byte) 1;
                    a = w07.a(zd3Var, this);
                    if (a == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (b5 != 1) {
                        if (b5 != 2) {
                            kp.w("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        longValue = this.t;
                        u42.R(obj);
                        do {
                            cs0Var = new cs0(ym4Var, longValue, (byte) 9);
                            this.v = null;
                            this.t = longValue;
                            this.u = (byte) 2;
                        } while (w07.a(cs0Var, this) != bi0Var);
                        return bi0Var;
                    }
                    u42.R(obj);
                    a = obj;
                }
                longValue = ((Number) a).longValue();
                do {
                    cs0Var = new cs0(ym4Var, longValue, (byte) 9);
                    this.v = null;
                    this.t = longValue;
                    this.u = (byte) 2;
                } while (w07.a(cs0Var, this) != bi0Var);
                return bi0Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee2(ym4 ym4Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.w = ym4Var;
    }
}
