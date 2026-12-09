package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p10 extends rq4 implements bg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ s10 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p10(s10 s10Var, ne0 ne0Var, byte b) {
        super(1, ne0Var);
        this.s = b;
        this.u = s10Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        s10 s10Var = this.u;
        ne0 ne0Var = (ne0) obj;
        switch (b) {
            case u42.s /* 0 */:
                return new p10(s10Var, ne0Var, (byte) 0).t(t45Var);
            default:
                return new p10(s10Var, ne0Var, (byte) 1).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        s10 s10Var = this.u;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    ha1 ha1Var = s10Var.c.b;
                    this.t = true;
                    obj = e44.A(ha1Var, this);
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
                return f14.a(obj, s10.h);
            default:
                boolean z2 = this.t;
                if (z2) {
                    if (z2) {
                        u42.R(obj);
                        return obj;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                this.t = true;
                Set set = s10.h;
                Object b2 = s10Var.b(this);
                return b2 == bi0Var ? bi0Var : b2;
        }
    }
}
