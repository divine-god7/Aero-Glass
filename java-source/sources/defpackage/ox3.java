package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ox3 implements f71 {
    public static final Charset q = Charset.forName("UTF-8");
    public final File o;
    public nx3 p;

    public ox3(File file) {
        this.o = file;
    }

    @Override // defpackage.f71
    public final void a() {
        o90.b(this.p, "There was a problem closing the Crashlytics log file.");
        this.p = null;
    }

    public final void b() {
        File file = this.o;
        if (this.p == null) {
            try {
                this.p = new nx3(file);
            } catch (IOException e) {
                Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0054 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:5:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x004c  */
    @Override // defpackage.f71
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String e() {
        /*
            r6 = this;
            java.io.File r0 = r6.o
            boolean r0 = r0.exists()
            r1 = 0
            r2 = 0
            if (r0 != 0) goto Lc
        La:
            r6 = r2
            goto L3b
        Lc:
            r6.b()
            nx3 r0 = r6.p
            if (r0 != 0) goto L14
            goto La
        L14:
            int[] r3 = new int[]{r1}
            int r0 = r0.t()
            byte[] r0 = new byte[r0]
            nx3 r6 = r6.p     // Catch: java.io.IOException -> L2b
            q72 r4 = new q72     // Catch: java.io.IOException -> L2b
            r5 = 22
            r4.<init>(r0, r3, r5)     // Catch: java.io.IOException -> L2b
            r6.f(r4)     // Catch: java.io.IOException -> L2b
            goto L33
        L2b:
            r6 = move-exception
            java.lang.String r4 = "A problem occurred while reading the Crashlytics log file."
            java.lang.String r5 = "FirebaseCrashlytics"
            android.util.Log.e(r5, r4, r6)
        L33:
            v90 r6 = new v90
            r3 = r3[r1]
            r4 = 7
            r6.<init>(r0, r3, r4)
        L3b:
            if (r6 != 0) goto L3f
            r3 = r2
            goto L4a
        L3f:
            int r0 = r6.b
            byte[] r3 = new byte[r0]
            java.lang.Object r6 = r6.c
            byte[] r6 = (byte[]) r6
            java.lang.System.arraycopy(r6, r1, r3, r1, r0)
        L4a:
            if (r3 == 0) goto L54
            java.lang.String r6 = new java.lang.String
            java.nio.charset.Charset r0 = defpackage.ox3.q
            r6.<init>(r3, r0)
            return r6
        L54:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ox3.e():java.lang.String");
    }

    @Override // defpackage.f71
    public final void n(String str, long j) {
        b();
        if (this.p == null) {
            return;
        }
        try {
            if (str.length() > 16384) {
                str = "...".concat(str.substring(str.length() - 16384));
            }
            this.p.b(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(q));
            while (!this.p.j() && this.p.t() > 65536) {
                this.p.q();
            }
        } catch (IOException e) {
            Log.e("FirebaseCrashlytics", "There was a problem writing to the Crashlytics log.", e);
        }
    }
}
