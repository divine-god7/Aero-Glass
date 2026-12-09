package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class vn6 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v3, types: [tg4] */
    public static jd5 a(String str) {
        Object obj;
        if (str == null) {
            str = "";
        }
        List D = ko4.D(str);
        ArrayList arrayList = new ArrayList();
        Iterator it = D.iterator();
        while (it.hasNext()) {
            List L = ko4.L((String) it.next(), new String[]{"|"}, 6);
            if (x92.j(v70.v0(L), "a") && L.size() >= 6) {
                String str2 = (String) L.get(3);
                str2.getClass();
                Long s = so4.s(10, str2);
                if (s != null) {
                    long longValue = s.longValue();
                    String str3 = (String) L.get(1);
                    String str4 = (String) L.get(2);
                    ?? r2 = (CharSequence) L.get(4);
                    r6 = new tg4(longValue, str3, str4, (String) (r2.length() != 0 ? r2 : null), v70.A0(v70.r0(L, 5), "|", null, null, null, 62));
                }
            } else if (x92.j(v70.v0(L), "t") && L.size() == 2) {
                x41 x41Var = yg4.p;
                x41Var.getClass();
                i0 i0Var = new i0(x41Var);
                while (true) {
                    if (!i0Var.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = i0Var.next();
                    String lowerCase = ((yg4) obj).name().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (lowerCase.equals(L.get(1))) {
                        break;
                    }
                }
                yg4 yg4Var = (yg4) obj;
                if (yg4Var != null) {
                    r6 = new ug4(yg4Var);
                }
            }
            if (r6 != null) {
                arrayList.add(r6);
            }
        }
        return new jd5(v70.K0(v70.q0(arrayList), 8));
    }

    public static Object[] b(int i, Object[] objArr) {
        if (objArr.length < i) {
            return (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }
}
