package defpackage;

import java.io.Closeable;
import java.util.UUID;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class a77 implements Closeable {
    public final a77 o = null;
    public final UUID p;
    public final String q;
    public final String r;
    public Thread s;

    public a77(String str, UUID uuid, String str2, s77 s77Var) {
        this.r = str;
        this.p = uuid;
        this.q = str2;
        s77Var.getClass();
        this.s = Thread.currentThread();
    }

    public static String b(UUID uuid) {
        return "tk-trace-id: ".concat(String.valueOf(Long.toString(uuid.getLeastSignificantBits() >>> 1, 36)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        s77 c = i77.c();
        a77 a77Var = c.b;
        String str = this.r;
        if (a77Var == null) {
            throw new l70(yk2.f(new StringBuilder(str.length() + 101), "Tried to end [", str, "], but no trace was active. This is caused by mismatched or missing calls to beginSpan."));
        }
        if (this == a77Var) {
            i77.b(c, a77Var.o);
            this.s = null;
            return;
        }
        String str2 = a77Var.r;
        StringBuilder sb = new StringBuilder(str.length() + 79 + str2.length() + 1);
        ru3.y(sb, "Tried to end span ", str, ", but that span is not the current span. The current span is ", str2);
        sb.append('.');
        throw new l70(sb.toString());
    }

    public p77 e() {
        return o77.e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x00b3, code lost:
    
        r4 = r4.d;
        r10 = java.lang.Integer.valueOf(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00bd, code lost:
    
        if (r4.containsKey(r10) != false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00bf, code lost:
    
        ((defpackage.r77) r1.g).d.put(r10, new defpackage.r77(r8, 1073741824));
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00cd, code lost:
    
        if (r15 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00cf, code lost:
    
        r15.c = (defpackage.r77) r1.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00e1, code lost:
    
        if (r15 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00e3, code lost:
    
        r15.c = (defpackage.r77) r1.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00e9, code lost:
    
        r1.b = r8;
        r1.c++;
        r1.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01f1, code lost:
    
        if (r1.e(r13, r14, r15, (r15 + r14) - r13) != false) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02d6 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a77.toString():java.lang.String");
    }
}
