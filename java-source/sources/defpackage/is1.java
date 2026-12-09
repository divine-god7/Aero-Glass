package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class is1 extends rq4 implements pg1 {
    public yv3 s;
    public boolean t;
    public /* synthetic */ Object u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ Context w;
    public final /* synthetic */ String x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is1(boolean z, Context context, String str, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = z;
        this.w = context;
        this.x = str;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((is1) r((ne0) obj2, (yv3) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        is1 is1Var = new is1(this.v, this.w, this.x, ne0Var);
        is1Var.u = obj;
        return is1Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        yv3 yv3Var = (yv3) this.u;
        boolean z = this.t;
        ne0 ne0Var = null;
        byte b = 1;
        if (!z) {
            u42.R(obj);
            if (!this.v) {
                lq0 lq0Var = vw0.a;
                bq0 bq0Var = bq0.q;
                ds1 ds1Var = new ds1(this.w, this.x, ne0Var, b);
                this.u = null;
                this.s = yv3Var;
                this.t = true;
                obj = kp0.Z(bq0Var, ds1Var, this);
                bi0 bi0Var = bi0.o;
                if (obj == bi0Var) {
                    return bi0Var;
                }
            }
            return t45.a;
        }
        if (!z) {
            kp.w("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yv3Var = this.s;
        u42.R(obj);
        yv3Var.setValue(obj);
        return t45.a;
    }
}
