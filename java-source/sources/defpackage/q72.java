package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.LauncherApps;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.net.Uri;
import android.os.Handler;
import android.os.Process;
import android.os.RemoteException;
import android.os.UserManager;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.util.Log;
import android.view.View;
import android.view.ViewStructure;
import android.view.WindowInsetsAnimation;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import android.view.inputmethod.InputMethodManager;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class q72 implements td0, vp4, pm4, y30, mx3, id3 {
    public static final av1 r = new av1(21);
    public final /* synthetic */ byte o;
    public Object p;
    public Object q;

    public q72(Context context, byte b) {
        this.o = b;
        switch (b) {
            case 9:
                this.p = context;
                this.q = null;
                return;
            default:
                Object systemService = context.getSystemService((Class<Object>) LauncherApps.class);
                if (systemService == null) {
                    kp.w("Required value was null.");
                    throw null;
                }
                this.p = (LauncherApps) systemService;
                Object systemService2 = context.getSystemService((Class<Object>) UserManager.class);
                if (systemService2 != null) {
                    this.q = (UserManager) systemService2;
                    return;
                } else {
                    kp.w("Required value was null.");
                    throw null;
                }
        }
    }

    public static q72 I(WindowInsetsAnimation.Bounds bounds) {
        return new q72(bounds);
    }

    public static q72 J(ContentCaptureSession contentCaptureSession, View view) {
        return new q72(contentCaptureSession, view, false, (byte) 6);
    }

    public static q72 c(Context context) {
        FileChannel fileChannel;
        FileLock fileLock;
        try {
            fileChannel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLock = fileChannel.lock();
            } catch (IOException | Error | OverlappingFileLockException e) {
                e = e;
                fileLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e2) {
            e = e2;
            fileChannel = null;
            fileLock = null;
        }
        try {
            return new q72((Object) fileChannel, (Object) fileLock, (byte) 8);
        } catch (IOException | Error | OverlappingFileLockException e3) {
            e = e3;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (IOException unused) {
                }
            }
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException unused2) {
                }
            }
            return null;
        }
    }

    public void A(AutofillId autofillId, String str) {
        ((ContentCaptureSession) this.q).notifyViewTextChanged(autofillId, str);
    }

    public void B(de1 de1Var) {
        p14 p14Var = (p14) this.q;
        k44 k44Var = (k44) this.p;
        int i = de1Var.b;
        byte b = 0;
        if (i == 0) {
            p14Var.execute(new m30(k44Var, de1Var.a, b));
        } else {
            p14Var.execute(new n30(k44Var, i, b));
        }
    }

    public fv C() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(h());
            while (true) {
                try {
                    int read = fileInputStream.read(bArr, 0, 16384);
                    if (read < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } finally {
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        int optInt = jSONObject.optInt("Status", 0);
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i = fv.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = ru3.E(5)[optInt];
        if (i2 == 0) {
            kp.t("Null registrationStatus");
            return null;
        }
        byte b2 = (byte) (((byte) (b | 2)) | 1);
        if (b2 == 3 && i2 != 0) {
            return new fv(optString, i2, optString2, optString3, optLong2, optLong, optString4);
        }
        StringBuilder sb = new StringBuilder();
        if (i2 == 0) {
            sb.append(" registrationStatus");
        }
        if ((b2 & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((b2 & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        kp.w(ge.i("Missing required properties:", sb));
        return null;
    }

    public void D(x9 x9Var, Handler handler) {
        if (x9Var == null) {
            kp.q("callback must not be null");
            return;
        }
        if (!((Set) this.q).add(x9Var)) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        x9Var.b(handler);
        a aVar = (a) this.p;
        aVar.a.registerCallback(x9Var.a, handler);
        synchronized (aVar.b) {
            if (aVar.e.b() != null) {
                s33 s33Var = new s33(x9Var);
                aVar.d.put(x9Var, s33Var);
                x9Var.c = s33Var;
                try {
                    ((e32) aVar.e.b()).a(s33Var);
                    x9Var.a(13, null, null);
                } catch (RemoteException e) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                }
            } else {
                x9Var.c = null;
                aVar.c.add(x9Var);
            }
        }
    }

    public void E() {
        try {
            ((FileLock) this.q).release();
            ((FileChannel) this.p).close();
        } catch (IOException e) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e);
        }
    }

    public void F() {
        this.q = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0044, code lost:
    
        if (r6 == null) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List G() {
        /*
            r17 = this;
            r0 = r17
            java.lang.Object r1 = r0.p
            android.content.pm.LauncherApps r1 = (android.content.pm.LauncherApps) r1
            boolean r2 = r1.hasShortcutHostPermission()
            s31 r3 = defpackage.s31.o
            if (r2 != 0) goto Lf
            return r3
        Lf:
            android.content.pm.LauncherApps$ShortcutQuery r2 = new android.content.pm.LauncherApps$ShortcutQuery
            r2.<init>()
            r4 = 9
            android.content.pm.LauncherApps$ShortcutQuery r2 = r2.setQueryFlags(r4)
            java.util.List r4 = r1.getProfiles()
            r4.getClass()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r4.iterator()
        L2c:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto Lda
            java.lang.Object r6 = r4.next()
            android.os.UserHandle r6 = (android.os.UserHandle) r6
            java.lang.Object r7 = r0.q
            android.os.UserManager r7 = (android.os.UserManager) r7
            long r7 = r7.getSerialNumberForUser(r6)
            java.util.List r6 = r1.getShortcuts(r2, r6)     // Catch: java.lang.Throwable -> L46
            if (r6 != 0) goto L47
        L46:
            r6 = r3
        L47:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r6 = r6.iterator()
        L52:
            boolean r10 = r6.hasNext()
            if (r10 == 0) goto L69
            java.lang.Object r10 = r6.next()
            r11 = r10
            android.content.pm.ShortcutInfo r11 = (android.content.pm.ShortcutInfo) r11
            boolean r11 = r11.isEnabled()
            if (r11 == 0) goto L52
            r9.add(r10)
            goto L52
        L69:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            int r10 = r9.size()
            r11 = 0
        L73:
            if (r11 >= r10) goto Ld1
            java.lang.Object r12 = r9.get(r11)
            int r11 = r11 + 1
            android.content.pm.ShortcutInfo r12 = (android.content.pm.ShortcutInfo) r12
            android.content.ComponentName r13 = r12.getActivity()
            r14 = 0
            if (r13 != 0) goto L87
        L84:
            r16 = r1
            goto Lc7
        L87:
            java.lang.CharSequence r15 = r12.getShortLabel()
            if (r15 != 0) goto L91
            java.lang.CharSequence r15 = r12.getLongLabel()
        L91:
            if (r15 == 0) goto L84
            java.lang.String r15 = r15.toString()
            if (r15 == 0) goto L84
            boolean r16 = defpackage.ko4.C(r15)
            if (r16 != 0) goto La0
            goto La1
        La0:
            r15 = r14
        La1:
            if (r15 != 0) goto La4
            goto L84
        La4:
            af1 r14 = new af1
            java.lang.String r0 = r12.getId()
            r0.getClass()
            r16 = r1
            uk r1 = new uk
            java.lang.String r12 = r12.getPackage()
            r12.getClass()
            java.lang.String r13 = r13.getClassName()
            r13.getClass()
            r1.<init>(r7, r12, r13)
            java.lang.String r12 = ""
            r14.<init>(r0, r1, r15, r12)
        Lc7:
            if (r14 == 0) goto Lcc
            r6.add(r14)
        Lcc:
            r0 = r17
            r1 = r16
            goto L73
        Ld1:
            r16 = r1
            defpackage.a80.k0(r5, r6)
            r0 = r17
            goto L2c
        Lda:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q72.G():java.util.List");
    }

    public WindowInsetsAnimation.Bounds H() {
        zj4.i();
        return zj4.f(((v72) this.p).d(), ((v72) this.q).d());
    }

    public void K(x9 x9Var) {
        if (x9Var == null) {
            kp.q("callback must not be null");
        } else {
            if (!((Set) this.q).remove(x9Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.p).b(x9Var);
            } finally {
                x9Var.b(null);
            }
        }
    }

    public void L(i33 i33Var) {
        ((tm3) this.q).setValue(i33Var);
    }

    @Override // defpackage.mx3
    public void a(lx3 lx3Var, int i) {
        int[] iArr = (int[]) this.q;
        try {
            lx3Var.read((byte[]) this.p, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            lx3Var.close();
        }
    }

    public Intent b() {
        Uri parse = Uri.parse("package:" + ((Context) this.p).getPackageName());
        parse.getClass();
        return new Intent("android.settings.USAGE_ACCESS_SETTINGS", parse);
    }

    @Override // defpackage.y30
    public void cancel() {
        if (((mq) this.q).compareAndSet(1, 1)) {
            return;
        }
        ((c) this.p).a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    @Override // defpackage.vp4
    public t67 d(Object obj) {
        FileWriter fileWriter;
        Closeable closeable = null;
        switch (this.o) {
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                Boolean bool = (Boolean) obj;
                qi0 qi0Var = (qi0) this.q;
                if (bool.booleanValue()) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
                    }
                    boolean booleanValue = bool.booleanValue();
                    tn0 tn0Var = qi0Var.b;
                    if (booleanValue) {
                        tn0Var.h.b(null);
                        return ((t67) this.p).k((ik0) qi0Var.e.p, new qs1(this));
                    }
                    kp.w("An invalid data collection token was used.");
                    return null;
                }
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
                }
                Iterator it = q71.e(((File) qi0Var.g.c).listFiles(qi0.s)).iterator();
                while (it.hasNext()) {
                    ((File) it.next()).delete();
                }
                q71 q71Var = ((fk0) qi0Var.m.b).b;
                fk0.b(q71.e(((File) q71Var.e).listFiles()));
                fk0.b(q71.e(((File) q71Var.f).listFiles()));
                fk0.b(q71.e(((File) q71Var.g).listFiles()));
                qi0Var.r.b(null);
                return dh6.h(null);
            default:
                fi fiVar = (fi) this.q;
                JSONObject jSONObject = (JSONObject) ((ik0) ((ki0) this.p).r).o.submit(new si0(this, (byte) 1)).get();
                if (jSONObject != null) {
                    qd4 p = ((k44) fiVar.d).p(jSONObject);
                    qs1 qs1Var = (qs1) fiVar.e;
                    long j = p.c;
                    ?? isLoggable = Log.isLoggable("FirebaseCrashlytics", 2);
                    FileWriter fileWriter2 = isLoggable;
                    if (isLoggable != 0) {
                        Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
                        fileWriter2 = "Writing settings to cache file...";
                    }
                    try {
                        try {
                            try {
                                jSONObject.put("expires_at", j);
                                try {
                                    fileWriter = new FileWriter((File) qs1Var.o);
                                } catch (Exception e) {
                                    e = e;
                                    fileWriter = null;
                                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                                    fileWriter2 = fileWriter;
                                    o90.b(fileWriter2, "Failed to close settings writer.");
                                    fi.e(jSONObject, "Loaded settings: ");
                                    String str = ((zd4) fiVar.c).f;
                                    SharedPreferences.Editor edit = ((Context) fiVar.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                                    edit.putString("existing_instance_identifier", str);
                                    edit.apply();
                                    ((AtomicReference) fiVar.a).set(p);
                                    ((ms4) ((AtomicReference) fiVar.h).get()).b(p);
                                    return dh6.h(null);
                                }
                            } catch (Throwable th) {
                                th = th;
                                closeable = fileWriter2;
                                o90.b(closeable, "Failed to close settings writer.");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                        try {
                            fileWriter.write(jSONObject.toString());
                            fileWriter.flush();
                            fileWriter2 = fileWriter;
                        } catch (Exception e3) {
                            e = e3;
                            Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                            fileWriter2 = fileWriter;
                            o90.b(fileWriter2, "Failed to close settings writer.");
                            fi.e(jSONObject, "Loaded settings: ");
                            String str2 = ((zd4) fiVar.c).f;
                            SharedPreferences.Editor edit2 = ((Context) fiVar.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                            edit2.putString("existing_instance_identifier", str2);
                            edit2.apply();
                            ((AtomicReference) fiVar.a).set(p);
                            ((ms4) ((AtomicReference) fiVar.h).get()).b(p);
                            return dh6.h(null);
                        }
                        o90.b(fileWriter2, "Failed to close settings writer.");
                        fi.e(jSONObject, "Loaded settings: ");
                        String str22 = ((zd4) fiVar.c).f;
                        SharedPreferences.Editor edit22 = ((Context) fiVar.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                        edit22.putString("existing_instance_identifier", str22);
                        edit22.apply();
                        ((AtomicReference) fiVar.a).set(p);
                        ((ms4) ((AtomicReference) fiVar.h).get()).b(p);
                    } catch (Throwable th2) {
                        th = th2;
                        o90.b(closeable, "Failed to close settings writer.");
                        throw th;
                    }
                }
                return dh6.h(null);
        }
    }

    public void e(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.p).add(yk2.f(new StringBuilder(length + 1 + valueOf.length()), str, "=", valueOf));
    }

    public bv4 f(List list) {
        g21 g21Var;
        Exception e;
        g21 g21Var2;
        try {
            int size = list.size();
            int i = 0;
            g21Var = null;
            while (i < size) {
                try {
                    g21Var2 = (g21) list.get(i);
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    g21Var2.a((j21) this.q);
                    i++;
                    g21Var = g21Var2;
                } catch (Exception e3) {
                    e = e3;
                    g21Var = g21Var2;
                    StringBuilder sb = new StringBuilder();
                    int e4 = ((j21) this.q).a.e();
                    aw4 c = ((j21) this.q).c();
                    j21 j21Var = (j21) this.q;
                    sb.append("Error while applying EditCommand batch to buffer (length=" + e4 + ", composition=" + c + ", selection=" + aw4.h(im4.a(j21Var.b, j21Var.c)) + "):");
                    sb.append('\n');
                    v70.z0(list, sb, "\n", new w(g21Var, this), 60);
                    throw new RuntimeException(sb.toString(), e);
                }
            }
            j21 j21Var2 = (j21) this.q;
            j21Var2.getClass();
            rg rgVar = new rg(j21Var2.a.toString());
            j21 j21Var3 = (j21) this.q;
            long a = im4.a(j21Var3.b, j21Var3.c);
            aw4 aw4Var = aw4.g(((bv4) this.p).b) ? null : new aw4(a);
            bv4 bv4Var = new bv4(rgVar, aw4Var != null ? aw4Var.a : im4.a(aw4.e(a), aw4.f(a)), ((j21) this.q).c());
            this.p = bv4Var;
            return bv4Var;
        } catch (Exception e5) {
            g21Var = null;
            e = e5;
        }
    }

    public void g() {
        ((ContentCaptureSession) this.q).notifyViewsDisappeared(((View) this.p).getAutofillId(), new long[]{Long.MIN_VALUE});
    }

    public File h() {
        if (((File) this.p) == null) {
            synchronized (this) {
                try {
                    if (((File) this.p) == null) {
                        String str = "PersistedInstallation." + ((n81) this.q).c() + ".json";
                        n81 n81Var = (n81) this.q;
                        n81Var.a();
                        File file = new File(n81Var.a.getNoBackupFilesDir(), str);
                        this.p = file;
                        if (file.exists()) {
                            return (File) this.p;
                        }
                        n81 n81Var2 = (n81) this.q;
                        n81Var2.a();
                        File file2 = new File(n81Var2.a.getFilesDir(), str);
                        if (file2.exists() && !file2.renameTo((File) this.p)) {
                            Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                            return file2;
                        }
                    }
                } finally {
                }
            }
        }
        return (File) this.p;
    }

    public InputMethodManager i() {
        return (InputMethodManager) ((yl2) this.q).getValue();
    }

    @Override // defpackage.id3
    public void j(t67 t67Var) {
        ((Map) ((c23) this.q).q).remove((ms4) this.p);
    }

    @Override // defpackage.pm4
    public StackTraceElement[] k(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        pm4[] pm4VarArr = (pm4[]) this.p;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            pm4 pm4Var = pm4VarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = pm4Var.k(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > 1024 ? ((av6) this.q).k(stackTraceElementArr2) : stackTraceElementArr2;
    }

    public i33 l() {
        return (i33) ((tm3) this.q).getValue();
    }

    public List m() {
        return (ArrayList) this.p;
    }

    public u33 n() {
        return new u33(((a) this.p).a.getTransportControls());
    }

    public boolean o() {
        Context context = (Context) this.p;
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
        return appOpsManager != null && appOpsManager.checkOpNoThrow("android:get_usage_stats", Process.myUid(), context.getPackageName()) == 0;
    }

    public void p(fv fvVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", fvVar.a);
            jSONObject.put("Status", ru3.D(fvVar.b));
            jSONObject.put("AuthToken", fvVar.c);
            jSONObject.put("RefreshToken", fvVar.d);
            jSONObject.put("TokenCreationEpochInSecs", fvVar.f);
            jSONObject.put("ExpiresInSecs", fvVar.e);
            jSONObject.put("FisError", fvVar.g);
            n81 n81Var = (n81) this.q;
            n81Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", n81Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (createTempFile.renameTo(h())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public void q(Configuration configuration) {
        int i = configuration.smallestScreenWidthDp < 600 ? 1 : -1;
        Integer num = (Integer) this.q;
        if (num != null && i == num.intValue()) {
            return;
        }
        this.q = Integer.valueOf(i);
        ((bg1) this.p).k(Integer.valueOf(i));
    }

    public void r() {
        String str = (String) this.p;
        if (((FileChannel) this.q) != null) {
            return;
        }
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.q = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th) {
            FileChannel fileChannel = (FileChannel) this.q;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.q = null;
            throw new IllegalStateException(ru3.o("Unable to lock file: '", str, "'."), th);
        }
    }

    public int s(int i) {
        i33 l = l();
        gl2 gl2Var = (gl2) this.p;
        return l.a(gl2Var.T.d, gl2Var.m(), i);
    }

    public int t(int i) {
        i33 l = l();
        gl2 gl2Var = (gl2) this.p;
        return l.b(gl2Var.T.d, gl2Var.m(), i);
    }

    public String toString() {
        switch (this.o) {
            case 18:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.q.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.p;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            case 27:
                return "Bounds{lower=" + ((v72) this.p) + " upper=" + ((v72) this.q) + "}";
            default:
                return super.toString();
        }
    }

    public int u(int i) {
        i33 l = l();
        gl2 gl2Var = (gl2) this.p;
        return l.d(gl2Var.T.d, gl2Var.m(), i);
    }

    public int v(int i) {
        i33 l = l();
        gl2 gl2Var = (gl2) this.p;
        return l.e(gl2Var.T.d, gl2Var.m(), i);
    }

    public AutofillId w(long j) {
        return ((ContentCaptureSession) this.q).newAutofillId(((View) this.p).getAutofillId(), j);
    }

    public qs1 x(AutofillId autofillId, long j) {
        return new qs1(((ContentCaptureSession) this.q).newVirtualViewStructure(autofillId, j));
    }

    public void y(ViewStructure viewStructure) {
        ((ContentCaptureSession) this.q).notifyViewAppeared(viewStructure);
    }

    public void z(AutofillId autofillId) {
        ((ContentCaptureSession) this.q).notifyViewDisappeared(autofillId);
    }

    public /* synthetic */ q72(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    public /* synthetic */ q72(Object obj, Object obj2, boolean z, byte b) {
        this.o = b;
        this.q = obj;
        this.p = obj2;
    }

    public /* synthetic */ q72(Object obj) {
        this.o = (byte) 18;
        this.q = obj;
        this.p = new ArrayList();
    }

    public q72(String str, zl5 zl5Var, av1 av1Var) {
        this.o = (byte) 4;
        this.q = str;
        this.p = zl5Var;
    }

    public q72(bg1 bg1Var) {
        this.o = (byte) 26;
        this.p = bg1Var;
    }

    public q72(pm4[] pm4VarArr) {
        this.o = (byte) 17;
        this.p = pm4VarArr;
        this.q = new av6((byte) 21);
    }

    public q72(gl2 gl2Var, i33 i33Var) {
        this.o = (byte) 14;
        this.p = gl2Var;
        this.q = ux5.x(i33Var);
    }

    public q72(String str) {
        this.o = (byte) 12;
        this.p = str.concat(".lck");
    }

    public q72(q71 q71Var) {
        this.o = (byte) 1;
        this.p = q71Var;
        this.q = r;
    }

    public q72(c cVar) {
        this.o = (byte) 19;
        this.p = cVar;
        this.q = new mq(0);
    }

    public /* synthetic */ q72(byte b) {
        this.o = b;
    }

    public q72(View view) {
        this.o = (byte) 0;
        this.p = view;
        this.q = e44.K(kp2.p, new la(this, (byte) 23));
    }

    public q72(n81 n81Var) {
        this.o = (byte) 20;
        this.q = n81Var;
    }

    public q72() {
        this.o = (byte) 23;
        this.p = new LinkedHashMap();
        this.q = new LinkedHashMap();
    }

    public q72(ArrayList arrayList, ArrayList arrayList2) {
        this.o = (byte) 13;
        int size = arrayList.size();
        this.p = new int[size];
        this.q = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.p)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.q)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public q72(WindowInsetsAnimation.Bounds bounds) {
        Insets lowerBound;
        Insets upperBound;
        this.o = (byte) 27;
        lowerBound = bounds.getLowerBound();
        this.p = v72.c(lowerBound);
        upperBound = bounds.getUpperBound();
        this.q = v72.c(upperBound);
    }

    public q72(int i, int i2) {
        this.o = (byte) 13;
        this.p = new int[]{i, i2};
        this.q = new float[]{0.0f, 1.0f};
    }

    public q72(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.o = (byte) 16;
        if (mediaSessionCompat$Token != null) {
            this.q = Collections.synchronizedSet(new HashSet());
            this.p = new a(context, mediaSessionCompat$Token);
        } else {
            kp.q("sessionToken must not be null");
            throw null;
        }
    }

    public q72(int i, int i2, int i3) {
        this.o = (byte) 13;
        this.p = new int[]{i, i2, i3};
        this.q = new float[]{0.0f, 0.5f, 1.0f};
    }

    public q72(pg1 pg1Var, pg1 pg1Var2) {
        this.o = (byte) 11;
        pg1Var.getClass();
        pg1Var2.getClass();
        this.p = pg1Var;
        this.q = pg1Var2;
    }
}
