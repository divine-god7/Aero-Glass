package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class rl implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ Object q;

    public /* synthetic */ rl(Object obj, boolean z, byte b) {
        this.o = b;
        this.q = obj;
        this.p = z;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        List list;
        z8 z8Var;
        byte b = this.o;
        t45 t45Var = t45.a;
        boolean z = this.p;
        Object obj2 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                qm3 qm3Var = (qm3) obj2;
                b92 b92Var = (b92) obj;
                if (!z) {
                    qm3Var.i((int) (b92Var.a >> 32));
                }
                return t45Var;
            case 1:
                ru0 ru0Var = (ru0) obj2;
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                h01.Q(h01Var, z ? ou0.b : ou0.a, 0L, 0L, 0.0f, null, 0, 126);
                if (ru0Var != null && (list = ru0Var.b.a) != null && (z8Var = (z8) v70.C0(list)) != null) {
                    ou0.f(h01Var, z8Var);
                    h01.Q(h01Var, z ? ou0.d : ou0.c, 0L, 0L, 0.0f, null, 0, 126);
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                r12 r12Var = (r12) obj2;
                h01 h01Var2 = (h01) obj;
                h01Var2.getClass();
                qt2 b2 = r12Var.b();
                if (b2 != null) {
                    qt2 qt2Var = (qt2) r12Var.f.getValue();
                    boolean z2 = this.p;
                    if (qt2Var == null) {
                        or4.o(h01Var2, b2, r12Var.c(), 1.0f, z2);
                    } else {
                        or4.o(h01Var2, qt2Var, qt2Var.c.a(r12Var.e.h()), 1.0f, z2);
                        float h = r12Var.g.h();
                        if (((Boolean) r12Var.h.getValue()).booleanValue()) {
                            or4.o(h01Var2, b2, r12Var.c(), h, z2);
                        } else {
                            b40 i = h01Var2.L().i();
                            i.r(o35.i(0L, h01Var2.d()), x92.g());
                            or4.o(h01Var2, b2, r12Var.c(), 1.0f, z2);
                            long d = h01Var2.d();
                            float D = h01Var2.D(96.0f);
                            float hypot = (((float) Math.hypot(Float.intBitsToFloat((int) (d >> 32)) / 2.0f, Float.intBitsToFloat((int) (4294967295L & d)) / 2.0f)) + D) * h;
                            if (hypot < 1.0f) {
                                hypot = 1.0f;
                            }
                            float x = b33.x((hypot - D) / hypot, 0.0f, 1.0f);
                            Float valueOf = Float.valueOf(0.0f);
                            long j = b80.b;
                            h01.G(h01Var2, o63.t(new dm3[]{new dm3(valueOf, new b80(j)), new dm3(Float.valueOf(x), new b80(j)), new dm3(Float.valueOf(1.0f), new b80(b80.k))}, d7.v(d), hypot, 8), 0L, 0L, 0.0f, null, 6, 62);
                            i.l();
                        }
                    }
                }
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.j(hb4Var, 3);
                eb4.k(hb4Var, z);
                eb4.c(hb4Var, null, new by1((w83) obj2, (byte) 9));
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                View view = (View) obj2;
                ((ex0) obj).getClass();
                Context context = view.getContext();
                Activity activity = context instanceof Activity ? (Activity) context : null;
                Window window = activity != null ? activity.getWindow() : null;
                m04 m04Var = window != null ? new m04(window, view) : null;
                Boolean valueOf2 = m04Var != null ? Boolean.valueOf(((tn4) m04Var.p).d()) : null;
                if (m04Var != null) {
                    ((tn4) m04Var.p).h(z);
                }
                return new d72(m04Var, valueOf2, (byte) 3);
            default:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.I(Float.intBitsToFloat((int) (t24Var.F >> 32)) * ((pm3) obj2).h() * (z ? -1 : 1));
                return t45Var;
        }
    }

    public /* synthetic */ rl(boolean z, w83 w83Var, byte b) {
        this.o = b;
        this.p = z;
        this.q = w83Var;
    }
}
