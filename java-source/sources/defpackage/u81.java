package defpackage;

import android.net.TrafficStats;
import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class u81 implements v81 {
    public static final Object l = new Object();
    public final n81 a;
    public final s81 b;
    public final q72 c;
    public final z55 d;
    public final zl2 e;
    public final Object f;
    public final ExecutorService g;
    public final xb4 h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public u81(n81 n81Var, zw3 zw3Var, ExecutorService executorService, xb4 xb4Var) {
        n81Var.a();
        s81 s81Var = new s81(n81Var.a, zw3Var);
        q72 q72Var = new q72(n81Var);
        av1 av1Var = av1.C;
        if (av1Var == null) {
            av1Var = new av1((byte) 24);
            av1.C = av1Var;
        }
        z55 z55Var = z55.b;
        if (z55Var == null) {
            z55Var = new z55(av1Var);
            z55.b = z55Var;
        }
        zl2 zl2Var = new zl2(new ua0(n81Var, (byte) 1));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = n81Var;
        this.b = s81Var;
        this.c = q72Var;
        this.d = z55Var;
        this.e = zl2Var;
        this.g = executorService;
        this.h = xb4Var;
    }

    public static u81 d() {
        n81 b = n81.b();
        b.a();
        return (u81) b.d.a(v81.class);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        r3 = g(r2);
        r5 = r6.c;
        r2 = r2.a();
        r2.a = r3;
        r2.b = 3;
        r2 = r2.a();
        r5.p(r2);
     */
    /* JADX WARN: Finally extract failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r6 = this;
            java.lang.Object r0 = defpackage.u81.l
            monitor-enter(r0)
            n81 r1 = r6.a     // Catch: java.lang.Throwable -> L3f
            r1.a()     // Catch: java.lang.Throwable -> L3f
            android.content.Context r1 = r1.a     // Catch: java.lang.Throwable -> L3f
            q72 r1 = defpackage.q72.c(r1)     // Catch: java.lang.Throwable -> L3f
            q72 r2 = r6.c     // Catch: java.lang.Throwable -> L37
            fv r2 = r2.C()     // Catch: java.lang.Throwable -> L37
            int r3 = r2.b     // Catch: java.lang.Throwable -> L37
            r4 = 2
            r5 = 1
            if (r3 == r4) goto L1e
            if (r3 != r5) goto L1d
            goto L1e
        L1d:
            r5 = 0
        L1e:
            if (r5 == 0) goto L39
            java.lang.String r3 = r6.g(r2)     // Catch: java.lang.Throwable -> L37
            q72 r5 = r6.c     // Catch: java.lang.Throwable -> L37
            ev r2 = r2.a()     // Catch: java.lang.Throwable -> L37
            r2.a = r3     // Catch: java.lang.Throwable -> L37
            r3 = 3
            r2.b = r3     // Catch: java.lang.Throwable -> L37
            fv r2 = r2.a()     // Catch: java.lang.Throwable -> L37
            r5.p(r2)     // Catch: java.lang.Throwable -> L37
            goto L39
        L37:
            r6 = move-exception
            goto L50
        L39:
            if (r1 == 0) goto L41
            r1.E()     // Catch: java.lang.Throwable -> L3f
            goto L41
        L3f:
            r6 = move-exception
            goto L56
        L41:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            r6.j(r2)
            xb4 r0 = r6.h
            t81 r1 = new t81
            r1.<init>(r6, r4)
            r0.execute(r1)
            return
        L50:
            if (r1 == 0) goto L55
            r1.E()     // Catch: java.lang.Throwable -> L3f
        L55:
            throw r6     // Catch: java.lang.Throwable -> L3f
        L56:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u81.a():void");
    }

    public final fv b(fv fvVar) {
        int i;
        int responseCode;
        ov ovVar;
        ov ovVar2;
        s81 s81Var = this.b;
        n81 n81Var = this.a;
        n81Var.a();
        String str = n81Var.c.a;
        String str2 = fvVar.a;
        n81 n81Var2 = this.a;
        n81Var2.a();
        String str3 = n81Var2.c.h;
        String str4 = fvVar.d;
        q14 q14Var = s81Var.c;
        if (!q14Var.a()) {
            throw new w81("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = s81.a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        for (int i2 = 0; i2 <= 1; i2 = i + 1) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection c = s81Var.c(a, str);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    c.setDoOutput(true);
                    s81.h(c);
                    responseCode = c.getResponseCode();
                    q14Var.b(responseCode);
                } finally {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused) {
                i = i2;
            }
            if (responseCode >= 200 && responseCode < 300) {
                ovVar2 = s81.f(c);
            } else {
                s81.b(c, null, str, str3);
                i = i2;
                if (responseCode == 401 || responseCode == 404) {
                    if (((byte) (0 | 1)) != 1) {
                        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                    }
                    ovVar = new ov(3, 0L, null);
                } else {
                    if (responseCode == 429) {
                        throw new w81("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        if (((byte) (0 | 1)) != 1) {
                            throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                        }
                        ovVar = new ov(2, 0L, null);
                    }
                }
                c.disconnect();
                TrafficStats.clearThreadStatsTag();
                ovVar2 = ovVar;
            }
            int D = ru3.D(ovVar2.c);
            if (D == 0) {
                String str5 = ovVar2.a;
                long j = ovVar2.b;
                long currentTimeMillis = System.currentTimeMillis() / 1000;
                ev a2 = fvVar.a();
                a2.c = str5;
                a2.e = j;
                byte b = (byte) (a2.h | 1);
                a2.f = currentTimeMillis;
                a2.h = (byte) (b | 2);
                return a2.a();
            }
            if (D == 1) {
                ev a3 = fvVar.a();
                a3.g = "BAD CONFIG";
                a3.b = 5;
                return a3.a();
            }
            if (D != 2) {
                throw new w81("Firebase Installations Service is unavailable. Please try again later.");
            }
            synchronized (this) {
                this.i = null;
            }
            ev a4 = fvVar.a();
            a4.b = 2;
            return a4.a();
        }
        throw new w81("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final t67 c() {
        String str;
        f();
        synchronized (this) {
            str = this.i;
        }
        if (str != null) {
            return dh6.h(str);
        }
        ms4 ms4Var = new ms4();
        oi1 oi1Var = new oi1(ms4Var);
        synchronized (this.f) {
            this.k.add(oi1Var);
        }
        t67 t67Var = ms4Var.a;
        this.g.execute(new t81(this, (byte) 0));
        return t67Var;
    }

    public final t67 e() {
        f();
        ms4 ms4Var = new ms4();
        ni1 ni1Var = new ni1(this.d, ms4Var);
        synchronized (this.f) {
            this.k.add(ni1Var);
        }
        t67 t67Var = ms4Var.a;
        this.g.execute(new t81(this, (byte) 1));
        return t67Var;
    }

    public final void f() {
        n81 n81Var = this.a;
        n81Var.a();
        o35.r(n81Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        n81Var.a();
        o35.r(n81Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        n81Var.a();
        o35.r(n81Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        n81Var.a();
        String str = n81Var.c.b;
        Pattern pattern = z55.a;
        o35.m("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        n81Var.a();
        o35.m("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", z55.a.matcher(n81Var.c.a).matches());
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
    
        if ("[DEFAULT]".equals(r1) != false) goto L6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [ne0] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String g(defpackage.fv r6) {
        /*
            r5 = this;
            n81 r0 = r5.a
            r0.a()
            java.lang.String r1 = r0.b
            java.lang.String r2 = "CHIME_ANDROID_SDK"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L1a
            r0.a()
            java.lang.String r0 = "[DEFAULT]"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lb2
        L1a:
            int r6 = r6.b
            r0 = 1
            if (r6 != r0) goto Lb2
            zl2 r5 = r5.e
            java.lang.Object r5 = r5.get()
            y42 r5 = (defpackage.y42) r5
            wb2 r5 = r5.a
            iu3 r6 = defpackage.y42.d
            r6.getClass()
            gy1 r0 = new gy1
            r1 = 0
            r2 = 8
            r0.<init>(r5, r6, r1, r2)
            p31 r6 = defpackage.p31.o
            java.lang.Object r0 = defpackage.u42.N(r6, r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L42
            r1 = r0
            goto La7
        L42:
            java.lang.String r0 = "ContentValues"
            iu3 r3 = defpackage.y42.c
            r3.getClass()
            gy1 r4 = new gy1
            r4.<init>(r5, r3, r1, r2)
            java.lang.Object r5 = defpackage.u42.N(r6, r4)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L57
            goto La7
        L57:
            byte[] r5 = android.util.Base64.decode(r5, r2)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r6 = "RSA"
            java.security.KeyFactory r6 = java.security.KeyFactory.getInstance(r6)     // Catch: java.lang.Throwable -> L6b
            java.security.spec.X509EncodedKeySpec r3 = new java.security.spec.X509EncodedKeySpec     // Catch: java.lang.Throwable -> L6b
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L6b
            java.security.PublicKey r5 = r6.generatePublic(r3)     // Catch: java.lang.Throwable -> L6b
            goto L7e
        L6b:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid key stored "
            r6.<init>(r3)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            android.util.Log.w(r0, r5)
            r5 = r1
        L7e:
            if (r5 != 0) goto L81
            goto La7
        L81:
            byte[] r5 = r5.getEncoded()
            java.lang.String r6 = "SHA1"
            java.security.MessageDigest r6 = java.security.MessageDigest.getInstance(r6)     // Catch: java.security.NoSuchAlgorithmException -> La2
            byte[] r5 = r6.digest(r5)     // Catch: java.security.NoSuchAlgorithmException -> La2
            r6 = 0
            r3 = r5[r6]     // Catch: java.security.NoSuchAlgorithmException -> La2
            r3 = r3 & 15
            int r3 = r3 + 112
            r3 = r3 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3     // Catch: java.security.NoSuchAlgorithmException -> La2
            r5[r6] = r3     // Catch: java.security.NoSuchAlgorithmException -> La2
            r3 = 11
            java.lang.String r1 = android.util.Base64.encodeToString(r5, r6, r2, r3)     // Catch: java.security.NoSuchAlgorithmException -> La2
            goto La7
        La2:
            java.lang.String r5 = "Unexpected error, device missing required algorithms"
            android.util.Log.w(r0, r5)
        La7:
            boolean r5 = android.text.TextUtils.isEmpty(r1)
            if (r5 == 0) goto Lb1
            java.lang.String r1 = defpackage.tx3.a()
        Lb1:
            return r1
        Lb2:
            java.lang.String r5 = defpackage.tx3.a()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u81.g(fv):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [ne0] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final fv h(fv fvVar) {
        int responseCode;
        vu e;
        String str = fvVar.a;
        String str2 = 0;
        str2 = 0;
        str2 = 0;
        str2 = 0;
        if (str != null && str.length() == 11) {
            y42 y42Var = (y42) this.e.get();
            y42Var.getClass();
            String[] strArr = y42.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = strArr[i];
                String str4 = (String) u42.N(p31.o, new gy1((Object) y42Var.a, (Object) new iu3("|T|" + y42Var.b + "|" + str3), (ne0) str2, (byte) 8));
                if (str4 == null || str4.isEmpty()) {
                    i++;
                } else if (str4.startsWith("{")) {
                    try {
                        str2 = new JSONObject(str4).getString("token");
                    } catch (JSONException unused) {
                    }
                } else {
                    str2 = str4;
                }
            }
        }
        n81 n81Var = this.a;
        n81Var.a();
        String str5 = n81Var.c.a;
        n81Var.a();
        String str6 = n81Var.c.h;
        n81Var.a();
        String str7 = n81Var.c.b;
        s81 s81Var = this.b;
        q14 q14Var = s81Var.c;
        if (!q14Var.a()) {
            throw new w81("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = s81.a("projects/" + str6 + "/installations");
        for (int i2 = 0; i2 <= 1; i2++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection c = s81Var.c(a, str5);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != 0) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    s81.g(c, str, str7);
                    responseCode = c.getResponseCode();
                    q14Var.b(responseCode);
                } catch (Throwable th) {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused2) {
            }
            if ((responseCode >= 200 && responseCode < 300) == true) {
                e = s81.e(c);
                c.disconnect();
                TrafficStats.clearThreadStatsTag();
            } else {
                s81.b(c, str7, str5, str6);
                if (responseCode == 429) {
                    throw new w81("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                }
                if (responseCode < 500 || responseCode >= 600) {
                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                    vu vuVar = new vu(null, null, null, null, 2);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    e = vuVar;
                }
                c.disconnect();
                TrafficStats.clearThreadStatsTag();
            }
            int D = ru3.D(e.e);
            if (D != 0) {
                if (D != 1) {
                    throw new w81("Firebase Installations Service is unavailable. Please try again later.");
                }
                ev a2 = fvVar.a();
                a2.g = "BAD CONFIG";
                a2.b = 5;
                return a2.a();
            }
            String str8 = e.b;
            String str9 = e.c;
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            ov ovVar = e.d;
            String str10 = ovVar.a;
            long j = ovVar.b;
            ev a3 = fvVar.a();
            a3.a = str8;
            a3.b = 4;
            a3.c = str10;
            a3.d = str9;
            a3.e = j;
            byte b = (byte) (a3.h | 1);
            a3.f = currentTimeMillis;
            a3.h = (byte) (b | 2);
            return a3.a();
        }
        throw new w81("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void i(Exception exc) {
        synchronized (this.f) {
            try {
                Iterator it = this.k.iterator();
                while (it.hasNext()) {
                    if (((nn4) it.next()).a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(fv fvVar) {
        synchronized (this.f) {
            try {
                Iterator it = this.k.iterator();
                while (it.hasNext()) {
                    if (((nn4) it.next()).b(fvVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
