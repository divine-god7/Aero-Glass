package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hv6 extends e86 {
    public final uu6 q;
    public hd6 r;
    public volatile Boolean s;
    public final nt6 t;
    public ScheduledExecutorService u;
    public final fw6 v;
    public final ArrayList w;
    public final nt6 x;

    public hv6(ui6 ui6Var) {
        super(ui6Var);
        this.w = new ArrayList();
        this.v = new fw6(ui6Var.y);
        this.q = new uu6(this);
        this.t = new nt6(this, ui6Var, (byte) 0);
        this.x = new nt6(this, ui6Var, (byte) 1);
    }

    @Override // defpackage.e86
    public final boolean U() {
        return false;
    }

    public final void V(AtomicReference atomicReference) {
        G();
        S();
        g0(new d14(this, atomicReference, i0(false)));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W(android.os.Bundle r8) {
        /*
            r7 = this;
            r7.G()
            r7.S()
            rx5 r4 = new rx5
            r4.<init>(r8)
            r7.e0()
            java.lang.Object r0 = r7.o
            ui6 r0 = (defpackage.ui6) r0
            aw5 r1 = r0.r
            r2 = 0
            tc6 r3 = defpackage.xc6.N0
            boolean r1 = r1.b0(r2, r3)
            r2 = 0
            if (r1 == 0) goto L59
            na6 r0 = r0.n()
            java.lang.Object r1 = r0.o
            ui6 r1 = (defpackage.ui6) r1
            vy6 r3 = r1.w
            gf6 r1 = r1.t
            defpackage.ui6.k(r3)
            byte[] r3 = defpackage.vy6.D0(r4)
            if (r3 != 0) goto L3f
            defpackage.ui6.m(r1)
            af6 r0 = r1.u
            java.lang.String r1 = "Null default event parameters; not writing to database"
            r0.a(r1)
        L3d:
            r0 = r2
            goto L54
        L3f:
            int r5 = r3.length
            r6 = 131072(0x20000, float:1.83671E-40)
            if (r5 <= r6) goto L4f
            defpackage.ui6.m(r1)
            af6 r0 = r1.u
            java.lang.String r1 = "Default event parameters too long for local database. Sending directly to service"
            r0.a(r1)
            goto L3d
        L4f:
            r1 = 4
            boolean r0 = r0.Y(r1, r3)
        L54:
            if (r0 == 0) goto L59
            r0 = 1
            r3 = r0
            goto L5a
        L59:
            r3 = r2
        L5a:
            k57 r2 = r7.i0(r2)
            sn6 r0 = new sn6
            r1 = r7
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r1.g0(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hv6.W(android.os.Bundle):void");
    }

    public final void X() {
        G();
        S();
        if (j0()) {
            return;
        }
        if (Y()) {
            uu6 uu6Var = this.q;
            hv6 hv6Var = uu6Var.q;
            hv6Var.G();
            Context context = ((ui6) hv6Var.o).o;
            synchronized (uu6Var) {
                try {
                    if (uu6Var.o) {
                        gf6 gf6Var = ((ui6) uu6Var.q.o).t;
                        ui6.m(gf6Var);
                        gf6Var.B.a("Connection attempt already in progress");
                        return;
                    } else {
                        if (uu6Var.p != null && (uu6Var.p.e() || uu6Var.p.isConnected())) {
                            gf6 gf6Var2 = ((ui6) uu6Var.q.o).t;
                            ui6.m(gf6Var2);
                            gf6Var2.B.a("Already awaiting connection attempt");
                            return;
                        }
                        uu6Var.p = new ie6(context, Looper.getMainLooper(), g17.a(context), jt1.b, 93, uu6Var, uu6Var, null);
                        gf6 gf6Var3 = ((ui6) uu6Var.q.o).t;
                        ui6.m(gf6Var3);
                        gf6Var3.B.a("Connecting to remote service");
                        uu6Var.o = true;
                        o35.t(uu6Var.p);
                        uu6Var.p.l();
                        return;
                    }
                } finally {
                }
            }
        }
        ui6 ui6Var = (ui6) this.o;
        if (ui6Var.r.T()) {
            return;
        }
        List<ResolveInfo> queryIntentServices = ui6Var.o.getPackageManager().queryIntentServices(new Intent().setClassName(ui6Var.o, "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            gf6 gf6Var4 = ui6Var.t;
            ui6.m(gf6Var4);
            gf6Var4.t.a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(ui6Var.o, "com.google.android.gms.measurement.AppMeasurementService"));
        uu6 uu6Var2 = this.q;
        hv6 hv6Var2 = uu6Var2.q;
        hv6Var2.G();
        Context context2 = ((ui6) hv6Var2.o).o;
        k44 l = k44.l();
        synchronized (uu6Var2) {
            try {
                boolean z = uu6Var2.o;
                hv6 hv6Var3 = uu6Var2.q;
                ui6 ui6Var2 = (ui6) hv6Var3.o;
                if (z) {
                    gf6 gf6Var5 = ui6Var2.t;
                    ui6.m(gf6Var5);
                    gf6Var5.B.a("Connection attempt already in progress");
                } else {
                    gf6 gf6Var6 = ui6Var2.t;
                    ui6.m(gf6Var6);
                    gf6Var6.B.a("Using local app measurement service");
                    uu6Var2.o = true;
                    l.i0(context2, context2.getClass().getName(), intent, hv6Var3.q, 129, null);
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Y() {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hv6.Y():boolean");
    }

    public final void Z() {
        G();
        S();
        uu6 uu6Var = this.q;
        if (uu6Var.p != null && (uu6Var.p.isConnected() || uu6Var.p.e())) {
            uu6Var.p.n();
        }
        uu6Var.p = null;
        try {
            k44.l().u(((ui6) this.o).o, uu6Var);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.r = null;
    }

    public final boolean a0() {
        G();
        S();
        if (!Y()) {
            return true;
        }
        vy6 vy6Var = ((ui6) this.o).w;
        ui6.k(vy6Var);
        return vy6Var.F0() >= ((Integer) xc6.I0.a(null)).intValue();
    }

    public final boolean b0() {
        G();
        S();
        if (!Y()) {
            return true;
        }
        vy6 vy6Var = ((ui6) this.o).w;
        ui6.k(vy6Var);
        return vy6Var.F0() >= 234200;
    }

    public final boolean c0() {
        G();
        S();
        if (!Y()) {
            return true;
        }
        vy6 vy6Var = ((ui6) this.o).w;
        ui6.k(vy6Var);
        return vy6Var.F0() >= 241200;
    }

    public final void d0(ComponentName componentName) {
        G();
        if (this.r != null) {
            this.r = null;
            gf6 gf6Var = ((ui6) this.o).t;
            ui6.m(gf6Var);
            gf6Var.B.b(componentName, "Disconnected from device MeasurementService");
            G();
            X();
        }
    }

    public final void e0() {
        ((ui6) this.o).getClass();
    }

    public final void f0() {
        G();
        fw6 fw6Var = this.v;
        fw6Var.getClass();
        fw6Var.a = SystemClock.elapsedRealtime();
        aw5 aw5Var = ((ui6) this.o).r;
        this.t.b(((Long) xc6.i0.a(null)).longValue());
    }

    public final void g0(Runnable runnable) {
        G();
        if (j0()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.w;
        long size = arrayList.size();
        ui6 ui6Var = (ui6) this.o;
        aw5 aw5Var = ui6Var.r;
        if (size >= 1000) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.t.a("Discarding data. Max runnable queue size reached");
        } else {
            arrayList.add(runnable);
            this.x.b(60000L);
            X();
        }
    }

    public final void h0() {
        G();
        ui6 ui6Var = (ui6) this.o;
        gf6 gf6Var = ui6Var.t;
        ui6.m(gf6Var);
        af6 af6Var = gf6Var.B;
        ArrayList arrayList = this.w;
        af6Var.b(Integer.valueOf(arrayList.size()), "Processing queued up service tasks");
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            try {
                ((Runnable) obj).run();
            } catch (RuntimeException e) {
                gf6 gf6Var2 = ui6Var.t;
                ui6.m(gf6Var2);
                gf6Var2.t.b(e, "Task exception while flushing queue");
            }
        }
        arrayList.clear();
        this.x.d();
    }

    public final k57 i0(boolean z) {
        long abs;
        Pair pair;
        ui6 ui6Var = (ui6) this.o;
        ui6Var.getClass();
        yd6 q = ui6Var.q();
        String str = null;
        if (z) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            ui6 ui6Var2 = (ui6) gf6Var.o;
            zg6 zg6Var = ui6Var2.s;
            ui6.k(zg6Var);
            if (zg6Var.s != null) {
                zg6 zg6Var2 = ui6Var2.s;
                ui6.k(zg6Var2);
                c15 c15Var = zg6Var2.s;
                zg6 zg6Var3 = (zg6) c15Var.q;
                zg6Var3.G();
                zg6Var3.G();
                long j = ((zg6) c15Var.q).W().getLong("health_monitor:start", 0L);
                if (j == 0) {
                    c15Var.f();
                    abs = 0;
                } else {
                    ((ui6) zg6Var3.o).y.getClass();
                    abs = Math.abs(j - System.currentTimeMillis());
                }
                long j2 = c15Var.p;
                if (abs >= j2) {
                    if (abs > j2 + j2) {
                        c15Var.f();
                    } else {
                        String string = zg6Var3.W().getString("health_monitor:value", null);
                        long j3 = zg6Var3.W().getLong("health_monitor:count", 0L);
                        c15Var.f();
                        pair = (string == null || j3 <= 0) ? zg6.L : new Pair(string, Long.valueOf(j3));
                        if (pair != null && pair != zg6.L) {
                            String valueOf = String.valueOf(pair.second);
                            String str2 = (String) pair.first;
                            StringBuilder sb = new StringBuilder(valueOf.length() + 1 + String.valueOf(str2).length());
                            sb.append(valueOf);
                            sb.append(':');
                            sb.append(str2);
                            str = sb.toString();
                        }
                    }
                }
                pair = null;
                if (pair != null) {
                    String valueOf2 = String.valueOf(pair.second);
                    String str22 = (String) pair.first;
                    StringBuilder sb2 = new StringBuilder(valueOf2.length() + 1 + String.valueOf(str22).length());
                    sb2.append(valueOf2);
                    sb2.append(':');
                    sb2.append(str22);
                    str = sb2.toString();
                }
            }
        }
        return q.V(str);
    }

    public final boolean j0() {
        G();
        S();
        return this.r != null;
    }

    public final void k0(List list) {
        G();
        S();
        if (((ui6) this.o).r.b0(null, xc6.Q0)) {
            g0(new d14((byte) 12, this, i0(true), list, false));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x047e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x047e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x041c A[Catch: all -> 0x0458, TRY_ENTER, TryCatch #30 {all -> 0x0458, blocks: (B:182:0x0448, B:210:0x041c, B:212:0x0422, B:213:0x0425, B:202:0x0469, B:350:0x038a, B:354:0x0394, B:355:0x03a7), top: B:181:0x0448 }] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x047e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x02cf A[Catch: all -> 0x01eb, SQLiteException -> 0x02a9, SQLiteDatabaseLockedException -> 0x02ae, SQLiteFullException -> 0x02b2, TryCatch #44 {all -> 0x01eb, blocks: (B:163:0x01c4, B:171:0x01da, B:173:0x01df, B:222:0x0209, B:223:0x020c, B:220:0x0205, B:241:0x0218, B:244:0x022c, B:246:0x0244, B:249:0x024d, B:250:0x0250, B:252:0x023e, B:255:0x0254, B:258:0x0268, B:260:0x0280, B:265:0x028a, B:266:0x028d, B:263:0x027a, B:276:0x0291, B:284:0x02a5, B:286:0x02cf, B:294:0x02d9, B:295:0x02dc, B:300:0x02c9, B:271:0x02eb, B:273:0x02f6, B:347:0x0373), top: B:162:0x01c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0637 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x06b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l0(defpackage.hd6 r80, defpackage.g1 r81, defpackage.k57 r82) {
        /*
            Method dump skipped, instructions count: 1892
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hv6.l0(hd6, g1, k57):void");
    }

    public final void m0(at5 at5Var) {
        boolean Y;
        G();
        S();
        ui6 ui6Var = (ui6) this.o;
        ui6Var.getClass();
        na6 n = ui6Var.n();
        ui6 ui6Var2 = (ui6) n.o;
        ui6.k(ui6Var2.w);
        byte[] D0 = vy6.D0(at5Var);
        if (D0.length > 131072) {
            gf6 gf6Var = ui6Var2.t;
            ui6.m(gf6Var);
            gf6Var.u.a("Conditional user property too long for local database. Sending directly to service");
            Y = false;
        } else {
            Y = n.Y(2, D0);
        }
        g0(new us6(this, i0(true), Y, new at5(at5Var)));
    }
}
