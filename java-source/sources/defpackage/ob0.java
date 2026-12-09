package defpackage;

import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ob0 implements ScrollCaptureCallback {
    public final ya4 a;
    public final x82 b;
    public final n13 c;
    public final n6 d;
    public final me0 e;
    public final c22 f;

    public ob0(ya4 ya4Var, x82 x82Var, me0 me0Var, n13 n13Var, n6 n6Var) {
        this.a = ya4Var;
        this.b = x82Var;
        this.c = n13Var;
        this.d = n6Var;
        this.e = new me0(me0Var.o.l(nw0.o));
        this.f = new c22(x82Var.d - x82Var.b, new nb0(this, (ne0) null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0082, code lost:
    
        if (r4 == r6) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(android.view.ScrollCaptureSession r9, defpackage.x82 r10, defpackage.pe0 r11) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob0.a(android.view.ScrollCaptureSession, x82, pe0):java.lang.Object");
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        kp0.M(this.e, ib3.p, new n((Object) this, (Object) runnable, (ne0) null, (byte) 10), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        zm4 M = kp0.M(this.e, null, new o9(this, scrollCaptureSession, rect, consumer, null, (byte) 4), 3);
        M.w(new w((Object) cancellationSignal, (byte) 15));
        cancellationSignal.setOnCancelListener(new pb0(M, (byte) 0));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(i16.b(this.b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f.b = 0.0f;
        ((tm3) this.c.o).setValue(Boolean.TRUE);
        runnable.run();
    }
}
