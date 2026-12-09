package defpackage;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class et6 {
    public static hi0 a(String str) {
        if (str != null) {
            List L = ko4.L(str, new String[]{"|"}, 2);
            if (L.size() != 2) {
                L = null;
            }
            if (L != null) {
                String str2 = (String) L.get(0);
                String str3 = (String) L.get(1);
                try {
                    if (!ko4.u(str2, 'T')) {
                        LocalDate parse = LocalDate.parse(str2);
                        parse.getClass();
                        return new hi0(parse, str3, null);
                    }
                    LocalDateTime parse2 = LocalDateTime.parse(str2);
                    LocalDate localDate = parse2.toLocalDate();
                    localDate.getClass();
                    return new hi0(localDate, str3, parse2.toLocalTime());
                } catch (DateTimeParseException unused) {
                }
            }
        }
        return null;
    }

    public static int b(int i) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i2 = 0; i2 < 6; i2++) {
            int i3 = iArr[i2];
            int i4 = i3 - 1;
            if (i3 == 0) {
                throw null;
            }
            if (i4 == i) {
                return i3;
            }
        }
        return 1;
    }
}
