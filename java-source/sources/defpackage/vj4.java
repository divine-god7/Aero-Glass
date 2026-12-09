package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class vj4 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ vj4(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        Object obj2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                xj4 xj4Var = (xj4) obj2;
                synchronized (xj4Var.g) {
                    wj4 wj4Var = xj4Var.i;
                    wj4Var.getClass();
                    Object obj3 = wj4Var.b;
                    obj3.getClass();
                    int i = wj4Var.d;
                    d83 d83Var = wj4Var.c;
                    if (d83Var == null) {
                        d83Var = new d83();
                        wj4Var.c = d83Var;
                        wj4Var.f.m(obj3, d83Var);
                    }
                    wj4Var.b(obj, i, obj3, d83Var);
                }
                return t45.a;
            case 1:
                return new r3((a25) obj2, (byte) 5);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Float) obj).getClass();
                return new qc3(((f95) obj2).a());
            default:
                y84 y84Var = (y84) obj2;
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.c(y84Var != null ? 1.0f - b33.x(y84Var.a.h() / 0.15f, 0.0f, 1.0f) : 1.0f);
                return t45.a;
        }
    }
}
