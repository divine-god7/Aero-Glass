package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class oi5 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ y4 p;
    public final /* synthetic */ jk5 q;

    public /* synthetic */ oi5(y4 y4Var, jk5 jk5Var, byte b) {
        this.o = b;
        this.p = y4Var;
        this.q = jk5Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        jk5 jk5Var = this.q;
        y4 y4Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                Map singletonMap = Collections.singletonMap("source", "settings");
                singletonMap.getClass();
                y4Var.a(new c5("features_restore", singletonMap));
                kp0.M(x92.D(jk5Var), null, new zj5(jk5Var, null, (byte) 1), 3);
                break;
            default:
                Map singletonMap2 = Collections.singletonMap("action", "add");
                singletonMap2.getClass();
                y4Var.a(new c5("page_edit", singletonMap2));
                jk5Var.Y(new hc5((byte) 13));
                break;
        }
        return t45Var;
    }
}
