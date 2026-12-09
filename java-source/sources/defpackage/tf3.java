package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class tf3 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ y4 p;
    public final /* synthetic */ zf1 q;

    public /* synthetic */ tf3(y4 y4Var, zf1 zf1Var, byte b) {
        this.o = b;
        this.p = y4Var;
        this.q = zf1Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        zf1 zf1Var = this.q;
        y4 y4Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                Map singletonMap = Collections.singletonMap("action", "not_now");
                singletonMap.getClass();
                y4Var.a(new c5("setup_home", singletonMap));
                zf1Var.a();
                break;
            case 1:
                Map singletonMap2 = Collections.singletonMap("action", "later");
                singletonMap2.getClass();
                y4Var.a(new c5("setup_island", singletonMap2));
                zf1Var.a();
                break;
            default:
                y4Var.a(new c5("today_add_widget"));
                zf1Var.a();
                break;
        }
        return t45Var;
    }
}
