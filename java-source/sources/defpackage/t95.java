package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class t95 implements PointerInputEventHandler {
    public final /* synthetic */ pm3 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ bg1 d;
    public final /* synthetic */ x41 e;

    public t95(float f, int i, x41 x41Var, bg1 bg1Var, pm3 pm3Var) {
        this.a = pm3Var;
        this.b = f;
        this.c = i;
        this.d = bg1Var;
        this.e = x41Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        final pm3 pm3Var = this.a;
        pv2 pv2Var = new pv2(pm3Var, (byte) 1);
        final float f = this.b;
        final int i = this.c;
        final x41 x41Var = this.e;
        final bg1 bg1Var = this.d;
        Object i2 = rz0.i(ct3Var, pv2Var, new zf1() { // from class: s95
            @Override // defpackage.zf1
            public final Object a() {
                pm3 pm3Var2 = pm3Var;
                if (Math.abs(pm3Var2.h()) >= f) {
                    float h = pm3Var2.h();
                    int i3 = i;
                    bg1Var.k(Integer.valueOf(b33.y(h < 0.0f ? i3 + 1 : i3 - 1, 0, x41Var.size() - 1)));
                }
                return t45.a;
            }
        }, null, new qx4(pm3Var, (byte) 4), ne0Var, 4);
        return i2 == bi0.o ? i2 : t45.a;
    }
}
