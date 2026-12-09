package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.LauncherApps;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.os.UserManager;
import android.util.Base64;
import android.util.Log;
import android.util.LruCache;
import android.util.TypedValue;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.zip.Adler32;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class ki0 implements e5, d5, tr6 {
    public static final ii0 s = new ii0((byte) 0);
    public static final ji0 t = new ji0(0);
    public static final jk0 u = new jk0();
    public static ki0 v;
    public final /* synthetic */ byte o;
    public Object p;
    public Object q;
    public Object r;

    public ki0(byte b) {
        this.o = b;
        switch (b) {
            case 13:
                this.q = "    ";
                this.r = "type";
                this.p = n60.o;
                break;
            case 18:
                this.p = new b13(8);
                break;
            case 21:
                this.p = new xn5("", 0L, null);
                this.q = new xn5("", 0L, null);
                this.r = new ArrayList();
                break;
            default:
                this.p = new ArrayList();
                final byte b2 = 1;
                this.q = new oh((byte) 1);
                new cf1(this);
                this.r = new AtomicInteger();
                Collections.synchronizedMap(new HashMap());
                Collections.synchronizedMap(new HashMap());
                Collections.synchronizedMap(new HashMap());
                new av6(this);
                new CopyOnWriteArrayList();
                final byte b3 = 0;
                new qd0(this) { // from class: bf1
                    public final /* synthetic */ ki0 b;

                    {
                        this.b = this;
                    }

                    @Override // defpackage.qd0
                    public final void accept(Object obj) {
                        byte b4 = b3;
                        ki0 ki0Var = this.b;
                        switch (b4) {
                            case u42.s /* 0 */:
                                ki0Var.h();
                                break;
                            case 1:
                                if (((Integer) obj).intValue() == 80) {
                                    ki0Var.i();
                                    break;
                                }
                                break;
                            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                boolean z = ((h73) obj).a;
                                ki0Var.j();
                                break;
                            default:
                                boolean z2 = ((nq3) obj).a;
                                ki0Var.k();
                                break;
                        }
                    }
                };
                new qd0(this) { // from class: bf1
                    public final /* synthetic */ ki0 b;

                    {
                        this.b = this;
                    }

                    @Override // defpackage.qd0
                    public final void accept(Object obj) {
                        byte b4 = b2;
                        ki0 ki0Var = this.b;
                        switch (b4) {
                            case u42.s /* 0 */:
                                ki0Var.h();
                                break;
                            case 1:
                                if (((Integer) obj).intValue() == 80) {
                                    ki0Var.i();
                                    break;
                                }
                                break;
                            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                boolean z = ((h73) obj).a;
                                ki0Var.j();
                                break;
                            default:
                                boolean z2 = ((nq3) obj).a;
                                ki0Var.k();
                                break;
                        }
                    }
                };
                final byte b4 = 2;
                new qd0(this) { // from class: bf1
                    public final /* synthetic */ ki0 b;

                    {
                        this.b = this;
                    }

                    @Override // defpackage.qd0
                    public final void accept(Object obj) {
                        byte b42 = b4;
                        ki0 ki0Var = this.b;
                        switch (b42) {
                            case u42.s /* 0 */:
                                ki0Var.h();
                                break;
                            case 1:
                                if (((Integer) obj).intValue() == 80) {
                                    ki0Var.i();
                                    break;
                                }
                                break;
                            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                boolean z = ((h73) obj).a;
                                ki0Var.j();
                                break;
                            default:
                                boolean z2 = ((nq3) obj).a;
                                ki0Var.k();
                                break;
                        }
                    }
                };
                final byte b5 = 3;
                new qd0(this) { // from class: bf1
                    public final /* synthetic */ ki0 b;

                    {
                        this.b = this;
                    }

                    @Override // defpackage.qd0
                    public final void accept(Object obj) {
                        byte b42 = b5;
                        ki0 ki0Var = this.b;
                        switch (b42) {
                            case u42.s /* 0 */:
                                ki0Var.h();
                                break;
                            case 1:
                                if (((Integer) obj).intValue() == 80) {
                                    ki0Var.i();
                                    break;
                                }
                                break;
                            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                boolean z = ((h73) obj).a;
                                ki0Var.j();
                                break;
                            default:
                                boolean z2 = ((nq3) obj).a;
                                ki0Var.k();
                                break;
                        }
                    }
                };
                new ArrayDeque();
                new dw0(this, b2);
                break;
        }
    }

    public static final void c() {
        if (((Boolean) new je(0, u, jk0.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 4).a()).booleanValue()) {
            return;
        }
        String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static final void d() {
        if (((Boolean) new je(0, u, jk0.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 5).a()).booleanValue()) {
            return;
        }
        String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static String g(String str, HashMap hashMap) {
        StringBuilder sb = new StringBuilder();
        Iterator it = hashMap.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb.append((String) entry.getKey());
        sb.append("=");
        sb.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), "UTF-8") : "");
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb.append("&");
            sb.append((String) entry2.getKey());
            sb.append("=");
            sb.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), "UTF-8") : "");
        }
        String sb2 = sb.toString();
        if (sb2.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return ru3.o(str, "?", sb2);
        }
        if (!str.endsWith("&")) {
            sb2 = "&".concat(sb2);
        }
        return str.concat(sb2);
    }

    public static boolean r(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static void u(q71 q71Var, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            q71Var.b(str, "aqs.".concat(str2)).createNewFile();
        } catch (IOException e) {
            Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e);
        }
    }

    public void A(String str) {
        if (str != null) {
            this.q = str;
        } else {
            kp.t("Null backendName");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0081, code lost:
    
        if (r0.q(r8, r1) == r7) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0083, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
    
        if (r0.W(r8, r1) == r7) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0067, code lost:
    
        if (r0.T(r8, r1) != r7) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
    
        if (r0.U(r8, r1) == r7) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object B(defpackage.uw4 r9, defpackage.pe0 r10) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.p
            gk2 r0 = (defpackage.gk2) r0
            boolean r1 = r10 instanceof defpackage.ad
            if (r1 == 0) goto L17
            r1 = r10
            ad r1 = (defpackage.ad) r1
            int r2 = r1.u
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.u = r2
            goto L1c
        L17:
            ad r1 = new ad
            r1.<init>(r8, r10)
        L1c:
            java.lang.Object r8 = r1.s
            int r10 = r1.u
            r2 = 0
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            bi0 r7 = defpackage.bi0.o
            if (r10 == 0) goto L4d
            if (r10 == r6) goto L47
            if (r10 == r5) goto L41
            if (r10 == r4) goto L3b
            if (r10 != r3) goto L35
            defpackage.u42.R(r8)
            goto L84
        L35:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r8)
            return r2
        L3b:
            uw4 r9 = r1.r
            defpackage.u42.R(r8)
            goto L77
        L41:
            uw4 r9 = r1.r
            defpackage.u42.R(r8)
            goto L6a
        L47:
            uw4 r9 = r1.r
            defpackage.u42.R(r8)
            goto L5d
        L4d:
            defpackage.u42.R(r8)
            java.lang.String r8 = r9.a
            r1.r = r9
            r1.u = r6
            java.lang.Object r8 = r0.U(r8, r1)
            if (r8 != r7) goto L5d
            goto L83
        L5d:
            n32 r8 = r9.b
            r1.r = r9
            r1.u = r5
            java.lang.Object r8 = r0.T(r8, r1)
            if (r8 != r7) goto L6a
            goto L83
        L6a:
            java.lang.Integer r8 = r9.c
            r1.r = r9
            r1.u = r4
            java.lang.Object r8 = r0.W(r8, r1)
            if (r8 != r7) goto L77
            goto L83
        L77:
            q1 r8 = r9.d
            r1.r = r2
            r1.u = r3
            java.lang.Object r8 = r0.q(r8, r1)
            if (r8 != r7) goto L84
        L83:
            return r7
        L84:
            t45 r8 = defpackage.t45.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki0.B(uw4, pe0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object C(java.io.File r5, defpackage.kb5 r6, defpackage.pe0 r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof defpackage.bd
            if (r0 == 0) goto L13
            r0 = r7
            bd r0 = (defpackage.bd) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            bd r0 = new bd
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.r
            int r1 = r0.t
            r2 = 1
            if (r1 == 0) goto L2c
            if (r1 != r2) goto L25
            defpackage.u42.R(r7)
            goto L44
        L25:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            r4 = 0
            return r4
        L2c:
            defpackage.u42.R(r7)
            java.lang.Object r4 = r4.q
            la5 r4 = (defpackage.la5) r4
            yc r7 = new yc
            r1 = 0
            r7.<init>(r5, r1)
            r0.t = r2
            java.lang.Object r7 = defpackage.la5.c(r4, r7, r6, r0)
            bi0 r4 = defpackage.bi0.o
            if (r7 != r4) goto L44
            return r4
        L44:
            boolean r4 = r7 instanceof defpackage.ma5
            r4 = r4 ^ r2
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki0.C(java.io.File, kb5, pe0):java.lang.Object");
    }

    public void D(xm0 xm0Var) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream((File) this.p);
            try {
                ((Bitmap) xm0Var.d).compress(Bitmap.CompressFormat.PNG, 0, fileOutputStream);
                fileOutputStream.close();
                File file = (File) this.q;
                int i = xm0Var.b;
                int i2 = xm0Var.c;
                long j = xm0Var.a;
                a81.U(file, i + " " + i2 + " " + ((int) (j >> 32)) + " " + ((int) (j & 4294967295L)));
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    public Bundle E() {
        JSONObject jSONObject;
        String string;
        String string2;
        int hashCode;
        zg6 zg6Var = (zg6) this.r;
        ui6 ui6Var = (ui6) zg6Var.o;
        if (((Bundle) this.q) == null) {
            String string3 = zg6Var.W().getString("default_event_parameters", null);
            if (string3 != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string3);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        try {
                            jSONObject = jSONArray.getJSONObject(i);
                            string = jSONObject.getString("n");
                            string2 = jSONObject.getString("t");
                            hashCode = string2.hashCode();
                        } catch (NumberFormatException | JSONException unused) {
                            gf6 gf6Var = ui6Var.t;
                            ui6.m(gf6Var);
                            gf6Var.t.a("Error reading value from SharedPreferences. Value dropped");
                        }
                        if (hashCode != 100) {
                            if (hashCode != 108) {
                                if (hashCode != 115) {
                                    if (hashCode != 3352) {
                                        if (hashCode == 3445 && string2.equals("la")) {
                                            JSONArray jSONArray2 = new JSONArray(jSONObject.getString("v"));
                                            int length = jSONArray2.length();
                                            long[] jArr = new long[length];
                                            for (int i2 = 0; i2 < length; i2++) {
                                                jArr[i2] = jSONArray2.optLong(i2);
                                            }
                                            bundle.putLongArray(string, jArr);
                                        }
                                    } else if (string2.equals("ia")) {
                                        JSONArray jSONArray3 = new JSONArray(jSONObject.getString("v"));
                                        int length2 = jSONArray3.length();
                                        int[] iArr = new int[length2];
                                        for (int i3 = 0; i3 < length2; i3++) {
                                            iArr[i3] = jSONArray3.optInt(i3);
                                        }
                                        bundle.putIntArray(string, iArr);
                                    }
                                } else if (string2.equals("s")) {
                                    bundle.putString(string, jSONObject.getString("v"));
                                }
                            } else if (string2.equals("l")) {
                                bundle.putLong(string, Long.parseLong(jSONObject.getString("v")));
                            }
                        } else if (string2.equals("d")) {
                            bundle.putDouble(string, Double.parseDouble(jSONObject.getString("v")));
                        }
                        gf6 gf6Var2 = ui6Var.t;
                        ui6.m(gf6Var2);
                        gf6Var2.t.b(string2, "Unrecognized persisted bundle type. Type");
                    }
                    this.q = bundle;
                } catch (JSONException unused2) {
                    gf6 gf6Var3 = ui6Var.t;
                    ui6.m(gf6Var3);
                    gf6Var3.t.a("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (((Bundle) this.q) == null) {
                this.q = (Bundle) this.p;
            }
        }
        Bundle bundle2 = (Bundle) this.q;
        o35.t(bundle2);
        return new Bundle(bundle2);
    }

    public synchronized void F(int i, int i2, long j, long j2) {
        ((ui6) this.p).y.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        AtomicLong atomicLong = (AtomicLong) this.r;
        if (atomicLong.get() != -1 && elapsedRealtime - atomicLong.get() <= 1800000) {
            return;
        }
        ((en5) this.q).d(new qs4(0, Arrays.asList(new p43(36301, i, 0, j, j2, null, null, 0, i2)))).b(new c15(this, elapsedRealtime, (byte) 1));
    }

    public void G(Bundle bundle) {
        zg6 zg6Var = (zg6) this.r;
        ui6 ui6Var = (ui6) zg6Var.o;
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        SharedPreferences.Editor edit = zg6Var.W().edit();
        if (bundle2.size() == 0) {
            edit.remove("default_event_parameters");
        } else {
            JSONArray jSONArray = new JSONArray();
            for (String str : bundle2.keySet()) {
                Object obj = bundle2.get(str);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", str);
                        if (obj instanceof String) {
                            jSONObject.put("v", obj.toString());
                            jSONObject.put("t", "s");
                        } else if (obj instanceof Long) {
                            jSONObject.put("v", obj.toString());
                            jSONObject.put("t", "l");
                        } else if (obj instanceof int[]) {
                            jSONObject.put("v", Arrays.toString((int[]) obj));
                            jSONObject.put("t", "ia");
                        } else if (obj instanceof long[]) {
                            jSONObject.put("v", Arrays.toString((long[]) obj));
                            jSONObject.put("t", "la");
                        } else if (obj instanceof Double) {
                            jSONObject.put("v", obj.toString());
                            jSONObject.put("t", "d");
                        } else {
                            gf6 gf6Var = ui6Var.t;
                            ui6.m(gf6Var);
                            gf6Var.t.b(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                        }
                        jSONArray.put(jSONObject);
                    } catch (JSONException e) {
                        gf6 gf6Var2 = ui6Var.t;
                        ui6.m(gf6Var2);
                        gf6Var2.t.b(e, "Cannot serialize bundle value to SharedPreferences");
                    }
                }
            }
            edit.putString("default_event_parameters", jSONArray.toString());
        }
        edit.apply();
        this.q = bundle2;
    }

    public pv a() {
        String str = ((String) this.q) == null ? " backendName" : "";
        if (((jv3) this.r) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new pv((String) this.q, (byte[]) this.p, (jv3) this.r);
        }
        kp.w("Missing required properties:".concat(str));
        return null;
    }

    @Override // defpackage.e5
    public void b(String str, Bundle bundle) {
        CountDownLatch countDownLatch = (CountDownLatch) this.r;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }

    public /* bridge */ /* synthetic */ Object clone() {
        switch (this.o) {
            case 21:
                ki0 ki0Var = new ki0(((xn5) this.p).clone());
                ArrayList arrayList = (ArrayList) this.r;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ArrayList) ki0Var.r).add(((xn5) obj).clone());
                }
                return ki0Var;
            default:
                return super.clone();
        }
    }

    public void e() {
        ((LruCache) this.q).evictAll();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    @Override // defpackage.tr6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f(int r11, java.lang.Throwable r12, byte[] r13) {
        /*
            r10 = this;
            java.lang.Object r13 = r10.p
            mr6 r13 = (defpackage.mr6) r13
            r13.G()
            java.lang.Object r0 = r10.r
            kw6 r0 = (defpackage.kw6) r0
            r1 = 200(0xc8, float:2.8E-43)
            if (r11 == r1) goto L18
            r1 = 204(0xcc, float:2.86E-43)
            if (r11 == r1) goto L18
            r1 = 304(0x130, float:4.26E-43)
            if (r11 != r1) goto L33
            r11 = r1
        L18:
            if (r12 != 0) goto L33
            java.lang.Object r11 = r13.o
            ui6 r11 = (defpackage.ui6) r11
            gf6 r11 = r11.t
            defpackage.ui6.m(r11)
            af6 r11 = r11.B
            long r1 = r0.o
            java.lang.Long r12 = java.lang.Long.valueOf(r1)
            java.lang.String r1 = "[sgtm] Upload succeeded for row_id"
            r11.b(r12, r1)
            te6 r11 = defpackage.te6.q
            goto L6f
        L33:
            java.lang.Object r1 = r13.o
            ui6 r1 = (defpackage.ui6) r1
            gf6 r1 = r1.t
            defpackage.ui6.m(r1)
            af6 r1 = r1.w
            long r2 = r0.o
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r11)
            java.lang.String r4 = "[sgtm] Upload failed for row_id. response, exception"
            r1.d(r4, r2, r3, r12)
            tc6 r12 = defpackage.xc6.v
            r1 = 0
            java.lang.Object r12 = r12.a(r1)
            java.lang.String r12 = (java.lang.String) r12
            java.lang.String r1 = ","
            java.lang.String[] r12 = r12.split(r1)
            java.util.List r12 = java.util.Arrays.asList(r12)
            java.lang.String r11 = java.lang.String.valueOf(r11)
            boolean r11 = r12.contains(r11)
            if (r11 == 0) goto L6d
            te6 r11 = defpackage.te6.s
            goto L6f
        L6d:
            te6 r11 = defpackage.te6.r
        L6f:
            java.lang.Object r10 = r10.q
            java.util.concurrent.atomic.AtomicReference r10 = (java.util.concurrent.atomic.AtomicReference) r10
            java.lang.Object r12 = r13.o
            ui6 r12 = (defpackage.ui6) r12
            hv6 r3 = r12.o()
            qr5 r4 = new qr5
            long r6 = r0.o
            byte r5 = r11.o
            long r8 = r0.t
            r4.<init>(r5, r6, r8)
            r7 = r6
            r3.G()
            r3.S()
            r12 = 1
            k57 r12 = r3.i0(r12)
            d14 r1 = new d14
            r2 = 13
            r6 = 0
            r5 = r4
            r4 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            r3.g0(r1)
            java.lang.Object r12 = r13.o
            ui6 r12 = (defpackage.ui6) r12
            gf6 r12 = r12.t
            defpackage.ui6.m(r12)
            af6 r12 = r12.B
            java.lang.Long r13 = java.lang.Long.valueOf(r7)
            java.lang.String r0 = "[sgtm] Updated status for row_id"
            r12.c(r0, r13, r11)
            monitor-enter(r10)
            r10.set(r11)     // Catch: java.lang.Throwable -> Lbc
            r10.notifyAll()     // Catch: java.lang.Throwable -> Lbc
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lbc
            return
        Lbc:
            r0 = move-exception
            r11 = r0
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lbc
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki0.f(int, java.lang.Throwable, byte[]):void");
    }

    public void h() {
        for (gw0 gw0Var : ((oh) this.q).d()) {
            if (gw0Var != null) {
                gw0Var.q.h();
            }
        }
    }

    public void i() {
        for (gw0 gw0Var : ((oh) this.q).d()) {
            if (gw0Var != null) {
                gw0Var.q.i();
            }
        }
    }

    public void j() {
        for (gw0 gw0Var : ((oh) this.q).d()) {
            if (gw0Var != null) {
                gw0Var.q.j();
            }
        }
    }

    public void k() {
        for (gw0 gw0Var : ((oh) this.q).d()) {
            if (gw0Var != null) {
                gw0Var.q.k();
            }
        }
    }

    public void l() {
        throw new IllegalStateException("FragmentManager has not been attached to a host.");
    }

    public x20 m() {
        HttpsURLConnection httpsURLConnection;
        d();
        InputStream inputStream = null;
        String sb = null;
        inputStream = null;
        try {
            String g = g((String) this.q, (HashMap) this.p);
            String concat = "GET Request URL: ".concat(g);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", concat, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(g).openConnection();
            try {
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setRequestMethod("GET");
                for (Map.Entry entry : ((HashMap) this.r).entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, "UTF-8"));
                        char[] cArr = new char[8192];
                        StringBuilder sb2 = new StringBuilder();
                        while (true) {
                            int read = bufferedReader.read(cArr);
                            if (read == -1) {
                                break;
                            }
                            sb2.append(cArr, 0, read);
                        }
                        sb = sb2.toString();
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new x20(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public Drawable n(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.q;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : y14.c().d((Context) this.p, resourceId);
    }

    public Typeface o(int i, int i2, uh uhVar) {
        int resourceId = ((TypedArray) this.q).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        TypedValue typedValue = (TypedValue) this.r;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.r = typedValue;
        }
        TypedValue typedValue2 = typedValue;
        Context context = (Context) this.p;
        ThreadLocal threadLocal = c24.a;
        if (context.isRestricted()) {
            return null;
        }
        return c24.b(context, resourceId, typedValue2, i2, uhVar, true);
    }

    public Typeface p() {
        Object obj = this.r;
        obj.getClass();
        return (Typeface) obj;
    }

    public void q(String str, String str2) {
        ((HashMap) this.r).put(str, str2);
    }

    @Override // defpackage.d5
    public void s(Bundle bundle) {
        synchronized (this.q) {
            try {
                av6 av6Var = av6.w;
                av6Var.p("Logging event _ae to Firebase Analytics with params " + bundle);
                this.r = new CountDownLatch(1);
                ((tz5) this.p).s(bundle);
                av6Var.p("Awaiting app exception callback from Analytics...");
                try {
                    if (((CountDownLatch) this.r).await(500L, TimeUnit.MILLISECONDS)) {
                        av6Var.p("App exception callback received from Analytics listener.");
                    } else {
                        av6Var.q("Timeout exceeded while awaiting app exception callback from Analytics listener.", null);
                    }
                } catch (InterruptedException unused) {
                    Log.e("FirebaseCrashlytics", "Interrupted while awaiting app exception callback from Analytics listener.", null);
                }
                this.r = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean t() {
        if (((hn4) this.p).getValue() != this.r) {
            return true;
        }
        ki0 ki0Var = (ki0) this.q;
        return ki0Var != null && ki0Var.t();
    }

    public String toString() {
        switch (this.o) {
            case 10:
                StringBuilder sb = new StringBuilder(128);
                sb.append("FragmentManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in null}}");
                return sb.toString();
            case 13:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.q) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.r) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((n60) this.p) + ')';
            case 16:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.q);
                sb2.append('{');
                ki0 ki0Var = (ki0) ((ki0) this.p).p;
                String str = "";
                while (ki0Var != null) {
                    String str2 = (String) ki0Var.r;
                    sb2.append(str);
                    String str3 = (String) ki0Var.q;
                    if (str3 != null) {
                        sb2.append(str3);
                        sb2.append('=');
                    }
                    if (str2 == null || !str2.getClass().isArray()) {
                        sb2.append((Object) str2);
                    } else {
                        String deepToString = Arrays.deepToString(new Object[]{str2});
                        sb2.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    }
                    ki0Var = (ki0) ki0Var.p;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public xm0 v() {
        File file = (File) this.q;
        File file2 = (File) this.p;
        if (!file2.isFile() || !file.isFile()) {
            return null;
        }
        try {
            List L = ko4.L(ko4.S(a81.R(file)).toString(), new String[]{" "}, 6);
            ArrayList arrayList = new ArrayList(w70.s(L, 10));
            Iterator it = L.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
            }
            int intValue = ((Number) arrayList.get(0)).intValue();
            int intValue2 = ((Number) arrayList.get(1)).intValue();
            int intValue3 = ((Number) arrayList.get(2)).intValue();
            int intValue4 = ((Number) arrayList.get(3)).intValue();
            Bitmap decodeFile = BitmapFactory.decodeFile(file2.getPath());
            if (decodeFile != null) {
                return new xm0(decodeFile, intValue, intValue2, (intValue3 << 32) | (intValue4 & 4294967295L));
            }
            return null;
        } catch (IOException | IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    public void w() {
        ((TypedArray) this.q).recycle();
    }

    public LauncherApps.PinItemRequest x(Intent intent) {
        LauncherApps.PinItemRequest pinItemRequest = ((LauncherApps) this.q).getPinItemRequest(intent);
        if (pinItemRequest != null && pinItemRequest.isValid() && pinItemRequest.getRequestType() == 1) {
            return pinItemRequest;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object y(defpackage.i95 r5, defpackage.pe0 r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.zc
            if (r0 == 0) goto L13
            r0 = r6
            zc r0 = (defpackage.zc) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            zc r0 = new zc
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.r
            int r1 = r0.t
            r2 = 1
            if (r1 == 0) goto L2c
            if (r1 != r2) goto L25
            defpackage.u42.R(r6)
            goto L40
        L25:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            r4 = 0
            return r4
        L2c:
            defpackage.u42.R(r6)
            java.lang.Object r4 = r4.q
            la5 r4 = (defpackage.la5) r4
            r0.t = r2
            kb5 r6 = defpackage.kb5.q
            java.lang.Object r6 = r4.m(r5, r6, r0)
            bi0 r4 = defpackage.bi0.o
            if (r6 != r4) goto L40
            return r4
        L40:
            boolean r4 = r6 instanceof defpackage.ma5
            r4 = r4 ^ r2
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki0.y(i95, pe0):java.lang.Object");
    }

    public void z(pv pvVar, int i, boolean z) {
        boolean z2;
        h54 h54Var = (h54) this.q;
        Context context = (Context) this.p;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = pvVar.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        jv3 jv3Var = pvVar.c;
        adler32.update(allocate.putInt(kv3.a(jv3Var)).array());
        byte[] bArr = pvVar.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i2 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i2 >= i) {
                        t47.a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", pvVar);
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = h54Var.b().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(kv3.a(jv3Var))});
        try {
            byte b = 0;
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            boolean z3 = z && ((Boolean) h54Var.f(new d54(h54Var, pvVar, b))).booleanValue();
            hv hvVar = (hv) this.r;
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            jv3 jv3Var2 = pvVar.c;
            builder.setMinimumLatency(hvVar.a(jv3Var2, longValue, i, z3));
            Set set = ((iv) hvVar.b.get(jv3Var2)).c;
            if (set.contains(x64.o)) {
                builder.setRequiredNetworkType(2);
                z2 = true;
            } else {
                z2 = true;
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(x64.q)) {
                builder.setRequiresCharging(z2);
            }
            if (set.contains(x64.p)) {
                builder.setRequiresDeviceIdle(z2);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", kv3.a(jv3Var));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {pvVar, Integer.valueOf(value), Long.valueOf(((hv) this.r).a(pvVar.c, longValue, i, z3)), valueOf, Integer.valueOf(i)};
            if (Log.isLoggable("TRuntime.JobInfoScheduler", 3)) {
                Log.d("TRuntime.JobInfoScheduler", String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public /* synthetic */ ki0(Object obj, Object obj2, Object obj3, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
    }

    public ki0(Context context, ui6 ui6Var) {
        this.o = (byte) 26;
        this.r = new AtomicLong(-1L);
        this.q = new en5(context, en5.j, new rs4("measurement:api"), gt1.c);
        this.p = ui6Var;
    }

    public ki0(zg6 zg6Var) {
        this.o = (byte) 27;
        this.r = zg6Var;
        o35.q("default_event_parameters");
        this.p = new Bundle();
    }

    public ki0(xn5 xn5Var) {
        this.o = (byte) 21;
        this.p = xn5Var;
        this.q = xn5Var.clone();
        this.r = new ArrayList();
    }

    public ki0(ExecutorService executorService, ExecutorService executorService2) {
        this.o = (byte) 1;
        executorService.getClass();
        executorService2.getClass();
        this.p = new ik0(executorService);
        this.q = new ik0(executorService);
        dh6.h(null);
        this.r = new ik0(executorService2);
    }

    public ki0(String str, HashMap hashMap) {
        this.o = (byte) 11;
        this.q = str;
        this.p = hashMap;
        this.r = new HashMap();
    }

    public ki0(tz5 tz5Var) {
        this.o = (byte) 6;
        this.q = new Object();
        this.p = tz5Var;
    }

    public ki0(Context context) {
        this.o = (byte) 2;
        this.p = context;
        Object systemService = context.getSystemService((Class<Object>) LauncherApps.class);
        if (systemService != null) {
            this.q = (LauncherApps) systemService;
            Object systemService2 = context.getSystemService((Class<Object>) UserManager.class);
            if (systemService2 != null) {
                this.r = (UserManager) systemService2;
                return;
            } else {
                kp.w("Required value was null.");
                throw null;
            }
        }
        kp.w("Required value was null.");
        throw null;
    }

    public ki0(q71 q71Var) {
        this.o = (byte) 0;
        this.q = null;
        this.r = null;
        this.p = q71Var;
    }

    public ki0(Context context, TypedArray typedArray) {
        this.o = (byte) 19;
        this.p = context;
        this.q = typedArray;
    }

    public /* synthetic */ ki0(byte b, boolean z) {
        this.o = b;
    }

    public ki0(w8 w8Var) {
        this.o = (byte) 17;
        this.p = w8Var;
        this.q = new LruCache(2);
        this.r = new HashSet();
    }

    public ki0(String str) {
        this.o = (byte) 16;
        ki0 ki0Var = new ki0((byte) 15, false);
        this.p = ki0Var;
        this.r = ki0Var;
        this.q = str;
    }

    public ki0(File file, String str) {
        this.o = (byte) 9;
        str.getClass();
        String b = fv0.m.b(str, "_");
        this.p = new File(file, b.concat(".png"));
        this.q = new File(file, b.concat(".frame"));
        this.r = new File(file, b.concat(".none"));
        file.mkdirs();
    }

    public ki0(String str, Configuration configuration, Resources resources) {
        this.o = (byte) 4;
        this.q = str;
        this.p = configuration;
        this.r = resources;
    }

    public ki0(gk2 gk2Var, la5 la5Var) {
        this.o = (byte) 3;
        gk2Var.getClass();
        la5Var.getClass();
        this.p = gk2Var;
        this.q = la5Var;
        this.r = new fd(gk2Var.b, (byte) 0);
    }

    public ki0(a45 a45Var, ki0 ki0Var) {
        this.o = (byte) 20;
        this.p = a45Var;
        this.q = ki0Var;
        this.r = a45Var.getValue();
    }
}
