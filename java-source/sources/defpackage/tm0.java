package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tm0 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bg1 b;
    public final /* synthetic */ w83 c;

    public /* synthetic */ tm0(bg1 bg1Var, w83 w83Var, byte b) {
        this.a = b;
        this.b = bg1Var;
        this.c = w83Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        Object f;
        byte b = this.a;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        w83 w83Var = this.c;
        bg1 bg1Var = this.b;
        switch (b) {
            case u42.s /* 0 */:
                Object d = gs4.d(ct3Var, null, null, null, new g80(bg1Var, w83Var, (byte) 1), ne0Var, 7);
                return d == bi0Var ? d : t45Var;
            case 1:
                f = rz0.f(ct3Var, new cu0((byte) 23), new uv0((byte) 9), new uv0((byte) 10), new um0(bg1Var, w83Var, (byte) 0), ne0Var);
                return f == bi0Var ? f : t45Var;
            default:
                Object d2 = gs4.d(ct3Var, null, null, null, new g80(bg1Var, w83Var, (byte) 3), ne0Var, 7);
                return d2 == bi0Var ? d2 : t45Var;
        }
    }
}
