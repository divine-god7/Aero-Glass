package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class m47 {
    /* JADX WARN: Multi-variable type inference failed */
    public static cz2 a(String str) {
        pu2 pu2Var;
        float x;
        Float l;
        iu2 iu2Var;
        int i;
        char c;
        ju2 ju2Var;
        ju2 ju2Var2;
        Set set;
        Boolean R;
        Object obj;
        char c2;
        Object obj2;
        Float l2;
        Boolean R2;
        Float l3;
        Float l4;
        if (str == null || ko4.C(str)) {
            return new cz2();
        }
        int i2 = 0;
        List<String> K = ko4.K(str, new char[]{';'}, 6);
        ArrayList arrayList = new ArrayList();
        for (String str2 : K) {
            int z = ko4.z(str2, '=', 0, 6);
            dm3 dm3Var = z <= 0 ? null : new dm3(str2.substring(0, z), str2.substring(z + 1));
            if (dm3Var != null) {
                arrayList.add(dm3Var);
            }
        }
        Map b0 = v23.b0(arrayList);
        List R3 = w70.R(sz2.o, sz2.p);
        String str3 = (String) b0.get("font");
        pu2[] values = pu2.values();
        int length = values.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                pu2Var = null;
                break;
            }
            pu2Var = values[i3];
            if (x92.j(pu2Var.name(), str3)) {
                break;
            }
            i3++;
        }
        if (pu2Var == null) {
            pu2Var = pu2.p;
        }
        pu2 pu2Var2 = pu2Var;
        String str4 = (String) b0.get("wght");
        float f = 1.0f;
        if (str4 == null || (l4 = ro4.l(str4)) == null) {
            String str5 = (String) b0.get("weight");
            x = (str5 == null || (l = ro4.l(str5)) == null) ? 0.681f : (b33.x(l.floatValue(), 0.0f, 1.0f) * 0.58000004f) + 0.42f;
        } else {
            x = b33.x(l4.floatValue(), 0.0f, 1.0f);
        }
        float f2 = x;
        String str6 = (String) b0.get("color");
        iu2[] values2 = iu2.values();
        int length2 = values2.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length2) {
                iu2Var = null;
                break;
            }
            iu2Var = values2[i4];
            if (x92.j(iu2Var.name(), str6)) {
                break;
            }
            i4++;
        }
        if (iu2Var == null) {
            iu2Var = iu2.p;
        }
        String str7 = (String) b0.get("opacity");
        float x2 = (str7 == null || (l3 = ro4.l(str7)) == null) ? 0.9f : b33.x(l3.floatValue(), 0.0f, 1.0f);
        String str8 = (String) b0.get("solid");
        boolean booleanValue = (str8 == null || (R2 = ko4.R(str8)) == null) ? false : R2.booleanValue();
        String str9 = (String) b0.get("height");
        if (str9 != null && (l2 = ro4.l(str9)) != null) {
            f = b33.x(l2.floatValue(), 1.0f, 4.1f);
        }
        float f3 = f;
        String str10 = (String) b0.get("widgets");
        x41 x41Var = sz2.r;
        char c3 = ',';
        if (str10 != null) {
            List K2 = ko4.K(str10, new char[]{','}, 6);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : K2) {
                if (!ko4.C((String) obj3)) {
                    arrayList2.add(obj3);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj4 = arrayList2.get(i5);
                i5++;
                int i6 = i2;
                String str11 = (String) obj4;
                x41Var.getClass();
                i0 i0Var = new i0(x41Var);
                while (true) {
                    if (!i0Var.hasNext()) {
                        c2 = c3;
                        obj2 = null;
                        break;
                    }
                    obj2 = i0Var.next();
                    c2 = c3;
                    if (x92.j(((sz2) obj2).name(), str11)) {
                        break;
                    }
                    c3 = c2;
                }
                sz2 sz2Var = (sz2) obj2;
                if (sz2Var != null) {
                    arrayList3.add(sz2Var);
                }
                c3 = c2;
                i2 = i6;
            }
            i = i2;
            c = c3;
            R3 = v70.K0(v70.q0(arrayList3), 4);
        } else {
            i = 0;
            c = ',';
        }
        List list = R3;
        String str12 = (String) b0.get("leading");
        ju2[] values3 = ju2.values();
        int length3 = values3.length;
        int i7 = i;
        while (true) {
            if (i7 >= length3) {
                ju2Var = null;
                break;
            }
            ju2Var = values3[i7];
            if (x92.j(ju2Var.name(), str12)) {
                break;
            }
            i7++;
        }
        if (ju2Var == null) {
            ju2Var = ju2.o;
        }
        ju2 ju2Var3 = ju2Var;
        String str13 = (String) b0.get("trailing");
        ju2[] values4 = ju2.values();
        int length4 = values4.length;
        int i8 = i;
        while (true) {
            if (i8 >= length4) {
                ju2Var2 = null;
                break;
            }
            ju2Var2 = values4[i8];
            if (x92.j(ju2Var2.name(), str13)) {
                break;
            }
            i8++;
        }
        if (ju2Var2 == null) {
            ju2Var2 = ju2.p;
        }
        String str14 = (String) b0.get("wide");
        if (str14 != null) {
            char[] cArr = new char[1];
            cArr[i] = c;
            List<String> K3 = ko4.K(str14, cArr, 6);
            ArrayList arrayList4 = new ArrayList();
            for (String str15 : K3) {
                x41Var.getClass();
                i0 i0Var2 = new i0(x41Var);
                while (true) {
                    if (!i0Var2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = i0Var2.next();
                    if (x92.j(((sz2) obj).name(), str15)) {
                        break;
                    }
                }
                sz2 sz2Var2 = (sz2) obj;
                if (sz2Var2 != null) {
                    arrayList4.add(sz2Var2);
                }
            }
            set = v70.Q0(arrayList4);
        } else {
            set = null;
        }
        if (set == null) {
            set = x31.o;
        }
        Set set2 = set;
        String str16 = (String) b0.get("sized");
        cz2 cz2Var = new cz2(pu2Var2, f2, iu2Var, x2, booleanValue, f3, list, ju2Var3, ju2Var2, set2, (str16 == null || (R = ko4.R(str16)) == null) ? i : R.booleanValue());
        ArrayList arrayList5 = new ArrayList();
        int i9 = i;
        for (Object obj5 : list) {
            i9 += set2.contains((sz2) obj5) ? 2 : 1;
            if (i9 > 4) {
                break;
            }
            arrayList5.add(obj5);
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj6 : set2) {
            if (arrayList5.contains((sz2) obj6)) {
                arrayList6.add(obj6);
            }
        }
        return cz2.a(cz2Var, null, 0.0f, null, 0.0f, false, 0.0f, arrayList5, null, null, v70.Q0(arrayList6), 1471);
    }
}
