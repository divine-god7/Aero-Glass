package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class oa implements ai0 {
    public final View o;
    public final fv4 p;
    public final ai0 q;
    public final AtomicReference r = new AtomicReference(null);

    public oa(View view, fv4 fv4Var, ai0 ai0Var) {
        this.o = view;
        this.p = fv4Var;
        this.q = ai0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(defpackage.wp2 r5, defpackage.pe0 r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.ma
            if (r0 == 0) goto L13
            r0 = r6
            ma r0 = (defpackage.ma) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            ma r0 = new ma
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.r
            int r1 = r0.t
            r2 = 1
            if (r1 == 0) goto L2b
            if (r1 == r2) goto L27
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            return
        L27:
            defpackage.u42.R(r6)
            goto L4c
        L2b:
            defpackage.u42.R(r6)
            m r6 = new m
            r6.<init>(r5, r4, r2)
            n r5 = new n
            r1 = 2
            r3 = 0
            r5.<init>(r4, r3, r1)
            r0.t = r2
            en0 r1 = new en0
            java.util.concurrent.atomic.AtomicReference r4 = r4.r
            r1.<init>(r6, r4, r5, r3)
            java.lang.Object r4 = defpackage.n63.o(r1, r0)
            bi0 r5 = defpackage.bi0.o
            if (r4 != r5) goto L4c
            return
        L4c:
            defpackage.kp.o()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa.a(wp2, pe0):void");
    }

    @Override // defpackage.ai0
    public final rh0 j() {
        return this.q.j();
    }
}
