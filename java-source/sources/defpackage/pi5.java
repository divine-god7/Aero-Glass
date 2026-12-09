package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class pi5 implements zf1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ y4 p;
    public final /* synthetic */ zf1 q;
    public final /* synthetic */ w83 r;

    public /* synthetic */ pi5(y4 y4Var, zf1 zf1Var, w83 w83Var) {
        this.p = y4Var;
        this.q = zf1Var;
        this.r = w83Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.r;
        zf1 zf1Var = this.q;
        y4 y4Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                zf1Var.a();
                tj5.n(y4Var, w83Var, i74.s);
                break;
            default:
                Map singletonMap = Collections.singletonMap("action", "widgets");
                singletonMap.getClass();
                y4Var.a(new c5("edit_menu", singletonMap));
                w83Var.setValue(null);
                zf1Var.a();
                break;
        }
        return t45Var;
    }

    public /* synthetic */ pi5(zf1 zf1Var, y4 y4Var, w83 w83Var) {
        this.q = zf1Var;
        this.p = y4Var;
        this.r = w83Var;
    }
}
