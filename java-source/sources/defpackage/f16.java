package defpackage;

import android.view.inputmethod.ExtractedText;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class f16 {
    public static final o51 a = new o51(0);

    public static final ExtractedText a(bv4 bv4Var) {
        ExtractedText extractedText = new ExtractedText();
        String str = bv4Var.a.p;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = bv4Var.b;
        extractedText.selectionStart = aw4.f(j);
        extractedText.selectionEnd = aw4.e(j);
        extractedText.flags = !ko4.u(bv4Var.a.p, '\n') ? 1 : 0;
        return extractedText;
    }
}
