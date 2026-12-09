package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class g91 {
    public static final g91 a = new g91();
    public static final Map b = Collections.synchronizedMap(new LinkedHashMap());

    public static e91 a(cd4 cd4Var) {
        Map map = b;
        map.getClass();
        Object obj = map.get(cd4Var);
        if (obj != null) {
            return (e91) obj;
        }
        throw new IllegalStateException("Cannot get dependency " + cd4Var + ". Dependencies should be added at class load time.");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0098 -> B:10:0x0099). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.pe0 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.f91
            if (r0 == 0) goto L13
            r0 = r9
            f91 r0 = (defpackage.f91) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            f91 r0 = new f91
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r8 = r0.w
            int r9 = r0.y
            r1 = 0
            r2 = 1
            if (r9 == 0) goto L36
            if (r9 != r2) goto L30
            java.lang.Object r9 = r0.v
            java.util.Map r3 = r0.u
            cd4 r4 = r0.t
            java.util.Iterator r5 = r0.s
            java.util.Map r6 = r0.r
            defpackage.u42.R(r8)
            goto L99
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r8)
            return r1
        L36:
            defpackage.u42.R(r8)
            java.util.Map r8 = defpackage.g91.b
            r8.getClass()
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            int r3 = r8.size()
            int r3 = defpackage.v23.Y(r3)
            r9.<init>(r3)
            java.util.Set r8 = r8.entrySet()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
            r5 = r8
            r3 = r9
        L57:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto Lc2
            java.lang.Object r8 = r5.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r9 = r8.getKey()
            java.lang.Object r4 = r8.getKey()
            cd4 r4 = (defpackage.cd4) r4
            java.lang.Object r8 = r8.getValue()
            e91 r8 = (defpackage.e91) r8
            la r6 = new la
            r7 = 17
            r6.<init>(r8, r7)
            r0.r = r3
            r0.s = r5
            r0.t = r4
            r0.u = r3
            r0.v = r9
            r0.y = r2
            hm r8 = new hm
            r7 = 8
            r8.<init>(r6, r1, r7)
            p31 r6 = defpackage.p31.o
            java.lang.Object r8 = defpackage.kp0.Z(r6, r8, r0)
            bi0 r6 = defpackage.bi0.o
            if (r8 != r6) goto L98
            return r6
        L98:
            r6 = r3
        L99:
            r4.getClass()
            e91 r8 = a(r4)
            li0 r8 = r8.b
            if (r8 == 0) goto La9
            r3.put(r9, r8)
            r3 = r6
            goto L57
        La9:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "Subscriber "
            r9.<init>(r0)
            r9.append(r4)
            java.lang.String r0 = " has not been registered."
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        Lc2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g91.b(pe0):java.lang.Object");
    }
}
