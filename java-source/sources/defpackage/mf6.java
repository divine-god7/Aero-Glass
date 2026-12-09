package defpackage;

import android.text.Spanned;
import java.text.BreakIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class mf6 {
    public static final av6 a = new av6((byte) 23);

    /* JADX WARN: Multi-variable type inference failed */
    public static final int a(int i, String str) {
        String str2;
        int i2;
        w21 c = c();
        Integer num = null;
        if (c != null) {
            if (!(c.c() == 1)) {
                kp.w("Not initialized yet");
                return 0;
            }
            kp0.v(str, "charSequence cannot be null");
            sk skVar = c.e.b;
            skVar.getClass();
            if (i < 0 || i >= str.length()) {
                str2 = str;
                i2 = -1;
            } else {
                if (str instanceof Spanned) {
                    Spanned spanned = (Spanned) str;
                    w35[] w35VarArr = (w35[]) spanned.getSpans(i, i + 1, w35.class);
                    if (w35VarArr.length > 0) {
                        i2 = spanned.getSpanEnd(w35VarArr[0]);
                        str2 = str;
                    }
                }
                str2 = str;
                i2 = ((h31) skVar.y(str2, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, new h31(i))).q;
            }
            Integer valueOf = Integer.valueOf(i2);
            if (i2 != -1) {
                num = valueOf;
            }
        } else {
            str2 = str;
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str2);
        return characterInstance.following(i);
    }

    public static final int b(int i, String str) {
        w21 c = c();
        Integer num = null;
        if (c != null) {
            Integer valueOf = Integer.valueOf(c.b(str, Math.max(0, i - 1)));
            if (valueOf.intValue() != -1) {
                num = valueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i);
    }

    public static final w21 c() {
        if (!w21.d()) {
            return null;
        }
        w21 a2 = w21.a();
        if (a2.c() == 1) {
            return a2;
        }
        return null;
    }
}
