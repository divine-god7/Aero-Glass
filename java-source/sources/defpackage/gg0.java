package defpackage;

import java.util.Collections;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class gg0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ y4 p;

    public /* synthetic */ gg0(y4 y4Var, byte b) {
        this.o = b;
        this.p = y4Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        y4 y4Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                sg0 sg0Var = (sg0) obj;
                sg0Var.getClass();
                String lowerCase = sg0Var.name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                Map singletonMap = Collections.singletonMap("page", lowerCase);
                singletonMap.getClass();
                y4Var.a(new c5("control_page", singletonMap));
                break;
            default:
                ue4 ue4Var = (ue4) obj;
                ue4Var.getClass();
                Map singletonMap2 = Collections.singletonMap("action", ue4Var.o);
                singletonMap2.getClass();
                y4Var.a(new c5("setup_gesture", singletonMap2));
                break;
        }
        return t45Var;
    }
}
