package defpackage;

import android.view.inputmethod.HandwritingGesture;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class b07 {
    public static int a(HandwritingGesture handwritingGesture, iz1 iz1Var) {
        String fallbackText;
        fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        iz1Var.k(new k90(1, fallbackText));
        return 5;
    }

    public static void b(long j, rg rgVar, boolean z, iz1 iz1Var) {
        if (z) {
            int i = aw4.c;
            int i2 = (int) (j >> 32);
            int i3 = (int) (j & 4294967295L);
            int codePointBefore = i2 > 0 ? Character.codePointBefore(rgVar, i2) : 10;
            int codePointAt = i3 < rgVar.p.length() ? Character.codePointAt(rgVar, i3) : 10;
            if (d07.h(codePointBefore) && (d07.g(codePointAt) || d07.f(codePointAt))) {
                do {
                    i2 -= Character.charCount(codePointBefore);
                    if (i2 == 0) {
                        break;
                    } else {
                        codePointBefore = Character.codePointBefore(rgVar, i2);
                    }
                } while (d07.h(codePointBefore));
                j = im4.a(i2, i3);
            } else if (d07.h(codePointAt) && (d07.g(codePointBefore) || d07.f(codePointBefore))) {
                do {
                    i3 += Character.charCount(codePointAt);
                    if (i3 == rgVar.p.length()) {
                        break;
                    } else {
                        codePointAt = Character.codePointAt(rgVar, i3);
                    }
                } while (d07.h(codePointAt));
                j = im4.a(i2, i3);
            }
        }
        int i4 = (int) (4294967295L & j);
        iz1Var.k(new tu1(new g21[]{new kd4(i4, i4), new ur0(aw4.d(j), 0)}));
    }
}
