package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class p7 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ g53 q;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ p7(g53 g53Var, int i, int i2) {
        this.o = (byte) 0;
        this.q = g53Var;
        this.p = i2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        g53 g53Var = this.q;
        boolean z = this.p;
        ih1 ih1Var = (ih1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case u42.s /* 0 */:
                s7.b(g53Var, ih1Var, e44.Z(1), z ? 1 : 0);
                break;
            case 1:
                t61.d(e44.Z(1), ih1Var, g53Var, z);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                t61.e(e44.Z(1), ih1Var, g53Var, z);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                t61.h(e44.Z(1), ih1Var, g53Var, z);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                gz6.a(e44.Z(49), ih1Var, g53Var, z);
                break;
            case 5:
                dq1.e(e44.Z(1), ih1Var, g53Var, z);
                break;
            case 6:
                f47.a(e44.Z(1), ih1Var, g53Var, z);
                break;
            default:
                pp4.b(e44.Z(1), ih1Var, g53Var, z);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ p7(g53 g53Var, boolean z, int i) {
        this.o = (byte) 6;
        this.q = g53Var;
        this.p = z;
    }

    public /* synthetic */ p7(boolean z, g53 g53Var, int i, byte b) {
        this.o = b;
        this.p = z;
        this.q = g53Var;
    }
}
