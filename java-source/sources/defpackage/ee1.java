package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ee1 {
    public static final b13 a = new b13(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final gh4 d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new o14((byte) 0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new gh4(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((yd1) list.get(i2)).g);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050 A[Catch: all -> 0x00a0, TRY_LEAVE, TryCatch #1 {all -> 0x00a0, all -> 0x0070, NameNotFoundException -> 0x0096, blocks: (B:3:0x0007, B:5:0x000f, B:10:0x0018, B:11:0x001c, B:16:0x0050, B:19:0x0059, B:21:0x005f, B:24:0x006c, B:26:0x0081, B:29:0x008d, B:34:0x0071, B:35:0x0074, B:36:0x0075, B:38:0x002d, B:40:0x0035, B:43:0x0039, B:45:0x003d, B:47:0x0048, B:56:0x0096, B:23:0x0066), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059 A[Catch: all -> 0x00a0, TRY_ENTER, TryCatch #1 {all -> 0x00a0, all -> 0x0070, NameNotFoundException -> 0x0096, blocks: (B:3:0x0007, B:5:0x000f, B:10:0x0018, B:11:0x001c, B:16:0x0050, B:19:0x0059, B:21:0x005f, B:24:0x006c, B:26:0x0081, B:29:0x008d, B:34:0x0071, B:35:0x0074, B:36:0x0075, B:38:0x002d, B:40:0x0035, B:43:0x0039, B:45:0x003d, B:47:0x0048, B:56:0x0096, B:23:0x0066), top: B:2:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.de1 b(java.lang.String r8, android.content.Context r9, java.util.List r10, int r11) {
        /*
            b13 r0 = defpackage.ee1.a
            java.lang.String r1 = "getFontSync"
            defpackage.w55.a(r1)
            java.lang.Object r1 = r0.c(r8)     // Catch: java.lang.Throwable -> La0
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1     // Catch: java.lang.Throwable -> La0
            if (r1 == 0) goto L18
            de1 r8 = new de1     // Catch: java.lang.Throwable -> La0
            r8.<init>(r1)     // Catch: java.lang.Throwable -> La0
            android.os.Trace.endSection()
            return r8
        L18:
            se1 r10 = defpackage.xd1.a(r9, r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L96 java.lang.Throwable -> La0
            java.lang.Object r1 = r10.p     // Catch: java.lang.Throwable -> La0
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> La0
            boolean r10 = r10.o     // Catch: java.lang.Throwable -> La0
            r2 = 1
            r3 = -3
            r4 = 0
            if (r10 == 0) goto L2d
            if (r10 == r2) goto L2b
        L29:
            r10 = r3
            goto L4e
        L2b:
            r10 = -2
            goto L4e
        L2d:
            java.lang.Object r10 = r1.get(r4)     // Catch: java.lang.Throwable -> La0
            te1[] r10 = (defpackage.te1[]) r10     // Catch: java.lang.Throwable -> La0
            if (r10 == 0) goto L4d
            int r5 = r10.length     // Catch: java.lang.Throwable -> La0
            if (r5 != 0) goto L39
            goto L4d
        L39:
            int r5 = r10.length     // Catch: java.lang.Throwable -> La0
            r6 = r4
        L3b:
            if (r6 >= r5) goto L4b
            r7 = r10[r6]     // Catch: java.lang.Throwable -> La0
            int r7 = r7.f     // Catch: java.lang.Throwable -> La0
            if (r7 == 0) goto L48
            if (r7 >= 0) goto L46
            goto L29
        L46:
            r10 = r7
            goto L4e
        L48:
            int r6 = r6 + 1
            goto L3b
        L4b:
            r10 = r4
            goto L4e
        L4d:
            r10 = r2
        L4e:
            if (r10 == 0) goto L59
            de1 r8 = new de1     // Catch: java.lang.Throwable -> La0
            r8.<init>(r10)     // Catch: java.lang.Throwable -> La0
            android.os.Trace.endSection()
            return r8
        L59:
            int r10 = r1.size()     // Catch: java.lang.Throwable -> La0
            if (r10 <= r2) goto L75
            g70 r10 = defpackage.s35.a     // Catch: java.lang.Throwable -> La0
            java.lang.String r10 = "TypefaceCompat.createFromFontInfoWithFallback"
            defpackage.w55.a(r10)     // Catch: java.lang.Throwable -> La0
            g70 r10 = defpackage.s35.a     // Catch: java.lang.Throwable -> L70
            android.graphics.Typeface r9 = r10.p(r9, r1, r11)     // Catch: java.lang.Throwable -> L70
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> La0
            goto L7f
        L70:
            r8 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> La0
            throw r8     // Catch: java.lang.Throwable -> La0
        L75:
            java.lang.Object r10 = r1.get(r4)     // Catch: java.lang.Throwable -> La0
            te1[] r10 = (defpackage.te1[]) r10     // Catch: java.lang.Throwable -> La0
            android.graphics.Typeface r9 = defpackage.s35.a(r9, r10, r11)     // Catch: java.lang.Throwable -> La0
        L7f:
            if (r9 == 0) goto L8d
            r0.d(r8, r9)     // Catch: java.lang.Throwable -> La0
            de1 r8 = new de1     // Catch: java.lang.Throwable -> La0
            r8.<init>(r9)     // Catch: java.lang.Throwable -> La0
            android.os.Trace.endSection()
            return r8
        L8d:
            de1 r8 = new de1     // Catch: java.lang.Throwable -> La0
            r8.<init>(r3)     // Catch: java.lang.Throwable -> La0
            android.os.Trace.endSection()
            return r8
        L96:
            de1 r8 = new de1     // Catch: java.lang.Throwable -> La0
            r9 = -1
            r8.<init>(r9)     // Catch: java.lang.Throwable -> La0
            android.os.Trace.endSection()
            return r8
        La0:
            r8 = move-exception
            android.os.Trace.endSection()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee1.b(java.lang.String, android.content.Context, java.util.List, int):de1");
    }

    public static Typeface c(Context context, List list, int i, q72 q72Var) {
        String a2 = a(i, list);
        Typeface typeface = (Typeface) a.c(a2);
        byte b2 = 0;
        if (typeface != null) {
            ((p14) q72Var.q).execute(new m30((k44) q72Var.p, typeface, b2));
            return typeface;
        }
        ce1 ce1Var = new ce1(q72Var, b2);
        synchronized (c) {
            try {
                gh4 gh4Var = d;
                ArrayList arrayList = (ArrayList) gh4Var.get(a2);
                if (arrayList != null) {
                    arrayList.add(ce1Var);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(ce1Var);
                gh4Var.put(a2, arrayList2);
                be1 be1Var = new be1(a2, context, list, i, (byte) 1);
                ThreadPoolExecutor threadPoolExecutor = b;
                ce1 ce1Var2 = new ce1(a2, (byte) 1);
                Handler handler = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                d14 d14Var = new d14();
                d14Var.p = be1Var;
                d14Var.q = ce1Var2;
                d14Var.r = handler;
                threadPoolExecutor.execute(d14Var);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface d(Context context, yd1 yd1Var, q72 q72Var, int i, int i2) {
        k44 k44Var = (k44) q72Var.p;
        p14 p14Var = (p14) q72Var.q;
        ArrayList arrayList = new ArrayList(1);
        byte b2 = 0;
        Object obj = new Object[]{yd1Var}[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        String a2 = a(i, Collections.unmodifiableList(arrayList));
        Typeface typeface = (Typeface) a.c(a2);
        if (typeface != null) {
            p14Var.execute(new m30(k44Var, typeface, b2));
            return typeface;
        }
        if (i2 == -1) {
            ArrayList arrayList2 = new ArrayList(1);
            Object obj2 = new Object[]{yd1Var}[0];
            Objects.requireNonNull(obj2);
            arrayList2.add(obj2);
            de1 b3 = b(a2, context, Collections.unmodifiableList(arrayList2), i);
            q72Var.B(b3);
            return b3.a;
        }
        try {
            try {
                try {
                    de1 de1Var = (de1) b.submit(new be1(a2, context, yd1Var, i, (byte) 0)).get(i2, TimeUnit.MILLISECONDS);
                    q72Var.B(de1Var);
                    return de1Var.a;
                } catch (InterruptedException e) {
                    throw e;
                }
            } catch (ExecutionException e2) {
                throw new RuntimeException(e2);
            } catch (TimeoutException unused) {
                throw new InterruptedException("timeout");
            }
        } catch (InterruptedException unused2) {
            p14Var.execute(new n30(k44Var, -3, b2));
            return null;
        }
    }
}
