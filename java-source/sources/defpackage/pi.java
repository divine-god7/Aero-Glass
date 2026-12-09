package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class pi implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;

    public /* synthetic */ pi(int i, byte b) {
        this.o = b;
        this.p = i;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        int i = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    nv4.b(ho4.d(i, ih1Var), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, ih1Var, 0, 0, 262142);
                } else {
                    ih1Var.X();
                }
                return t45.a;
            default:
                k33 k33Var = (k33) obj;
                d33 d33Var = (d33) obj2;
                k33Var.getClass();
                d33Var.getClass();
                int i2 = i * 2;
                ar3 e = d33Var.e(pd0.i(i2, i2, ((od0) obj3).a));
                return k33Var.z0(e.o - i2, e.p - i2, t31.o, new hk(e, i, (byte) 3));
        }
    }
}
