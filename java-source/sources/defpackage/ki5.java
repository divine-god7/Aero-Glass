package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ki5 implements PointerInputEventHandler {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ zf1 b;
    public final /* synthetic */ bg1 c;
    public final /* synthetic */ zf1 d;
    public final /* synthetic */ zf1 e;

    public ki5(boolean z, zf1 zf1Var, bg1 bg1Var, zf1 zf1Var2, zf1 zf1Var3) {
        this.a = z;
        this.b = zf1Var;
        this.c = bg1Var;
        this.d = zf1Var2;
        this.e = zf1Var3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        Object d = gs4.d(ct3Var, this.a ? new eg3(this.b, (byte) 16) : null, new le4(this.c, this.d, (byte) 21), null, new eg3(this.e, (byte) 17), ne0Var, 4);
        return d == bi0.o ? d : t45.a;
    }
}
