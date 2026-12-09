package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b83 extends w13 implements wc2 {
    public final tp3 r;
    public ls2 s;
    public final int t;

    public b83(tp3 tp3Var, Object obj, ls2 ls2Var) {
        super(obj, ls2Var.a, (byte) 0);
        this.r = tp3Var;
        this.s = ls2Var;
        this.t = tp3Var.r.t;
    }

    @Override // defpackage.w13, java.util.Map.Entry
    public final Object getValue() {
        return this.s.a;
    }

    @Override // defpackage.w13, java.util.Map.Entry
    public final Object setValue(Object obj) {
        ls2 ls2Var = this.s;
        Object obj2 = ls2Var.a;
        ls2 ls2Var2 = new ls2(obj, ls2Var.b, ls2Var.c);
        this.s = ls2Var2;
        tp3 tp3Var = this.r;
        yo3 yo3Var = tp3Var.r;
        int i = yo3Var.t;
        int i2 = this.t;
        Object obj3 = this.p;
        if (i == i2) {
            tp3Var.o = null;
            yo3Var.put(obj3, ls2Var2);
            return obj2;
        }
        if (yo3Var.containsKey(obj3)) {
            tp3Var.put(obj3, obj);
        }
        return obj2;
    }
}
