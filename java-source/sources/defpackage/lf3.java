package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lf3 implements PointerInputEventHandler {
    public final /* synthetic */ yf3 a;
    public final /* synthetic */ ym4 b;
    public final /* synthetic */ w83 c;
    public final /* synthetic */ float d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ve4 g;
    public final /* synthetic */ w83 h;
    public final /* synthetic */ w83 i;
    public final /* synthetic */ ai1 j;
    public final /* synthetic */ ai0 k;
    public final /* synthetic */ xe4 l;

    public lf3(yf3 yf3Var, ym4 ym4Var, w83 w83Var, float f, boolean z, List list, ve4 ve4Var, w83 w83Var2, w83 w83Var3, ai1 ai1Var, ai0 ai0Var, xe4 xe4Var) {
        this.a = yf3Var;
        this.b = ym4Var;
        this.c = w83Var;
        this.d = f;
        this.e = z;
        this.f = list;
        this.g = ve4Var;
        this.h = w83Var2;
        this.i = w83Var3;
        this.j = ai1Var;
        this.k = ai0Var;
        this.l = xe4Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        yf3 yf3Var = this.a;
        int ordinal = yf3Var.ordinal();
        bi0 bi0Var = bi0.o;
        if (ordinal == 0) {
            Object d = gs4.d(ct3Var, null, null, null, new cy2(this.b, yf3Var, this.c, (byte) 6), ne0Var, 7);
            if (d == bi0Var) {
                return d;
            }
        } else if (ordinal == 2) {
            final bz3 bz3Var = new bz3();
            wf0 wf0Var = new wf0(bz3Var, (byte) 3);
            final float f = this.d;
            final ym4 ym4Var = this.b;
            final boolean z = this.e;
            final List list = this.f;
            final ve4 ve4Var = this.g;
            final w83 w83Var = this.h;
            final w83 w83Var2 = this.i;
            Object i = rz0.i(ct3Var, wf0Var, new zf1() { // from class: jf3
                @Override // defpackage.zf1
                public final Object a() {
                    bz3 bz3Var2 = bz3.this;
                    if (Math.abs(bz3Var2.o) > f) {
                        ym4 ym4Var2 = ym4Var;
                        if (((ff4) ym4Var2.q.getValue()) == null) {
                            float f2 = bz3Var2.o;
                            boolean z2 = false;
                            if (!z ? f2 < 0.0f : f2 > 0.0f) {
                                z2 = true;
                            }
                            jp jpVar = rf3.a;
                            ef4 ef4Var = (ef4) w83Var.getValue();
                            List list2 = list;
                            ef4 ef4Var2 = (ef4) list2.get((list2.size() + (list2.indexOf(ef4Var) + (z2 ? 1 : -1))) % list2.size());
                            ym4Var2.h.i(z2 ? 1.0f : -1.0f);
                            ve4Var.a();
                            ((bg1) w83Var2.getValue()).k(ef4Var2);
                        }
                    }
                    return t45.a;
                }
            }, null, new kz0(bz3Var, (byte) 4), ne0Var, 4);
            if (i == bi0Var) {
                return i;
            }
        } else if (ordinal == 4) {
            final bz3 bz3Var2 = new bz3();
            bz3Var2.o = -1.0f;
            bz3 bz3Var3 = new bz3();
            ym4 ym4Var2 = this.b;
            lo loVar = new lo((byte) 5, ct3Var, bz3Var2, ym4Var2, bz3Var3, this.e);
            final byte b = 0;
            final ai1 ai1Var = this.j;
            final ai0 ai0Var = this.k;
            zf1 zf1Var = new zf1() { // from class: kf3
                @Override // defpackage.zf1
                public final Object a() {
                    byte b2 = b;
                    t45 t45Var = t45.a;
                    ai0 ai0Var2 = ai0Var;
                    ai1 ai1Var2 = ai1Var;
                    bz3 bz3Var4 = bz3Var2;
                    switch (b2) {
                        case u42.s /* 0 */:
                            float f2 = bz3Var4.o;
                            if (f2 >= 0.0f) {
                                ai1Var2.a(f2, ai0Var2);
                            }
                            bz3Var4.o = -1.0f;
                            break;
                        default:
                            float f3 = bz3Var4.o;
                            if (f3 >= 0.0f) {
                                ai1Var2.a(f3, ai0Var2);
                            }
                            bz3Var4.o = -1.0f;
                            break;
                    }
                    return t45Var;
                }
            };
            final byte b2 = 1;
            Object j = rz0.j(ct3Var, loVar, zf1Var, new zf1() { // from class: kf3
                @Override // defpackage.zf1
                public final Object a() {
                    byte b22 = b2;
                    t45 t45Var = t45.a;
                    ai0 ai0Var2 = ai0Var;
                    ai1 ai1Var2 = ai1Var;
                    bz3 bz3Var4 = bz3Var2;
                    switch (b22) {
                        case u42.s /* 0 */:
                            float f2 = bz3Var4.o;
                            if (f2 >= 0.0f) {
                                ai1Var2.a(f2, ai0Var2);
                            }
                            bz3Var4.o = -1.0f;
                            break;
                        default:
                            float f3 = bz3Var4.o;
                            if (f3 >= 0.0f) {
                                ai1Var2.a(f3, ai0Var2);
                            }
                            bz3Var4.o = -1.0f;
                            break;
                    }
                    return t45Var;
                }
            }, new b(bz3Var2, bz3Var3, ym4Var2, this.l, (byte) 20), ne0Var);
            if (j == bi0Var) {
                return j;
            }
        }
        return t45.a;
    }
}
