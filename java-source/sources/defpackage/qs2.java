package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qs2 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qs2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        byte b = this.a;
        byte b2 = 2;
        ne0 ne0Var2 = null;
        Object obj = this.b;
        bi0 bi0Var = bi0.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                Object b3 = jy6.b(ct3Var, new e8((ts2) obj, ne0Var2, b2), ne0Var);
                return b3 == bi0Var ? b3 : t45Var;
            case 1:
                Object b4 = jy6.b(ct3Var, new kw2((lz2) obj, ne0Var2, (byte) 0), ne0Var);
                return b4 == bi0Var ? b4 : t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Object e1 = ((xq4) ct3Var).e1(new kw2((yg0) obj, ne0Var2, (byte) 1), ne0Var);
                return e1 == bi0Var ? e1 : t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                Object b5 = jy6.b(ct3Var, new xn2((xo4) obj, ne0Var2, b2), ne0Var);
                return b5 == bi0Var ? b5 : t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                Object b6 = jy6.b(ct3Var, new e8(new ql0(1, (lt4) obj, lt4.class, "tryShowContextMenu", "tryShowContextMenu-k-4lQ0M(J)V", 0, (byte) 29), ne0Var2, (byte) 3), ne0Var);
                if (b6 != bi0Var) {
                    b6 = t45Var;
                }
                return b6 == bi0Var ? b6 : t45Var;
            case 5:
                tu4 tu4Var = (tu4) obj;
                h77 h77Var = tu4Var.z;
                ru4 ru4Var = tu4Var.y;
                xq4 xq4Var = (xq4) ct3Var;
                xq4Var.getClass();
                Object b7 = jy6.b(ct3Var, new xn2(new a9(x92.X(xq4Var).O), h77Var, ru4Var, null), ne0Var);
                if (b7 != bi0Var) {
                    b7 = t45Var;
                }
                return b7 == bi0Var ? b7 : t45Var;
            default:
                Object o = n63.o(new ib(ct3Var, (cu4) obj, ne0Var2, (byte) 9), ne0Var);
                if (o != bi0Var) {
                    o = t45Var;
                }
                return o == bi0Var ? o : t45Var;
        }
    }
}
