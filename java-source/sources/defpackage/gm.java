package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gm extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ re u;
    public final /* synthetic */ w83 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gm(re reVar, w83 w83Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = reVar;
        this.v = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((gm) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        w83 w83Var = this.v;
        re reVar = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new gm(reVar, w83Var, ne0Var, (byte) 0);
            default:
                return new gm(reVar, w83Var, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        w83 w83Var = this.v;
        bi0 bi0Var = bi0.o;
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
                float[] fArr = qm.a;
                if (((gq2) w83Var.getValue()) == null) {
                    return t45Var;
                }
                Float f = new Float(1.0f);
                lm4 lm4Var = qm.d;
                this.t = true;
                return re.a(this.u, f, lm4Var, null, null, this, 12) == bi0Var ? bi0Var : t45Var;
            default:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    Float f2 = new Float(0.0f);
                    lm4 lm4Var2 = qm.d;
                    this.t = true;
                    if (re.a(this.u, f2, lm4Var2, null, null, this, 12) == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z2) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                float[] fArr2 = qm.a;
                w83Var.setValue(null);
                return t45Var;
        }
    }
}
