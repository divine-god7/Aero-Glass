package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gx2 {
    public final Context a;
    public final gk2 b;
    public final xb3 c;
    public final x10 d;
    public volatile boolean e;
    public volatile hz2 f;
    public volatile boolean g;
    public long h;
    public ai0 i;
    public final th0 j;
    public final AtomicInteger k;
    public volatile float l;
    public final kn4 m;
    public volatile Long n;
    public final ay3 o;
    public final kn4 p;
    public final ay3 q;
    public final iz2 r;
    public final Handler s;
    public final yw2 t;
    public final z7 u;
    public final zw2 v;
    public final yd2 w;
    public zm4 x;
    public volatile boolean y;
    public final yw2 z;

    /* JADX WARN: Type inference failed for: r3v4, types: [yw2] */
    /* JADX WARN: Type inference failed for: r5v12, types: [yw2] */
    public gx2(Context context, gk2 gk2Var, xb3 xb3Var, x10 x10Var) {
        gk2Var.getClass();
        xb3Var.getClass();
        x10Var.getClass();
        this.a = context;
        this.b = gk2Var;
        this.c = xb3Var;
        this.d = x10Var;
        lq0 lq0Var = vw0.a;
        bq0 bq0Var = bq0.q;
        final byte b = 1;
        this.j = bq0Var.I(1);
        final byte b2 = 0;
        this.k = new AtomicInteger(0);
        this.l = 0.5f;
        kn4 f = o35.f(0);
        this.m = f;
        this.o = or4.e(f);
        kn4 f2 = o35.f(null);
        this.p = f2;
        this.q = or4.e(f2);
        this.r = new iz2(new iz1(this, (byte) 15));
        this.s = new Handler(Looper.getMainLooper());
        this.t = new Runnable(this) { // from class: yw2
            public final /* synthetic */ gx2 p;

            {
                this.p = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                gx2 gx2Var = this.p;
                switch (b3) {
                    case u42.s /* 0 */:
                        iz2 iz2Var = gx2Var.r;
                        if (iz2Var.b && !iz2Var.c) {
                            iz2Var.b = false;
                            iz2Var.a.k(lw2.q);
                            break;
                        }
                        break;
                    default:
                        gx2Var.y = false;
                        gx2Var.c("com.siddastic.launcher.lock.HOME_UNDER_LOCK", "");
                        break;
                }
            }
        };
        this.u = new z7(this, (byte) 4);
        this.v = new zw2(this);
        Executor J = bq0Var.J();
        this.w = new yd2(J == null ? new tw0(bq0Var) : J, new la(this, (byte) 26));
        this.z = new Runnable(this) { // from class: yw2
            public final /* synthetic */ gx2 p;

            {
                this.p = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                gx2 gx2Var = this.p;
                switch (b3) {
                    case u42.s /* 0 */:
                        iz2 iz2Var = gx2Var.r;
                        if (iz2Var.b && !iz2Var.c) {
                            iz2Var.b = false;
                            iz2Var.a.k(lw2.q);
                            break;
                        }
                        break;
                    default:
                        gx2Var.y = false;
                        gx2Var.c("com.siddastic.launcher.lock.HOME_UNDER_LOCK", "");
                        break;
                }
            }
        };
    }

    public final void a() {
        if (this.e && this.y) {
            this.s.removeCallbacks(this.z);
            this.s.postDelayed(this.z, 1000L);
        }
    }

    public final boolean b() {
        return this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x011d, code lost:
    
        if (r21.equals("com.siddastic.launcher.lock.HOME_UNDER_LOCK") == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0130, code lost:
    
        if (r4 != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x013e, code lost:
    
        if (r4 != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0114, code lost:
    
        if (r21.equals("com.siddastic.launcher.lock.CALL_ENDED") == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0120, code lost:
    
        if (r11 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0122, code lost:
    
        if (r2 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0124, code lost:
    
        if (r4 != false) goto L105;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:101:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x025a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(java.lang.String r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx2.c(java.lang.String, java.lang.String):void");
    }

    public final String d() {
        Long l = this.n;
        if (l != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - l.longValue();
            if (0 <= elapsedRealtime && elapsedRealtime < 5001) {
                return ", " + elapsedRealtime + " ms after the display turned on";
            }
        }
        return "";
    }

    public final void e(me0 me0Var) {
        me0Var.getClass();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        Context context = this.a;
        ne0 ne0Var = null;
        o35.V(context, this.u, intentFilter, null, 4);
        DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
        if (displayManager != null) {
            displayManager.registerDisplayListener(this.v, this.s);
        }
        yd2 yd2Var = this.w;
        byte b = 0;
        byte b2 = 1;
        byte b3 = 3;
        if (yd2Var.d.compareAndSet(false, true)) {
            yd2Var.a.execute(new pc(yd2Var, b3));
        }
        this.i = me0Var;
        kp0.M(me0Var, null, new dx2(this, ne0Var, b), 3);
        kp0.M(me0Var, null, new dx2(this, ne0Var, b2), 3);
    }
}
