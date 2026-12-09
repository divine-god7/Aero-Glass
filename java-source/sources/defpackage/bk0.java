package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bk0 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final w42 b;
    public final fi c;
    public final q72 d;
    public final fi e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        hashMap.put("armeabi", 5);
        hashMap.put("armeabi-v7a", 6);
        hashMap.put("arm64-v8a", 9);
        hashMap.put("x86", 0);
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/21.0.1";
    }

    public bk0(Context context, w42 w42Var, fi fiVar, q72 q72Var, fi fiVar2) {
        this.a = context;
        this.b = w42Var;
        this.c = fiVar;
        this.d = q72Var;
        this.e = fiVar2;
    }

    public static ut c(m40 m40Var, int i) {
        String str = (String) m40Var.r;
        String str2 = (String) m40Var.o;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) m40Var.p;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        m40 m40Var2 = (m40) m40Var.q;
        if (i >= 8) {
            m40 m40Var3 = m40Var2;
            while (m40Var3 != null) {
                m40Var3 = (m40) m40Var3.q;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d == null) {
            kp.t("Null frames");
            return null;
        }
        byte b = (byte) (0 | 1);
        ut c = (m40Var2 == null || i3 != 0) ? null : c(m40Var2, i + 1);
        if (b == 1) {
            return new ut(str, str2, d, c, i3);
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" overflowCount");
        }
        kp.w(ge.i("Missing required properties:", sb));
        return null;
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            xt xtVar = new xt();
            xtVar.e = i;
            xtVar.f = (byte) (xtVar.f | 4);
            long j = 0;
            long max = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j = stackTraceElement.getLineNumber();
            }
            xtVar.a = max;
            byte b = (byte) (xtVar.f | 1);
            xtVar.b = str;
            xtVar.c = fileName;
            xtVar.d = j;
            xtVar.f = (byte) (b | 2);
            arrayList.add(xtVar.a());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static vt e() {
        return new vt(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        fi fiVar = this.c;
        String str = (String) fiVar.e;
        if (str == null) {
            kp.t("Null name");
            return null;
        }
        String str2 = (String) fiVar.c;
        if (b == 3) {
            return Collections.singletonList(new tt(0L, 0L, str, str2));
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" baseAddress");
        }
        if ((b & 2) == 0) {
            sb.append(" size");
        }
        kp.w(ge.i("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.cu b(int r17) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk0.b(int):cu");
    }
}
