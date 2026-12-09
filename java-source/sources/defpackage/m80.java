package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class m80 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w83 b;
    public final /* synthetic */ w83 c;

    public /* synthetic */ m80(w83 w83Var, w83 w83Var2, byte b) {
        this.a = b;
        this.b = w83Var;
        this.c = w83Var2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        Object f;
        byte b = this.a;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        w83 w83Var = this.c;
        w83 w83Var2 = this.b;
        switch (b) {
            case u42.s /* 0 */:
                f = rz0.f(ct3Var, new cu0((byte) 23), new uv0((byte) 9), new uv0((byte) 10), new kk3(w83Var2, w83Var, (byte) 10), ne0Var);
                return f == bi0Var ? f : t45Var;
            default:
                Object d = gs4.d(ct3Var, null, null, null, new h80(w83Var2, w83Var, (byte) 1), ne0Var, 7);
                return d == bi0Var ? d : t45Var;
        }
    }
}
