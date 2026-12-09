package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r57 {
    public final /* synthetic */ byte a;
    public final Object b;

    public r57(Context context, i57 i57Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                j20 j20Var = j20.e;
                i25.b(context);
                g25 c = i25.a().c(j20Var);
                if (j20.d.contains(new b41("json"))) {
                    new zl2(new gu6(c, (byte) 2));
                }
                this.b = new zl2(new gu6(c, (byte) 3));
                break;
            default:
                ArrayList arrayList = new ArrayList();
                this.b = arrayList;
                arrayList.add(new r57(context, i57Var, (byte) 1));
                break;
        }
    }

    public final void a(h77 h77Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case u42.s /* 0 */:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((r57) obj2).a(h77Var);
                }
                break;
            default:
                ((h25) ((zl2) obj).get()).a(h77Var.b ? new mu(h77Var.k(), jv3.o) : new mu(h77Var.k(), jv3.p), new g24((byte) 12));
                break;
        }
    }
}
