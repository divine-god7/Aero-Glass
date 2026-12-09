package defpackage;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mr6 extends e86 {
    public final hh6 A;
    public boolean B;
    public qn6 C;
    public uq6 D;
    public qn6 E;
    public volatile ExecutorService F;
    public final AtomicBoolean G;
    public final tz5 H;
    public x76 q;
    public lx5 r;
    public final CopyOnWriteArraySet s;
    public boolean t;
    public final AtomicReference u;
    public final Object v;
    public fo4 w;
    public c96 x;
    public final AtomicLong y;
    public long z;

    public mr6(ui6 ui6Var) {
        super(ui6Var);
        this.s = new CopyOnWriteArraySet();
        this.v = new Object();
        this.B = true;
        this.G = new AtomicBoolean(false);
        this.H = new tz5(this, (byte) 23);
        this.u = new AtomicReference();
        this.x = c96.c;
        this.z = -1L;
        this.y = new AtomicLong(0L);
        this.A = new hh6(ui6Var);
    }

    @Override // defpackage.e86
    public final boolean U() {
        return false;
    }

    public final void V(q86 q86Var, boolean z) {
        m30 m30Var = new m30(this, q86Var, false, (byte) 17);
        if (z) {
            G();
            m30Var.run();
        } else {
            xb6 xb6Var = ((ui6) this.o).u;
            ui6.m(xb6Var);
            xb6Var.b0(m30Var);
        }
    }

    public final void W(c96 c96Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        c96 c96Var2;
        S();
        int i = c96Var.b;
        if (i != -10) {
            t86 t86Var = (t86) c96Var.a.get(z86.p);
            if (t86Var == null) {
                t86Var = t86.p;
            }
            t86 t86Var2 = t86.p;
            if (t86Var == t86Var2) {
                t86 t86Var3 = (t86) c96Var.a.get(z86.q);
                if (t86Var3 == null) {
                    t86Var3 = t86Var2;
                }
                if (t86Var3 == t86Var2) {
                    gf6 gf6Var = ((ui6) this.o).t;
                    ui6.m(gf6Var);
                    gf6Var.y.a("Ignoring empty consent settings");
                    return;
                }
            }
        }
        synchronized (this.v) {
            try {
                z2 = false;
                if (c96.l(i, this.x.b)) {
                    c96 c96Var3 = this.x;
                    EnumMap enumMap = c96Var.a;
                    z86[] z86VarArr = (z86[]) enumMap.keySet().toArray(new z86[0]);
                    int length = z86VarArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            z3 = false;
                            break;
                        }
                        z86 z86Var = z86VarArr[i2];
                        t86 t86Var4 = (t86) enumMap.get(z86Var);
                        t86 t86Var5 = (t86) c96Var3.a.get(z86Var);
                        t86 t86Var6 = t86.r;
                        if (t86Var4 == t86Var6 && t86Var5 != t86Var6) {
                            z3 = true;
                            break;
                        }
                        i2++;
                    }
                    z86 z86Var2 = z86.q;
                    if (c96Var.i(z86Var2) && !this.x.i(z86Var2)) {
                        z2 = true;
                    }
                    c96Var = c96Var.k(this.x);
                    this.x = c96Var;
                    z4 = z2;
                    z2 = true;
                } else {
                    z3 = false;
                    z4 = false;
                }
                c96Var2 = c96Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            gf6 gf6Var2 = ((ui6) this.o).t;
            ui6.m(gf6Var2);
            gf6Var2.z.b(c96Var2, "Ignoring lower-priority consent settings, proposed settings");
            return;
        }
        long andIncrement = this.y.getAndIncrement();
        if (z3) {
            this.u.set(null);
            vp6 vp6Var = new vp6(this, c96Var2, andIncrement, z4, (byte) 0);
            if (z) {
                G();
                vp6Var.run();
                return;
            } else {
                xb6 xb6Var = ((ui6) this.o).u;
                ui6.m(xb6Var);
                xb6Var.d0(vp6Var);
                return;
            }
        }
        vp6 vp6Var2 = new vp6(this, c96Var2, andIncrement, z4, (byte) 1);
        if (z) {
            G();
            vp6Var2.run();
        } else if (i == 30 || i == -10) {
            xb6 xb6Var2 = ((ui6) this.o).u;
            ui6.m(xb6Var2);
            xb6Var2.d0(vp6Var2);
        } else {
            xb6 xb6Var3 = ((ui6) this.o).u;
            ui6.m(xb6Var3);
            xb6Var3.b0(vp6Var2);
        }
    }

    public final dw5 X() {
        G();
        hv6 o = ((ui6) this.o).o();
        ui6 ui6Var = (ui6) o.o;
        o.G();
        o.S();
        hd6 hd6Var = o.r;
        if (hd6Var == null) {
            o.X();
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.A.a("Failed to get consents; not connected to service yet.");
            return null;
        }
        try {
            dw5 G = hd6Var.G(o.i0(false));
            o.f0();
            return G;
        } catch (RemoteException e) {
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.t.b(e, "Failed to get consents; remote exception");
            return null;
        }
    }

    public final void Y(Runnable runnable) {
        S();
        ui6 ui6Var = (ui6) this.o;
        gf6 gf6Var = ui6Var.t;
        ui6.m(gf6Var);
        gf6Var.B.b(Thread.currentThread().getName(), "[sgtm] retrieveAndUploadBatches called from");
        if (!ui6Var.r.b0(null, xc6.L)) {
            m0(runnable);
            return;
        }
        if (!this.G.compareAndSet(false, true)) {
            gf6 gf6Var2 = ((ui6) this.o).t;
            ui6.m(gf6Var2);
            gf6Var2.B.b(Thread.currentThread().getName(), "[sgtm] Already retrieving batches, skip this call from");
            runnable.run();
            return;
        }
        try {
            ExecutorService executorService = this.F;
            if (executorService == null) {
                synchronized (this) {
                    try {
                        executorService = this.F;
                        if (executorService == null) {
                            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new z56(this));
                            threadPoolExecutor.allowCoreThreadTimeOut(true);
                            executorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
                            this.F = executorService;
                        }
                    } finally {
                    }
                }
            }
            executorService.execute(new m30((Object) this, (Object) runnable, (byte) 18));
        } catch (RejectedExecutionException e) {
            gf6 gf6Var3 = ((ui6) this.o).t;
            ui6.m(gf6Var3);
            gf6Var3.w.b(e, "[sgtm] Failed to schedule batch upload");
            this.G.set(false);
            runnable.run();
        }
    }

    public final void Z(c96 c96Var) {
        G();
        boolean z = (c96Var.i(z86.q) && c96Var.i(z86.p)) || ((ui6) this.o).o().a0();
        ui6 ui6Var = (ui6) this.o;
        xb6 xb6Var = ui6Var.u;
        ui6.m(xb6Var);
        xb6Var.G();
        if (z != ui6Var.O) {
            xb6 xb6Var2 = ui6Var.u;
            ui6.m(xb6Var2);
            xb6Var2.G();
            ui6Var.O = z;
            zg6 zg6Var = ((ui6) this.o).s;
            ui6.k(zg6Var);
            zg6Var.G();
            Boolean valueOf = zg6Var.W().contains("measurement_enabled_from_api") ? Boolean.valueOf(zg6Var.W().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || valueOf == null || valueOf.booleanValue()) {
                n0(Boolean.valueOf(z), false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        if (r4 > 500) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008f, code lost:
    
        if (r6 > 500) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a0(java.lang.String r15, java.lang.String r16, android.os.Bundle r17, boolean r18, boolean r19, long r20, long r22) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr6.a0(java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean, long, long):void");
    }

    public final void b0() {
        zg6 zg6Var;
        String str;
        String str2;
        Object obj;
        pz3 g;
        gf6 gf6Var;
        int i;
        f96 f96Var;
        G();
        ui6 ui6Var = (ui6) this.o;
        gf6 gf6Var2 = ui6Var.t;
        ui6.m(gf6Var2);
        gf6Var2.A.a("Handle tcf update.");
        zg6 zg6Var2 = ui6Var.s;
        ui6.k(zg6Var2);
        l96 l96Var = new l96(zg6Var2.X());
        if (l96Var.o) {
            pz3 pz3Var = l96Var.b;
            uq5 uq5Var = uq5.p;
            vq5 vq5Var = (vq5) pz3Var.get(uq5Var);
            uq5 uq5Var2 = uq5.r;
            vq5 vq5Var2 = (vq5) pz3Var.get(uq5Var2);
            zg6Var = zg6Var2;
            uq5 uq5Var3 = uq5.s;
            vq5 vq5Var3 = (vq5) pz3Var.get(uq5Var3);
            str = "0";
            uq5 uq5Var4 = uq5.t;
            vq5 vq5Var4 = (vq5) pz3Var.get(uq5Var4);
            a9 a9Var = new a9(4);
            a9Var.k("Version", "2");
            str2 = "1";
            a9Var.k("VendorConsent", true != l96Var.m ? str : str2);
            a9Var.k("VendorLegitimateInterest", true != l96Var.n ? str : str2);
            a9Var.k("gdprApplies", l96Var.g != 1 ? str : str2);
            a9Var.k("EnableAdvertiserConsentMode", l96Var.f != 1 ? str : str2);
            a9Var.k("PolicyVersion", String.valueOf(l96Var.h));
            a9Var.k("CmpSdkID", String.valueOf(l96Var.e));
            a9Var.k("PurposeOneTreatment", l96Var.i != 1 ? str : str2);
            a9Var.k("PublisherCC", l96Var.j);
            vq5 vq5Var5 = vq5.s;
            a9Var.k("PublisherRestrictions1", String.valueOf(vq5Var != null ? vq5Var.zza() : vq5Var5.zza()));
            a9Var.k("PublisherRestrictions3", String.valueOf(vq5Var2 != null ? vq5Var2.zza() : vq5Var5.zza()));
            a9Var.k("PublisherRestrictions4", String.valueOf(vq5Var3 != null ? vq5Var3.zza() : vq5Var5.zza()));
            a9Var.k("PublisherRestrictions7", String.valueOf(vq5Var4 != null ? vq5Var4.zza() : vq5Var5.zza()));
            obj = "EnableAdvertiserConsentMode";
            a9Var.l(pz3.b(4, new Object[]{"Purpose1", l96Var.c(uq5Var), "Purpose3", l96Var.c(uq5Var2), "Purpose4", l96Var.c(uq5Var3), "Purpose7", l96Var.c(uq5Var4)}, null));
            a9Var.l(pz3.b(5, new Object[]{"AuthorizePurpose1", true != l96Var.a(uq5Var) ? str : str2, "AuthorizePurpose3", true != l96Var.a(uq5Var2) ? str : str2, "AuthorizePurpose4", true != l96Var.a(uq5Var3) ? str : str2, "AuthorizePurpose7", true != l96Var.a(uq5Var4) ? str : str2, "PurposeDiagnostics", new String(l96Var.d)}, null));
            g = a9Var.g(true);
        } else {
            g = pz3.r;
            zg6Var = zg6Var2;
            obj = "EnableAdvertiserConsentMode";
            str2 = "1";
            str = "0";
        }
        f96 f96Var2 = new f96(g);
        ui6.m(gf6Var2);
        af6 af6Var = gf6Var2.B;
        af6Var.b(f96Var2, "Tcf preferences read");
        zg6Var.G();
        String string = zg6Var.W().getString("stored_tcf_param", "");
        HashMap hashMap = new HashMap();
        if (TextUtils.isEmpty(string)) {
            f96Var = new f96(hashMap);
            gf6Var = gf6Var2;
            i = 0;
        } else {
            String[] split = string.split(";");
            int length = split.length;
            int i2 = 0;
            while (i2 < length) {
                String[] split2 = split[i2].split("=");
                gf6 gf6Var3 = gf6Var2;
                if (split2.length >= 2 && l96.p.contains(split2[0])) {
                    hashMap.put(split2[0], split2[1]);
                }
                i2++;
                gf6Var2 = gf6Var3;
            }
            gf6Var = gf6Var2;
            i = 0;
            f96Var = new f96(hashMap);
        }
        zg6Var.G();
        String string2 = zg6Var.W().getString("stored_tcf_param", "");
        String a = f96Var2.a();
        if (a.equals(string2)) {
            return;
        }
        SharedPreferences.Editor edit = zg6Var.W().edit();
        edit.putString("stored_tcf_param", a);
        edit.apply();
        Bundle b = f96Var2.b();
        ui6.m(gf6Var);
        af6Var.b(b, "Consent generated from Tcf");
        if (b != Bundle.EMPTY) {
            ui6Var.y.getClass();
            v0(b, -30, System.currentTimeMillis());
        }
        Bundle bundle = new Bundle();
        HashMap hashMap2 = f96Var.a;
        String str3 = (hashMap2.isEmpty() || ((String) hashMap2.get("Version")) != null) ? str : str2;
        Bundle b2 = f96Var2.b();
        Bundle b3 = f96Var.b();
        bundle.putString("_tcfm", str3.concat((b2.size() == b3.size() && Objects.equals(b2.getString("ad_storage"), b3.getString("ad_storage")) && Objects.equals(b2.getString("ad_personalization"), b3.getString("ad_personalization")) && Objects.equals(b2.getString("ad_user_data"), b3.getString("ad_user_data"))) ? str : str2));
        HashMap hashMap3 = f96Var2.a;
        String str4 = (String) hashMap3.get("PurposeDiagnostics");
        if (TextUtils.isEmpty(str4)) {
            str4 = "200000";
        }
        bundle.putString("_tcfd2", str4);
        String str5 = str2;
        StringBuilder sb = new StringBuilder(str5);
        int i3 = -1;
        try {
            String str6 = (String) hashMap3.get("CmpSdkID");
            if (!TextUtils.isEmpty(str6)) {
                i3 = Integer.parseInt(str6);
            }
        } catch (NumberFormatException unused) {
        }
        if (i3 < 0 || i3 > 4095) {
            sb.append("00");
        } else {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i3 >> 6));
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i3 & 63));
        }
        int c = f96Var2.c();
        if (c < 0 || c > 63) {
            sb.append('0');
        } else {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(c));
        }
        int i4 = true != str5.equals(hashMap3.get("gdprApplies")) ? i : 2;
        int i5 = i4 | 4;
        if (str5.equals(hashMap3.get(obj))) {
            i5 = i4 | 12;
        }
        sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i5));
        bundle.putString("_tcfd", sb.toString());
        c0("auto", "_tcf", bundle);
    }

    public final void c0(String str, String str2, Bundle bundle) {
        G();
        ui6 ui6Var = (ui6) this.o;
        ui6Var.y.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        ui6Var.y.getClass();
        d0(currentTimeMillis, SystemClock.elapsedRealtime(), bundle, str, str2);
    }

    public final void d0(long j, long j2, Bundle bundle, String str, String str2) {
        G();
        boolean z = true;
        if (this.r != null && !vy6.y0(str2)) {
            z = false;
        }
        e0(str, str2, j, j2, bundle, true, z, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0484  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e0(java.lang.String r24, java.lang.String r25, long r26, long r28, android.os.Bundle r30, boolean r31, boolean r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 1504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr6.e0(java.lang.String, java.lang.String, long, long, android.os.Bundle, boolean, boolean, boolean):void");
    }

    public final void f0(String str, String str2, Object obj, boolean z, long j) {
        int i;
        int length;
        ui6 ui6Var = (ui6) this.o;
        if (z) {
            vy6 vy6Var = ui6Var.w;
            ui6.k(vy6Var);
            i = vy6Var.g1(str2);
        } else {
            vy6 vy6Var2 = ui6Var.w;
            ui6.k(vy6Var2);
            if (vy6Var2.a1("user property", str2)) {
                if (vy6Var2.c1("user property", pi6.a, null, str2)) {
                    aw5 aw5Var = ((ui6) vy6Var2.o).r;
                    if (vy6Var2.d1(24, "user property", str2)) {
                        i = 0;
                    }
                } else {
                    i = 15;
                }
            }
            i = 6;
        }
        tz5 tz5Var = this.H;
        if (i != 0) {
            ui6.k(ui6Var.w);
            String b0 = vy6.b0(24, str2, true);
            length = str2 != null ? str2.length() : 0;
            ui6.k(ui6Var.w);
            vy6.l0(tz5Var, null, i, "_ev", b0, length);
            return;
        }
        String str3 = str == null ? "app" : str;
        if (obj == null) {
            xb6 xb6Var = ui6Var.u;
            ui6.m(xb6Var);
            xb6Var.b0(new qc6(this, str3, str2, null, j, (byte) 2));
            return;
        }
        vy6 vy6Var3 = ui6Var.w;
        ui6.k(vy6Var3);
        int i0 = vy6Var3.i0(obj, str2);
        if (i0 == 0) {
            ui6.k(vy6Var3);
            Object j0 = vy6Var3.j0(obj, str2);
            if (j0 != null) {
                xb6 xb6Var2 = ui6Var.u;
                ui6.m(xb6Var2);
                xb6Var2.b0(new qc6(this, str3, str2, j0, j, (byte) 2));
                return;
            }
            return;
        }
        if ("_id".equals(str2) && ui6Var.r.b0(null, xc6.i1)) {
            xb6 xb6Var3 = ui6Var.u;
            ui6.m(xb6Var3);
            xb6Var3.b0(new in6(this, (byte) 2));
        }
        ui6.k(vy6Var3);
        String b02 = vy6.b0(24, str2, true);
        length = ((obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0;
        ui6.k(ui6Var.w);
        vy6.l0(tz5Var, null, i0, "_ev", b02, length);
    }

    public final void g0(long j, Object obj, String str, String str2) {
        String str3;
        Object obj2 = obj;
        ui6 ui6Var = (ui6) this.o;
        o35.q(str);
        o35.q(str2);
        G();
        S();
        if ("allow_personalized_ads".equals(str2)) {
            String str4 = "_npa";
            if (obj2 instanceof String) {
                String str5 = (String) obj2;
                if (!TextUtils.isEmpty(str5)) {
                    long j2 = true != "false".equals(str5.toLowerCase(Locale.ENGLISH)) ? 0L : 1L;
                    obj2 = Long.valueOf(j2);
                    zg6 zg6Var = ui6Var.s;
                    ui6.k(zg6Var);
                    zg6Var.A.c(j2 == 1 ? "true" : "false");
                    gf6 gf6Var = ui6Var.t;
                    ui6.m(gf6Var);
                    gf6Var.B.c("Setting user property(FE)", "non_personalized_ads(_npa)", obj2);
                    str3 = str4;
                }
            }
            if (obj2 == null) {
                zg6 zg6Var2 = ui6Var.s;
                ui6.k(zg6Var2);
                zg6Var2.A.c("unset");
            } else {
                str4 = str2;
            }
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.B.c("Setting user property(FE)", "non_personalized_ads(_npa)", obj2);
            str3 = str4;
        } else {
            str3 = str2;
        }
        Object obj3 = obj2;
        if (!ui6Var.g()) {
            gf6 gf6Var3 = ui6Var.t;
            ui6.m(gf6Var3);
            gf6Var3.B.a("User property not set since app measurement is disabled");
            return;
        }
        if (ui6Var.i()) {
            ky6 ky6Var = new ky6(j, obj3, str3, str);
            hv6 o = ui6Var.o();
            o.G();
            o.S();
            o.e0();
            na6 n = ((ui6) o.o).n();
            n.getClass();
            Parcel obtain = Parcel.obtain();
            boolean z = false;
            ky6Var.writeToParcel(obtain, 0);
            byte[] marshall = obtain.marshall();
            obtain.recycle();
            if (marshall.length > 131072) {
                gf6 gf6Var4 = ((ui6) n.o).t;
                ui6.m(gf6Var4);
                gf6Var4.u.a("User property too long for local database. Sending directly to service");
            } else {
                z = n.Y(1, marshall);
            }
            o.g0(new us6(o, o.i0(true), z, ky6Var, (byte) 0));
        }
    }

    public final void h0() {
        G();
        S();
        ui6 ui6Var = (ui6) this.o;
        if (ui6Var.i()) {
            aw5 aw5Var = ui6Var.r;
            ((ui6) aw5Var.o).getClass();
            Boolean d0 = aw5Var.d0("google_analytics_deferred_deep_link_enabled");
            byte b = 3;
            if (d0 != null && d0.booleanValue()) {
                gf6 gf6Var = ui6Var.t;
                ui6.m(gf6Var);
                gf6Var.A.a("Deferred Deep Link feature enabled.");
                xb6 xb6Var = ui6Var.u;
                ui6.m(xb6Var);
                xb6Var.b0(new in6(this, b));
            }
            hv6 o = ui6Var.o();
            o.G();
            o.S();
            k57 i0 = o.i0(true);
            o.e0();
            ui6 ui6Var2 = (ui6) o.o;
            ui6Var2.r.b0(null, xc6.N0);
            ui6Var2.n().Y(3, new byte[0]);
            o.g0(new xs6(o, i0, (byte) 1));
            this.B = false;
            zg6 zg6Var = ui6Var.s;
            ui6.k(zg6Var);
            zg6Var.G();
            String string = zg6Var.W().getString("previous_os_version", null);
            ((ui6) zg6Var.o).p().T();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor edit = zg6Var.W().edit();
                edit.putString("previous_os_version", str);
                edit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            ui6Var.p().T();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            c0("auto", "_ou", bundle);
        }
    }

    public final void i0(Bundle bundle, long j) {
        ui6 ui6Var = (ui6) this.o;
        o35.t(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.w.a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        es6.d(bundle2, "app_id", String.class, null);
        es6.d(bundle2, "origin", String.class, null);
        es6.d(bundle2, "name", String.class, null);
        es6.d(bundle2, "value", Object.class, null);
        es6.d(bundle2, "trigger_event_name", String.class, null);
        es6.d(bundle2, "trigger_timeout", Long.class, 0L);
        es6.d(bundle2, "timed_out_event_name", String.class, null);
        es6.d(bundle2, "timed_out_event_params", Bundle.class, null);
        es6.d(bundle2, "triggered_event_name", String.class, null);
        es6.d(bundle2, "triggered_event_params", Bundle.class, null);
        es6.d(bundle2, "time_to_live", Long.class, 0L);
        es6.d(bundle2, "expired_event_name", String.class, null);
        es6.d(bundle2, "expired_event_params", Bundle.class, null);
        o35.q(bundle2.getString("name"));
        o35.q(bundle2.getString("origin"));
        o35.t(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        vy6 vy6Var = ui6Var.w;
        fe6 fe6Var = ui6Var.x;
        gf6 gf6Var2 = ui6Var.t;
        ui6.k(vy6Var);
        if (vy6Var.g1(string) != 0) {
            ui6.m(gf6Var2);
            gf6Var2.t.b(fe6Var.c(string), "Invalid conditional user property name");
            return;
        }
        ui6.k(vy6Var);
        if (vy6Var.i0(obj, string) != 0) {
            ui6.m(gf6Var2);
            gf6Var2.t.c("Invalid conditional user property value", fe6Var.c(string), obj);
            return;
        }
        Object j0 = vy6Var.j0(obj, string);
        if (j0 == null) {
            ui6.m(gf6Var2);
            gf6Var2.t.c("Unable to normalize conditional user property value", fe6Var.c(string), obj);
            return;
        }
        es6.c(bundle2, j0);
        long j2 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j2 > 15552000000L || j2 < 1)) {
            ui6.m(gf6Var2);
            gf6Var2.t.c("Invalid conditional user property timeout", fe6Var.c(string), Long.valueOf(j2));
            return;
        }
        long j3 = bundle2.getLong("time_to_live");
        if (j3 > 15552000000L || j3 < 1) {
            ui6.m(gf6Var2);
            gf6Var2.t.c("Invalid conditional user property time to live", fe6Var.c(string), Long.valueOf(j3));
        } else {
            xb6 xb6Var = ui6Var.u;
            ui6.m(xb6Var);
            xb6Var.b0(new qo6(this, bundle2, (byte) 0));
        }
    }

    public final void j0(String str, String str2, Bundle bundle) {
        ui6 ui6Var = (ui6) this.o;
        ui6Var.y.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        o35.q(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", currentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        xb6 xb6Var = ui6Var.u;
        ui6.m(xb6Var);
        xb6Var.b0(new qo6(this, bundle2, (byte) 1));
    }

    public final String k0() {
        ui6 ui6Var = (ui6) this.o;
        try {
            return gs6.c(ui6Var.o, ui6Var.D);
        } catch (IllegalStateException e) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.t.b(e, "getGoogleAppId failed with exception");
            return null;
        }
    }

    public final void l0(c96 c96Var, long j, boolean z) {
        int i = c96Var.b;
        G();
        S();
        ui6 ui6Var = (ui6) this.o;
        zg6 zg6Var = ui6Var.s;
        gf6 gf6Var = ui6Var.t;
        ui6.k(zg6Var);
        c96 Y = zg6Var.Y();
        if (j <= this.z && c96.l(Y.b, i)) {
            ui6.m(gf6Var);
            gf6Var.z.b(c96Var, "Dropped out-of-date consent setting, proposed settings");
            return;
        }
        zg6 zg6Var2 = ui6Var.s;
        ui6.k(zg6Var2);
        zg6Var2.G();
        if (!c96.l(i, zg6Var2.W().getInt("consent_source", 100))) {
            ui6.m(gf6Var);
            gf6Var.z.b(Integer.valueOf(i), "Lower precedence consent source ignored, proposed source");
            return;
        }
        SharedPreferences.Editor edit = zg6Var2.W().edit();
        edit.putString("consent_settings", c96Var.g());
        edit.putInt("consent_source", i);
        edit.apply();
        ui6.m(gf6Var);
        gf6Var.B.b(c96Var, "Setting storage consent(FE)");
        this.z = j;
        if (ui6Var.o().c0()) {
            hv6 o = ui6Var.o();
            o.G();
            o.S();
            o.g0(new qu6(o, (byte) 2));
        } else {
            hv6 o2 = ui6Var.o();
            o2.G();
            o2.S();
            if (o2.a0()) {
                o2.g0(new xs6(o2, o2.i0(false)));
            }
        }
        if (z) {
            ui6Var.o().V(new AtomicReference());
        }
    }

    public final void m0(Runnable runnable) {
        te6 te6Var;
        S();
        ui6 ui6Var = (ui6) this.o;
        gf6 gf6Var = ui6Var.t;
        ui6.m(gf6Var);
        gf6Var.B.b(Thread.currentThread().getName(), "[sgtm] retrieveAndUploadBatchesBlocking called from");
        xb6 xb6Var = ui6Var.u;
        ui6.m(xb6Var);
        if (xb6Var.Y()) {
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.t.a("Cannot retrieve and upload batches from analytics worker thread");
            return;
        }
        xb6 xb6Var2 = ui6Var.u;
        ui6.m(xb6Var2);
        if (Thread.currentThread() == xb6Var2.r) {
            gf6 gf6Var3 = ui6Var.t;
            ui6.m(gf6Var3);
            gf6Var3.t.a("Cannot retrieve and upload batches from analytics network thread");
            return;
        }
        boolean u = av6.u();
        gf6 gf6Var4 = ui6Var.t;
        if (u) {
            ui6.m(gf6Var4);
            gf6Var4.t.a("Cannot retrieve and upload batches from main thread");
            return;
        }
        ui6.m(gf6Var4);
        gf6Var4.B.a("[sgtm] Started client-side batch upload work.");
        boolean z = false;
        int i = 0;
        int i2 = 0;
        while (!z) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            gf6 gf6Var5 = ui6Var.t;
            ui6.m(gf6Var5);
            gf6Var5.B.a("[sgtm] Getting upload batches from service (FE)");
            long longValue = ((Long) xc6.D.a(null)).longValue();
            AtomicReference atomicReference = new AtomicReference();
            xb6 xb6Var3 = ui6Var.u;
            ui6.m(xb6Var3);
            xb6Var3.c0(atomicReference, longValue, "[sgtm] Getting upload batches", new mo6(this, atomicReference, (byte) 5));
            qw6 qw6Var = (qw6) atomicReference.get();
            if (ui6Var.r.b0(null, xc6.Q0) && ui6Var.r.b0(null, xc6.a1)) {
                long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                gf6 gf6Var6 = ui6Var.t;
                ui6.m(gf6Var6);
                gf6Var6.B.c("[sgtm] Recording batch retrieval diagnostics. batch count, duration millis", Integer.valueOf(qw6Var == null ? -1 : qw6Var.o.size()), Long.valueOf(elapsedRealtime2));
                xb6 xb6Var4 = ui6Var.u;
                ui6.m(xb6Var4);
                xb6Var4.b0(new ed6(this, elapsedRealtime2, qw6Var));
            } else {
                gf6 gf6Var7 = ui6Var.t;
                ui6.m(gf6Var7);
                gf6Var7.B.a("[sgtm] Diagnostics not enabled, skipping batch retrieval diagnostics recording");
            }
            if (qw6Var == null) {
                break;
            }
            List list = qw6Var.o;
            if (list.isEmpty()) {
                break;
            }
            gf6 gf6Var8 = ui6Var.t;
            ui6.m(gf6Var8);
            gf6Var8.B.b(Integer.valueOf(list.size()), "[sgtm] Retrieved upload batches. count");
            i += list.size();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                kw6 kw6Var = (kw6) it.next();
                try {
                    URL url = new URI(kw6Var.q).toURL();
                    AtomicReference atomicReference2 = new AtomicReference();
                    yd6 q = ((ui6) this.o).q();
                    q.S();
                    o35.t(q.u);
                    String str = q.u;
                    ui6 ui6Var2 = (ui6) this.o;
                    gf6 gf6Var9 = ui6Var2.t;
                    ui6.m(gf6Var9);
                    af6 af6Var = gf6Var9.B;
                    Long valueOf = Long.valueOf(kw6Var.o);
                    af6Var.d("[sgtm] Uploading data from app. row_id, url, uncompressed size", valueOf, kw6Var.q, Integer.valueOf(kw6Var.p.length));
                    if (!TextUtils.isEmpty(kw6Var.u)) {
                        gf6 gf6Var10 = ui6Var2.t;
                        ui6.m(gf6Var10);
                        gf6Var10.B.c("[sgtm] Uploading data from app. row_id", valueOf, kw6Var.u);
                    }
                    HashMap hashMap = new HashMap();
                    Bundle bundle = kw6Var.r;
                    for (String str2 : bundle.keySet()) {
                        String string = bundle.getString(str2);
                        if (!TextUtils.isEmpty(string)) {
                            hashMap.put(str2, string);
                        }
                    }
                    cs6 cs6Var = ui6Var2.C;
                    ui6.m(cs6Var);
                    byte[] bArr = kw6Var.p;
                    ki0 ki0Var = new ki0(this, atomicReference2, kw6Var, (byte) 29);
                    cs6Var.T();
                    o35.t(url);
                    o35.t(bArr);
                    xb6 xb6Var5 = ((ui6) cs6Var.o).u;
                    ui6.m(xb6Var5);
                    xb6Var5.e0(new vf6(cs6Var, str, url, bArr, hashMap, ki0Var));
                    try {
                        vy6 vy6Var = ui6Var2.w;
                        ui6.k(vy6Var);
                        ui6 ui6Var3 = (ui6) vy6Var.o;
                        ui6Var3.y.getClass();
                        long currentTimeMillis = System.currentTimeMillis() + 60000;
                        synchronized (atomicReference2) {
                            for (long j = 60000; atomicReference2.get() == null && j > 0; j = currentTimeMillis - System.currentTimeMillis()) {
                                try {
                                    atomicReference2.wait(j);
                                    ui6Var3.y.getClass();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    } catch (InterruptedException unused) {
                        gf6 gf6Var11 = ((ui6) this.o).t;
                        ui6.m(gf6Var11);
                        gf6Var11.w.a("[sgtm] Interrupted waiting for uploading batch");
                    }
                    te6Var = atomicReference2.get() == null ? te6.p : (te6) atomicReference2.get();
                } catch (MalformedURLException | URISyntaxException e) {
                    gf6 gf6Var12 = ((ui6) this.o).t;
                    ui6.m(gf6Var12);
                    gf6Var12.t.d("[sgtm] Bad upload url for row_id", kw6Var.q, Long.valueOf(kw6Var.o), e);
                    te6Var = te6.r;
                }
                if (te6Var != te6.q) {
                    if (te6Var == te6.s) {
                        z = true;
                        break;
                    }
                } else {
                    i2++;
                }
            }
        }
        gf6 gf6Var13 = ui6Var.t;
        ui6.m(gf6Var13);
        gf6Var13.B.c("[sgtm] Completed client-side batch upload work. total, success", Integer.valueOf(i), Integer.valueOf(i2));
        runnable.run();
    }

    public final void n0(Boolean bool, boolean z) {
        G();
        S();
        ui6 ui6Var = (ui6) this.o;
        gf6 gf6Var = ui6Var.t;
        ui6.m(gf6Var);
        gf6Var.A.b(bool, "Setting app measurement enabled (FE)");
        zg6 zg6Var = ui6Var.s;
        ui6.k(zg6Var);
        zg6Var.G();
        SharedPreferences.Editor edit = zg6Var.W().edit();
        if (bool != null) {
            edit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            edit.remove("measurement_enabled");
        }
        edit.apply();
        if (z) {
            zg6Var.G();
            SharedPreferences.Editor edit2 = zg6Var.W().edit();
            if (bool != null) {
                edit2.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                edit2.remove("measurement_enabled_from_api");
            }
            edit2.apply();
        }
        xb6 xb6Var = ui6Var.u;
        ui6.m(xb6Var);
        xb6Var.G();
        if (ui6Var.O || !(bool == null || bool.booleanValue())) {
            o0();
        }
    }

    public final void o0() {
        G();
        ui6 ui6Var = (ui6) this.o;
        zg6 zg6Var = ui6Var.s;
        gf6 gf6Var = ui6Var.t;
        av6 av6Var = ui6Var.y;
        ui6.k(zg6Var);
        String b = zg6Var.A.b();
        if (b != null) {
            if ("unset".equals(b)) {
                av6Var.getClass();
                g0(System.currentTimeMillis(), null, "app", "_npa");
            } else {
                Long valueOf = Long.valueOf(true != "true".equals(b) ? 0L : 1L);
                av6Var.getClass();
                g0(System.currentTimeMillis(), valueOf, "app", "_npa");
            }
        }
        if (!ui6Var.g() || !this.B) {
            ui6.m(gf6Var);
            gf6Var.A.a("Updating Scion state (FE)");
            hv6 o = ui6Var.o();
            o.G();
            o.S();
            o.g0(new xs6(o, o.i0(true), (byte) 4));
            return;
        }
        ui6.m(gf6Var);
        gf6Var.A.a("Recording app launch after enabling measurement for the first time (FE)");
        h0();
        vd6 vd6Var = ui6Var.v;
        ui6.l(vd6Var);
        vd6Var.s.S();
        xb6 xb6Var = ui6Var.u;
        ui6.m(xb6Var);
        xb6Var.b0(new in6(this, (byte) 0));
    }

    public final void p0() {
        ui6 ui6Var = (ui6) this.o;
        aw5 aw5Var = ui6Var.r;
        if (aw5Var.b0(null, xc6.R0) && aw5Var.b0(null, xc6.Z0)) {
            if (!aw5Var.b0(null, xc6.S0)) {
                ui6Var.o().k0(Collections.singletonList(new vw5(1, 0L, "event_dropped_count", "invalid_event_name")));
                return;
            }
            fo4 s0 = s0();
            synchronized (s0) {
                s0.s(1, 0L, "event_dropped_count", "invalid_event_name");
            }
            s0().t();
        }
    }

    public final void q0(String str, Map map) {
        String str2;
        G();
        if (!((ui6) this.o).r.b0(null, xc6.S0)) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new vw5(((Integer) entry.getValue()).intValue(), 0L, str, (String) entry.getKey()));
            }
            ((ui6) this.o).o().k0(arrayList);
            return;
        }
        fo4 s0 = s0();
        for (Map.Entry entry2 : map.entrySet()) {
            String str3 = (String) entry2.getKey();
            int intValue = ((Integer) entry2.getValue()).intValue();
            synchronized (s0) {
                str2 = str;
                s0.s(intValue, 0L, str2, str3);
            }
            str = str2;
        }
        s0.t();
    }

    public final void r0(String str) {
        q0(str, Collections.singletonMap("", 1));
    }

    public final fo4 s0() {
        fo4 fo4Var;
        synchronized (this) {
            try {
                fo4Var = this.w;
                if (fo4Var == null) {
                    fo4Var = new fo4(this);
                    this.w = fo4Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fo4Var;
    }

    public final void t0(String str, long j) {
        G();
        if (((ui6) this.o).r.b0(null, xc6.S0)) {
            fo4 s0 = s0();
            synchronized (s0) {
                s0.s(1, j, "execution_time_millis", str);
            }
            s0.t();
        }
    }

    public final void u0() {
        ui6 ui6Var = (ui6) this.o;
        if (!(ui6Var.o.getApplicationContext() instanceof Application) || this.q == null) {
            return;
        }
        ((Application) ui6Var.o.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.q);
    }

    public final void v0(Bundle bundle, int i, long j) {
        Object obj;
        t86 t86Var;
        String string;
        ui6 ui6Var = (ui6) this.o;
        S();
        c96 c96Var = c96.c;
        z86[] z86VarArr = w86.STORAGE.o;
        int length = z86VarArr.length;
        int i2 = 0;
        while (true) {
            obj = null;
            if (i2 >= length) {
                break;
            }
            String str = z86VarArr[i2].o;
            if (bundle.containsKey(str) && (string = bundle.getString(str)) != null) {
                if (string.equals("granted")) {
                    obj = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    obj = Boolean.FALSE;
                }
                if (obj == null) {
                    obj = string;
                    break;
                }
            }
            i2++;
        }
        if (obj != null) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.y.b(obj, "Ignoring invalid consent setting");
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.y.a("Valid consent values are 'granted', 'denied'");
        }
        xb6 xb6Var = ui6Var.u;
        ui6.m(xb6Var);
        boolean Y = xb6Var.Y();
        c96 b = c96.b(i, bundle);
        Iterator it = b.a.values().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            t86Var = t86.p;
            if (!hasNext) {
                break;
            } else if (((t86) it.next()) != t86Var) {
                W(b, Y);
                break;
            }
        }
        q86 c = q86.c(i, bundle);
        Iterator it2 = c.e.values().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (((t86) it2.next()) != t86Var) {
                V(c, Y);
                break;
            }
        }
        Boolean d = q86.d(bundle);
        if (d != null) {
            String str2 = i == -30 ? "tcf" : "app";
            if (Y) {
                g0(j, d.toString(), str2, "allow_personalized_ads");
            } else {
                f0(str2, "allow_personalized_ads", d.toString(), false, j);
            }
        }
    }
}
