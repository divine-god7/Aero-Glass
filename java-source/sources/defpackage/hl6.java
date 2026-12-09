package defpackage;

import android.text.style.TtsSpan;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class hl6 {
    public static String a(int i) {
        return i != -1 ? i != 0 ? String.valueOf(i) : "RESULT_CANCELED" : "RESULT_OK";
    }

    public static final TtsSpan b(f75 f75Var) {
        if (f75Var instanceof f75) {
            return new TtsSpan.VerbatimBuilder(f75Var.a).build();
        }
        g24.c();
        return null;
    }
}
