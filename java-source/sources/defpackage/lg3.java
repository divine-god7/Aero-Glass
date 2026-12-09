package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lg3 implements PointerInputEventHandler {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ w83 b;
    public final /* synthetic */ w83 c;
    public final /* synthetic */ w83 d;
    public final /* synthetic */ Object e;

    public lg3(w83 w83Var, w83 w83Var2, w83 w83Var3, w83 w83Var4) {
        this.b = w83Var;
        this.c = w83Var2;
        this.d = w83Var3;
        this.e = w83Var4;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        byte b = this.a;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        Object obj = this.e;
        switch (b) {
            case u42.s /* 0 */:
                Object d = gs4.d(ct3Var, null, null, null, new ne(this.b, this.c, this.d, (w83) obj, (byte) 15), ne0Var, 7);
                return d == bi0Var ? d : t45Var;
            default:
                Object d2 = gs4.d(ct3Var, null, new h80(this.c, this.d, (byte) 12), null, ((dy4) obj).a ? new he4(this.b, (byte) 13) : null, ne0Var, 5);
                return d2 == bi0Var ? d2 : t45Var;
        }
    }

    public lg3(dy4 dy4Var, w83 w83Var, w83 w83Var2, w83 w83Var3) {
        this.e = dy4Var;
        this.b = w83Var;
        this.c = w83Var2;
        this.d = w83Var3;
    }
}
