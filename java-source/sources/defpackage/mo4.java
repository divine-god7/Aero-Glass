package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class mo4 extends lo4 {
    public static String g(String str) {
        s15 s15Var = new s15(new bq(str, (byte) 4), new ab2("    ", (byte) 12));
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        Iterator it = s15Var.iterator();
        int i = 0;
        while (true) {
            r15 r15Var = (r15) it;
            if (!r15Var.hasNext()) {
                sb.append((CharSequence) "");
                return sb.toString();
            }
            Object next = r15Var.next();
            i++;
            if (i > 1) {
                sb.append((CharSequence) "\n");
            }
            lo4.a(sb, next, null);
        }
    }

    public static String h(String str) {
        Comparable comparable;
        List D = ko4.D(str);
        List list = D;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!ko4.C((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(w70.s(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            int length = str2.length();
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                }
                if (!or4.H(str2.charAt(i3))) {
                    break;
                }
                i3++;
            }
            if (i3 == -1) {
                i3 = str2.length();
            }
            arrayList2.add(Integer.valueOf(i3));
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            comparable = (Comparable) it.next();
            while (it.hasNext()) {
                Comparable comparable2 = (Comparable) it.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int intValue = num != null ? num.intValue() : 0;
        int length2 = str.length();
        D.size();
        c84 c84Var = new c84((byte) 17);
        int size2 = D.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            int i4 = i + 1;
            if (i < 0) {
                w70.g0();
                throw null;
            }
            String str3 = (String) obj3;
            if ((i == 0 || i == size2) && ko4.C(str3)) {
                str3 = null;
            } else {
                str3.getClass();
                if (intValue < 0) {
                    k64.a(ru3.k(intValue, "Requested character count ", " is less than zero."));
                    return null;
                }
                int length3 = str3.length();
                if (intValue <= length3) {
                    length3 = intValue;
                }
                String str4 = (String) c84Var.k(str3.substring(length3));
                if (str4 != null) {
                    str3 = str4;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i = i4;
        }
        StringBuilder sb = new StringBuilder(length2);
        v70.z0(arrayList3, sb, "\n", null, 124);
        return sb.toString();
    }

    public static String i(String str) {
        String str2;
        if (ko4.C("|")) {
            kp.q("marginPrefix must be non-blank string.");
            return null;
        }
        List D = ko4.D(str);
        int length = str.length();
        D.size();
        c84 c84Var = new c84((byte) 17);
        int size = D.size() - 1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : D) {
            int i2 = i + 1;
            if (i < 0) {
                w70.g0();
                throw null;
            }
            String str3 = (String) obj;
            if ((i == 0 || i == size) && ko4.C(str3)) {
                str3 = null;
            } else {
                int length2 = str3.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!or4.H(str3.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                String substring = (i3 != -1 && str3.startsWith("|", i3)) ? str3.substring("|".length() + i3) : null;
                if (substring != null && (str2 = (String) c84Var.k(substring)) != null) {
                    str3 = str2;
                }
            }
            if (str3 != null) {
                arrayList.add(str3);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        v70.z0(arrayList, sb, "\n", null, 124);
        return sb.toString();
    }
}
