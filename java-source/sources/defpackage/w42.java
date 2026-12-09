package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class w42 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = Pattern.quote("/");
    public final r91 a;
    public final Context b;
    public final String c;
    public final v81 d;
    public final tn0 e;
    public uu f;

    public w42(Context context, String str, v81 v81Var, tn0 tn0Var) {
        if (context == null) {
            kp.q("appContext must not be null");
            throw null;
        }
        if (str == null) {
            kp.q("appIdentifier must not be null");
            throw null;
        }
        this.b = context;
        this.c = str;
        this.d = v81Var;
        this.e = tn0Var;
        this.a = new r91();
    }

    public final synchronized String a(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        lowerCase = g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        String str2 = "Created new Crashlytics installation ID: " + lowerCase + " for FID: " + str;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str2, null);
        }
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(1:5))|6|(7:18|19|9|10|11|12|13)|8|9|10|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005e, code lost:
    
        android.util.Log.w("FirebaseCrashlytics", "Error getting Firebase installation id.", r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.r81 b(boolean r6) {
        /*
            r5 = this;
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            boolean r0 = r0.isCurrentThread()
            r1 = 0
            java.lang.String r2 = "FirebaseCrashlytics"
            if (r0 == 0) goto L32
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "Must not be called on a main thread, was called on "
            r0.<init>(r3)
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.String r3 = r3.getName()
            r0.append(r3)
            r3 = 46
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r3 = 3
            boolean r3 = android.util.Log.isLoggable(r2, r3)
            if (r3 == 0) goto L32
            android.util.Log.d(r2, r0, r1)
        L32:
            r3 = 10000(0x2710, double:4.9407E-320)
            v81 r5 = r5.d
            if (r6 == 0) goto L4e
            r6 = r5
            u81 r6 = (defpackage.u81) r6     // Catch: java.lang.Exception -> L48
            t67 r6 = r6.e()     // Catch: java.lang.Exception -> L48
            java.lang.Object r6 = defpackage.dh6.e(r6, r3)     // Catch: java.lang.Exception -> L48
            wu r6 = (defpackage.wu) r6     // Catch: java.lang.Exception -> L48
            java.lang.String r6 = r6.a     // Catch: java.lang.Exception -> L48
            goto L4f
        L48:
            r6 = move-exception
            java.lang.String r0 = "Error getting Firebase authentication token."
            android.util.Log.w(r2, r0, r6)
        L4e:
            r6 = r1
        L4f:
            u81 r5 = (defpackage.u81) r5     // Catch: java.lang.Exception -> L5d
            t67 r5 = r5.c()     // Catch: java.lang.Exception -> L5d
            java.lang.Object r5 = defpackage.dh6.e(r5, r3)     // Catch: java.lang.Exception -> L5d
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L5d
            r1 = r5
            goto L63
        L5d:
            r5 = move-exception
            java.lang.String r0 = "Error getting Firebase installation id."
            android.util.Log.w(r2, r0, r5)
        L63:
            r81 r5 = new r81
            r5.<init>(r1, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w42.b(boolean):r81");
    }

    public final synchronized uu c() {
        String str;
        uu uuVar = this.f;
        if (uuVar != null && (uuVar.b != null || !this.e.b())) {
            return this.f;
        }
        av6 av6Var = av6.w;
        av6Var.p("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        av6Var.p("Cached Firebase Installation ID: " + string);
        if (this.e.b()) {
            r81 b = b(false);
            av6Var.p("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new r81(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new uu(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new uu(a(sharedPreferences, b.a), b.a, b.b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f = new uu(a(sharedPreferences, "SYN_" + UUID.randomUUID().toString()), null, null);
        } else {
            this.f = new uu(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        av6Var.p("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        r91 r91Var = this.a;
        Context context = this.b;
        synchronized (r91Var) {
            try {
                String str2 = r91Var.o;
                if (str2 == null) {
                    String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                    if (installerPackageName == null) {
                        installerPackageName = "";
                    }
                    str2 = installerPackageName;
                    r91Var.o = str2;
                }
                str = "".equals(str2) ? null : r91Var.o;
            } finally {
            }
        }
        return str;
    }
}
