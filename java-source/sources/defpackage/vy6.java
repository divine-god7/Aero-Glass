package defpackage;

import android.app.BroadcastOptions;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vy6 extends yl6 {
    public static final String[] u = {"firebase_", "google_", "ga_"};
    public static final List v = Arrays.asList("currency", "transaction_id", "value");
    public static final String[] w = {"_err"};
    public SecureRandom q;
    public final AtomicLong r;
    public int s;
    public Integer t;

    public vy6(ui6 ui6Var) {
        super(ui6Var);
        this.t = null;
        this.r = new AtomicLong(0L);
    }

    public static byte[] D0(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(obtain, 0);
            return obtain.marshall();
        } finally {
            obtain.recycle();
        }
    }

    public static ArrayList O0(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            at5 at5Var = (at5) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", at5Var.o);
            bundle.putString("origin", at5Var.p);
            bundle.putLong("creation_timestamp", at5Var.r);
            bundle.putString("name", at5Var.q.p);
            Object b = at5Var.q.b();
            o35.t(b);
            es6.c(bundle, b);
            bundle.putBoolean("active", at5Var.s);
            String str = at5Var.t;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            ey5 ey5Var = at5Var.u;
            if (ey5Var != null) {
                bundle.putString("timed_out_event_name", ey5Var.o);
                rx5 rx5Var = ey5Var.p;
                if (rx5Var != null) {
                    bundle.putBundle("timed_out_event_params", rx5Var.f());
                }
            }
            bundle.putLong("trigger_timeout", at5Var.v);
            ey5 ey5Var2 = at5Var.w;
            if (ey5Var2 != null) {
                bundle.putString("triggered_event_name", ey5Var2.o);
                rx5 rx5Var2 = ey5Var2.p;
                if (rx5Var2 != null) {
                    bundle.putBundle("triggered_event_params", rx5Var2.f());
                }
            }
            bundle.putLong("triggered_timestamp", at5Var.q.q);
            bundle.putLong("time_to_live", at5Var.x);
            ey5 ey5Var3 = at5Var.y;
            if (ey5Var3 != null) {
                bundle.putString("expired_event_name", ey5Var3.o);
                rx5 rx5Var3 = ey5Var3.p;
                if (rx5Var3 != null) {
                    bundle.putBundle("expired_event_params", rx5Var3.f());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean S0(Context context) {
        ActivityInfo receiverInfo;
        o35.t(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) != null) {
                if (receiverInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static void T0(nc6 nc6Var, Bundle bundle, boolean z) {
        if (bundle != null && nc6Var != null) {
            if (!bundle.containsKey("_sc") || z) {
                String str = nc6Var.a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = nc6Var.b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", nc6Var.c);
                return;
            }
            z = false;
        }
        if (bundle != null && nc6Var == null && z) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    public static boolean W0(String str) {
        o35.q(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static boolean X(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public static boolean Z0(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        if ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) {
            return true;
        }
        if (TextUtils.isEmpty(stringExtra)) {
            return false;
        }
        try {
            String host = new URL(stringExtra).getHost();
            if (TextUtils.isEmpty(host)) {
                return false;
            }
            return host.matches("^(www\\.)?google(\\.com?)?(\\.[a-z]{2}t?)?$");
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    public static String b0(int i, String str, boolean z) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i) {
            return str;
        }
        if (z) {
            return str.substring(0, str.offsetByCodePoints(0, i)).concat("...");
        }
        return null;
    }

    public static void l0(ry6 ry6Var, String str, int i, String str2, String str3, int i2) {
        Bundle bundle = new Bundle();
        s0(i, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i == 6 || i == 7 || i == 2) {
            bundle.putLong("_el", i2);
        }
        ry6Var.c(str, "_err", bundle);
    }

    public static MessageDigest m0() {
        MessageDigest messageDigest;
        for (int i = 0; i < 2; i++) {
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }

    public static long n0(byte[] bArr) {
        o35.t(bArr);
        int length = bArr.length;
        int i = 0;
        o35.A(length > 0);
        long j = 0;
        for (int i2 = length - 1; i2 >= 0 && i2 >= bArr.length - 8; i2--) {
            j += (bArr[i2] & 255) << i;
            i += 8;
        }
        return j;
    }

    public static boolean o0(Context context) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0)) != null) {
                if (serviceInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static boolean p0(String str) {
        return r0((String) xc6.F0.a(null), str);
    }

    public static boolean r0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals("*") || Arrays.asList(str.split(",")).contains(str2);
    }

    public static final boolean s0(int i, Bundle bundle) {
        if (bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i);
        return true;
    }

    public static boolean w0(String str, String[] strArr) {
        o35.t(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static final String x0(int i) {
        if (i == 3) {
            return "invalid_param_name";
        }
        if (i == 4) {
            return "invalid_param_value";
        }
        if (i == 5) {
            return "too_many_params";
        }
        if (i == 14) {
            return "invalid_param_name";
        }
        if (i == 17) {
            return "too_many_params";
        }
        if (i == 25) {
            return "invalid_param_value";
        }
        if (i == 28) {
            return "too_many_params";
        }
        switch (i) {
            case 20:
            case 21:
                return "invalid_param_name";
            case 22:
            case 23:
                return "invalid_param_value";
            default:
                return "";
        }
    }

    public static boolean y0(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public final Bundle A0(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object d0 = d0(bundle.get(str), str);
                if (d0 == null) {
                    ui6 ui6Var = (ui6) this.o;
                    gf6 gf6Var = ui6Var.t;
                    ui6.m(gf6Var);
                    gf6Var.y.b(ui6Var.x.b(str), "Param value can't be null");
                } else {
                    k0(bundle2, str, d0);
                }
            }
        }
        return bundle2;
    }

    public final ey5 B0(String str, String str2, Bundle bundle, String str3, long j, long j2, boolean z, ib6 ib6Var) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (e1(str2) != 0) {
            ui6 ui6Var = (ui6) this.o;
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.t.b(ui6Var.x.c(str2), "Invalid conditional property event name");
            kp.k();
            return null;
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str3);
        Bundle e0 = e0(str, str2, bundle2, Collections.singletonList("_o"), true, ib6Var);
        if (z) {
            e0 = A0(e0);
        }
        o35.t(e0);
        return new ey5(str2, new rx5(e0), str3, j, j2);
    }

    public final boolean C0(Context context, String str) {
        Signature[] signatureArr;
        ui6 ui6Var = (ui6) this.o;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo b = nl5.a(context).b(64, str);
            if (b == null || (signatureArr = b.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.t.b(e, "Package name not found");
            return true;
        } catch (CertificateException e2) {
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.t.b(e2, "Error obtaining certificate");
            return true;
        }
    }

    public final boolean E0(int i) {
        Boolean bool = ((ui6) this.o).o().s;
        if (F0() < i / 1000) {
            return (bool == null || bool.booleanValue()) ? false : true;
        }
        return true;
    }

    public final int F0() {
        Integer num = this.t;
        if (num == null) {
            ui6 ui6Var = (ui6) this.o;
            jt1 jt1Var = jt1.b;
            Context context = ui6Var.o;
            jt1Var.getClass();
            int i = ot1.e;
            int i2 = 0;
            try {
                i2 = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            }
            num = Integer.valueOf(i2 / 1000);
            this.t = num;
        }
        return num.intValue();
    }

    public final void G0(Bundle bundle, long j) {
        long j2 = bundle.getLong("_et");
        if (j2 != 0) {
            gf6 gf6Var = ((ui6) this.o).t;
            ui6.m(gf6Var);
            gf6Var.w.b(Long.valueOf(j2), "Params already contained engagement");
        } else {
            j2 = 0;
        }
        bundle.putLong("_et", j + j2);
    }

    public final void H0(String str, c26 c26Var) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            c26Var.r(bundle);
        } catch (RemoteException e) {
            gf6 gf6Var = ((ui6) this.o).t;
            ui6.m(gf6Var);
            gf6Var.w.b(e, "Error returning string value to wrapper");
        }
    }

    public final void I0(c26 c26Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j);
        try {
            c26Var.r(bundle);
        } catch (RemoteException e) {
            gf6 gf6Var = ((ui6) this.o).t;
            ui6.m(gf6Var);
            gf6Var.w.b(e, "Error returning long value to wrapper");
        }
    }

    public final void J0(c26 c26Var, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i);
        try {
            c26Var.r(bundle);
        } catch (RemoteException e) {
            gf6 gf6Var = ((ui6) this.o).t;
            ui6.m(gf6Var);
            gf6Var.w.b(e, "Error returning int value to wrapper");
        }
    }

    public final void K0(c26 c26Var, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            c26Var.r(bundle);
        } catch (RemoteException e) {
            gf6 gf6Var = ((ui6) this.o).t;
            ui6.m(gf6Var);
            gf6Var.w.b(e, "Error returning byte array to wrapper");
        }
    }

    public final void L0(c26 c26Var, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            c26Var.r(bundle);
        } catch (RemoteException e) {
            gf6 gf6Var = ((ui6) this.o).t;
            ui6.m(gf6Var);
            gf6Var.w.b(e, "Error returning boolean value to wrapper");
        }
    }

    public final void M0(c26 c26Var, Bundle bundle) {
        try {
            c26Var.r(bundle);
        } catch (RemoteException e) {
            gf6 gf6Var = ((ui6) this.o).t;
            ui6.m(gf6Var);
            gf6Var.w.b(e, "Error returning bundle value to wrapper");
        }
    }

    public final void N0(c26 c26Var, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            c26Var.r(bundle);
        } catch (RemoteException e) {
            gf6 gf6Var = ((ui6) this.o).t;
            ui6.m(gf6Var);
            gf6Var.w.b(e, "Error returning bundle list to wrapper");
        }
    }

    public final URL P0(long j, String str, String str2, String str3) {
        ui6 ui6Var = (ui6) this.o;
        try {
            o35.q(str2);
            o35.q(str);
            String str4 = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v192000." + F0()) + "&rdid=" + str2 + "&bundleid=" + str + "&retry=" + j;
            if (str.equals(ui6Var.r.V("debug.deferred.deeplink"))) {
                str4 = str4.concat("&ddl_test=1");
            }
            if (!str3.isEmpty()) {
                if (str3.charAt(0) != '&') {
                    str4 = str4.concat("&");
                }
                str4 = str4.concat(str3);
            }
            return new URL(str4);
        } catch (IllegalArgumentException | MalformedURLException e) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.t.b(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
            return null;
        }
    }

    public final boolean Q0(String str) {
        List<ResolveInfo> queryIntentActivities;
        return (TextUtils.isEmpty(str) || (queryIntentActivities = ((ui6) this.o).o.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(str)), 0)) == null || queryIntentActivities.isEmpty()) ? false : true;
    }

    public final void R0(String str, double d) {
        BroadcastOptions makeBasic;
        BroadcastOptions shareIdentityEnabled;
        Bundle bundle;
        ui6 ui6Var = (ui6) this.o;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            SharedPreferences.Editor edit = ui6Var.o.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
            edit.putString("deeplink", str);
            edit.putLong("timestamp", Double.doubleToRawLongBits(d));
            if (edit.commit()) {
                Intent intent = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
                Context context = ui6Var.o;
                if (Build.VERSION.SDK_INT < 34) {
                    context.sendBroadcast(intent);
                    return;
                }
                makeBasic = BroadcastOptions.makeBasic();
                shareIdentityEnabled = makeBasic.setShareIdentityEnabled(true);
                bundle = shareIdentityEnabled.toBundle();
                context.sendBroadcast(intent, null, bundle);
            }
        } catch (RuntimeException e) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.t.b(e, "Failed to persist Deferred Deep Link. exception");
        }
    }

    @Override // defpackage.yl6
    public final boolean S() {
        return true;
    }

    public final long U0() {
        long andIncrement;
        long j;
        AtomicLong atomicLong = this.r;
        if (atomicLong.get() != 0) {
            AtomicLong atomicLong2 = this.r;
            synchronized (atomicLong2) {
                atomicLong2.compareAndSet(-1L, 1L);
                andIncrement = atomicLong2.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long nanoTime = System.nanoTime();
            ((ui6) this.o).y.getClass();
            long nextLong = new Random(nanoTime ^ System.currentTimeMillis()).nextLong();
            int i = this.s + 1;
            this.s = i;
            j = nextLong + i;
        }
        return j;
    }

    public final int V(String str) {
        if (!a1("event param", str)) {
            return 3;
        }
        if (!c1("event param", null, null, str)) {
            return 14;
        }
        aw5 aw5Var = ((ui6) this.o).r;
        return !d1(40, "event param", str) ? 3 : 0;
    }

    public final SecureRandom V0() {
        G();
        SecureRandom secureRandom = this.q;
        if (secureRandom != null) {
            return secureRandom;
        }
        SecureRandom secureRandom2 = new SecureRandom();
        this.q = secureRandom2;
        return secureRandom2;
    }

    public final int W(String str) {
        if (!b1("event param", str)) {
            return 3;
        }
        if (!c1("event param", null, null, str)) {
            return 14;
        }
        aw5 aw5Var = ((ui6) this.o).r;
        return !d1(40, "event param", str) ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X0(android.os.Bundle r8, android.net.Uri r9, boolean r10) {
        /*
            r7 = this;
            java.lang.String r0 = ""
            if (r9 != 0) goto L6
            goto Lb0
        L6:
            java.lang.String r1 = "://"
            boolean r2 = r9.isHierarchical()     // Catch: java.lang.UnsupportedOperationException -> L59
            if (r2 == 0) goto L5b
            java.lang.String r2 = r9.getScheme()     // Catch: java.lang.UnsupportedOperationException -> L59
            if (r2 == 0) goto L5b
            java.lang.String r2 = r9.getAuthority()     // Catch: java.lang.UnsupportedOperationException -> L59
            if (r2 != 0) goto L1b
            goto L5b
        L1b:
            java.lang.String r2 = r9.getScheme()     // Catch: java.lang.UnsupportedOperationException -> L59
            java.lang.String r3 = r9.getAuthority()     // Catch: java.lang.UnsupportedOperationException -> L59
            java.lang.String r4 = r9.getPath()     // Catch: java.lang.UnsupportedOperationException -> L59
            java.lang.String r5 = java.lang.String.valueOf(r2)     // Catch: java.lang.UnsupportedOperationException -> L59
            int r5 = r5.length()     // Catch: java.lang.UnsupportedOperationException -> L59
            int r5 = r5 + 3
            java.lang.String r6 = java.lang.String.valueOf(r3)     // Catch: java.lang.UnsupportedOperationException -> L59
            int r6 = r6.length()     // Catch: java.lang.UnsupportedOperationException -> L59
            int r5 = r5 + r6
            java.lang.String r6 = java.lang.String.valueOf(r4)     // Catch: java.lang.UnsupportedOperationException -> L59
            int r6 = r6.length()     // Catch: java.lang.UnsupportedOperationException -> L59
            int r5 = r5 + r6
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.UnsupportedOperationException -> L59
            r6.<init>(r5)     // Catch: java.lang.UnsupportedOperationException -> L59
            r6.append(r2)     // Catch: java.lang.UnsupportedOperationException -> L59
            r6.append(r1)     // Catch: java.lang.UnsupportedOperationException -> L59
            r6.append(r3)     // Catch: java.lang.UnsupportedOperationException -> L59
            r6.append(r4)     // Catch: java.lang.UnsupportedOperationException -> L59
            java.lang.String r7 = r6.toString()     // Catch: java.lang.UnsupportedOperationException -> L59
            goto L6e
        L59:
            r1 = move-exception
            goto L5d
        L5b:
            r7 = r0
            goto L6e
        L5d:
            java.lang.Object r7 = r7.o
            ui6 r7 = (defpackage.ui6) r7
            gf6 r7 = r7.t
            defpackage.ui6.m(r7)
            af6 r7 = r7.w
            java.lang.String r2 = "Install referrer url isn't a hierarchical URI"
            r7.b(r1, r2)
            goto L5b
        L6e:
            boolean r1 = android.text.TextUtils.isEmpty(r7)
            r2 = 500(0x1f4, float:7.0E-43)
            r3 = 0
            if (r1 != 0) goto L88
            int r1 = r7.length()
            int r1 = java.lang.Math.min(r2, r1)
            java.lang.String r7 = r7.substring(r3, r1)
            java.lang.String r1 = "_dlurl"
            r8.putString(r1, r7)
        L88:
            java.lang.String r7 = r9.getQuery()
            if (r7 != 0) goto L8f
            goto L90
        L8f:
            r0 = r7
        L90:
            boolean r7 = android.text.TextUtils.isEmpty(r0)
            if (r7 != 0) goto La7
            int r7 = r0.length()
            int r7 = java.lang.Math.min(r2, r7)
            java.lang.String r7 = r0.substring(r3, r7)
            java.lang.String r9 = "_dlqp"
            r8.putString(r9, r7)
        La7:
            if (r10 != 0) goto Lb0
            java.lang.String r7 = "_dlee"
            r9 = 1
            r8.putLong(r7, r9)
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vy6.X0(android.os.Bundle, android.net.Uri, boolean):void");
    }

    public final boolean Y(String str, String str2, int i, Object obj) {
        if (obj == null || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof Double)) {
            return true;
        }
        if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
            return false;
        }
        String obj2 = obj.toString();
        if (obj2.codePointCount(0, obj2.length()) <= i) {
            return true;
        }
        gf6 gf6Var = ((ui6) this.o).t;
        ui6.m(gf6Var);
        gf6Var.y.d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(obj2.length()));
        return false;
    }

    public final Bundle Y0(Uri uri) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        ui6 ui6Var;
        ui6 ui6Var2 = (ui6) this.o;
        if (uri != null) {
            try {
                if (uri.isHierarchical()) {
                    str2 = uri.getQueryParameter("utm_campaign");
                    str3 = uri.getQueryParameter("utm_source");
                    str4 = uri.getQueryParameter("utm_medium");
                    str5 = uri.getQueryParameter("gclid");
                    str6 = uri.getQueryParameter("gbraid");
                    str7 = uri.getQueryParameter("utm_id");
                    str8 = uri.getQueryParameter("dclid");
                    str9 = uri.getQueryParameter("srsltid");
                    str = uri.getQueryParameter("sfmc_id");
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                    str5 = null;
                    str6 = null;
                    str7 = null;
                    str8 = null;
                    str9 = null;
                }
                if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3) || !TextUtils.isEmpty(str4) || !TextUtils.isEmpty(str5) || !TextUtils.isEmpty(str6) || !TextUtils.isEmpty(str7) || !TextUtils.isEmpty(str8) || !TextUtils.isEmpty(str9) || !TextUtils.isEmpty(str)) {
                    Bundle bundle = new Bundle();
                    if (TextUtils.isEmpty(str2)) {
                        ui6Var = ui6Var2;
                    } else {
                        ui6Var = ui6Var2;
                        bundle.putString("campaign", str2);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        bundle.putString("source", str3);
                    }
                    if (!TextUtils.isEmpty(str4)) {
                        bundle.putString("medium", str4);
                    }
                    if (!TextUtils.isEmpty(str5)) {
                        bundle.putString("gclid", str5);
                    }
                    if (!TextUtils.isEmpty(str6)) {
                        bundle.putString("gbraid", str6);
                    }
                    String queryParameter = uri.getQueryParameter("gad_source");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        bundle.putString("gad_source", queryParameter);
                    }
                    String queryParameter2 = uri.getQueryParameter("utm_term");
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        bundle.putString("term", queryParameter2);
                    }
                    String queryParameter3 = uri.getQueryParameter("utm_content");
                    if (!TextUtils.isEmpty(queryParameter3)) {
                        bundle.putString("content", queryParameter3);
                    }
                    String queryParameter4 = uri.getQueryParameter("aclid");
                    if (!TextUtils.isEmpty(queryParameter4)) {
                        bundle.putString("aclid", queryParameter4);
                    }
                    String queryParameter5 = uri.getQueryParameter("cp1");
                    if (!TextUtils.isEmpty(queryParameter5)) {
                        bundle.putString("cp1", queryParameter5);
                    }
                    String queryParameter6 = uri.getQueryParameter("anid");
                    if (!TextUtils.isEmpty(queryParameter6)) {
                        bundle.putString("anid", queryParameter6);
                    }
                    if (!TextUtils.isEmpty(str7)) {
                        bundle.putString("campaign_id", str7);
                    }
                    if (!TextUtils.isEmpty(str8)) {
                        bundle.putString("dclid", str8);
                    }
                    String queryParameter7 = uri.getQueryParameter("utm_source_platform");
                    if (!TextUtils.isEmpty(queryParameter7)) {
                        bundle.putString("source_platform", queryParameter7);
                    }
                    String queryParameter8 = uri.getQueryParameter("utm_creative_format");
                    if (!TextUtils.isEmpty(queryParameter8)) {
                        bundle.putString("creative_format", queryParameter8);
                    }
                    String queryParameter9 = uri.getQueryParameter("utm_marketing_tactic");
                    if (!TextUtils.isEmpty(queryParameter9)) {
                        bundle.putString("marketing_tactic", queryParameter9);
                    }
                    if (!TextUtils.isEmpty(str9)) {
                        bundle.putString("srsltid", str9);
                    }
                    if (!TextUtils.isEmpty(str)) {
                        bundle.putString("sfmc_id", str);
                    }
                    for (String str10 : uri.getQueryParameterNames()) {
                        if (str10.startsWith("gad_")) {
                            String queryParameter10 = uri.getQueryParameter(str10);
                            if (!TextUtils.isEmpty(queryParameter10)) {
                                bundle.putString(str10, queryParameter10);
                            }
                        }
                    }
                    String uri2 = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).build().toString();
                    ui6Var.r.getClass();
                    int max = Math.max(500, 256);
                    if (uri2.length() > max) {
                        uri2 = b0(max - 3, uri2, true);
                    }
                    if (!TextUtils.isEmpty(uri2)) {
                        bundle.putString("deep_link_url", uri2);
                    }
                    return bundle;
                }
            } catch (UnsupportedOperationException e) {
                gf6 gf6Var = ui6Var2.t;
                ui6.m(gf6Var);
                gf6Var.w.b(e, "Install referrer url isn't a hierarchical URI");
            }
        }
        return null;
    }

    public final void Z(String str, String str2, String str3, Bundle bundle, List list, boolean z, ib6 ib6Var) {
        int V;
        int i;
        String str4;
        boolean z2;
        int c0;
        List list2 = list;
        ui6 ui6Var = (ui6) this.o;
        aw5 aw5Var = ui6Var.r;
        gf6 gf6Var = ui6Var.t;
        fe6 fe6Var = ui6Var.x;
        String str5 = null;
        boolean b0 = aw5Var.b0(null, xc6.S0);
        vy6 vy6Var = ((ui6) ui6Var.r.o).w;
        ui6.k(vy6Var);
        int i2 = 231100000;
        int i3 = true != vy6Var.E0(231100000) ? 0 : 35;
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        int i4 = 0;
        boolean z3 = false;
        while (it.hasNext()) {
            String str6 = (String) it.next();
            if (list2 == null || !list2.contains(str6)) {
                V = !z ? V(str6) : 0;
                if (V == 0) {
                    V = W(str6);
                }
            } else {
                V = 0;
            }
            if (V != 0) {
                u0(bundle, V, str6, V == 3 ? str6 : str5);
                bundle.remove(str6);
                if (b0) {
                    ib6Var.c(str, x0(V));
                }
                i = i3;
                z2 = true;
            } else {
                if (X(bundle.get(str6))) {
                    ui6.m(gf6Var);
                    gf6Var.y.d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str6);
                    c0 = 22;
                    i = i3;
                    str4 = str6;
                    z2 = true;
                } else {
                    i = i3;
                    str4 = str6;
                    z2 = true;
                    c0 = c0(str, str2, str4, bundle.get(str6), bundle, list2, z, false, ib6Var);
                }
                if (c0 != 0 && !"_ev".equals(str4)) {
                    u0(bundle, c0, str4, bundle.get(str4));
                    bundle.remove(str4);
                    if (b0) {
                        ib6Var.c(str, x0(c0));
                    }
                } else if (W0(str4) && !w0(str4, ni6.d)) {
                    int i5 = i4 + 1;
                    if (!E0(i2)) {
                        ui6.m(gf6Var);
                        gf6Var.v.c("Item array not supported on client's version of Google Play Services (Android Only)", fe6Var.a(str2), fe6Var.e(bundle));
                        s0(23, bundle);
                        bundle.remove(str4);
                        if (b0) {
                            ib6Var.c(str, x0(23));
                        }
                    } else if (i5 > i) {
                        if (!z3) {
                            ui6.m(gf6Var);
                            af6 af6Var = gf6Var.v;
                            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 55);
                            sb.append("Item can't contain more than ");
                            sb.append(i);
                            sb.append(" item-scoped custom params");
                            af6Var.c(sb.toString(), fe6Var.a(str2), fe6Var.e(bundle));
                        }
                        s0(28, bundle);
                        bundle.remove(str4);
                        if (b0) {
                            ib6Var.c(str, x0(28));
                        }
                        list2 = list;
                        i4 = i5;
                        i3 = i;
                        z3 = z2;
                        str5 = null;
                        i2 = 231100000;
                    }
                    list2 = list;
                    i4 = i5;
                    i3 = i;
                    str5 = null;
                    i2 = 231100000;
                }
            }
            list2 = list;
            i3 = i;
            str5 = null;
            i2 = 231100000;
        }
    }

    public final boolean a0(String str) {
        ui6 ui6Var = (ui6) this.o;
        if (TextUtils.isEmpty(str)) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.v.a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            return false;
        }
        o35.t(str);
        if (str.matches("^1:\\d+:android:[a-f0-9]+$")) {
            return true;
        }
        gf6 gf6Var2 = ui6Var.t;
        ui6.m(gf6Var2);
        gf6Var2.v.b(gf6.V(str), "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id");
        return false;
    }

    public final boolean a1(String str, String str2) {
        ui6 ui6Var = (ui6) this.o;
        if (str2 == null) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.v.b(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.v.b(str, "Name is required and can't be empty. Type");
            return false;
        }
        int codePointAt = str2.codePointAt(0);
        if (!Character.isLetter(codePointAt)) {
            gf6 gf6Var3 = ui6Var.t;
            ui6.m(gf6Var3);
            gf6Var3.v.c("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int charCount = Character.charCount(codePointAt);
        while (charCount < length) {
            int codePointAt2 = str2.codePointAt(charCount);
            if (codePointAt2 != 95 && !Character.isLetterOrDigit(codePointAt2)) {
                gf6 gf6Var4 = ui6Var.t;
                ui6.m(gf6Var4);
                gf6Var4.v.c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            charCount += Character.charCount(codePointAt2);
        }
        return true;
    }

    public final boolean b1(String str, String str2) {
        ui6 ui6Var = (ui6) this.o;
        if (str2 == null) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.v.b(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.v.b(str, "Name is required and can't be empty. Type");
            return false;
        }
        int codePointAt = str2.codePointAt(0);
        if (!Character.isLetter(codePointAt)) {
            if (codePointAt != 95) {
                gf6 gf6Var3 = ui6Var.t;
                ui6.m(gf6Var3);
                gf6Var3.v.c("Name must start with a letter or _ (underscore). Type, name", str, str2);
                return false;
            }
            codePointAt = 95;
        }
        int length = str2.length();
        int charCount = Character.charCount(codePointAt);
        while (charCount < length) {
            int codePointAt2 = str2.codePointAt(charCount);
            if (codePointAt2 != 95 && !Character.isLetterOrDigit(codePointAt2)) {
                gf6 gf6Var4 = ui6Var.t;
                ui6.m(gf6Var4);
                gf6Var4.v.c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            charCount += Character.charCount(codePointAt2);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int c0(java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.Object r17, android.os.Bundle r18, java.util.List r19, boolean r20, boolean r21, defpackage.ib6 r22) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vy6.c0(java.lang.String, java.lang.String, java.lang.String, java.lang.Object, android.os.Bundle, java.util.List, boolean, boolean, ib6):int");
    }

    public final boolean c1(String str, String[] strArr, String[] strArr2, String str2) {
        ui6 ui6Var = (ui6) this.o;
        if (str2 == null) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.v.b(str, "Name is required and can't be null. Type");
            return false;
        }
        for (int i = 0; i < 3; i++) {
            if (str2.startsWith(u[i])) {
                gf6 gf6Var2 = ui6Var.t;
                ui6.m(gf6Var2);
                gf6Var2.v.c("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !w0(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && w0(str2, strArr2)) {
            return true;
        }
        gf6 gf6Var3 = ui6Var.t;
        ui6.m(gf6Var3);
        gf6Var3.v.c("Name is reserved. Type, name", str, str2);
        return false;
    }

    public final Object d0(Object obj, String str) {
        ui6 ui6Var = (ui6) this.o;
        int i = 500;
        if ("_ev".equals(str)) {
            ui6Var.r.getClass();
            return t0(Math.max(500, 256), obj, true, true);
        }
        if (y0(str)) {
            ui6Var.r.getClass();
            i = Math.max(500, 256);
        } else {
            ui6Var.r.getClass();
        }
        return t0(i, obj, false, true);
    }

    public final boolean d1(int i, String str, String str2) {
        ui6 ui6Var = (ui6) this.o;
        if (str2 == null) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.v.b(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i) {
            return true;
        }
        gf6 gf6Var2 = ui6Var.t;
        ui6.m(gf6Var2);
        gf6Var2.v.d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i), str2);
        return false;
    }

    public final Bundle e0(String str, String str2, Bundle bundle, List list, boolean z, ib6 ib6Var) {
        int i;
        ArrayList arrayList;
        int i2;
        int i3;
        vy6 vy6Var = this;
        String str3 = str2;
        List list2 = list;
        String str4 = null;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        ui6 ui6Var = (ui6) vy6Var.o;
        aw5 aw5Var = ui6Var.r;
        fe6 fe6Var = ui6Var.x;
        vy6 vy6Var2 = ((ui6) aw5Var.o).w;
        ui6.k(vy6Var2);
        int i4 = vy6Var2.E0(201500000) ? 100 : 25;
        boolean b0 = ui6Var.r.b0(null, xc6.S0);
        ArrayList arrayList2 = new ArrayList(bundle.keySet());
        Collections.sort(arrayList2, new tm(v, (byte) 13));
        int size = arrayList2.size();
        int i5 = 0;
        int i6 = 0;
        boolean z2 = false;
        while (i5 < size) {
            String str5 = (String) arrayList2.get(i5);
            String str6 = str4;
            boolean w0 = w0(str3, li6.e);
            if (list2 == null || !list2.contains(str5)) {
                int V = !z ? vy6Var.V(str5) : 0;
                if (V == 0) {
                    V = vy6Var.W(str5);
                }
                i = V;
            } else {
                i = 0;
            }
            if (i != 0) {
                vy6Var.u0(bundle2, i, str5, i == 3 ? str5 : str6);
                bundle2.remove(str5);
                if (b0) {
                    ib6Var.c(str, x0(i));
                }
                str3 = str2;
                arrayList = arrayList2;
                i2 = size;
                i3 = i5;
            } else {
                arrayList = arrayList2;
                i2 = size;
                i3 = i5;
                str3 = str2;
                int c0 = vy6Var.c0(str, str3, str5, bundle.get(str5), bundle2, list2, z, w0, ib6Var);
                if (c0 == 17) {
                    vy6Var.u0(bundle2, 17, str5, Boolean.FALSE);
                } else if (c0 != 0 && !"_ev".equals(str5)) {
                    vy6Var.u0(bundle2, c0, c0 == 21 ? str3 : str5, bundle.get(str5));
                    bundle2.remove(str5);
                    if (b0) {
                        ib6Var.c(str, x0(c0));
                    }
                }
                if (W0(str5)) {
                    int i7 = i6 + 1;
                    if (i7 > i4) {
                        if (!z2) {
                            StringBuilder sb = new StringBuilder(String.valueOf(i4).length() + 37);
                            sb.append("Event can't contain more than ");
                            sb.append(i4);
                            sb.append(" params");
                            String sb2 = sb.toString();
                            gf6 gf6Var = ui6Var.t;
                            ui6.m(gf6Var);
                            gf6Var.v.c(sb2, fe6Var.a(str3), fe6Var.e(bundle));
                        }
                        s0(5, bundle2);
                        bundle2.remove(str5);
                        z2 = true;
                        if (b0) {
                            ib6Var.c(str, "too_many_params");
                        }
                    }
                    i6 = i7;
                }
            }
            i5 = i3 + 1;
            vy6Var = this;
            list2 = list;
            arrayList2 = arrayList;
            str4 = str6;
            size = i2;
        }
        return bundle2;
    }

    public final int e1(String str) {
        if (!b1("event", str)) {
            return 2;
        }
        if (!c1("event", li6.a, li6.b, str)) {
            return 13;
        }
        aw5 aw5Var = ((ui6) this.o).r;
        return !d1(40, "event", str) ? 2 : 0;
    }

    public final void f0(kf6 kf6Var, int i) {
        Bundle bundle = kf6Var.e;
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        int i2 = 0;
        boolean z = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (W0(str) && (i2 = i2 + 1) > i) {
                if (!z) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 37);
                    sb.append("Event can't contain more than ");
                    sb.append(i);
                    sb.append(" params");
                    String sb2 = sb.toString();
                    ui6 ui6Var = (ui6) this.o;
                    gf6 gf6Var = ui6Var.t;
                    fe6 fe6Var = ui6Var.x;
                    ui6.m(gf6Var);
                    gf6Var.v.c(sb2, fe6Var.a(kf6Var.a), fe6Var.e(bundle));
                    s0(5, bundle);
                }
                bundle.remove(str);
                z = true;
            }
        }
    }

    public final boolean f1(String str) {
        return w0(str, li6.c);
    }

    public final void g0(Parcelable[] parcelableArr, int i) {
        o35.t(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            Iterator it = new TreeSet(bundle.keySet()).iterator();
            int i2 = 0;
            boolean z = false;
            while (it.hasNext()) {
                String str = (String) it.next();
                if (W0(str) && !w0(str, ni6.d) && (i2 = i2 + 1) > i) {
                    if (!z) {
                        ui6 ui6Var = (ui6) this.o;
                        gf6 gf6Var = ui6Var.t;
                        fe6 fe6Var = ui6Var.x;
                        ui6.m(gf6Var);
                        af6 af6Var = gf6Var.v;
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 60);
                        sb.append("Param can't contain more than ");
                        sb.append(i);
                        sb.append(" item-scoped custom parameters");
                        af6Var.c(sb.toString(), fe6Var.b(str), fe6Var.e(bundle));
                    }
                    s0(28, bundle);
                    bundle.remove(str);
                    z = true;
                }
            }
        }
    }

    public final int g1(String str) {
        if (!b1("user property", str)) {
            return 6;
        }
        if (!c1("user property", pi6.a, null, str)) {
            return 15;
        }
        aw5 aw5Var = ((ui6) this.o).r;
        return !d1(24, "user property", str) ? 6 : 0;
    }

    public final void h0(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                vy6 vy6Var = ((ui6) this.o).w;
                ui6.k(vy6Var);
                vy6Var.k0(bundle, str, bundle2.get(str));
            }
        }
    }

    public final int i0(Object obj, String str) {
        return "_ldl".equals(str) ? Y("user property referrer", str, v0(str), obj) : Y("user property", str, v0(str), obj) ? 0 : 7;
    }

    public final Object j0(Object obj, String str) {
        return "_ldl".equals(str) ? t0(v0(str), obj, true, false) : t0(v0(str), obj, false, false);
    }

    public final void k0(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
            return;
        }
        if (str != null) {
            String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
            ui6 ui6Var = (ui6) this.o;
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.y.c("Not putting event parameter. Invalid value type. name, type", ui6Var.x.b(str), simpleName);
        }
    }

    public final boolean q0(String str) {
        G();
        ui6 ui6Var = (ui6) this.o;
        if (nl5.a(ui6Var.o).o.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        gf6 gf6Var = ui6Var.t;
        ui6.m(gf6Var);
        gf6Var.A.b(str, "Permission not granted");
        return false;
    }

    public final Object t0(int i, Object obj, boolean z, boolean z2) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Long) {
            return obj;
        }
        if (obj instanceof Double) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return b0(i, obj.toString(), z);
        }
        if (!z2) {
            return null;
        }
        if (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[])) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle A0 = A0((Bundle) parcelable);
                if (!A0.isEmpty()) {
                    arrayList.add(A0);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public final void u0(Bundle bundle, int i, String str, Object obj) {
        if (s0(i, bundle)) {
            aw5 aw5Var = ((ui6) this.o).r;
            bundle.putString("_ev", b0(40, str, true));
            if (obj != null) {
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    public final int v0(String str) {
        ui6 ui6Var = (ui6) this.o;
        if ("_ldl".equals(str)) {
            aw5 aw5Var = ui6Var.r;
            return 2048;
        }
        if ("_id".equals(str)) {
            aw5 aw5Var2 = ui6Var.r;
            return 256;
        }
        if ("_lgclid".equals(str)) {
            aw5 aw5Var3 = ui6Var.r;
            return 100;
        }
        aw5 aw5Var4 = ui6Var.r;
        return 36;
    }

    public final boolean z0(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return ((ui6) this.o).r.V("debug.firebase.analytics.app").equals(str);
    }
}
