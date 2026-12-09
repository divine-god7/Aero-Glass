package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class a83 extends w13 implements wc2 {
    public final ep3 r;
    public Object s;

    public a83(ep3 ep3Var, Object obj, Object obj2) {
        super(obj, obj2, (byte) 0);
        this.r = ep3Var;
        this.s = obj2;
    }

    @Override // defpackage.w13, java.util.Map.Entry
    public final Object getValue() {
        return this.s;
    }

    @Override // defpackage.w13, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.s;
        this.s = obj;
        ap3 ap3Var = (ap3) this.r.p;
        yo3 yo3Var = ap3Var.r;
        Object obj3 = this.p;
        if (!yo3Var.containsKey(obj3)) {
            return obj2;
        }
        boolean z = ap3Var.q;
        if (!z) {
            yo3Var.put(obj3, obj);
        } else {
            if (!z) {
                kp.u();
                return null;
            }
            s25 s25Var = ap3Var.o[ap3Var.p];
            Object obj4 = s25Var.o[s25Var.q];
            yo3Var.put(obj3, obj);
            ap3Var.c(obj4 != null ? obj4.hashCode() : 0, yo3Var.q, obj4, 0, 0, false);
        }
        ap3Var.u = yo3Var.s;
        return obj2;
    }
}
