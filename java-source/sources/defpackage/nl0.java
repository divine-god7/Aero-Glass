package defpackage;

import com.siddastic.launcher.overlay.OverlayService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class nl0 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ nl0(int i, Object obj, byte b) {
        this.o = b;
        this.p = i;
        this.q = obj;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.p;
        Object obj = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((rd4) obj).p(i);
                return t45Var;
            case 1:
                return Integer.valueOf(b33.y((int) ru3.B(i, 70.0f, ((fu0) obj).a(), 1300.0f), 0, eu0.s.size() - 1));
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                bj3 bj3Var = (bj3) obj;
                aj3 aj3Var = OverlayService.R;
                if (i > 0) {
                    bj3Var.a = true;
                }
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return Integer.valueOf(((qv4) ((eh1) obj).e).b.d(i));
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return Integer.valueOf(i + (((sg1) obj) != null ? 1 : 0));
            default:
                return Float.valueOf(b33.x((((tl3) obj).d.c.h() + r5.d.b.h()) - (i - 1), 0.0f, 1.0f));
        }
    }

    public /* synthetic */ nl0(Object obj, int i, byte b) {
        this.o = b;
        this.q = obj;
        this.p = i;
    }
}
