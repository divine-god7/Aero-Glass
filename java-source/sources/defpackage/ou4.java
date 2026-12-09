package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ou4 extends rq4 implements bg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ tu4 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ou4(tu4 tu4Var, ne0 ne0Var, byte b) {
        super(1, ne0Var);
        this.s = b;
        this.t = tu4Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        tu4 tu4Var = this.t;
        ne0 ne0Var = (ne0) obj;
        switch (b) {
            case u42.s /* 0 */:
                new ou4(tu4Var, ne0Var, (byte) 0).t(t45Var);
                break;
            case 1:
                new ou4(tu4Var, ne0Var, (byte) 1).t(t45Var);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                new ou4(tu4Var, ne0Var, (byte) 2).t(t45Var);
                break;
            default:
                new ou4(tu4Var, ne0Var, (byte) 3).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        tu4 tu4Var = this.t;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                tu4Var.A = false;
                break;
            case 1:
                u42.R(obj);
                tu4Var.c();
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                u42.R(obj);
                tu4Var.a(tu4Var.A);
                break;
            default:
                u42.R(obj);
                tu4Var.o();
                break;
        }
        return t45Var;
    }
}
