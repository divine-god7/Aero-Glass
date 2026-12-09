package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class cs0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ long p;
    public final /* synthetic */ Object q;

    public /* synthetic */ cs0(long j, Object obj, byte b) {
        this.o = b;
        this.p = j;
        this.q = obj;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        Object obj2;
        byte b = this.o;
        int i = -1;
        int i2 = 0;
        t45 t45Var = t45.a;
        long j = this.p;
        Object obj3 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                float a = ((fu0) obj3).a();
                float d = (1.0f - nz5.d(nz5.i(a, 2500.0f, 2950.0f))) * nz5.d(nz5.i(a, 760.0f, 1250.0f));
                if (d > 0.0f) {
                    et0.o(h01Var, this.p, d, Float.intBitsToFloat((int) (h01Var.d() >> 32)) / 402.0f, nz5.i(d, 0.0f, 0.08f));
                }
                return t45Var;
            case 1:
                tt1 tt1Var = (tt1) obj3;
                h01 h01Var2 = (h01) obj;
                h01Var2.getClass();
                float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                float intBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & j));
                ((m04) h01Var2.L().o).s(intBitsToFloat, intBitsToFloat2);
                try {
                    u42.p(h01Var2, tt1Var);
                    return t45Var;
                } finally {
                    ((m04) h01Var2.L().o).s(-intBitsToFloat, -intBitsToFloat2);
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                id1 id1Var = (id1) obj3;
                gz1 gz1Var = (gz1) obj;
                gz1Var.getClass();
                return gz1Var.getId() == j ? id1Var : gz1Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                pd5 pd5Var = (pd5) obj3;
                gz1 gz1Var2 = (gz1) obj;
                gz1Var2.getClass();
                return gz1Var2.getId() == j ? pd5Var : gz1Var2;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                Long l = (Long) obj3;
                jz1 jz1Var = (jz1) obj;
                jz1Var.getClass();
                List list = jz1Var.d;
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj2 = it.next();
                        if (((gz1) obj2).getId() == j) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                gz1 gz1Var3 = (gz1) obj2;
                if (gz1Var3 == null) {
                    return jz1Var;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : list) {
                    if (((gz1) obj4).getId() != j) {
                        arrayList.add(obj4);
                    }
                }
                int size = arrayList.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        Object obj5 = arrayList.get(i3);
                        i3++;
                        long id = ((gz1) obj5).getId();
                        if (l != null && id == l.longValue()) {
                            i = i2;
                        } else {
                            i2++;
                        }
                    }
                }
                Integer valueOf = i >= 0 ? Integer.valueOf(i) : null;
                int intValue = valueOf != null ? valueOf.intValue() : arrayList.size();
                return jz1.a(jz1Var, null, null, 0, v70.F0(v70.G0(v70.K0(arrayList, intValue), gz1Var3), v70.r0(arrayList, intValue)), 7);
            case 5:
                jz1 jz1Var2 = (jz1) obj;
                jz1Var2.getClass();
                return jz1Var2.s(j, (dc5) obj3);
            case 6:
                jz1 jz1Var3 = (jz1) obj;
                jz1Var3.getClass();
                cu1 cu1Var = (cu1) ((y02) obj3).q.o.getValue();
                cu1Var.getClass();
                jz1 q = jz1Var3.q(cu1Var);
                List list2 = q.a;
                oz1 h = q.h(j);
                nz1 nz1Var = h instanceof nz1 ? (nz1) h : null;
                if (nz1Var == null) {
                    return null;
                }
                long j2 = nz1Var.a;
                gz1 b2 = q.b(j);
                qm4 qm4Var = b2 instanceof qm4 ? (qm4) b2 : null;
                if (qm4Var == null) {
                    return null;
                }
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        List list3 = ((pz1) it2.next()).b;
                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                if (((gz1) it3.next()).getId() == j2) {
                                    i = i2;
                                }
                            }
                        }
                        i2++;
                    }
                }
                Integer valueOf2 = Integer.valueOf(i);
                if (i < 0) {
                    valueOf2 = null;
                }
                if (valueOf2 == null) {
                    return null;
                }
                int intValue2 = valueOf2.intValue();
                return q.v(j).l(qm4Var, intValue2, (p40) ((pz1) list2.get(intValue2)).d(cu1Var).c.get(Long.valueOf(j2)), cu1Var);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                iu2 iu2Var = (iu2) obj3;
                h01 h01Var3 = (h01) obj;
                h01Var3.getClass();
                lm4 lm4Var = rz2.b;
                iu2Var.getClass();
                Long l2 = iu2Var.o;
                if (l2 != null) {
                    j = x92.c(l2.longValue());
                }
                h01.Q(h01Var3, j, 0L, 0L, 0.0f, null, 0, 126);
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                w83 w83Var = (w83) obj3;
                long longValue = ((((Long) obj).longValue() - j) / 1000000) - 1200;
                qb2 qb2Var = qb2.o;
                if (longValue < 0) {
                    jp jpVar = rf3.a;
                } else {
                    List list4 = rf3.r0;
                    long size2 = longValue % (list4.size() * 3400);
                    int i4 = (int) (size2 / 3400);
                    if (size2 - (i4 * 3400) < 2800) {
                        qb2Var = (qb2) list4.get(i4);
                    }
                }
                w83Var.setValue(qb2Var);
                return t45Var;
            case 9:
                ((ym4) obj3).n.i((((Long) obj).longValue() - j) / 1.0E9f);
                return t45Var;
            default:
                h01 h01Var4 = (h01) obj;
                h01Var4.getClass();
                h01.G(h01Var4, o63.v(new dm3[]{new dm3(Float.valueOf(0.0f), new b80(b80.b(((uz4) obj3).a ? 0.3f : 0.22f, j))), new dm3(Float.valueOf(1.0f), new b80(b80.b(0.0f, j)))}, 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, 0, 126);
                return t45Var;
        }
    }

    public /* synthetic */ cs0(Object obj, long j, byte b) {
        this.o = b;
        this.q = obj;
        this.p = j;
    }
}
