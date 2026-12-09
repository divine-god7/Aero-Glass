package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vh implements Runnable {
    public final /* synthetic */ TextView o;
    public final /* synthetic */ Typeface p;
    public final /* synthetic */ int q;

    public vh(TextView textView, Typeface typeface, int i) {
        this.o = textView;
        this.p = typeface;
        this.q = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.o.setTypeface(this.p, this.q);
    }
}
