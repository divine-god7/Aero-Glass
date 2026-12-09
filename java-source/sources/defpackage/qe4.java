package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qe4 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ d84 u;
    public final /* synthetic */ float v;
    public final /* synthetic */ w83 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qe4(d84 d84Var, float f, w83 w83Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = d84Var;
        this.v = f;
        this.w = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((qe4) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new qe4(this.u, this.v, this.w, ne0Var, (byte) 0);
            default:
                return new qe4(this.u, this.v, this.w, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        w83 w83Var = this.w;
        final float f = this.v;
        final d84 d84Var = this.u;
        bi0 bi0Var = bi0.o;
        final byte b2 = 1;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    final byte b3 = 0;
                    po0 W = o35.W(new zf1() { // from class: pe4
                        @Override // defpackage.zf1
                        public final Object a() {
                            byte b4 = b3;
                            float f2 = f;
                            d84 d84Var2 = d84Var;
                            switch (b4) {
                                case u42.s /* 0 */:
                                    return Boolean.valueOf(((float) d84Var2.a.h()) > f2);
                                default:
                                    return Boolean.valueOf(((float) d84Var2.a.h()) > f2);
                            }
                        }
                    });
                    es1 es1Var = new es1(w83Var, (byte) 1);
                    this.t = true;
                    if (W.b(es1Var, this) == bi0Var) {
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
            default:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    po0 W2 = o35.W(new zf1() { // from class: pe4
                        @Override // defpackage.zf1
                        public final Object a() {
                            byte b4 = b2;
                            float f2 = f;
                            d84 d84Var2 = d84Var;
                            switch (b4) {
                                case u42.s /* 0 */:
                                    return Boolean.valueOf(((float) d84Var2.a.h()) > f2);
                                default:
                                    return Boolean.valueOf(((float) d84Var2.a.h()) > f2);
                            }
                        }
                    });
                    es1 es1Var2 = new es1(w83Var, (byte) 3);
                    this.t = true;
                    if (W2.b(es1Var2, this) == bi0Var) {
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
        }
        return bi0Var;
    }
}
