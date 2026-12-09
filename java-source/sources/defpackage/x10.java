package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Process;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class x10 {
    public final Context a;
    public final th0 b;
    public final File c;
    public final Object d = new Object();
    public me0 e;
    public final kn4 f;
    public final CopyOnWriteArrayList g;
    public final ay3 h;
    public final gr4 i;

    public x10(Context context, th0 th0Var) {
        this.a = context;
        this.b = th0Var;
        this.c = new File(context.getNoBackupFilesDir(), "logs");
        kn4 f = o35.f(Boolean.FALSE);
        this.f = f;
        this.g = new CopyOnWriteArrayList();
        this.h = or4.e(f);
        this.i = new gr4(new e9(this, (byte) 2));
    }

    public static InputStream e() {
        Object k24Var;
        try {
            InputStream inputStream = new ProcessBuilder("logcat", "-d", "-v", "threadtime", "-t", "5000", "-b", "main,system,crash").redirectErrorStream(true).start().getInputStream();
            try {
                inputStream.getClass();
                byte[] b = pp6.b(inputStream);
                inputStream.close();
                int length = b.length - 2000000;
                if (length < 0) {
                    length = 0;
                }
                int length2 = b.length;
                x92.r(length2, b.length);
                byte[] copyOfRange = Arrays.copyOfRange(b, length, length2);
                copyOfRange.getClass();
                k24Var = new ByteArrayInputStream(copyOfRange);
            } finally {
            }
        } catch (Throwable th) {
            k24Var = new k24(th);
        }
        Throwable a = l24.a(k24Var);
        if (a != null) {
            byte[] bytes = ("logcat unavailable: " + a).getBytes(c60.a);
            bytes.getClass();
            k24Var = new ByteArrayInputStream(bytes);
        }
        return (InputStream) k24Var;
    }

    public final String a() {
        PackageInfo f = f();
        Long valueOf = f != null ? Long.valueOf(f.getLongVersionCode()) : null;
        String str = f != null ? f.versionName : null;
        String str2 = Build.MANUFACTURER;
        String str3 = Build.MODEL;
        String str4 = Build.VERSION.RELEASE;
        int i = Build.VERSION.SDK_INT;
        int myPid = Process.myPid();
        StringBuilder sb = new StringBuilder("Liquid OS ");
        sb.append(str);
        sb.append(" (");
        sb.append(valueOf);
        sb.append(") · ");
        ru3.y(sb, str2, " ", str3, " · Android ");
        sb.append(str4);
        sb.append(" (API ");
        sb.append(i);
        sb.append(") · process ");
        sb.append(myPid);
        return sb.toString();
    }

    public final void b(String str, bg1 bg1Var) {
        this.g.add(new dm3(str, bg1Var));
    }

    public final boolean c() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    public final void d(String str, Throwable th) {
        CharSequence charSequence;
        byte b = 1;
        if (th != null) {
            String b2 = aw6.b(th);
            int length = b2.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (!or4.H(b2.charAt(length))) {
                        charSequence = b2.subSequence(0, length + 1);
                        break;
                    } else if (i < 0) {
                        break;
                    } else {
                        length = i;
                    }
                }
                str = ru3.o(str, "\n", charSequence.toString());
            }
            charSequence = "";
            str = ru3.o(str, "\n", charSequence.toString());
        }
        me0 me0Var = this.e;
        if (me0Var == null) {
            j(str);
        } else {
            kp0.M(me0Var, this.b, new hm(this, str, null, b), 2);
        }
    }

    public final PackageInfo f() {
        Object k24Var;
        Context context = this.a;
        try {
            k24Var = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (Throwable th) {
            k24Var = new k24(th);
        }
        if (k24Var instanceof k24) {
            k24Var = null;
        }
        return (PackageInfo) k24Var;
    }

    public final void g() {
        long currentTimeMillis = System.currentTimeMillis() - 604800000;
        synchronized (this.d) {
            try {
                File[] listFiles = this.c.listFiles();
                int i = 0;
                if (listFiles == null) {
                    listFiles = new File[0];
                }
                ArrayList arrayList = new ArrayList();
                for (File file : listFiles) {
                    if (!x92.j(file.getName(), "exits.seen") && !x92.j(file.getName(), "crashed") && file.lastModified() < currentTimeMillis) {
                        arrayList.add(file);
                    }
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((File) obj).delete();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0163, code lost:
    
        if (r0 == 5) goto L136;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h() {
        /*
            Method dump skipped, instructions count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x10.h():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00b6 A[LOOP:0: B:14:0x00b0->B:16:0x00b6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0092 -> B:12:0x0095). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.pe0 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.w10
            if (r0 == 0) goto L13
            r0 = r9
            w10 r0 = (defpackage.w10) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            w10 r0 = new w10
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.u
            int r1 = r0.w
            r2 = 1
            r3 = 10
            r4 = 0
            if (r1 == 0) goto L36
            if (r1 != r2) goto L30
            java.util.Iterator r8 = r0.t
            java.lang.StringBuilder r1 = r0.s
            java.lang.StringBuilder r4 = r0.r
            defpackage.u42.R(r9)     // Catch: java.lang.Exception -> L2e java.util.concurrent.CancellationException -> Ld5
            goto L95
        L2e:
            r9 = move-exception
            goto L98
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r8)
            return r4
        L36:
            defpackage.u42.R(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            qe r1 = new qe
            r1.<init>(r8, r4, r2)
            dm3 r4 = new dm3
            java.lang.String r5 = "Phone"
            r4.<init>(r5, r1)
            java.util.List r1 = defpackage.w70.Q(r4)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.concurrent.CopyOnWriteArrayList r8 = r8.g
            java.util.ArrayList r8 = defpackage.v70.F0(r1, r8)
            java.util.Iterator r8 = r8.iterator()
            r1 = r9
            r4 = r1
        L5c:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto Ld7
            java.lang.Object r9 = r8.next()
            dm3 r9 = (defpackage.dm3) r9
            java.lang.Object r5 = r9.o
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r9 = r9.p
            bg1 r9 = (defpackage.bg1) r9
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "## "
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r1.append(r5)
            r1.append(r3)
            r0.r = r4     // Catch: java.lang.Exception -> L2e java.util.concurrent.CancellationException -> Ld5
            r0.s = r1     // Catch: java.lang.Exception -> L2e java.util.concurrent.CancellationException -> Ld5
            r0.t = r8     // Catch: java.lang.Exception -> L2e java.util.concurrent.CancellationException -> Ld5
            r0.w = r2     // Catch: java.lang.Exception -> L2e java.util.concurrent.CancellationException -> Ld5
            java.lang.Object r9 = r9.k(r0)     // Catch: java.lang.Exception -> L2e java.util.concurrent.CancellationException -> Ld5
            bi0 r5 = defpackage.bi0.o
            if (r9 != r5) goto L95
            return r5
        L95:
            java.util.List r9 = (java.util.List) r9     // Catch: java.lang.Exception -> L2e java.util.concurrent.CancellationException -> Ld5
            goto Laa
        L98:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "unreadable: "
            r5.<init>(r6)
            r5.append(r9)
            java.lang.String r9 = r5.toString()
            java.util.List r9 = defpackage.w70.Q(r9)
        Laa:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        Lb0:
            boolean r5 = r9.hasNext()
            if (r5 == 0) goto Ld1
            java.lang.Object r5 = r9.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "- "
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r1.append(r5)
            r1.append(r3)
            goto Lb0
        Ld1:
            r1.append(r3)
            goto L5c
        Ld5:
            r8 = move-exception
            throw r8
        Ld7:
            java.lang.String r8 = r4.toString()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x10.i(pe0):java.lang.Object");
    }

    public final void j(String str) {
        File file;
        synchronized (this.d) {
            try {
                File file2 = this.c;
                String format = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                format.getClass();
                file = new File(file2, "launcher-" + format + ".log");
            } catch (Throwable unused) {
            }
            if (file.length() > 1000000) {
                return;
            }
            String format2 = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS"));
            format2.getClass();
            String str2 = format2 + " " + str + "\n";
            Charset charset = c60.a;
            charset.getClass();
            FileOutputStream fileOutputStream = new FileOutputStream(file, true);
            try {
                a81.V(fileOutputStream, str2, charset);
                fileOutputStream.close();
            } finally {
            }
        }
    }
}
