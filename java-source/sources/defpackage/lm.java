package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lm implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ lm(Object obj, Object obj2, Object obj3, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj = this.r;
        Object obj2 = this.q;
        Object obj3 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                float[] fArr = qm.a;
                ((pg1) obj3).f((bk) obj2, (vy3) ((w83) obj).getValue());
                break;
            case 1:
                ((bg1) obj3).k(((String) obj2) + "/" + ((String) obj));
                break;
            default:
                Map singletonMap = Collections.singletonMap("action", "opened");
                singletonMap.getClass();
                ((y4) obj3).a(new c5("tip_search", singletonMap));
                vy4 vy4Var = (vy4) obj;
                ((qg1) obj2).e(vy4Var.b, vy4Var.a, null);
                break;
        }
        return t45Var;
    }
}
