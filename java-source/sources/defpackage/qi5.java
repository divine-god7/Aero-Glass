package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qi5 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ y4 p;
    public final /* synthetic */ Context q;

    public /* synthetic */ qi5(y4 y4Var, Context context, byte b) {
        this.o = b;
        this.p = y4Var;
        this.q = context;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        Context context = this.q;
        y4 y4Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                Map singletonMap = Collections.singletonMap("source", "app_icons");
                singletonMap.getClass();
                y4Var.a(new c5("icon_packs_get", singletonMap));
                o26.e(context);
                break;
            default:
                Map singletonMap2 = Collections.singletonMap("source", "icon_packs");
                singletonMap2.getClass();
                y4Var.a(new c5("icon_packs_get", singletonMap2));
                o26.e(context);
                break;
        }
        return t45Var;
    }
}
