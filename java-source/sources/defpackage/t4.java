package defpackage;

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class t4 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ Object u;
    public Object v;
    public /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t4(Object obj, Object obj2, w83 w83Var, w83 w83Var2, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
        this.w = obj2;
        this.u = w83Var;
        this.x = w83Var2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((t4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 1:
                return ((t4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((t4) r((ne0) obj2, (yv3) obj)).t(t45Var);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                Object obj3 = ((h50) obj).a;
                t4 t4Var = new t4((ez3) this.x, (ia1) this.u, (ne0) obj2);
                t4Var.w = obj3;
                return t4Var.t(t45Var);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return ((t4) r((ne0) obj2, (yv3) obj)).t(t45Var);
            case 5:
                return ((t4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 6:
                return ((t4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((t4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                return ((t4) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.x;
        Object obj3 = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new t4(this.v, this.w, obj2, obj3, ne0Var, (byte) 0);
            case 1:
                return new t4(this.v, this.w, (w83) obj3, (w83) obj2, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                t4 t4Var = new t4((er2) this.v, (rq2) obj2, (ha1) obj3, ne0Var, (byte) 2);
                t4Var.w = obj;
                return t4Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                t4 t4Var2 = new t4((ez3) obj2, (ia1) obj3, ne0Var);
                t4Var2.w = ((h50) obj).a;
                return t4Var2;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                t4 t4Var3 = new t4((w83) obj3, (Context) obj2, ne0Var);
                t4Var3.w = obj;
                return t4Var3;
            case 5:
                t4 t4Var4 = new t4((er2) this.v, (rq2) obj2, (pg1) obj3, ne0Var, (byte) 5);
                t4Var4.w = obj;
                return t4Var4;
            case 6:
                t4 t4Var5 = new t4((c44) this.w, (x30) obj2, (bn0) obj3, ne0Var);
                t4Var5.v = obj;
                return t4Var5;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new t4(this.v, this.w, obj2, obj3, ne0Var, (byte) 7);
            default:
                return new t4(this.v, this.w, (w83) obj3, (w83) obj2, ne0Var, (byte) 8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v58, types: [ne0] */
    @Override // defpackage.ax
    public final Object t(Object obj) {
        ez3 ez3Var;
        ez3 ez3Var2;
        Object Z;
        x30 x30Var;
        Object Z2;
        byte b = this.s;
        t45 t45Var = t45.a;
        Object obj2 = this.x;
        bi0 bi0Var = bi0.o;
        Object obj3 = this.u;
        ne0 ne0Var = null;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (z) {
                    if (z) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                er2 er2Var = (er2) this.v;
                s4 s4Var = new s4((or2) this.w, (el1) obj2, (w83) obj3, null, (byte) 0);
                this.t = true;
                return d7.J(er2Var, rq2.s, s4Var, this) == bi0Var ? bi0Var : t45Var;
            case 1:
                re reVar = (re) this.w;
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    if (x92.j(this.v, reVar.e.getValue())) {
                        return t45Var;
                    }
                    re reVar2 = (re) this.w;
                    Object obj4 = this.v;
                    lm4 lm4Var = te.a;
                    fg fgVar = (fg) ((w83) obj3).getValue();
                    this.t = true;
                    if (re.a(reVar2, obj4, fgVar, null, null, this, 12) == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z2) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                lm4 lm4Var2 = te.a;
                bg1 bg1Var = (bg1) ((w83) obj2).getValue();
                if (bg1Var == null) {
                    return t45Var;
                }
                bg1Var.k(reVar.d());
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    la1 la1Var = new la1((ha1) obj3, (yv3) this.w, ne0Var, (byte) 0);
                    this.t = true;
                    return d7.J((er2) this.v, (rq2) obj2, la1Var, this) == bi0Var ? bi0Var : t45Var;
                }
                if (z3) {
                    u42.R(obj);
                    return t45Var;
                }
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                Object obj5 = this.w;
                boolean z4 = this.t;
                if (!z4) {
                    u42.R(obj);
                    ez3Var = (ez3) obj2;
                    boolean z5 = obj5 instanceof g50;
                    if (!z5) {
                        ez3Var.o = obj5;
                    }
                    ia1 ia1Var = (ia1) obj3;
                    if (!z5) {
                        return t45Var;
                    }
                    f50 f50Var = obj5 instanceof f50 ? (f50) obj5 : null;
                    Throwable th = f50Var != null ? f50Var.a : null;
                    if (th != null) {
                        throw th;
                    }
                    Object obj6 = ez3Var.o;
                    if (obj6 != null) {
                        if (obj6 == o35.b) {
                            obj6 = null;
                        }
                        this.w = null;
                        this.v = ez3Var;
                        this.t = true;
                        if (ia1Var.m(obj6, this) == bi0Var) {
                            return bi0Var;
                        }
                        ez3Var2 = ez3Var;
                    }
                    ez3Var.o = o35.d;
                    return t45Var;
                }
                if (!z4) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ez3Var2 = (ez3) this.v;
                u42.R(obj);
                ez3Var = ez3Var2;
                ez3Var.o = o35.d;
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                yv3 yv3Var = (yv3) this.w;
                boolean z6 = this.t;
                if (!z6) {
                    u42.R(obj);
                    yv3Var.setValue(null);
                    m35 m35Var = qy1.a;
                    Uri uri = (Uri) ((w83) obj3).getValue();
                    if (uri == null) {
                        return t45Var;
                    }
                    lq0 lq0Var = vw0.a;
                    bq0 bq0Var = bq0.q;
                    hm hmVar = new hm((Context) obj2, uri, ne0Var, (byte) 7);
                    this.w = null;
                    this.v = yv3Var;
                    this.t = true;
                    Z = kp0.Z(bq0Var, hmVar, this);
                    if (Z == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z6) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yv3Var = (yv3) this.v;
                    u42.R(obj);
                    Z = obj;
                }
                yv3Var.setValue(Z);
                return t45Var;
            case 5:
                boolean z7 = this.t;
                if (z7) {
                    if (z7) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                ai0 ai0Var = (ai0) this.w;
                lq0 lq0Var2 = vw0.a;
                pu1 pu1Var = i13.a.t;
                se seVar = new se((er2) this.v, (rq2) obj2, ai0Var, (pg1) obj3, null, (byte) 1);
                this.t = true;
                return kp0.Z(pu1Var, seVar, this) == bi0Var ? bi0Var : t45Var;
            case 6:
                boolean z8 = this.t;
                if (!z8) {
                    u42.R(obj);
                    ph0 q = ((ai0) this.v).j().q(za6.p);
                    q.getClass();
                    th0 th0Var = (th0) q;
                    c44 c44Var = (c44) this.w;
                    rh0 Z3 = w70.Z(th0Var, new h15(th0Var));
                    rh0 l = Z3.l(new sx4(Z3, c44Var.h));
                    x30Var = (x30) obj2;
                    this.v = x30Var;
                    this.t = true;
                    Z2 = kp0.Z(l, (bn0) obj3, this);
                    if (Z2 == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z8) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r0 = (ne0) this.v;
                    u42.R(obj);
                    x30Var = r0;
                    Z2 = obj;
                }
                x30Var.h(Z2);
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ag5 ag5Var = (ag5) obj3;
                br2 br2Var = (br2) obj2;
                ly3 ly3Var = (ly3) this.w;
                boolean z9 = this.t;
                try {
                    if (!z9) {
                        u42.R(obj);
                        w53 w53Var = (w53) ((ez3) this.v).o;
                        if (w53Var != null) {
                            w53Var.p = n63.c(ly3Var.x);
                        }
                        this.t = true;
                        ky3 ky3Var = new ky3(ly3Var, null);
                        rh0 rh0Var = this.p;
                        rh0Var.getClass();
                        Object Z4 = kp0.Z(ly3Var.a, new w4(ly3Var, ky3Var, n63.x(rh0Var), null), this);
                        if (Z4 != bi0Var) {
                            Z4 = t45Var;
                        }
                        if (Z4 != bi0Var) {
                            Z4 = t45Var;
                        }
                        if (Z4 == bi0Var) {
                            return bi0Var;
                        }
                    } else {
                        if (!z9) {
                            kp.w("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        u42.R(obj);
                    }
                    return t45Var;
                } finally {
                    br2Var.h().f(ag5Var);
                }
            default:
                w83 w83Var = (w83) obj3;
                boolean z10 = this.t;
                if (!z10) {
                    u42.R(obj);
                    if (((vj5) this.v).d) {
                        return t45Var;
                    }
                    lm4 lm4Var3 = li5.a;
                    if (((Boolean) w83Var.getValue()).booleanValue()) {
                        return t45Var;
                    }
                    tl3 tl3Var = (tl3) this.w;
                    int intValue = ((Number) ((w83) obj2).getValue()).intValue();
                    this.t = true;
                    if (tl3.s(tl3Var, intValue, this) == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z10) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                lm4 lm4Var4 = li5.a;
                w83Var.setValue(Boolean.TRUE);
                return t45Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(w83 w83Var, Context context, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 4;
        this.u = w83Var;
        this.x = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(ez3 ez3Var, ia1 ia1Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 3;
        this.x = ez3Var;
        this.u = ia1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(c44 c44Var, x30 x30Var, bn0 bn0Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 6;
        this.w = c44Var;
        this.x = x30Var;
        this.u = bn0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t4(er2 er2Var, rq2 rq2Var, Object obj, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = er2Var;
        this.x = rq2Var;
        this.u = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t4(Object obj, Object obj2, Object obj3, Object obj4, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
        this.w = obj2;
        this.x = obj3;
        this.u = obj4;
    }
}
