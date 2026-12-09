package defpackage;

import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class up2 implements zq2 {
    public final /* synthetic */ byte o = 0;
    public final Object p;
    public final Object q;

    public up2(Object obj) {
        this.p = obj;
        r60 r60Var = r60.c;
        Class<?> cls = obj.getClass();
        p60 p60Var = (p60) r60Var.a.get(cls);
        this.q = p60Var == null ? r60Var.a(cls, null) : p60Var;
    }

    @Override // defpackage.zq2
    public final void l(br2 br2Var, qq2 qq2Var) {
        byte b = this.o;
        Object obj = this.p;
        Object obj2 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                if (qq2Var == qq2.ON_START) {
                    ((er2) obj).f(this);
                    ((f44) obj2).D();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((p60) obj2).a;
                p60.a((List) hashMap.get(qq2Var), br2Var, qq2Var, obj);
                p60.a((List) hashMap.get(qq2.ON_ANY), br2Var, qq2Var, obj);
                break;
        }
    }

    public up2(er2 er2Var, f44 f44Var) {
        this.p = er2Var;
        this.q = f44Var;
    }
}
