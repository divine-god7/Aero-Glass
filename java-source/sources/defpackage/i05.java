package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class i05 implements bg1 {
    public final /* synthetic */ vz4 o;
    public final /* synthetic */ tu0 p;
    public final /* synthetic */ xz4 q;
    public final /* synthetic */ float r;
    public final /* synthetic */ w83 s;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ w83 u;

    public /* synthetic */ i05(vz4 vz4Var, tu0 tu0Var, xz4 xz4Var, float f, w83 w83Var, boolean z, w83 w83Var2) {
        this.o = vz4Var;
        this.p = tu0Var;
        this.q = xz4Var;
        this.r = f;
        this.s = w83Var;
        this.t = z;
        this.u = w83Var2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        float intBitsToFloat;
        float f;
        Object obj2;
        char c;
        ArrayList arrayList;
        List F0;
        qc3 qc3Var = (qc3) obj;
        lm4 lm4Var = s05.a;
        w83 w83Var = this.s;
        s52 s52Var = (s52) w83Var.getValue();
        vz4 vz4Var = this.o;
        List a = vz4Var.a(s52Var);
        boolean z = this.t;
        w83 w83Var2 = this.u;
        char c2 = ' ';
        if (z) {
            intBitsToFloat = ((vy3) w83Var2.getValue()).c;
            f = Float.intBitsToFloat((int) (qc3Var.a >> 32));
        } else {
            intBitsToFloat = Float.intBitsToFloat((int) (qc3Var.a >> 32));
            f = ((vy3) w83Var2.getValue()).a;
        }
        float f2 = intBitsToFloat - f;
        tu0 tu0Var = this.p;
        long j = 4294967295L;
        long floatToRawIntBits = (Float.floatToRawIntBits(tu0Var.O0(f2)) << 32) | (Float.floatToRawIntBits(tu0Var.O0(Float.intBitsToFloat((int) (qc3Var.a & 4294967295L)) - ((vy3) w83Var2.getValue()).b)) & 4294967295L);
        long id = this.q.a.getId();
        ArrayList g = s05.g(a, this.r);
        Iterator it = a.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (((b05) obj2).a.getId() == id) {
                break;
            }
        }
        b05 b05Var = (b05) obj2;
        if (b05Var == null) {
            F0 = a;
        } else {
            w82 F = w70.F(a);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = F.iterator();
            while (true) {
                v82 v82Var = (v82) it2;
                c = c2;
                if (!v82Var.q) {
                    break;
                }
                Object next = v82Var.next();
                if (((b05) a.get(((Number) next).intValue())).a.getId() != id) {
                    arrayList2.add(next);
                }
                c2 = c;
            }
            int size = arrayList2.size();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    arrayList = arrayList2;
                    i = -1;
                    break;
                }
                Object obj3 = arrayList2.get(i2);
                i2++;
                int intValue = ((Number) obj3).intValue();
                hy0 hy0Var = (hy0) g.get(intValue);
                long j2 = j;
                boolean z2 = ((b05) a.get(intValue)).b.a <= 2;
                arrayList = arrayList2;
                int i3 = (int) (floatToRawIntBits & j2);
                float intBitsToFloat2 = Float.intBitsToFloat(i3);
                float f3 = hy0Var.b;
                ArrayList arrayList3 = g;
                float f4 = hy0Var.d;
                if (ey0.a(intBitsToFloat2, f3) < 0) {
                    break;
                }
                if (ey0.a(Float.intBitsToFloat(i3), f4) < 0) {
                    if (z2) {
                        if (ey0.a(Float.intBitsToFloat((int) (floatToRawIntBits >> c)), (hy0Var.a + hy0Var.c) / 2.0f) < 0) {
                            break;
                        }
                    } else if (ey0.a(Float.intBitsToFloat(i3), (hy0Var.b + f4) / 2.0f) < 0) {
                        break;
                    }
                }
                i++;
                arrayList2 = arrayList;
                j = j2;
                g = arrayList3;
            }
            Integer valueOf = i >= 0 ? Integer.valueOf(i) : null;
            int intValue2 = valueOf != null ? valueOf.intValue() : arrayList.size();
            ArrayList arrayList4 = new ArrayList(w70.s(arrayList, 10));
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj4 = arrayList.get(i4);
                i4++;
                arrayList4.add((b05) a.get(((Number) obj4).intValue()));
            }
            F0 = v70.F0(v70.G0(v70.K0(arrayList4, intValue2), b05Var), v70.r0(arrayList4, intValue2));
        }
        if (!F0.equals(a)) {
            s52 s52Var2 = (s52) w83Var.getValue();
            s52Var2.getClass();
            vz4Var.b.setValue(new dm3(s52Var2, F0));
        }
        return t45.a;
    }
}
