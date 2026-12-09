package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ef implements i33 {
    public final mf a;
    public ar3[] b;
    public ar3[] c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final df h = new df(this, (byte) 1);
    public final df i = new df(this, (byte) 0);

    public ef(mf mfVar) {
        this.a = mfVar;
    }

    @Override // defpackage.i33
    public final int a(q92 q92Var, List list, int i) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((d33) list.get(0)).g(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((d33) list.get(i2)).g(i));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.i33
    public final int b(q92 q92Var, List list, int i) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((d33) list.get(0)).g0(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((d33) list.get(i2)).g0(i));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.i33
    public final j33 c(k33 k33Var, List list, long j) {
        dm3 dm3Var;
        int size = list.size();
        ar3[] ar3VarArr = new ar3[size];
        List list2 = list;
        int size2 = list2.size();
        long j2 = 0;
        for (int i = 0; i < size2; i++) {
            d33 d33Var = (d33) list.get(i);
            Object k = d33Var.k();
            hf hfVar = k instanceof hf ? (hf) k : null;
            if (hfVar != null && ((Boolean) hfVar.a.getValue()).booleanValue()) {
                ar3VarArr[i] = d33Var.e(j);
                j2 = (r9.p & 4294967295L) | (r9.o << 32);
            }
        }
        int size3 = list2.size();
        for (int i2 = 0; i2 < size3; i2++) {
            d33 d33Var2 = (d33) list.get(i2);
            if (ar3VarArr[i2] == null) {
                ar3VarArr[i2] = d33Var2.e(j);
            }
        }
        if (k33Var.v()) {
            dm3Var = new dm3(Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) (j2 & 4294967295L)));
        } else {
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                ar3 ar3Var = ar3VarArr[i5];
                if (ar3Var != null) {
                    Object k2 = ((d33) list.get(i5)).k();
                    hf hfVar2 = k2 instanceof hf ? (hf) k2 : null;
                    if (hfVar2 == null || !((Boolean) hfVar2.b.getValue()).booleanValue()) {
                        int i6 = ar3Var.o;
                        if (i6 > i3) {
                            i3 = i6;
                        }
                        int i7 = ar3Var.p;
                        if (i7 > i4) {
                            i4 = i7;
                        }
                    }
                }
            }
            dm3Var = new dm3(Integer.valueOf(i3), Integer.valueOf(i4));
        }
        int intValue = ((Number) dm3Var.o).intValue();
        int intValue2 = ((Number) dm3Var.p).intValue();
        boolean v = k33Var.v();
        t31 t31Var = t31.o;
        if (v) {
            this.b = ar3VarArr;
            this.d = intValue;
            this.f = intValue2;
            return k33Var.z0(intValue, intValue2, t31Var, this.h);
        }
        this.a.b.setValue(new b92((intValue << 32) | (intValue2 & 4294967295L)));
        this.c = ar3VarArr;
        this.e = intValue;
        this.g = intValue2;
        return k33Var.z0(intValue, intValue2, t31Var, this.i);
    }

    @Override // defpackage.i33
    public final int d(q92 q92Var, List list, int i) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((d33) list.get(0)).j0(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((d33) list.get(i2)).j0(i));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.i33
    public final int e(q92 q92Var, List list, int i) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((d33) list.get(0)).V(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((d33) list.get(i2)).V(i));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }
}
