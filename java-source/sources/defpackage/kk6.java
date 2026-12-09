package defpackage;

import android.graphics.Shader;
import java.text.BreakIterator;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class kk6 {
    public static Shader.TileMode a() {
        Shader.TileMode tileMode;
        tileMode = Shader.TileMode.DECAL;
        return tileMode;
    }

    public static x1 b(Locale locale) {
        x1 x1Var = x1.e;
        if (x1Var != null) {
            return x1Var;
        }
        x1 x1Var2 = new x1((byte) 0);
        x1Var2.d = BreakIterator.getCharacterInstance(locale);
        x1.e = x1Var2;
        return x1Var2;
    }
}
