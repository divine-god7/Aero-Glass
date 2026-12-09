package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nb0 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public /* synthetic */ float u;
    public /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nb0(Object obj, float f, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
        this.u = f;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((nb0) r((ne0) obj2, Float.valueOf(((Number) obj).floatValue()))).t(t45Var);
            case 1:
                return ((nb0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((nb0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return ((nb0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return ((nb0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 5:
                return ((nb0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                return ((nb0) r((ne0) obj2, (gk2) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                nb0 nb0Var = new nb0((ob0) this.v, ne0Var);
                nb0Var.u = ((Number) obj).floatValue();
                return nb0Var;
            case 1:
                return new nb0((b62) this.v, this.u, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new nb0((re) this.v, this.u, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new nb0((rj3) this.v, this.u, ne0Var, (byte) 3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new nb0((o01) this.v, this.u, ne0Var, (byte) 4);
            case 5:
                return new nb0((a05) this.v, this.u, ne0Var, (byte) 5);
            default:
                nb0 nb0Var2 = new nb0(this.u, ne0Var);
                nb0Var2.v = obj;
                return nb0Var2;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                ob0 ob0Var = (ob0) this.v;
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    float f = this.u;
                    Object g = ob0Var.a.d.o.g(sa4.e);
                    pg1 pg1Var = (pg1) (g != null ? g : null);
                    if (pg1Var == null) {
                        throw ru3.d("Required value was null.");
                    }
                    qc3 qc3Var = new qc3((Float.floatToRawIntBits(f) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
                    this.t = true;
                    obj = pg1Var.f(qc3Var, this);
                    if (obj == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                return new Float(Float.intBitsToFloat((int) (((qc3) obj).a & 4294967295L)));
            case 1:
                b62 b62Var = (b62) this.v;
                boolean z2 = this.t;
                if (z2) {
                    if (z2) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                float h = b62Var.D.e.h();
                float f2 = this.u;
                m35 m0 = or4.m0(300, 0, null, 6);
                pw2 pw2Var = new pw2(b62Var, (byte) 12);
                this.t = true;
                return ig6.c(h, f2, m0, pw2Var, this, 4) == bi0Var ? bi0Var : t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                boolean z3 = this.t;
                if (z3) {
                    if (z3) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                re reVar = (re) this.v;
                Float f3 = new Float(this.u);
                this.t = true;
                return reVar.e(this, f3) == bi0Var ? bi0Var : t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                boolean z4 = this.t;
                if (z4) {
                    if (z4) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                re reVar2 = ((rj3) this.v).d;
                Float f4 = new Float(this.u);
                this.t = true;
                return reVar2.e(this, f4) == bi0Var ? bi0Var : t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                boolean z5 = this.t;
                if (z5) {
                    if (z5) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                o01 o01Var = (o01) this.v;
                if (o01Var == null) {
                    return t45Var;
                }
                float f5 = this.u;
                this.t = true;
                return o01Var.b(f5, this) == bi0Var ? bi0Var : t45Var;
            case 5:
                boolean z6 = this.t;
                if (z6) {
                    if (z6) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                a05 a05Var = (a05) this.v;
                float f6 = this.u;
                this.t = true;
                return a05Var.b(f6, this) == bi0Var ? bi0Var : t45Var;
            default:
                gk2 gk2Var = (gk2) this.v;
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
                float f7 = this.u;
                this.v = null;
                this.t = true;
                return gk2Var.L(f7, this) == bi0Var ? bi0Var : t45Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb0(ob0 ob0Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 0;
        this.v = ob0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb0(float f, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 6;
        this.u = f;
    }
}
