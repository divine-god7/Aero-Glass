package defpackage;

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class eu2 {
    public final fu2 a;

    static {
        new LocaleList(new Locale[0]);
    }

    public eu2(fu2 fu2Var) {
        this.a = fu2Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof eu2) {
            return this.a.equals(((eu2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return this.a.a.toString();
    }
}
