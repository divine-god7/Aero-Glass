package defpackage;

import android.content.pm.ApplicationInfo;
import android.os.Parcel;
import android.os.Process;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class au6 implements k04, of6 {
    public final /* synthetic */ byte o;
    public Object p;
    public Object q;
    public Object r;

    public au6() {
        this.o = (byte) 5;
        this.p = new AtomicBoolean(false);
        new ConcurrentHashMap();
        this.q = new ConcurrentHashMap();
        new ConcurrentHashMap();
        this.r = new ConcurrentHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x008e  */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.String] */
    @Override // defpackage.of6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r9, int r10, java.lang.Throwable r11, byte[] r12, java.util.Map r13) {
        /*
            r8 = this;
            byte r9 = r8.o
            switch(r9) {
                case 2: goto Lad;
                default: goto L5;
            }
        L5:
            java.lang.Object r9 = r8.p
            ey6 r9 = (defpackage.ey6) r9
            long r0 = r9.a
            java.lang.Object r9 = r8.r
            xx6 r9 = (defpackage.xx6) r9
            java.lang.Object r8 = r8.q
            java.lang.String r8 = (java.lang.String) r8
            xb6 r13 = r9.e()
            r13.G()
            r9.m0()
            r13 = 0
            if (r12 != 0) goto L27
            byte[] r12 = new byte[r13]     // Catch: java.lang.Throwable -> L23
            goto L27
        L23:
            r0 = move-exception
            r8 = r0
            goto La7
        L27:
            r2 = 200(0xc8, float:2.8E-43)
            if (r10 == r2) goto L30
            r2 = 204(0xcc, float:2.86E-43)
            if (r10 != r2) goto L6b
            r10 = r2
        L30:
            if (r11 != 0) goto L6b
            da6 r11 = r9.q     // Catch: java.lang.Throwable -> L23
            defpackage.xx6.V(r11)     // Catch: java.lang.Throwable -> L23
            java.lang.Long r12 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L23
            r11.d0(r12)     // Catch: java.lang.Throwable -> L23
            gf6 r11 = r9.d()     // Catch: java.lang.Throwable -> L23
            af6 r11 = r11.B     // Catch: java.lang.Throwable -> L23
            java.lang.String r12 = "Successfully uploaded batch from upload queue. appId, status"
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L23
            r11.c(r12, r8, r10)     // Catch: java.lang.Throwable -> L23
            zf6 r10 = r9.p     // Catch: java.lang.Throwable -> L23
            defpackage.xx6.V(r10)     // Catch: java.lang.Throwable -> L23
            boolean r10 = r10.W()     // Catch: java.lang.Throwable -> L23
            if (r10 == 0) goto L67
            da6 r10 = r9.q     // Catch: java.lang.Throwable -> L23
            defpackage.xx6.V(r10)     // Catch: java.lang.Throwable -> L23
            boolean r10 = r10.c0(r8)     // Catch: java.lang.Throwable -> L23
            if (r10 == 0) goto L67
            r9.u(r8)     // Catch: java.lang.Throwable -> L23
            goto La1
        L67:
            r9.O()     // Catch: java.lang.Throwable -> L23
            goto La1
        L6b:
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Throwable -> L23
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L23
            r2.<init>(r12, r3)     // Catch: java.lang.Throwable -> L23
            int r12 = r2.length()     // Catch: java.lang.Throwable -> L23
            r3 = 32
            int r12 = java.lang.Math.min(r3, r12)     // Catch: java.lang.Throwable -> L23
            java.lang.String r12 = r2.substring(r13, r12)     // Catch: java.lang.Throwable -> L23
            gf6 r2 = r9.d()     // Catch: java.lang.Throwable -> L23
            af6 r2 = r2.y     // Catch: java.lang.Throwable -> L23
            java.lang.String r3 = "Network upload failed. Will retry later. appId, status, error"
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L23
            if (r11 != 0) goto L8f
            r11 = r12
        L8f:
            r2.d(r3, r8, r10, r11)     // Catch: java.lang.Throwable -> L23
            da6 r8 = r9.q     // Catch: java.lang.Throwable -> L23
            defpackage.xx6.V(r8)     // Catch: java.lang.Throwable -> L23
            java.lang.Long r10 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L23
            r8.h0(r10)     // Catch: java.lang.Throwable -> L23
            r9.O()     // Catch: java.lang.Throwable -> L23
        La1:
            r9.J = r13
            r9.P()
            return
        La7:
            r9.J = r13
            r9.P()
            throw r8
        Lad:
            java.lang.Object r9 = r8.r
            r0 = r9
            xx6 r0 = (defpackage.xx6) r0
            java.lang.Object r9 = r8.q
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r8 = r8.p
            r6 = r8
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            r1 = 1
            r2 = r10
            r3 = r11
            r4 = r12
            r7 = r13
            r0.y(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au6.a(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    @Override // defpackage.k04
    public void accept(Object obj, Object obj2) {
        zu6 zu6Var = (zu6) ((cv6) obj).s();
        ot6 ot6Var = new ot6((ju6) this.p, (w73) this.r);
        String str = (String) this.q;
        Parcel I = zu6Var.I();
        I.writeString(str);
        gz5.c(I, ot6Var);
        zu6Var.K(I, 28);
    }

    public jz3 b() {
        String substring;
        int i;
        y07 y07Var;
        y07 y07Var2;
        String str;
        FileInputStream fileInputStream;
        String str2 = (String) this.q;
        ow6 ow6Var = (ow6) this.p;
        if (!sv6.h(ow6Var.b)) {
            return new jz3(g57.B(), new b57(3, 17, false));
        }
        Boolean bool = gw6.a;
        if (bool == null) {
            bool = Boolean.valueOf(Process.isIsolated());
            gw6.a = bool;
        }
        if (bool.booleanValue()) {
            return new jz3(g57.B(), new b57(3, 18, false));
        }
        u47 b = ow6Var.f.b();
        ir5 ir5Var = b.c;
        ar5 ar5Var = ar5.s;
        int indexOf = str2.indexOf("#");
        if (indexOf >= 0) {
            substring = str2.substring(0, indexOf);
        } else {
            if (str2.contains("@")) {
                kp.q("Invalid package name: ".concat(str2));
                return null;
            }
            substring = str2;
        }
        if (!b.h) {
            i = 14;
        } else if (!b.a || !b.b.contains(ar5Var)) {
            i = 3;
        } else if (ir5Var.d() != 0) {
            List list = b.f;
            i = (list.isEmpty() || list.contains(substring)) ? b.g.contains(substring) ? 6 : 0 : 5;
        } else {
            i = 4;
        }
        if (i != 0) {
            y07Var2 = new y07(null, new b57(i, true));
        } else {
            try {
                str = b.e;
            } catch (Exception e) {
                ms6.b(Level.WARNING, ow6Var.a(), e, "Failed to read shared file for %s", str2);
                y07Var = new y07(zz6.c, new b57(3, 10, false));
            }
            if (str.isEmpty()) {
                fi3 fi3Var = (fi3) ow6Var.g.get();
                if (fi3Var.b()) {
                    str = ((ApplicationInfo) fi3Var.a()).dataDir;
                } else {
                    ms6.b(Level.WARNING, ow6Var.a(), null, "Unable to get GMS application info, using defaults.", new Object[0]);
                    y07Var = new y07(zz6.c, new b57(3, 7, false));
                    y07Var2 = y07Var;
                }
            }
            au6 au6Var = new au6(ir5Var, str2);
            String str3 = File.separator;
            String str4 = b.d;
            String obj = au6Var.c().toString();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(str3).length() + obj.length());
            sb.append(str);
            sb.append(str3);
            sb.append(str4);
            sb.append(str3);
            sb.append(obj);
            try {
                fileInputStream = new FileInputStream(sb.toString());
                try {
                    y07 y07Var3 = new y07(zz6.a(lr5.h(fileInputStream)), new b57(5, 2, false));
                    fileInputStream.close();
                    y07Var2 = y07Var3;
                } finally {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                }
            } catch (FileNotFoundException unused) {
                ms6.b(Level.INFO, ow6Var.a(), null, "Shared storage file not found for %s", str2);
                y07Var2 = new y07(null, new b57(8, false));
            } catch (rs5 e2) {
                ms6.b(Level.SEVERE, ow6Var.a(), e2, "Failed to parse snapshot from shared storage for %s", str2);
                y07Var2 = new y07(null, new b57(9, false));
            }
        }
        b57 b57Var = y07Var2.b;
        boolean z = b57Var.a;
        zz6 zz6Var = y07Var2.a;
        if (zz6Var != null) {
            return new jz3(zz6Var, b57Var);
        }
        try {
            fileInputStream = new FileInputStream((String) ((bq4) this.r).get());
            try {
                wr5 wr5Var = wr5.a;
                int i2 = dr5.a;
                jz3 jz3Var = new jz3(g57.z(fileInputStream, wr5.b), new b57(4, b57Var.c, z));
                fileInputStream.close();
                return jz3Var;
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (IOException | RuntimeException unused2) {
            ms6.b(Level.INFO, ow6Var.a(), null, "Unable to retrieve flag snapshot for %s, using defaults.", str2);
            return z ? new jz3(g57.B(), new b57(3, 11, true)) : new jz3(zz6.c, new b57(3, 16, false));
        }
    }

    public File c() {
        String str = (String) ((bq4) this.q).get();
        String str2 = (String) ((bq4) this.r).get();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length() + 3);
        sb.append(str);
        sb.append('/');
        sb.append(str2);
        sb.append(".pb");
        return new File(sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(defpackage.ir5 r10, java.util.Set r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au6.d(ir5, java.util.Set, java.lang.String):void");
    }

    public boolean e() {
        h07 d = ((ow6) this.p).f.d();
        return d.v() && d.A().contains(ar5.s);
    }

    public /* synthetic */ au6(ju6 ju6Var, String str, w73 w73Var) {
        this.o = (byte) 0;
        this.p = ju6Var;
        this.q = str;
        this.r = w73Var;
    }

    public /* synthetic */ au6(xx6 xx6Var, String str, Object obj, byte b) {
        this.o = b;
        this.q = str;
        this.p = obj;
        this.r = xx6Var;
    }

    public /* synthetic */ au6(byte b) {
        this.o = b;
    }

    public au6(ir5 ir5Var, String str) {
        this.o = (byte) 4;
        this.p = ex.c;
        this.q = eg6.a(new lx5(this, ir5Var, (byte) 7));
        this.r = eg6.a(new mz6(this, str, (byte) 0));
    }

    public au6(ow6 ow6Var, String str) {
        this.o = (byte) 7;
        this.p = ow6Var;
        this.q = str;
        this.r = eg6.a(new mz6(ow6Var, str, (byte) 3));
    }
}
