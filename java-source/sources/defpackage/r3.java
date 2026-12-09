package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class r3 implements dx0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.dx0
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case u42.s /* 0 */:
                o3 o3Var = ((j3) obj).a;
                if (o3Var == null) {
                    kp.w("Launcher has not been initialized");
                    break;
                } else {
                    o3Var.v.d(o3Var.w);
                    break;
                }
            case 1:
                ((ln2) obj).d = null;
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                eo2 eo2Var = (eo2) obj;
                zd2 zd2Var = eo2Var.c;
                if (zd2Var != null) {
                    zd2Var.a = false;
                }
                eo2Var.c = null;
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                zn2 zn2Var = (zn2) obj;
                zn2Var.f = true;
                zn2Var.d = 0;
                zn2Var.b.o.remove(zn2Var);
                zn2 zn2Var2 = zn2Var.e;
                if (zn2Var2 != null) {
                    zn2Var2.b();
                }
                zn2Var.e = null;
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((x04) obj).d();
                break;
            default:
                ((a25) obj).i();
                break;
        }
    }
}
