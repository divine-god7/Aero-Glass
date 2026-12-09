package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rp0 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 0;
    public boolean t;
    public final /* synthetic */ float u;
    public Object v;
    public Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp0(bv2 bv2Var, float f, az3 az3Var, w83 w83Var, w83 w83Var2, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = bv2Var;
        this.u = f;
        this.w = az3Var;
        this.x = w83Var;
        this.y = w83Var2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((rp0) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.y;
        Object obj3 = this.x;
        switch (b) {
            case u42.s /* 0 */:
                return new rp0(this.u, (sp0) obj3, (t84) obj2, ne0Var);
            default:
                return new rp0((bv2) this.v, this.u, (az3) this.w, (w83) obj3, (w83) obj2, ne0Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        bz3 bz3Var;
        gg ggVar;
        byte b = this.s;
        Object obj2 = this.y;
        Object obj3 = this.x;
        float f = this.u;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    if (Math.abs(f) > 1.0f) {
                        bz3 bz3Var2 = new bz3();
                        bz3Var2.o = f;
                        bz3 bz3Var3 = new bz3();
                        gg a = o35.a(0.0f, f, 28);
                        try {
                            sp0 sp0Var = (sp0) obj3;
                            mp0 mp0Var = sp0Var.a;
                            rd rdVar = new rd(bz3Var3, (t84) obj2, bz3Var2, sp0Var);
                            this.v = bz3Var2;
                            this.w = a;
                            this.t = true;
                            if (ig6.d(a, mp0Var, false, rdVar, this) == bi0Var) {
                                return bi0Var;
                            }
                            bz3Var = bz3Var2;
                        } catch (CancellationException unused) {
                            bz3Var = bz3Var2;
                            ggVar = a;
                            bz3Var.o = ((Number) ggVar.b()).floatValue();
                            f = bz3Var.o;
                            return new Float(f);
                        }
                    }
                    return new Float(f);
                }
                if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ggVar = (gg) this.w;
                bz3Var = (bz3) this.v;
                try {
                    u42.R(obj);
                } catch (CancellationException unused2) {
                    bz3Var.o = ((Number) ggVar.b()).floatValue();
                    f = bz3Var.o;
                    return new Float(f);
                }
                f = bz3Var.o;
                return new Float(f);
            default:
                az3 az3Var = (az3) this.w;
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    bv2 bv2Var = (bv2) this.v;
                    this.t = true;
                    obj = bv2Var.d(f, this);
                    if (obj == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z2) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                boolean booleanValue = ((Boolean) obj).booleanValue();
                if (booleanValue && !az3Var.o) {
                    lm4 lm4Var = mv2.a;
                    ((zf1) ((w83) obj3).getValue()).a();
                }
                if (!booleanValue && az3Var.o) {
                    lm4 lm4Var2 = mv2.a;
                    ((zf1) ((w83) obj2).getValue()).a();
                }
                return t45.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp0(float f, sp0 sp0Var, t84 t84Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = f;
        this.x = sp0Var;
        this.y = t84Var;
    }
}
