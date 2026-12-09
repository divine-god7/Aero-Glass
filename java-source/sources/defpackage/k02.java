package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class k02 extends rq4 implements qg1 {
    public final /* synthetic */ byte s = 0;
    public /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k02(ka2 ka2Var, ne0 ne0Var) {
        super(3, ne0Var);
        this.t = ka2Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                jz1 jz1Var = (jz1) obj;
                new k02(3, (ne0) obj3).t = jz1Var;
                u42.R(t45Var);
                return jz1Var;
            default:
                new k02((ka2) this.t, (ne0) obj3).t(t45Var);
                return t45Var;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                jz1 jz1Var = (jz1) this.t;
                u42.R(obj);
                return jz1Var;
            default:
                u42.R(obj);
                ((ka2) this.t).e.decrementAndGet();
                return t45.a;
        }
    }

    public /* synthetic */ k02(int i, ne0 ne0Var) {
        super(i, ne0Var);
    }
}
