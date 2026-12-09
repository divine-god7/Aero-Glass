package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kw implements dx0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kw(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.dx0
    public final void a() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case u42.s /* 0 */:
                fw fwVar = (fw) obj2;
                gb0 gb0Var = (gb0) obj;
                if (fwVar.a == null) {
                    if (fwVar.b == null) {
                        kp.w("Unreachable");
                        break;
                    } else {
                        ew ewVar = gb0Var.a;
                        ArrayList arrayList = (ArrayList) ewVar.b;
                        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ewVar.c;
                        Iterator it = copyOnWriteArrayList.iterator();
                        it.getClass();
                        while (it.hasNext()) {
                            yk2.n((AutoCloseable) it.next());
                        }
                        copyOnWriteArrayList.clear();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj3 = arrayList.get(i);
                            i++;
                            ((cd3) obj3).e();
                        }
                        arrayList.clear();
                        break;
                    }
                } else {
                    gb0Var.b.e();
                    break;
                }
            case 1:
                ((fp2) obj2).q.k(obj);
                break;
            default:
                lf5 lf5Var = (lf5) obj2;
                View view = (View) obj;
                int i2 = lf5Var.u - 1;
                lf5Var.u = i2;
                if (i2 == 0) {
                    int i3 = v75.a;
                    q75.b(view, null);
                    me5.a(view, null);
                    view.removeOnAttachStateChangeListener(lf5Var.v);
                    break;
                }
                break;
        }
    }
}
