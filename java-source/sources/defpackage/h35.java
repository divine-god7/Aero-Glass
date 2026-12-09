package defpackage;

import com.siddastic.launcher.core.database.LauncherDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class h35 {
    public static final String[] l = {"INSERT", "UPDATE", "DELETE"};
    public final LauncherDatabase_Impl a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;
    public final boolean d;
    public final o e;
    public final String[] g;
    public final lc3 h;
    public final n13 i;
    public final AtomicBoolean j = new AtomicBoolean(false);
    public zf1 k = new l3((byte) 10);
    public final LinkedHashMap f = new LinkedHashMap();

    public h35(LauncherDatabase_Impl launcherDatabase_Impl, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String[] strArr, boolean z, o oVar) {
        String str;
        this.a = launcherDatabase_Impl;
        this.b = linkedHashMap;
        this.c = linkedHashMap2;
        this.d = z;
        this.e = oVar;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str2 = strArr[i];
            Locale locale = Locale.ROOT;
            String lowerCase = str2.toLowerCase(locale);
            lowerCase.getClass();
            this.f.put(lowerCase, Integer.valueOf(i));
            String str3 = (String) this.b.get(strArr[i]);
            if (str3 != null) {
                str = str3.toLowerCase(locale);
                str.getClass();
            } else {
                str = null;
            }
            if (str != null) {
                lowerCase = str;
            }
            strArr2[i] = lowerCase;
        }
        this.g = strArr2;
        for (Map.Entry entry : this.b.entrySet()) {
            String str4 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase2 = str4.toLowerCase(locale2);
            lowerCase2.getClass();
            if (this.f.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase3.getClass();
                LinkedHashMap linkedHashMap3 = this.f;
                linkedHashMap3.put(lowerCase3, v23.X(linkedHashMap3, lowerCase2));
            }
        }
        this.h = new lc3(this.g.length);
        int length2 = this.g.length;
        n13 n13Var = new n13();
        n13Var.o = o35.f(new int[length2]);
        this.i = n13Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        if (r4 == r3) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.lt3 r5, defpackage.pe0 r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.a35
            if (r0 == 0) goto L13
            r0 = r6
            a35 r0 = (defpackage.a35) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            a35 r0 = new a35
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r4 = r0.s
            int r6 = r0.u
            r1 = 2
            r2 = 1
            bi0 r3 = defpackage.bi0.o
            if (r6 == 0) goto L3d
            if (r6 == r2) goto L35
            if (r6 != r1) goto L2e
            java.lang.Object r5 = r0.r
            java.util.Set r5 = (java.util.Set) r5
            defpackage.u42.R(r4)
            return r5
        L2e:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            r4 = 0
            return r4
        L35:
            java.lang.Object r5 = r0.r
            lt3 r5 = (defpackage.lt3) r5
            defpackage.u42.R(r4)
            goto L53
        L3d:
            defpackage.u42.R(r4)
            z25 r4 = new z25
            r6 = 0
            r4.<init>(r6)
            r0.r = r5
            r0.u = r2
            java.lang.String r6 = "SELECT * FROM room_table_modification_log WHERE invalidated = 1"
            java.lang.Object r4 = r5.c(r6, r4, r0)
            if (r4 != r3) goto L53
            goto L6a
        L53:
            java.util.Set r4 = (java.util.Set) r4
            r6 = r4
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L6b
            r0.r = r4
            r0.u = r1
            java.lang.String r6 = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1"
            java.lang.Object r5 = defpackage.ik4.b(r5, r6, r0)
            if (r5 != r3) goto L6b
        L6a:
            return r3
        L6b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h35.a(lt3, pe0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:11:0x0025, B:12:0x0072, B:14:0x007d, B:17:0x00b5, B:19:0x0089, B:20:0x008d, B:22:0x009a, B:24:0x00a4, B:26:0x00aa, B:27:0x00a8, B:30:0x00af), top: B:10:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.pe0 r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof defpackage.c35
            if (r0 == 0) goto L13
            r0 = r11
            c35 r0 = (defpackage.c35) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            c35 r0 = new c35
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.s
            int r1 = r0.u
            r2 = 0
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L32
            if (r1 != r4) goto L2c
            sk r0 = r0.r
            defpackage.u42.R(r11)     // Catch: java.lang.Throwable -> L29
            goto L72
        L29:
            r10 = move-exception
            goto Lc0
        L2c:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r10)
            return r2
        L32:
            defpackage.u42.R(r11)
            com.siddastic.launcher.core.database.LauncherDatabase_Impl r11 = r10.a
            sk r1 = r11.g
            boolean r5 = r1.c()
            x31 r6 = defpackage.x31.o
            if (r5 == 0) goto Lc4
            java.util.concurrent.atomic.AtomicBoolean r5 = r10.j     // Catch: java.lang.Throwable -> Lbe
            boolean r5 = r5.compareAndSet(r4, r3)     // Catch: java.lang.Throwable -> Lbe
            if (r5 != 0) goto L4d
            r1.E()
            return r6
        L4d:
            zf1 r5 = r10.k     // Catch: java.lang.Throwable -> Lbe
            java.lang.Object r5 = r5.a()     // Catch: java.lang.Throwable -> Lbe
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.Throwable -> Lbe
            boolean r5 = r5.booleanValue()     // Catch: java.lang.Throwable -> Lbe
            if (r5 != 0) goto L5f
            r1.E()
            return r6
        L5f:
            la1 r5 = new la1     // Catch: java.lang.Throwable -> Lbe
            r5.<init>(r10, r2)     // Catch: java.lang.Throwable -> Lbe
            r0.r = r1     // Catch: java.lang.Throwable -> Lbe
            r0.u = r4     // Catch: java.lang.Throwable -> Lbe
            java.lang.Object r11 = r11.j(r3, r5, r0)     // Catch: java.lang.Throwable -> Lbe
            bi0 r0 = defpackage.bi0.o
            if (r11 != r0) goto L71
            return r0
        L71:
            r0 = r1
        L72:
            java.util.Set r11 = (java.util.Set) r11     // Catch: java.lang.Throwable -> L29
            r1 = r11
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L29
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L29
            if (r1 != 0) goto Lba
            n13 r1 = r10.i     // Catch: java.lang.Throwable -> L29
            r11.getClass()     // Catch: java.lang.Throwable -> L29
            boolean r2 = r11.isEmpty()     // Catch: java.lang.Throwable -> L29
            if (r2 == 0) goto L89
            goto Lb5
        L89:
            java.lang.Object r1 = r1.o     // Catch: java.lang.Throwable -> L29
            kn4 r1 = (defpackage.kn4) r1     // Catch: java.lang.Throwable -> L29
        L8d:
            java.lang.Object r2 = r1.getValue()     // Catch: java.lang.Throwable -> L29
            r5 = r2
            int[] r5 = (int[]) r5     // Catch: java.lang.Throwable -> L29
            int r6 = r5.length     // Catch: java.lang.Throwable -> L29
            int[] r7 = new int[r6]     // Catch: java.lang.Throwable -> L29
            r8 = r3
        L98:
            if (r8 >= r6) goto Laf
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L29
            boolean r9 = r11.contains(r9)     // Catch: java.lang.Throwable -> L29
            if (r9 == 0) goto La8
            r9 = r5[r8]     // Catch: java.lang.Throwable -> L29
            int r9 = r9 + r4
            goto Laa
        La8:
            r9 = r5[r8]     // Catch: java.lang.Throwable -> L29
        Laa:
            r7[r8] = r9     // Catch: java.lang.Throwable -> L29
            int r8 = r8 + 1
            goto L98
        Laf:
            boolean r2 = r1.i(r2, r7)     // Catch: java.lang.Throwable -> L29
            if (r2 == 0) goto L8d
        Lb5:
            o r10 = r10.e     // Catch: java.lang.Throwable -> L29
            r10.k(r11)     // Catch: java.lang.Throwable -> L29
        Lba:
            r0.E()
            return r11
        Lbe:
            r10 = move-exception
            r0 = r1
        Lc0:
            r0.E()
            throw r10
        Lc4:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h35.b(pe0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00d5, code lost:
    
        if (defpackage.ik4.b(r11, r3, r4) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00d7, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        if (defpackage.ik4.b(r1, r3, r4) == r8) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Type inference failed for: r2v6, types: [lt3] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00d5 -> B:11:0x00d8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.l15 r18, int r19, defpackage.pe0 r20) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h35.c(l15, int, pe0):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Type inference failed for: r3v5, types: [lt3] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0089 -> B:10:0x008c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.l15 r8, int r9, defpackage.pe0 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.e35
            if (r0 == 0) goto L13
            r0 = r10
            e35 r0 = (defpackage.e35) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            e35 r0 = new e35
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.w
            int r1 = r0.y
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L31
            int r7 = r0.v
            int r8 = r0.u
            java.lang.String[] r9 = r0.t
            java.lang.String r1 = r0.s
            lt3 r3 = r0.r
            defpackage.u42.R(r10)
            r10 = r9
            r9 = r3
            goto L8c
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r7)
            r7 = 0
            return r7
        L38:
            defpackage.u42.R(r10)
            java.lang.String[] r7 = r7.g
            r7 = r7[r9]
            java.lang.String[] r9 = defpackage.h35.l
            r10 = 0
            r1 = 3
            r6 = r1
            r1 = r7
            r7 = r6
            r6 = r9
            r9 = r8
            r8 = r10
            r10 = r6
        L4a:
            if (r8 >= r7) goto L8e
            r3 = r10[r8]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "room_table_modification_trigger_"
            r4.<init>(r5)
            r4.append(r1)
            r5 = 95
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "DROP TRIGGER IF EXISTS `"
            r4.<init>(r5)
            r4.append(r3)
            r3 = 96
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.r = r9
            r0.s = r1
            r0.t = r10
            r0.u = r8
            r0.v = r7
            r0.y = r2
            java.lang.Object r3 = defpackage.ik4.b(r9, r3, r0)
            bi0 r4 = defpackage.bi0.o
            if (r3 != r4) goto L8c
            return r4
        L8c:
            int r8 = r8 + r2
            goto L4a
        L8e:
            t45 r7 = defpackage.t45.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h35.d(l15, int, pe0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.pe0 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.f35
            if (r0 == 0) goto L13
            r0 = r7
            f35 r0 = (defpackage.f35) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            f35 r0 = new f35
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.s
            int r1 = r0.u
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            sk r6 = r0.r
            defpackage.u42.R(r7)     // Catch: java.lang.Throwable -> L28
            goto L52
        L28:
            r7 = move-exception
            goto L58
        L2a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            return r2
        L30:
            defpackage.u42.R(r7)
            com.siddastic.launcher.core.database.LauncherDatabase_Impl r7 = r6.a
            sk r1 = r7.g
            boolean r4 = r1.c()
            if (r4 == 0) goto L5c
            qo0 r4 = new qo0     // Catch: java.lang.Throwable -> L56
            r5 = 2
            r4.<init>(r6, r2, r5)     // Catch: java.lang.Throwable -> L56
            r0.r = r1     // Catch: java.lang.Throwable -> L56
            r0.u = r3     // Catch: java.lang.Throwable -> L56
            r6 = 0
            java.lang.Object r6 = r7.j(r6, r4, r0)     // Catch: java.lang.Throwable -> L56
            bi0 r7 = defpackage.bi0.o
            if (r6 != r7) goto L51
            return r7
        L51:
            r6 = r1
        L52:
            r6.E()
            goto L5c
        L56:
            r7 = move-exception
            r6 = r1
        L58:
            r6.E()
            throw r7
        L5c:
            t45 r6 = defpackage.t45.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h35.e(pe0):java.lang.Object");
    }
}
