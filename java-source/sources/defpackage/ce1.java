package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ce1 implements qd0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ce1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.qd0
    public final void accept(Object obj) {
        switch (this.a) {
            case u42.s /* 0 */:
                de1 de1Var = (de1) obj;
                if (de1Var == null) {
                    de1Var = new de1(-3);
                }
                ((q72) this.b).B(de1Var);
                return;
            default:
                de1 de1Var2 = (de1) obj;
                synchronized (ee1.c) {
                    try {
                        gh4 gh4Var = ee1.d;
                        ArrayList arrayList = (ArrayList) gh4Var.get((String) this.b);
                        if (arrayList == null) {
                            return;
                        }
                        gh4Var.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((qd0) arrayList.get(i)).accept(de1Var2);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
