package defpackage;

import com.siddastic.launcher.overlay.OverlayService;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ui3 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ OverlayService p;

    public /* synthetic */ ui3(OverlayService overlayService, byte b) {
        this.o = b;
        this.p = overlayService;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        b95 b95Var = b95.o;
        t45 t45Var = t45.a;
        OverlayService overlayService = this.p;
        switch (b) {
            case u42.s /* 0 */:
                aj3 aj3Var = OverlayService.R;
                ((ex0) obj).getClass();
                return new dj3(overlayService, (byte) 1);
            case 1:
                aj3 aj3Var2 = OverlayService.R;
                ((ex0) obj).getClass();
                return new dj3(overlayService, (byte) 0);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                float floatValue = ((Float) obj).floatValue();
                aj3 aj3Var3 = OverlayService.R;
                overlayService.g().l(floatValue, b95Var);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                aj3 aj3Var4 = OverlayService.R;
                overlayService.Q.setValue(bool);
                LinkedHashSet linkedHashSet = overlayService.g().n;
                if (booleanValue) {
                    linkedHashSet.add(b95Var);
                } else {
                    linkedHashSet.remove(b95Var);
                }
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                a95 a95Var = (a95) obj;
                aj3 aj3Var5 = OverlayService.R;
                a95Var.getClass();
                y4 y4Var = overlayService.x;
                if (y4Var != null) {
                    y4Var.a(t85.c(a95Var));
                    return t45Var;
                }
                x92.g0("analytics");
                throw null;
            case 5:
                zw zwVar = (zw) obj;
                aj3 aj3Var6 = OverlayService.R;
                zwVar.getClass();
                overlayService.E.setValue(zwVar);
                return t45Var;
            default:
                aj3 aj3Var7 = OverlayService.R;
                overlayService.g().c(w85.r);
                return t45Var;
        }
    }
}
