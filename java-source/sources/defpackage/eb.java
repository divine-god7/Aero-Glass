package defpackage;

import android.os.Trace;
import android.view.Choreographer;
import android.view.View;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class eb implements wu3, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {
    public static long v;
    public final View o;
    public boolean q;
    public boolean t;
    public long u;
    public final PriorityQueue p = new PriorityQueue(11, new cb(0));
    public final Choreographer r = Choreographer.getInstance();
    public final db s = new db();

    /* JADX WARN: Code restructure failed: missing block: B:7:0x003d, code lost:
    
        if (r0 >= 30.0f) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public eb(android.view.View r5) {
        /*
            r4 = this;
            r4.<init>()
            r4.o = r5
            java.util.PriorityQueue r0 = new java.util.PriorityQueue
            cb r1 = new cb
            r2 = 0
            r1.<init>(r2)
            r2 = 11
            r0.<init>(r2, r1)
            r4.p = r0
            android.view.Choreographer r0 = android.view.Choreographer.getInstance()
            r4.r = r0
            db r0 = new db
            r0.<init>()
            r4.s = r0
            long r0 = defpackage.eb.v
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L49
            android.view.Display r0 = r5.getDisplay()
            boolean r1 = r5.isInEditMode()
            if (r1 != 0) goto L40
            if (r0 == 0) goto L40
            float r0 = r0.getRefreshRate()
            r1 = 1106247680(0x41f00000, float:30.0)
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 < 0) goto L40
            goto L42
        L40:
            r0 = 1114636288(0x42700000, float:60.0)
        L42:
            r1 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r1 = r1 / r0
            long r0 = (long) r1
            defpackage.eb.v = r0
        L49:
            r5.addOnAttachStateChangeListener(r4)
            boolean r5 = r5.isAttachedToWindow()
            if (r5 == 0) goto L55
            r5 = 1
            r4.t = r5
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb.<init>(android.view.View):void");
    }

    @Override // defpackage.wu3
    public final void a(vu3 vu3Var) {
        this.p.add(new lv3(1, vu3Var));
        if (this.q) {
            return;
        }
        this.q = true;
        this.o.post(this);
    }

    public final boolean b() {
        db dbVar = this.s;
        long a = dbVar.a();
        Trace.setCounter("compose:lazy:prefetch:available_time_nanos", a);
        boolean z = true;
        if (a > 0) {
            PriorityQueue priorityQueue = this.p;
            Object peek = priorityQueue.peek();
            peek.getClass();
            if (!((lv3) peek).b.c(dbVar)) {
                priorityQueue.poll();
                z = false;
            }
            dbVar.a = false;
        }
        return z;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.t) {
            this.u = j;
            this.o.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.t = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.t = false;
        this.o.removeCallbacks(this);
        this.r.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        PriorityQueue priorityQueue = this.p;
        if (!priorityQueue.isEmpty() && this.q && this.t) {
            View view = this.o;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime());
                boolean z = System.nanoTime() > (2 * v) + nanos;
                db dbVar = this.s;
                dbVar.a = z;
                dbVar.b = Math.max(this.u, nanos) + v;
                boolean z2 = false;
                while (!priorityQueue.isEmpty() && !z2) {
                    if (dbVar.a) {
                        Trace.beginSection("compose:lazy:prefetch:idle_frame");
                        try {
                            z2 = b();
                        } finally {
                            Trace.endSection();
                        }
                    } else {
                        z2 = b();
                    }
                }
                if (z2) {
                    this.r.postFrameCallback(this);
                } else {
                    this.q = false;
                }
                Trace.setCounter("compose:lazy:prefetch:available_time_nanos", 0L);
                return;
            }
        }
        this.q = false;
    }
}
