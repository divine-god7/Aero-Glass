package defpackage;

import android.os.Handler;
import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k31 extends t21 implements Runnable {
    public final WeakReference o;

    public k31(qh qhVar) {
        this.o = new WeakReference(qhVar);
    }

    @Override // defpackage.t21
    public final void b() {
        Handler handler;
        EditText editText = (EditText) this.o.get();
        if (editText == null || (handler = editText.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        l31.a((EditText) this.o.get(), 1);
    }
}
