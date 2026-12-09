package defpackage;

import android.view.ViewGroup;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class ml5 {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.jl5 a(defpackage.a0 r7, defpackage.wb0 r8, defpackage.ab0 r9) {
        /*
            java.util.concurrent.atomic.AtomicBoolean r0 = defpackage.xs1.a
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            r3 = 0
            if (r0 == 0) goto L41
            r0 = 6
            i10 r0 = defpackage.e44.g(r2, r0, r3)
            gr4 r4 = defpackage.jd.A
            java.lang.Object r4 = r4.getValue()
            rh0 r4 = (defpackage.rh0) r4
            me0 r4 = defpackage.n63.c(r4)
            s4 r5 = new s4
            r5.<init>(r0, r3)
            r6 = 3
            defpackage.kp0.M(r4, r3, r5, r6)
            e6 r4 = new e6
            r5 = 8
            r4.<init>(r0, r5)
            java.lang.Object r0 = defpackage.ej4.c
            monitor-enter(r0)
            java.util.List r5 = defpackage.ej4.i     // Catch: java.lang.Throwable -> L3e
            java.util.Collection r5 = (java.util.Collection) r5     // Catch: java.lang.Throwable -> L3e
            java.util.ArrayList r4 = defpackage.v70.G0(r5, r4)     // Catch: java.lang.Throwable -> L3e
            defpackage.ej4.i = r4     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r0)
            defpackage.ej4.c()
            goto L41
        L3e:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        L41:
            int r0 = r7.getChildCount()
            if (r0 <= 0) goto L5b
            android.view.View r0 = r7.getChildAt(r1)
            boolean r1 = r0 instanceof defpackage.n6
            if (r1 == 0) goto L52
            n6 r0 = (defpackage.n6) r0
            goto L53
        L52:
            r0 = r3
        L53:
            if (r0 == 0) goto L59
            r0.setComposeViewContext(r8)
            goto L5f
        L59:
            r0 = r3
            goto L5f
        L5b:
            r7.removeAllViews()
            goto L59
        L5f:
            if (r0 != 0) goto L73
            n6 r0 = new n6
            android.content.Context r1 = r7.getContext()
            r0.<init>(r1, r8)
            android.view.View r1 = r0.getView()
            android.view.ViewGroup$LayoutParams r4 = defpackage.ml5.a
            r7.addView(r1, r4)
        L73:
            r0.setComposeViewContext(r8)
            wb0 r7 = r7.getComposeViewContext$ui()
            if (r7 == 0) goto L82
            r8.e()
            r0.setComposeViewContextIncrementedDuringInit$ui(r2)
        L82:
            r7 = 2131296478(0x7f0900de, float:1.8210874E38)
            java.lang.Object r1 = r0.getTag(r7)
            boolean r2 = r1 instanceof defpackage.jl5
            if (r2 == 0) goto L90
            r3 = r1
            jl5 r3 = (defpackage.jl5) r3
        L90:
            if (r3 != 0) goto Lac
            jl5 r3 = new jl5
            h45 r1 = new h45
            gl2 r2 = r0.getRoot()
            r1.<init>(r2)
            fc0 r2 = r8.c()
            kc0 r4 = new kc0
            r4.<init>(r2, r1)
            r3.<init>(r0, r4)
            r0.setTag(r7, r3)
        Lac:
            r3.b(r9)
            fc0 r7 = r8.c()
            ll5 r8 = new ll5
            r8.<init>(r7)
            r0.setFrameEndScheduler$ui(r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml5.a(a0, wb0, ab0):jl5");
    }
}
