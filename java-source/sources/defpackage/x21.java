package defpackage;

import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class x21 implements eq0 {
    public final /* synthetic */ er2 o;

    public x21(EmojiCompatInitializer emojiCompatInitializer, er2 er2Var) {
        this.o = er2Var;
    }

    @Override // defpackage.eq0
    public final void k(br2 br2Var) {
        uc0.a(Looper.getMainLooper()).postDelayed(new a31(), 500L);
        this.o.f(this);
    }
}
