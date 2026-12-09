package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.ViewStructure;
import java.io.File;
import java.io.FileInputStream;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qs1 implements zt3, vp4, yo, mg, fx, td3, tr6, k04, bq4 {
    public static volatile qs1 p;
    public static final Object q = new Object();
    public static qs1 r;
    public final Object o;

    public qs1(byte b) {
        switch (b) {
            case 21:
                Object obj = it1.c;
                this.o = new SparseIntArray();
                break;
            default:
                this.o = new HashSet();
                break;
        }
    }

    public static qs1 i() {
        qs1 qs1Var;
        synchronized (q) {
            try {
                qs1Var = r;
                if (qs1Var == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    qs1 qs1Var2 = new qs1(handlerThread.getLooper());
                    r = qs1Var2;
                    qs1Var = qs1Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qs1Var;
    }

    public static t67 n(Callable callable) {
        ms4 ms4Var = new ms4();
        x06.a(1, new m30((Object) callable, (Object) ms4Var, (byte) 11));
        return ms4Var.a;
    }

    public static do2 o(qs1 qs1Var, int i) {
        bp2 bp2Var = (bp2) qs1Var.o;
        xi4 x = x92.x();
        bg1 e = x != null ? x.e() : null;
        xi4 I = x92.I(x);
        try {
            vo2 vo2Var = (vo2) bp2Var.f.getValue();
            x92.Z(x, I, e);
            return bp2Var.q.a(i, vo2Var.j, bp2Var.d, new qf2(i, vo2Var));
        } catch (Throwable th) {
            x92.Z(x, I, e);
            throw th;
        }
    }

    public static qs1 x(String str) {
        return new qs1((TextUtils.isEmpty(str) || str.length() > 1) ? t86.p : c96.e(str.charAt(0)));
    }

    @Override // defpackage.fx
    public void a(int i) {
        ((kt1) this.o).a(i);
    }

    @Override // defpackage.k04
    public void accept(Object obj, Object obj2) {
        zu6 zu6Var = (zu6) ((cv6) obj).s();
        ot6 ot6Var = new ot6((ju6) this.o, (ms4) obj2);
        Parcel I = zu6Var.I();
        gz5.c(I, ot6Var);
        zu6Var.K(I, 27);
    }

    @Override // defpackage.zt3
    public long b(x82 x82Var, long j, pk2 pk2Var, long j2) {
        return (os6.a(x82Var.b + ((int) (r0 & 4294967295L)), (int) (j2 & 4294967295L), (int) (j & 4294967295L), true) & 4294967295L) | (os6.a(x82Var.a + ((int) (((t82) ((zf1) this.o).a()).a >> 32)), (int) (j2 >> 32), (int) (j >> 32), pk2Var == pk2.o) << 32);
    }

    @Override // defpackage.fx
    public void c() {
        ((kt1) this.o).c();
    }

    @Override // defpackage.vp4
    public t67 d(Object obj) {
        qd4 qd4Var = (qd4) obj;
        q72 q72Var = (q72) this.o;
        if (qd4Var == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return dh6.h(null);
        }
        qi0 qi0Var = (qi0) q72Var.q;
        ii0 ii0Var = qi0.s;
        qi0Var.g();
        qi0Var.m.s(null, (ik0) qi0Var.e.p);
        qi0Var.r.b(null);
        return dh6.h(null);
    }

    @Override // defpackage.yo
    public Object e(a84 a84Var, Float f, Float f2, bg1 bg1Var, pi4 pi4Var) {
        Object f3 = w70.f(a84Var, f.floatValue(), o35.a(0.0f, f2.floatValue(), 28), (mp0) this.o, bg1Var, pi4Var);
        return f3 == bi0.o ? f3 : (cg) f3;
    }

    @Override // defpackage.tr6
    public void f(int i, Throwable th, byte[] bArr) {
        int i2 = i;
        lw5 lw5Var = (lw5) this.o;
        if (i2 != 200 && i2 != 204) {
            if (i2 == 304) {
                i2 = 304;
            }
            gf6 gf6Var = ((ui6) lw5Var.o).t;
            ui6.m(gf6Var);
            gf6Var.w.c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i2), th);
        }
        if (th == null) {
            ui6 ui6Var = (ui6) lw5Var.o;
            zg6 zg6Var = ui6Var.s;
            aw5 aw5Var = ui6Var.r;
            gf6 gf6Var2 = ui6Var.t;
            vy6 vy6Var = ui6Var.w;
            ui6.k(zg6Var);
            zg6Var.F.a(true);
            if (bArr == null || bArr.length == 0) {
                ui6.m(gf6Var2);
                gf6Var2.A.a("Deferred Deep Link response empty.");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr));
                String optString = jSONObject.optString("deeplink", "");
                if (TextUtils.isEmpty(optString)) {
                    ui6.m(gf6Var2);
                    gf6Var2.A.a("Deferred Deep Link is empty.");
                    return;
                }
                String optString2 = jSONObject.optString("gclid", "");
                String optString3 = jSONObject.optString("gbraid", "");
                String optString4 = jSONObject.optString("gad_source", "");
                double optDouble = jSONObject.optDouble("timestamp", 0.0d);
                Bundle bundle = new Bundle();
                ui6.k(vy6Var);
                if (!vy6Var.Q0(optString)) {
                    ui6.m(gf6Var2);
                    gf6Var2.w.d("Deferred Deep Link validation failed. gclid, gbraid, deep link", optString2, optString3, optString);
                    iu5.a();
                    if (aw5Var.b0(null, xc6.E0) && vy6.p0(ui6Var.q().X())) {
                        vy6Var.X0(bundle, Uri.parse(optString), false);
                        bundle.putString("_cis", "ddp");
                        mr6 mr6Var = ui6Var.A;
                        ui6.l(mr6Var);
                        mr6Var.c0("auto", "_cmp", bundle);
                        return;
                    }
                    return;
                }
                if (!TextUtils.isEmpty(optString3)) {
                    bundle.putString("gbraid", optString3);
                }
                if (!TextUtils.isEmpty(optString4)) {
                    bundle.putString("gad_source", optString4);
                }
                bundle.putString("gclid", optString2);
                bundle.putString("_cis", "ddp");
                iu5.a();
                if (aw5Var.b0(null, xc6.E0) && vy6.p0(ui6Var.q().X())) {
                    vy6Var.X0(bundle, Uri.parse(optString), true);
                }
                mr6 mr6Var2 = ui6Var.A;
                ui6.l(mr6Var2);
                mr6Var2.c0("auto", "_cmp", bundle);
                vy6Var.R0(optString, optDouble);
                return;
            } catch (JSONException e) {
                gf6 gf6Var3 = ui6Var.t;
                ui6.m(gf6Var3);
                gf6Var3.t.b(e, "Failed to parse the Deferred Deep Link response. exception");
                return;
            }
        }
        gf6 gf6Var4 = ((ui6) lw5Var.o).t;
        ui6.m(gf6Var4);
        gf6Var4.w.c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i2), th);
    }

    public Bundle g() {
        return ((ViewStructure) this.o).getExtras();
    }

    @Override // defpackage.bq4
    public /* synthetic */ Object get() {
        Object obj = ow6.i;
        return (s47) ((fi3) ((bq4) this.o).get()).c();
    }

    @Override // defpackage.td3
    public void h(Object obj) {
        ((ms4) ((y37) this.o).a).a.o();
    }

    public long j() {
        sr0 sr0Var = (sr0) this.o;
        long j = ((s34) sr0Var.H.o).b;
        if (j != 16) {
            return j;
        }
        n34 n34Var = (n34) x92.s(sr0Var, q34.a);
        if (n34Var != null) {
            long j2 = n34Var.a;
            if (j2 != 16) {
                return j2;
            }
        }
        return ((b80) x92.s(sr0Var, vd0.a)).a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x029f, code lost:
    
        if (defpackage.ed2.a(r13, defpackage.ed2.N) == false) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0193, code lost:
    
        if (defpackage.ed2.a(defpackage.z17.a(r14.getKeyCode()), defpackage.ed2.o) != false) goto L113;
     */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03cf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.fd2 k(android.view.KeyEvent r14) {
        /*
            Method dump skipped, instructions count: 976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qs1.k(android.view.KeyEvent):fd2");
    }

    public ArrayList l(LinkedHashMap linkedHashMap, long j) {
        double d;
        Instant ofEpochMilli = Instant.ofEpochMilli(j);
        ZoneId zoneId = (ZoneId) this.o;
        double d2 = 60.0d;
        double minute = (r0.getMinute() / 60.0d) + r0.getHour();
        DayOfWeek dayOfWeek = ofEpochMilli.atZone(zoneId).getDayOfWeek();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(v23.Y(linkedHashMap.size()));
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            double d3 = 0.0d;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Iterator it2 = ((List) entry.getValue()).iterator();
            while (it2.hasNext()) {
                long longValue = ((Number) it2.next()).longValue();
                ZonedDateTime atZone = Instant.ofEpochMilli(longValue).atZone(zoneId);
                long j2 = j - longValue;
                if (j2 < 0) {
                    j2 = 0;
                }
                double d4 = d2;
                double pow = Math.pow(0.5d, (j2 / 8.64E7d) / 14.0d);
                double d5 = minute;
                Iterator it3 = it;
                double abs = Math.abs(d5 - ((atZone.getMinute() / d4) + atZone.getHour()));
                double min = Math.min(abs, 24.0d - abs);
                double exp = Math.exp((-(min * min)) / 4.5d);
                if (atZone.getDayOfWeek() == dayOfWeek) {
                    d = 1.25d;
                } else {
                    DayOfWeek dayOfWeek2 = atZone.getDayOfWeek();
                    dayOfWeek2.getClass();
                    DayOfWeek dayOfWeek3 = DayOfWeek.SATURDAY;
                    boolean z = dayOfWeek2 == dayOfWeek3 || dayOfWeek2 == DayOfWeek.SUNDAY;
                    dayOfWeek.getClass();
                    d = z == (dayOfWeek == dayOfWeek3 || dayOfWeek == DayOfWeek.SUNDAY) ? 1.0d : 0.5d;
                }
                d3 += ((exp * d) + 0.1d) * pow;
                it = it3;
                d2 = d4;
                minute = d5;
            }
            linkedHashMap2.put(key, Double.valueOf(d3));
            it = it;
            minute = minute;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (((Number) entry2.getValue()).doubleValue() > 0.0d) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        List K0 = v70.K0(v70.J0(linkedHashMap3.entrySet(), new tm(new cd1((byte) 15), (byte) 3)), 8);
        ArrayList arrayList = new ArrayList(w70.s(K0, 10));
        Iterator it4 = K0.iterator();
        while (it4.hasNext()) {
            arrayList.add((String) ((Map.Entry) it4.next()).getKey());
        }
        return arrayList;
    }

    public JSONObject m() {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.o;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(o90.j(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        o90.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    o90.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            o90.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            o90.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    public void p(String str) {
        ((ViewStructure) this.o).setClassName(str);
    }

    public void q(String str) {
        ((ViewStructure) this.o).setContentDescription(str);
    }

    public void r(int i, int i2, int i3, int i4) {
        ((ViewStructure) this.o).setDimens(i, i2, 0, 0, i3, i4);
    }

    public void s(int i, String str) {
        ((ViewStructure) this.o).setId(i, null, null, str);
    }

    public void t(CharSequence charSequence) {
        ((ViewStructure) this.o).setText(charSequence);
    }

    public void u(float f) {
        ((ViewStructure) this.o).setTextStyle(f, 0, 0, 0);
    }

    public ViewStructure v() {
        return (ViewStructure) this.o;
    }

    public boolean w() {
        gf6 gf6Var = ((ui6) this.o).t;
        ui6.m(gf6Var);
        return Log.isLoggable(gf6Var.X(), 3);
    }

    @Override // defpackage.mg
    public aa1 get(int i) {
        return (aa1) this.o;
    }

    public /* synthetic */ qs1(Object obj, Object obj2) {
        this.o = obj2;
    }

    public qs1(Looper looper) {
        jn5 jn5Var = new jn5(looper);
        Looper.getMainLooper();
        this.o = jn5Var;
    }

    public qs1(ZoneId zoneId) {
        zoneId.getClass();
        this.o = zoneId;
    }

    public /* synthetic */ qs1(Object obj) {
        this.o = obj;
    }

    public qs1(q71 q71Var) {
        this.o = new File((File) q71Var.c, "com.crashlytics.settings.json");
    }

    public qs1(qh qhVar) {
        this.o = new c23(qhVar);
    }

    public qs1(rn rnVar) {
        rnVar.getClass();
        this.o = rnVar;
    }
}
