package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cq1 implements PointerInputEventHandler {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ bg1 b;
    public final /* synthetic */ zf1 c;
    public final /* synthetic */ pg1 d;

    public cq1(boolean z, bg1 bg1Var, zf1 zf1Var, pg1 pg1Var) {
        this.a = z;
        this.b = bg1Var;
        this.c = zf1Var;
        this.d = pg1Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(final ct3 ct3Var, ne0 ne0Var) {
        bi0 bi0Var = bi0.o;
        final pg1 pg1Var = this.d;
        boolean z = this.a;
        bg1 bg1Var = this.b;
        zf1 zf1Var = this.c;
        if (z) {
            final byte b = 0;
            Object h = rz0.h(ct3Var, bg1Var, zf1Var, zf1Var, new pg1() { // from class: bq1
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    byte b2 = b;
                    t45 t45Var = t45.a;
                    ct3 ct3Var2 = ct3Var;
                    pg1 pg1Var2 = pg1Var;
                    xs3 xs3Var = (xs3) obj;
                    Float f = (Float) obj2;
                    switch (b2) {
                        case u42.s /* 0 */:
                            f.floatValue();
                            xs3Var.getClass();
                            xs3Var.a();
                            pg1Var2.f(f, Float.valueOf((int) (((xq4) ct3Var2).M >> 32)));
                            break;
                        default:
                            float floatValue = f.floatValue();
                            xs3Var.getClass();
                            xs3Var.a();
                            pg1Var2.f(Float.valueOf(-floatValue), Float.valueOf((int) (((xq4) ct3Var2).M & 4294967295L)));
                            break;
                    }
                    return t45Var;
                }
            }, ne0Var);
            if (h == bi0Var) {
                return h;
            }
        } else {
            final byte b2 = 1;
            Object j = rz0.j(ct3Var, bg1Var, zf1Var, zf1Var, new pg1() { // from class: bq1
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    byte b22 = b2;
                    t45 t45Var = t45.a;
                    ct3 ct3Var2 = ct3Var;
                    pg1 pg1Var2 = pg1Var;
                    xs3 xs3Var = (xs3) obj;
                    Float f = (Float) obj2;
                    switch (b22) {
                        case u42.s /* 0 */:
                            f.floatValue();
                            xs3Var.getClass();
                            xs3Var.a();
                            pg1Var2.f(f, Float.valueOf((int) (((xq4) ct3Var2).M >> 32)));
                            break;
                        default:
                            float floatValue = f.floatValue();
                            xs3Var.getClass();
                            xs3Var.a();
                            pg1Var2.f(Float.valueOf(-floatValue), Float.valueOf((int) (((xq4) ct3Var2).M & 4294967295L)));
                            break;
                    }
                    return t45Var;
                }
            }, ne0Var);
            if (j == bi0Var) {
                return j;
            }
        }
        return t45.a;
    }
}
