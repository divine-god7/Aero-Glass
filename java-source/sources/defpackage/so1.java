package defpackage;

import android.content.Context;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class so1 implements dx0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ so1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // defpackage.dx0
    public final void a() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case u42.s /* 0 */:
                ((Context) obj3).unregisterReceiver((ro1) obj2);
                ((zf1) obj).a();
                break;
            case 1:
                ((br2) obj3).h().f((xq2) obj2);
                cr2 cr2Var = (cr2) ((ez3) obj).o;
                if (cr2Var != null) {
                    cr2Var.a();
                    break;
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((br2) obj3).h().f((xq2) obj2);
                kr2 kr2Var = (kr2) ((ez3) obj).o;
                if (kr2Var != null) {
                    kr2Var.a();
                    break;
                }
                break;
            default:
                u54 u54Var = (u54) obj3;
                z54 z54Var = (z54) obj;
                if (u54Var.p.k(obj2) == z54Var) {
                    Map map = u54Var.o;
                    Map e = z54Var.e();
                    if (!e.isEmpty()) {
                        map.put(obj2, e);
                        break;
                    } else {
                        map.remove(obj2);
                        break;
                    }
                }
                break;
        }
    }
}
