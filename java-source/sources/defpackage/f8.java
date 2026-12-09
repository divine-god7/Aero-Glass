package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class f8 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        byte b = this.a;
        byte b2 = 0;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        ne0 ne0Var2 = null;
        Object obj = this.b;
        switch (b) {
            case u42.s /* 0 */:
                Object b3 = jy6.b(ct3Var, new e8((g8) obj, ne0Var2, b2), ne0Var);
                return b3 == bi0Var ? b3 : t45Var;
            case 1:
                Object b4 = jy6.b(ct3Var, new az0((bz0) obj, ne0Var2, b2), ne0Var);
                return b4 == bi0Var ? b4 : t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Object o = n63.o(new p(ct3Var, (dn1) obj, ne0Var2, (byte) 10), ne0Var);
                return o == bi0Var ? o : t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                Object o2 = n63.o(new gy1((Object) ct3Var, obj, ne0Var2, (byte) 9), ne0Var);
                return o2 == bi0Var ? o2 : t45Var;
            default:
                Object b5 = jy6.b(ct3Var, new dl5((zf1) obj, null), ne0Var);
                return b5 == bi0Var ? b5 : t45Var;
        }
    }
}
