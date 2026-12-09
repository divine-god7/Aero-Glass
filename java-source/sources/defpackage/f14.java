package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class f14 {
    public static final iz3 a = new iz3("\\[([^\\]]+)\\]: \\[(.*)\\]");
    public static final List b = w70.R(new iz3("ro\\.build\\.version\\.(oneui|sem_platform_int|opporom|emui|magic|realmeui|incremental)"), new iz3("ro\\.miui\\.ui\\.version\\.(name|code)"), new iz3("ro\\.mi\\.os\\.version\\.(name|code|incremental)"), new iz3("ro\\.(vivo|oplus)\\.os\\.(version|name)"), new iz3("ro\\.vivo\\.os\\.build\\.display\\.id"), new iz3("ro\\.(tranos|os_name|os\\.name)(\\..+)?"), new iz3("ro\\.build\\.nothing\\.version|ro\\.nothing\\.version"), new iz3("ro\\.product\\.(first_api_level|cpu\\.abi)"), new iz3("ro\\.(hardware|board\\.platform|soc\\.model|soc\\.manufacturer)"), new iz3("ro\\.config\\.low_ram|ro\\.sf\\.lcd_density|ro\\.surface_flinger\\.supports_background_blur"), new iz3("ro\\.hwui\\.use_vulkan|debug\\.hwui\\.renderer|ro\\.opengles\\.version"));

    public static final List a(Object obj, Set set) {
        obj.getClass();
        set.getClass();
        String obj2 = obj.toString();
        int z = ko4.z(obj2, '(', 0, 6);
        if (z < 0 || !obj2.endsWith(")")) {
            return w70.Q(obj2);
        }
        String substring = obj2.substring(z + 1, obj2.length() - 1);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i < substring.length()) {
            char charAt = substring.charAt(i);
            int i5 = i3 + 1;
            if (charAt != '(') {
                if (charAt != ')') {
                    if (charAt != ',') {
                        if (charAt != '[') {
                            if (charAt != ']') {
                                if (charAt != '{') {
                                    if (charAt != '}') {
                                    }
                                }
                            }
                        }
                    } else if (i4 == 0) {
                        arrayList.add(ko4.S(substring.substring(i2, i3)).toString());
                        i2 = i5;
                    }
                    i++;
                    i3 = i5;
                }
                i4--;
                i++;
                i3 = i5;
            }
            i4++;
            i++;
            i3 = i5;
        }
        String obj3 = ko4.S(substring.substring(i2)).toString();
        if (obj3.length() <= 0) {
            obj3 = null;
        }
        if (obj3 != null) {
            arrayList.add(obj3);
        }
        ArrayList arrayList2 = new ArrayList(w70.s(arrayList, 10));
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj4 = arrayList.get(i6);
            i6++;
            String str = (String) obj4;
            String O = ko4.O(str, '=');
            int z2 = ko4.z(str, '=', 0, 6);
            String substring2 = z2 == -1 ? str : str.substring(z2 + 1, str.length());
            if (set.contains(O)) {
                str = ru3.o(O, "=", (substring2.equals("null") || substring2.equals("[]")) ? "none" : "set");
            }
            arrayList2.add(str);
        }
        return arrayList2;
    }
}
