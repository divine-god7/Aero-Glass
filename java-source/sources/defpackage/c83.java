package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class c83 extends v13 implements wc2 {
    public final ep3 q;
    public Object r;

    public c83(ep3 ep3Var, Object obj, Object obj2) {
        super(obj, obj2);
        this.q = ep3Var;
        this.r = obj2;
    }

    @Override // defpackage.v13, java.util.Map.Entry
    public final Object getValue() {
        return this.r;
    }

    @Override // defpackage.v13, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.r;
        this.r = obj;
        bp3 bp3Var = (bp3) this.q.p;
        zo3 zo3Var = bp3Var.r;
        Object obj3 = this.o;
        if (!zo3Var.containsKey(obj3)) {
            return obj2;
        }
        boolean z = bp3Var.q;
        if (!z) {
            zo3Var.put(obj3, obj);
        } else {
            if (!z) {
                kp.u();
                return null;
            }
            t25 t25Var = bp3Var.o[bp3Var.p];
            Object obj4 = t25Var.o[t25Var.q];
            zo3Var.put(obj3, obj);
            bp3Var.c(obj4 != null ? obj4.hashCode() : 0, zo3Var.q, obj4, 0);
        }
        bp3Var.u = zo3Var.s;
        return obj2;
    }
}
