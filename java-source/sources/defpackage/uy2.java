package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uy2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 2;
    public boolean t;
    public float u;
    public /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy2(re reVar, bz3 bz3Var, float f, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = reVar;
        this.w = bz3Var;
        this.u = f;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((uy2) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.w;
        switch (b) {
            case u42.s /* 0 */:
                return new uy2((re) this.v, (bz3) obj2, this.u, ne0Var);
            case 1:
                return new uy2((jz3) this.v, this.u, (fg) obj2, ne0Var);
            default:
                uy2 uy2Var = new uy2((a25) obj2, ne0Var);
                uy2Var.v = obj;
                return uy2Var;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        float h;
        ai0 ai0Var;
        byte b = this.s;
        t45 t45Var = t45.a;
        Object obj2 = this.w;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    re reVar = (re) this.v;
                    float f = ((bz3) obj2).o;
                    float f2 = this.u;
                    iw4 iw4Var = bz2.a;
                    if (f > 0.0f && f2 > 0.0f) {
                        f = (1.0f - (1.0f / (((f * 0.55f) / f2) + 1.0f))) * f2;
                    }
                    Float f3 = new Float(f);
                    this.t = true;
                    if (reVar.e(this, f3) == bi0Var) {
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
            case 1:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    this.t = true;
                    if (re.a((re) ((jz3) this.v).c, new Float(this.u), (fg) obj2, null, null, this, 12) == bi0Var) {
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
            default:
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    ai0 ai0Var2 = (ai0) this.v;
                    h = ig6.h(ai0Var2.j());
                    ai0Var = ai0Var2;
                } else if (!z3) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    h = this.u;
                    ai0Var = (ai0) this.v;
                    u42.R(obj);
                }
                while (n63.H(ai0Var)) {
                    wt0 wt0Var = new wt0(obj2, h, (byte) 4);
                    this.v = ai0Var;
                    this.u = h;
                    this.t = true;
                    rh0 rh0Var = this.p;
                    rh0Var.getClass();
                    if (n63.x(rh0Var).a(this, wt0Var) == bi0Var) {
                        break;
                    }
                }
                break;
        }
        return bi0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy2(jz3 jz3Var, float f, fg fgVar, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = jz3Var;
        this.u = f;
        this.w = fgVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy2(a25 a25Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.w = a25Var;
    }
}
