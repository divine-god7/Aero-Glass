package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wh5 implements PointerInputEventHandler {
    public final /* synthetic */ bg1 a;
    public final /* synthetic */ tl3 b;
    public final /* synthetic */ boolean c;

    public wh5(bg1 bg1Var, tl3 tl3Var, boolean z) {
        this.a = bg1Var;
        this.b = tl3Var;
        this.c = z;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        Object b;
        bg1 bg1Var = this.a;
        b = r47.b(ct3Var, li3.p, new ku2((byte) 22), bg1Var, new hi(bg1Var, (byte) 16), new rz4(this.b, this.c, (byte) 8), ne0Var);
        return b == bi0.o ? b : t45.a;
    }
}
