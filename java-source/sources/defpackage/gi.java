package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class gi implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;

    public /* synthetic */ gi(byte b, boolean z) {
        this.o = b;
        this.p = z;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        ce0 ce0Var;
        byte b = this.o;
        v05 v05Var = v05.p;
        v05 v05Var2 = v05.o;
        int i = 0;
        r15 = false;
        boolean z = false;
        t45 t45Var = t45.a;
        boolean z2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.c(z2 ? 0.0f : 1.0f);
                return t45Var;
            case 1:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                float D = h01Var.D(ik.o);
                h01.Q(h01Var, z2 ? ik.s : ik.r, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) - D) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var.d() >> 32))) << 32) | (Float.floatToRawIntBits(D) & 4294967295L), 0.0f, null, 0, 120);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                if (z2) {
                    v05Var = v05Var2;
                }
                eb4.n(hb4Var, v05Var);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                t24 t24Var2 = (t24) obj;
                t24Var2.getClass();
                t24Var2.c(z2 ? 1.0f : 0.45f);
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                hb4 hb4Var2 = (hb4) obj;
                hb4Var2.getClass();
                eb4.k(hb4Var2, z2);
                return t45Var;
            case 5:
                hb4 hb4Var3 = (hb4) obj;
                hb4Var3.getClass();
                if (z2) {
                    v05Var = v05Var2;
                }
                eb4.n(hb4Var3, v05Var);
                hb4Var3.b(db4.j, t45Var);
                return t45Var;
            case 6:
                t24 t24Var3 = (t24) obj;
                t24Var3.getClass();
                if (!z2) {
                    t24Var3.k(180.0f);
                }
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                h01 h01Var2 = (h01) obj;
                h01Var2.getClass();
                dq1.i(h01Var2, z2);
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                h01 h01Var3 = (h01) obj;
                h01Var3.getClass();
                dq1.g(h01Var3, 0.0f, z2);
                return t45Var;
            case 9:
                il2 il2Var = (il2) obj;
                il2Var.getClass();
                il2Var.a();
                dq1.h(il2Var, z2);
                return t45Var;
            case 10:
                il2 il2Var2 = (il2) obj;
                il2Var2.getClass();
                il2Var2.a();
                dq1.h(il2Var2, z2);
                return t45Var;
            case 11:
                h01 h01Var4 = (h01) obj;
                h01Var4.getClass();
                dq1.i(h01Var4, z2);
                return t45Var;
            case w17.c /* 12 */:
                jz1 jz1Var = (jz1) obj;
                jz1Var.getClass();
                List list = jz1Var.a;
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    a80.k0(arrayList, ((pz1) it.next()).b);
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    gz1 gz1Var = (gz1) obj2;
                    if (!z2 && ho6.a(gz1Var)) {
                        jz1Var = jz1Var.s(gz1Var.getId(), dc5.p);
                    } else if (z2 && (gz1Var instanceof tq1)) {
                        tq1 tq1Var = (tq1) gz1Var;
                        if (y02.t.contains(tq1Var.b) && !ho6.a(gz1Var)) {
                            jz1Var = jz1Var.s(tq1Var.a, dc5.o);
                        }
                    }
                }
                return jz1Var;
            case 13:
                l42 l42Var = (l42) obj;
                l42Var.getClass();
                c52 c52Var = l42Var.a;
                qf2 qf2Var = new qf2((byte) 14);
                if (z2) {
                    ck4 ck4Var = new ck4(b80.b);
                    int i2 = m65.a;
                    hn3 hn3Var = new hn3();
                    qf2Var.k(hn3Var);
                    vf2.c(hn3Var, new float[]{3.4f, 4.6f, 4.6f, 3.4f, 20.6f, 19.4f, 19.4f, 20.6f});
                    c52.a(c52Var, hn3Var.a, 1, ck4Var, null, 0.0f, 0, 0);
                } else {
                    ck4 ck4Var2 = new ck4(b80.b);
                    int i3 = m65.a;
                    hn3 hn3Var2 = new hn3();
                    qf2Var.k(hn3Var2);
                    c52.a(c52Var, hn3Var2.a, 0, ck4Var2, null, 0.0f, 0, 0);
                }
                l42Var.a(new qf2((byte) 15));
                if (z2) {
                    ck4 ck4Var3 = new ck4(b80.b);
                    int i4 = m65.a;
                    c52.a(c52Var, ru3.g(4.0f, 4.0f, 20.0f, 20.0f).a, 0, null, ck4Var3, 1.5f, 1, 1);
                }
                return t45Var;
            case 14:
                hn3 hn3Var3 = (hn3) obj;
                ru3.x(hn3Var3, 4.0f, 13.0f, 4.0f, 10.8f);
                hn3Var3.a(3.8f, 3.8f, false, true, 7.8f, 7.0f);
                hn3Var3.d(20.0f, 7.0f);
                hn3Var3.e(17.3f, 4.3f);
                hn3Var3.d(20.1f, 7.0f);
                hn3Var3.d(17.3f, 9.7f);
                hn3Var3.e(20.0f, 11.0f);
                hn3Var3.d(20.0f, 13.2f);
                hn3Var3.a(3.8f, 3.8f, false, true, 16.2f, 17.0f);
                hn3Var3.d(4.0f, 17.0f);
                hn3Var3.e(6.7f, 14.3f);
                hn3Var3.d(3.9f, 17.0f);
                hn3Var3.d(6.7f, 19.7f);
                if (z2) {
                    hn3Var3.e(10.9f, 10.8f);
                    hn3Var3.d(12.3f, 9.9f);
                    hn3Var3.d(12.3f, 14.1f);
                }
                return t45Var;
            case ho4.e /* 15 */:
                h01 h01Var5 = (h01) obj;
                h01Var5.getClass();
                if (z2) {
                    h01.Q(h01Var5, b80.b(0.18f, b80.d), 0L, 0L, 0.0f, null, 0, 126);
                }
                return t45Var;
            case 16:
                ((gf) obj).getClass();
                return z2 ? new ce0(o41.c(or4.m0(250, 0, null, 6), 2), o41.d(or4.m0(200, 0, null, 6), 2)) : new ce0(o41.c(or4.m0(600, 0, null, 6), 2).a(o41.e(0.97f, or4.m0(600, 0, null, 6))), o41.d(or4.m0(250, 0, null, 6), 2));
            case 17:
                il2 il2Var3 = (il2) obj;
                il2Var3.getClass();
                d40 d40Var = il2Var3.o;
                il2Var3.a();
                if (z2) {
                    float f = rf3.H;
                    float D2 = il2Var3.D(f * 2.0f);
                    float f2 = -D2;
                    float f3 = 2.0f * D2;
                    long floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (d40Var.d() >> 32)) + f3) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (d40Var.d() & 4294967295L)) + f3) & 4294967295L);
                    float D3 = il2Var3.D(rf3.G) + D2;
                    h01.J(il2Var3, b80.d, (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), floatToRawIntBits, (Float.floatToRawIntBits(D3) << 32) | (Float.floatToRawIntBits(D3) & 4294967295L), new to4(il2Var3.D(f), 0.0f, 0, 0, 30), 224);
                }
                return t45Var;
            case 18:
                int intValue = ((Integer) obj).intValue();
                if (!z2) {
                    intValue = -((int) (intValue * 0.3f));
                }
                return Integer.valueOf(intValue);
            case 19:
                int intValue2 = ((Integer) obj).intValue();
                if (z2) {
                    intValue2 = -((int) (intValue2 * 0.3f));
                }
                return Integer.valueOf(intValue2);
            case 20:
                int intValue3 = ((Integer) obj).intValue();
                if (!z2) {
                    intValue3 = -((int) (intValue3 * 0.3f));
                }
                return Integer.valueOf(intValue3);
            case 21:
                int intValue4 = ((Integer) obj).intValue();
                if (z2) {
                    intValue4 = -((int) (intValue4 * 0.3f));
                }
                return Integer.valueOf(intValue4);
            case 22:
                hn hnVar = (hn) obj;
                hnVar.getClass();
                return hn.a(hnVar, null, z2, null, 5);
            case 23:
                gf gfVar = (gf) obj;
                gfVar.getClass();
                if (z2) {
                    ce0Var = new ce0(o41.c(or4.m0(220, 0, null, 6), 2), o41.d(or4.m0(270, 0, null, 6), 2));
                } else {
                    m35 m35Var = new m35(220, 270, d21.b);
                    m35 m0 = or4.m0(270, 0, d21.c, 2);
                    ce0Var = new ce0(o41.c(m35Var, 2).a(o41.e(0.5f, m35Var)), o41.d(m0, 2).a(new u51(new z15((d61) null, (yh4) null, (t40) null, new s64(0.5f, o15.b, m0), (LinkedHashMap) null, 119))));
                }
                return gfVar.a(ce0Var, new vh4(false));
            default:
                p12 p12Var = (p12) obj;
                if ((p12Var instanceof vq1) || (z2 && (p12Var instanceof vd5))) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
