package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class aq1 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w83 b;

    public /* synthetic */ aq1(w83 w83Var, byte b) {
        this.a = b;
        this.b = w83Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        byte b = this.a;
        byte b2 = 1;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        w83 w83Var = this.b;
        switch (b) {
            case u42.s /* 0 */:
                Object b3 = jy6.b(ct3Var, new e8(w83Var, null, b2), ne0Var);
                return b3 == bi0Var ? b3 : t45Var;
            case 1:
                Object d = gs4.d(ct3Var, null, null, null, new uc(w83Var, (byte) 21), ne0Var, 7);
                return d == bi0Var ? d : t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                bz3 bz3Var = new bz3();
                Object i = rz0.i(ct3Var, new wf0(bz3Var, (byte) 1), new c((Object) ct3Var, (Object) bz3Var, (Object) w83Var, (byte) 19), null, new kz0(bz3Var, (byte) 2), ne0Var, 4);
                return i == bi0Var ? i : t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                Object d2 = gs4.d(ct3Var, null, null, null, new uw1(w83Var, (byte) 15), ne0Var, 7);
                return d2 == bi0Var ? d2 : t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                Object d3 = gs4.d(ct3Var, null, null, null, new uw1(w83Var, (byte) 16), ne0Var, 7);
                return d3 == bi0Var ? d3 : t45Var;
            case 5:
                Object d4 = gs4.d(ct3Var, null, null, null, new uw1(w83Var, (byte) 17), ne0Var, 7);
                return d4 == bi0Var ? d4 : t45Var;
            default:
                Object d5 = gs4.d(ct3Var, null, null, null, new uw1(w83Var, (byte) 18), ne0Var, 7);
                return d5 == bi0Var ? d5 : t45Var;
        }
    }
}
