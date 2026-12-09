package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import android.os.ProfilingTrigger;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.function.Consumer;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qi0 {
    public static final ii0 s = new ii0((byte) 1);
    public static final Charset t = Charset.forName("UTF-8");
    public final Context a;
    public final tn0 b;
    public final c23 c;
    public final q71 d;
    public final ki0 e;
    public final w42 f;
    public final q71 g;
    public final fi h;
    public final q72 i;
    public final yi0 j;
    public final b5 k;
    public final li0 l;
    public final sh m;
    public hk0 n;
    public fi o = null;
    public final ms4 p = new ms4();
    public final ms4 q = new ms4();
    public final ms4 r = new ms4();

    public qi0(Context context, w42 w42Var, tn0 tn0Var, q71 q71Var, c23 c23Var, fi fiVar, q71 q71Var2, q72 q72Var, sh shVar, yi0 yi0Var, b5 b5Var, li0 li0Var, ki0 ki0Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = w42Var;
        this.b = tn0Var;
        this.g = q71Var;
        this.c = c23Var;
        this.h = fiVar;
        this.d = q71Var2;
        this.i = q72Var;
        this.j = yi0Var;
        this.k = b5Var;
        this.l = li0Var;
        this.m = shVar;
        this.e = ki0Var;
    }

    public static void a(q71 q71Var, String str, String str2) {
        if (q71Var.b(str, str2).createNewFile()) {
            return;
        }
        String str3 = "Trigger file " + str2 + " exists for session: " + str;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str3, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:247:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0145 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(boolean r34, defpackage.fi r35, boolean r36) {
        /*
            Method dump skipped, instructions count: 2073
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi0.b(boolean, fi, boolean):void");
    }

    public final void c(String str, Boolean bool) {
        String str2;
        String str3;
        String str4;
        String str5;
        int i;
        Integer num;
        Map unmodifiableMap;
        List unmodifiableList;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String c = nt4.c("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", c, null);
        }
        Locale locale = Locale.US;
        w42 w42Var = this.f;
        fi fiVar = this.h;
        lv lvVar = new lv(w42Var.c, (String) fiVar.f, (String) fiVar.g, w42Var.c().a, ge.a(((String) fiVar.d) != null ? 4 : 1), (q72) fiVar.h);
        String str6 = Build.VERSION.RELEASE;
        String str7 = Build.VERSION.CODENAME;
        nv nvVar = new nv(o90.h());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        m90 m90Var = m90.o;
        String str8 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str8)) {
            m90 m90Var2 = (m90) m90.p.get(str8.toLowerCase(locale));
            if (m90Var2 != null) {
                m90Var = m90Var2;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int ordinal = m90Var.ordinal();
        String str9 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = o90.a(context);
        boolean g = o90.g();
        int d = o90.d();
        String str10 = Build.MANUFACTURER;
        String str11 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new kv(lvVar, nvVar, new mv(ordinal, availableProcessors, a, blockCount, g, d)));
        if (!bool.booleanValue() || str == null) {
            str2 = str7;
            str3 = str10;
            str4 = str11;
            str5 = str9;
            i = 4;
        } else {
            q71 q71Var = this.d;
            synchronized (((String) q71Var.a)) {
                q71Var.a = str;
                pd2 pd2Var = (pd2) ((AtomicMarkableReference) ((ij3) q71Var.d).b).getReference();
                synchronized (pd2Var) {
                    unmodifiableMap = Collections.unmodifiableMap(new HashMap(pd2Var.a));
                }
                kd1 kd1Var = (kd1) q71Var.f;
                synchronized (kd1Var) {
                    unmodifiableList = Collections.unmodifiableList(new ArrayList(kd1Var.o));
                }
                str3 = str10;
                str5 = str9;
                str2 = str7;
                str4 = str11;
                i = 4;
                ((ik0) ((ki0) q71Var.c).q).a(new kq0(q71Var, str, unmodifiableMap, unmodifiableList, (byte) 1));
            }
        }
        q72 q72Var = this.i;
        ((f71) q72Var.q).a();
        q72Var.q = q72.r;
        if (str != null) {
            q72Var.q = new ox3(((q71) q72Var.p).b(str, "userlog"));
        }
        this.l.a(str);
        sh shVar = this.m;
        bk0 bk0Var = (bk0) shVar.a;
        Charset charset = ak0.a;
        vs vsVar = new vs();
        vsVar.a = "21.0.1";
        fi fiVar2 = bk0Var.c;
        String str12 = (String) fiVar2.b;
        if (str12 == null) {
            kp.t("Null gmpAppId");
            return;
        }
        vsVar.b = str12;
        w42 w42Var2 = bk0Var.b;
        String str13 = w42Var2.c().a;
        if (str13 == null) {
            kp.t("Null installationUuid");
            return;
        }
        vsVar.d = str13;
        vsVar.e = w42Var2.c().b;
        vsVar.f = w42Var2.c().c;
        String str14 = (String) fiVar2.f;
        if (str14 == null) {
            kp.t("Null buildVersion");
            return;
        }
        vsVar.h = str14;
        String str15 = (String) fiVar2.g;
        if (str15 == null) {
            kp.t("Null displayVersion");
            return;
        }
        vsVar.i = str15;
        vsVar.c = i;
        vsVar.m = (byte) (vsVar.m | 1);
        ht htVar = new ht();
        htVar.f = false;
        byte b = (byte) (htVar.m | 2);
        htVar.d = currentTimeMillis;
        htVar.m = (byte) (b | 1);
        if (str == null) {
            kp.t("Null identifier");
            return;
        }
        htVar.b = str;
        String str16 = bk0.g;
        if (str16 == null) {
            kp.t("Null generator");
            return;
        }
        htVar.a = str16;
        String str17 = w42Var2.c;
        if (str17 == null) {
            kp.t("Null identifier");
            return;
        }
        q72 q72Var2 = (q72) fiVar2.h;
        String str18 = w42Var2.c().a;
        rv0 rv0Var = (rv0) q72Var2.q;
        if (rv0Var == null) {
            rv0Var = new rv0(q72Var2);
            q72Var2.q = rv0Var;
        }
        rv0 rv0Var2 = rv0Var;
        String str19 = rv0Var.a;
        if (rv0Var2 == null) {
            rv0Var2 = new rv0(q72Var2);
            q72Var2.q = rv0Var2;
        }
        htVar.g = new kt(str17, str14, str15, str18, str19, rv0Var2.b);
        iu iuVar = new iu();
        iuVar.a = 3;
        iuVar.e = (byte) (iuVar.e | 1);
        if (str6 == null) {
            kp.t("Null version");
            return;
        }
        iuVar.b = str6;
        if (str2 == null) {
            kp.t("Null buildVersion");
            return;
        }
        iuVar.c = str2;
        iuVar.d = o90.h();
        iuVar.e = (byte) (iuVar.e | 2);
        htVar.i = iuVar.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int i2 = 7;
        if (!TextUtils.isEmpty(str8) && (num = (Integer) bk0.f.get(str8.toLowerCase(locale))) != null) {
            i2 = num.intValue();
        }
        int availableProcessors2 = Runtime.getRuntime().availableProcessors();
        long a2 = o90.a(bk0Var.a);
        long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
        boolean g2 = o90.g();
        int d2 = o90.d();
        mt mtVar = new mt();
        mtVar.a = i2;
        byte b2 = (byte) (mtVar.j | 1);
        mtVar.j = b2;
        if (str5 == null) {
            kp.t("Null model");
            return;
        }
        mtVar.b = str5;
        mtVar.c = availableProcessors2;
        mtVar.d = a2;
        mtVar.e = blockCount2;
        mtVar.f = g2;
        mtVar.g = d2;
        mtVar.j = (byte) (((byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16)) | 32);
        String str20 = str3;
        if (str20 == null) {
            kp.t("Null manufacturer");
            return;
        }
        mtVar.h = str20;
        String str21 = str4;
        if (str21 == null) {
            kp.t("Null modelClass");
            return;
        }
        mtVar.i = str21;
        htVar.j = mtVar.a();
        htVar.l = 3;
        htVar.m = (byte) (htVar.m | 4);
        vsVar.j = htVar.a();
        ws a3 = vsVar.a();
        q71 q71Var2 = ((fk0) shVar.b).b;
        zj0 zj0Var = a3.k;
        if (zj0Var == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String str22 = ((jt) zj0Var).b;
        try {
            fk0.g.getClass();
            fk0.g(q71Var2.b(str22, "report"), ck0.a.f(a3));
            File b3 = q71Var2.b(str22, "start-time");
            long j = ((jt) zj0Var).d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b3), fk0.e);
            try {
                outputStreamWriter.write("");
                b3.setLastModified(j * 1000);
                outputStreamWriter.close();
            } finally {
            }
        } catch (IOException e) {
            String c2 = nt4.c("Could not persist report for session ", str22);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", c2, e);
            }
        }
    }

    public final void d(final String str) {
        ExecutorService executorService = ((ik0) this.e.q).o;
        ProfilingManager profilingManager = (ProfilingManager) this.a.getSystemService(ProfilingManager.class);
        boolean z = this.o.d().g.a;
        Log.i("FirebaseCrashlytics", "Registering with ProfilingManager; heap dump collection is ".concat(z ? "enabled" : "disabled"), null);
        if (z) {
            try {
                a(this.g, str, "trigger-heap-dump-collection-enabled");
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Wrote heap dump collection enabled marker", null);
                }
            } catch (IOException unused) {
                Log.e("FirebaseCrashlytics", "Unable to create trigger file trigger-heap-dump-collection-enabled", null);
            }
        }
        Object[] objArr = {new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManager.addProfilingTriggers(Collections.unmodifiableList(arrayList));
        profilingManager.registerForAllProfilingResults(executorService, new Consumer() { // from class: mi0
            @Override // java.util.function.Consumer
            public final void accept(Object obj2) {
                int triggerType;
                String resultFilePath;
                qi0 qi0Var = qi0.this;
                String str2 = str;
                ProfilingResult profilingResult = (ProfilingResult) obj2;
                triggerType = profilingResult.getTriggerType();
                if (triggerType != 8 || (resultFilePath = profilingResult.getResultFilePath()) == null || resultFilePath.isEmpty()) {
                    return;
                }
                try {
                    qi0.a(qi0Var.g, str2, "trigger-heap-dump-generated");
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Wrote heap dump generation marker", null);
                    }
                } catch (IOException unused2) {
                    Log.e("FirebaseCrashlytics", "Unable to create trigger file trigger-heap-dump-generated", null);
                }
            }
        });
    }

    public final boolean e(fi fiVar) {
        ki0.c();
        hk0 hk0Var = this.n;
        if (hk0Var != null && hk0Var.e.get()) {
            Log.w("FirebaseCrashlytics", "Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Finalizing previously open sessions.", null);
        }
        try {
            b(true, fiVar, true);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Closed all previously open sessions.", null);
            }
            return true;
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Unable to finalize previously open sessions.", e);
            return false;
        }
    }

    public final String f() {
        InputStream resourceAsStream;
        Context context = this.a;
        int e = o90.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = e == 0 ? null : context.getResources().getString(e);
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(t), 0);
        }
        ClassLoader classLoader = qi0.class.getClassLoader();
        if (classLoader == null) {
            Log.w("FirebaseCrashlytics", "Couldn't get Class Loader", null);
            resourceAsStream = null;
        } else {
            resourceAsStream = classLoader.getResourceAsStream("META-INF/version-control-info.textproto");
        }
        if (resourceAsStream == null) {
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
            Log.i("FirebaseCrashlytics", "No version control information found", null);
            return null;
        }
        try {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from file", null);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = resourceAsStream.read(bArr);
                    if (read == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        String encodeToString = Base64.encodeToString(byteArray, 0);
                        resourceAsStream.close();
                        return encodeToString;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                resourceAsStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final t67 g() {
        t67 f;
        ArrayList arrayList = new ArrayList();
        for (File file : q71.e(((File) this.g.c).listFiles(s))) {
            try {
                long parseLong = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    Log.w("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, FirebaseCrash exists", null);
                    f = dh6.h(null);
                } catch (ClassNotFoundException unused) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Logging app exception event to Firebase Analytics", null);
                    }
                    f = dh6.f(new ScheduledThreadPoolExecutor(1), new pi0(this, parseLong));
                }
                arrayList.add(f);
            } catch (NumberFormatException unused2) {
                Log.w("FirebaseCrashlytics", "Could not parse app exception timestamp from file " + file.getName(), null);
            }
            file.delete();
        }
        return dh6.k(arrayList);
    }

    public final void h() {
        try {
            String f = f();
            if (f != null) {
                try {
                    this.d.f(f);
                } catch (IllegalArgumentException e) {
                    Context context = this.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                }
                Log.i("FirebaseCrashlytics", "Saved version control info", null);
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Unable to save version control info", e2);
        }
    }

    public final void i(t67 t67Var) {
        t67 t67Var2;
        t67 a;
        ms4 ms4Var = this.p;
        q71 q71Var = ((fk0) this.m.b).b;
        if (q71.e(((File) q71Var.e).listFiles()).isEmpty() && q71.e(((File) q71Var.f).listFiles()).isEmpty() && q71.e(((File) q71Var.g).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            ms4Var.b(Boolean.FALSE);
            return;
        }
        av6 av6Var = av6.w;
        av6Var.p("Crash reports are available to be sent.");
        tn0 tn0Var = this.b;
        if (tn0Var.b()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Automatic data collection is enabled. Allowing upload.", null);
            }
            ms4Var.b(Boolean.FALSE);
            a = dh6.h(Boolean.TRUE);
        } else {
            av6Var.i("Automatic data collection is disabled.");
            av6Var.p("Notifying that unsent reports are available.");
            ms4Var.b(Boolean.TRUE);
            synchronized (tn0Var.c) {
                t67Var2 = tn0Var.d.a;
            }
            av6 av6Var2 = new av6((byte) 16);
            t67Var2.getClass();
            c67 c67Var = ns4.a;
            t67 t67Var3 = new t67();
            t67Var2.b.a(new me6(c67Var, av6Var2, t67Var3));
            t67Var2.p();
            av6Var.i("Waiting for send/deleteUnsentReports to be called.");
            a = jz5.a(t67Var3, this.q.a);
        }
        a.k((ik0) this.e.p, new q72(this, t67Var, false, (byte) 7));
    }
}
