package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class hb6 implements q06, y11, k04, ks5 {
    public static final /* synthetic */ hb6 p = new hb6(0);
    public static final /* synthetic */ hb6 q = new hb6(1);
    public static final /* synthetic */ hb6 r = new hb6(2);
    public static final /* synthetic */ hb6 s = new hb6(4);
    public final /* synthetic */ byte o;

    public /* synthetic */ hb6(byte b) {
        this.o = b;
    }

    @Override // defpackage.y11
    public x11 a(Context context, String str, w11 w11Var) {
        x11 x11Var = new x11();
        int b = w11Var.b(context, str);
        x11Var.a = b;
        if (b != 0) {
            x11Var.c = -1;
            return x11Var;
        }
        int a = w11Var.a(context, str, true);
        x11Var.b = a;
        if (a != 0) {
            x11Var.c = 1;
        }
        return x11Var;
    }

    @Override // defpackage.k04
    public /* synthetic */ void accept(Object obj, Object obj2) {
        int i = ju6.j;
    }

    @Override // defpackage.q06
    public Object zza() {
        switch (this.o) {
            case u42.s /* 0 */:
                List list = xc6.a;
                return (Boolean) wv5.a.get();
            case 1:
                List list2 = xc6.a;
                return (Boolean) sv5.a.get();
            default:
                return new Boolean(((Boolean) iv5.a.get()).booleanValue());
        }
    }
}
