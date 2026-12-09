package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class k42 {
    public static final char[] i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public final y8 a;
    public final ox4 b;
    public final int c;
    public final th0 d;
    public final int e;
    public final gr4 f;
    public final Object g;
    public final i42 h;

    public k42(Context context, y8 y8Var, ox4 ox4Var, th0 th0Var) {
        g42 g42Var = new g42(context, (byte) 0);
        int i2 = context.getResources().getDisplayMetrics().densityDpi;
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
        int i3 = (activityManager == null || !activityManager.isLowRamDevice()) ? 16777216 : 8388608;
        this.a = y8Var;
        this.b = ox4Var;
        this.c = i2;
        this.d = th0Var;
        this.e = 33554432;
        this.f = new gr4(g42Var);
        this.g = new Object();
        this.h = new i42(i3);
        d57.a(context, new ql0(this));
    }

    public final void a() {
        synchronized (this.g) {
            try {
                File[] listFiles = ((File) this.f.getValue()).listFiles();
                int i2 = 0;
                if (listFiles == null) {
                    listFiles = new File[0];
                }
                ArrayList P = e44.P(listFiles);
                int size = P.size();
                long j = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = P.get(i3);
                    i3++;
                    j += ((File) obj).length();
                }
                int size2 = P.size();
                while (i2 < size2) {
                    Object obj2 = P.get(i2);
                    i2++;
                    File file = (File) obj2;
                    if (j <= this.e) {
                        break;
                    }
                    j -= file.length();
                    file.delete();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
