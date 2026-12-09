package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y63 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ b73 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y63(b73 b73Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.t = b73Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((y63) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        b73 b73Var = this.t;
        switch (b) {
            case u42.s /* 0 */:
                return new y63(b73Var, ne0Var, (byte) 0);
            default:
                return new y63(b73Var, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        b73 b73Var = this.t;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                wf4 wf4Var = (wf4) ((xf4) b73Var.i.getValue());
                return new Integer(wf4Var.b.nativeGetCounterValue(wf4Var.c));
            default:
                u42.R(obj);
                wf4 wf4Var2 = (wf4) ((xf4) b73Var.i.getValue());
                return new Integer(wf4Var2.b.nativeIncrementAndGetCounterValue(wf4Var2.c));
        }
    }
}
