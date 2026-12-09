package defpackage;

import com.siddastic.launcher.overlay.OverlayService;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ww1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ y4 p;
    public final /* synthetic */ w83 q;

    public /* synthetic */ ww1(y4 y4Var, w83 w83Var, byte b) {
        this.o = b;
        this.p = y4Var;
        this.q = w83Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.q;
        y4 y4Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                aj3 aj3Var = OverlayService.R;
                if (aj3.b()) {
                    Map singletonMap = Collections.singletonMap("source", "settings");
                    singletonMap.getClass();
                    y4Var.a(new c5("overlays_pause", singletonMap));
                    w83Var.setValue(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                Map singletonMap2 = Collections.singletonMap("action", "not_now");
                singletonMap2.getClass();
                y4Var.a(new c5("icon_pack_offer", singletonMap2));
                w83Var.setValue(null);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                w83Var.setValue(Boolean.FALSE);
                Map singletonMap3 = Collections.singletonMap("action", "declined");
                singletonMap3.getClass();
                y4Var.a(new c5("overlays_disclosure", singletonMap3));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                w83Var.setValue(Boolean.FALSE);
                Map singletonMap4 = Collections.singletonMap("action", "declined");
                singletonMap4.getClass();
                y4Var.a(new c5("overlays_disclosure", singletonMap4));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                tj5.q(y4Var, w83Var, i74.p);
                break;
            default:
                Map singletonMap5 = Collections.singletonMap("action", "dismissed");
                singletonMap5.getClass();
                y4Var.a(new c5("edit_menu", singletonMap5));
                w83Var.setValue(null);
                break;
        }
        return t45Var;
    }
}
