package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class y5 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;

    public /* synthetic */ y5(bp2 bp2Var, int i) {
        this.o = (byte) 6;
        this.p = i;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        boolean l1;
        byte b = this.o;
        int i = 0;
        int i2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                l1 = ((zc1) obj).l1(i2);
                break;
            case 1:
                l1 = ((zc1) obj).l1(i2);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                float f = (i2 * 90.0f) + 1350.0f;
                return new qc3((Float.floatToRawIntBits((1.0f - nz5.e(nz5.i(((Float) obj).floatValue(), f - 380.0f, f))) * 60.0f) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                l1 = ((zc1) obj).l1(i2);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                l1 = ((zc1) obj).l1(i2);
                break;
            case 5:
                l1 = ((zc1) obj).e1(i2);
                break;
            case 6:
                co2 co2Var = (co2) obj;
                xi4 x = x92.x();
                x92.Z(x, x92.I(x), x != null ? x.e() : null);
                int i3 = co2Var.a;
                if (i3 == -1) {
                    i3 = 2;
                }
                while (i < i3) {
                    co2Var.a(i2 + i);
                    i++;
                }
                return t45.a;
            default:
                jz1 jz1Var = (jz1) obj;
                jz1Var.getClass();
                List list = jz1Var.a;
                if (i2 < 0 || i2 >= list.size()) {
                    return jz1Var;
                }
                if (list.size() == 1) {
                    return jz1.a(jz1Var, w70.Q(new pz1(((pz1) list.get(0)).a)), null, 0, null, 14);
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    int i4 = i + 1;
                    if (i < 0) {
                        w70.g0();
                        throw null;
                    }
                    if (i != i2) {
                        arrayList.add(obj2);
                    }
                    i = i4;
                }
                return jz1.a(jz1Var, arrayList, null, 0, null, 14);
        }
        return Boolean.valueOf(l1);
    }

    public /* synthetic */ y5(int i, byte b) {
        this.o = b;
        this.p = i;
    }
}
