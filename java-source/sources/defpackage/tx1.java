package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tx1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public /* synthetic */ float t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tx1(int i, ne0 ne0Var, byte b) {
        super(i, ne0Var);
        this.s = b;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        float floatValue = ((Number) obj).floatValue();
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((tx1) r(ne0Var, Float.valueOf(floatValue))).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        int i = 2;
        switch (this.s) {
            case u42.s /* 0 */:
                tx1 tx1Var = new tx1(i, ne0Var, (byte) 0);
                tx1Var.t = ((Number) obj).floatValue();
                return tx1Var;
            default:
                tx1 tx1Var2 = new tx1(i, ne0Var, (byte) 1);
                tx1Var2.t = ((Number) obj).floatValue();
                return tx1Var2;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                float f = this.t;
                u42.R(obj);
                return Boolean.valueOf(f >= 0.5f);
            default:
                u42.R(obj);
                return Boolean.valueOf(this.t > 0.0f);
        }
    }
}
