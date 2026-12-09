package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class lz6 {
    public static jp1 a(String str) {
        Boolean R;
        Integer r;
        if (str == null || ko4.C(str)) {
            return jp1.o;
        }
        List<String> K = ko4.K(str, new char[]{';'}, 6);
        ArrayList arrayList = new ArrayList();
        for (String str2 : K) {
            int z = ko4.z(str2, '=', 0, 6);
            dm3 dm3Var = z <= 0 ? null : new dm3(ko4.S(str2.substring(0, z)).toString(), ko4.S(str2.substring(z + 1)).toString());
            if (dm3Var != null) {
                arrayList.add(dm3Var);
            }
        }
        Map b0 = v23.b0(arrayList);
        float b = b(b0, "tint", 1.0f);
        String str3 = (String) b0.get("frost");
        int intValue = (str3 == null || (r = so4.r(str3)) == null) ? 0 : r.intValue();
        float b2 = b(b0, "band", 1.0f);
        float b3 = b(b0, "bend", 1.0f);
        float b4 = b(b0, "vibrancy", 1.0f);
        float b5 = b(b0, "rim", 1.0f);
        float b6 = b(b0, "glow", 1.0f);
        float b7 = b(b0, "focus", 1.0f);
        float b8 = b(b0, "shadow", 1.0f);
        float b9 = b(b0, "dispersion", 0.0f);
        float b10 = b(b0, "depth", 0.0f);
        float b11 = b(b0, "edgeLight", 0.0f);
        float b12 = b(b0, "magnification", 1.0f);
        String str4 = (String) b0.get("lip");
        return new jp1(b, intValue, b2, b3, b4, b5, b6, b7, b8, b9, b10, b11, b12, (str4 == null || (R = ko4.R(str4)) == null) ? false : R.booleanValue());
    }

    public static final float b(Map map, String str, float f) {
        Float l;
        String str2 = (String) map.get(str);
        if (str2 != null && (l = ro4.l(str2)) != null) {
            if (Math.abs(l.floatValue()) > Float.MAX_VALUE) {
                l = null;
            }
            if (l != null) {
                return l.floatValue();
            }
        }
        return f;
    }
}
