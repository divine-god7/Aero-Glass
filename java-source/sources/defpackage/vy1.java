package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vy1 extends rq4 implements bg1 {
    public boolean s;
    public final /* synthetic */ wy1 t;
    public final /* synthetic */ ArrayList u;
    public final /* synthetic */ ArrayList v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy1(wy1 wy1Var, ArrayList arrayList, ArrayList arrayList2, ne0 ne0Var) {
        super(1, ne0Var);
        this.t = wy1Var;
        this.u = arrayList;
        this.v = arrayList2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        ArrayList arrayList = this.u;
        ArrayList arrayList2 = this.v;
        return new vy1(this.t, arrayList, arrayList2, (ne0) obj).t(t45.a);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        if (!z) {
            u42.R(obj);
            this.s = true;
            Object a = wy1.a(this.t, this.u, this.v, this);
            bi0 bi0Var = bi0.o;
            if (a == bi0Var) {
                return bi0Var;
            }
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u42.R(obj);
        }
        return t45.a;
    }
}
