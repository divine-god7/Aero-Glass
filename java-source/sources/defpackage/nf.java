package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nf implements i33 {
    public final zf a;
    public boolean b;

    public nf(zf zfVar) {
        this.a = zfVar;
    }

    @Override // defpackage.i33
    public final int a(q92 q92Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int g = ((d33) list.get(0)).g(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int g2 = ((d33) list.get(i2)).g(i);
                if (g2 > g) {
                    g = g2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return g;
    }

    @Override // defpackage.i33
    public final int b(q92 q92Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int g0 = ((d33) list.get(0)).g0(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int g02 = ((d33) list.get(i2)).g0(i);
                if (g02 > g0) {
                    g0 = g02;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return g0;
    }

    @Override // defpackage.i33
    public final j33 c(k33 k33Var, List list, long j) {
        tm3 tm3Var = this.a.b;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            ar3 e = ((d33) list.get(i3)).e(j);
            i = Math.max(i, e.o);
            i2 = Math.max(i2, e.p);
            arrayList.add(e);
        }
        if (k33Var.v()) {
            this.b = true;
            tm3Var.setValue(new b92((i2 & 4294967295L) | (i << 32)));
        } else if (!this.b) {
            tm3Var.setValue(new b92((i2 & 4294967295L) | (i << 32)));
        }
        return k33Var.z0(i, i2, t31.o, new ye(arrayList, (byte) 1));
    }

    @Override // defpackage.i33
    public final int d(q92 q92Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int j0 = ((d33) list.get(0)).j0(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int j02 = ((d33) list.get(i2)).j0(i);
                if (j02 > j0) {
                    j0 = j02;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return j0;
    }

    @Override // defpackage.i33
    public final int e(q92 q92Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int V = ((d33) list.get(0)).V(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int V2 = ((d33) list.get(i2)).V(i);
                if (V2 > V) {
                    V = V2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return V;
    }
}
