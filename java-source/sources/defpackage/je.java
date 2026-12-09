package defpackage;

import com.siddastic.launcher.overlay.OverlayService;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class je extends ah1 implements zf1 {
    public final /* synthetic */ byte v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je(byte b) {
        super(0, OverlayService.R, aj3.class, "pause", "pause()Z", 0);
        this.v = b;
        switch (b) {
            case 23:
                super(0, OverlayService.R, aj3.class, "isRunning", "isRunning()Z", 0);
                break;
            case 24:
                super(0, OverlayService.R, aj3.class, "pause", "pause()Z", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0075, code lost:
    
        if (defpackage.m26.a((java.lang.Long) r0.e.getValue(), android.os.SystemClock.elapsedRealtime()) == false) goto L36;
     */
    @Override // defpackage.zf1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a() {
        /*
            Method dump skipped, instructions count: 1110
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.je.a():java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ je(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.v = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je(n70 n70Var) {
        super(0, n70Var, n70.class, "wake", "wake()V", 0);
        this.v = (byte) 7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je(ic1 ic1Var) {
        super(0, ic1Var, ic1.class, "invalidateNodes", "invalidateNodes()V", 0);
        this.v = (byte) 11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je(s85 s85Var) {
        super(0, s85Var, s85.class, "openPanel", "openPanel()V", 0);
        this.v = (byte) 22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je(Object obj) {
        super(0, obj, ex3.class, "startListening", "startListening()V", 0);
        this.v = (byte) 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je(ConcurrentHashMap concurrentHashMap) {
        super(0, concurrentHashMap, ConcurrentHashMap.class, "clear", "clear()V", 0);
        this.v = (byte) 0;
    }
}
