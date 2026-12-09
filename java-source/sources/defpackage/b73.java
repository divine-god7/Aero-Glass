package defpackage;

import android.os.ParcelFileDescriptor;
import java.io.File;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b73 implements e92 {
    public static final t57 j = new t57((byte) 21);
    public final rh0 a;
    public final File b;
    public final x40 c;
    public final String d;
    public final String e;
    public final String f;
    public final m93 g;
    public final gr4 h;
    public final gr4 i;

    public b73(rh0 rh0Var, File file) {
        rh0Var.getClass();
        this.a = rh0Var;
        this.b = file;
        Object obj = j73.b;
        this.c = new x40(new nd(file, null, (byte) 3), p31.o, -2, b10.o);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new m93();
        final byte b = 0;
        this.h = new gr4(new zf1(this) { // from class: w63
            public final /* synthetic */ b73 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                ParcelFileDescriptor parcelFileDescriptor;
                byte b2 = b;
                b73 b73Var = this.p;
                switch (b2) {
                    case u42.s /* 0 */:
                        File file2 = new File(b73Var.b.getAbsolutePath() + b73Var.d);
                        b73.f(file2);
                        return file2;
                    default:
                        xf4.a.getClass();
                        File file3 = new File(b73Var.b.getAbsolutePath() + b73Var.e);
                        b73.f(file3);
                        try {
                            parcelFileDescriptor = ParcelFileDescriptor.open(file3, 939524096);
                            try {
                                parcelFileDescriptor.getClass();
                                wf4 a = vf4.a(parcelFileDescriptor);
                                parcelFileDescriptor.close();
                                return a;
                            } catch (Throwable th) {
                                th = th;
                                if (parcelFileDescriptor != null) {
                                    parcelFileDescriptor.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            parcelFileDescriptor = null;
                        }
                }
            }
        });
        final byte b2 = 1;
        this.i = new gr4(new zf1(this) { // from class: w63
            public final /* synthetic */ b73 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                ParcelFileDescriptor parcelFileDescriptor;
                byte b22 = b2;
                b73 b73Var = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        File file2 = new File(b73Var.b.getAbsolutePath() + b73Var.d);
                        b73.f(file2);
                        return file2;
                    default:
                        xf4.a.getClass();
                        File file3 = new File(b73Var.b.getAbsolutePath() + b73Var.e);
                        b73.f(file3);
                        try {
                            parcelFileDescriptor = ParcelFileDescriptor.open(file3, 939524096);
                            try {
                                parcelFileDescriptor.getClass();
                                wf4 a = vf4.a(parcelFileDescriptor);
                                parcelFileDescriptor.close();
                                return a;
                            } catch (Throwable th) {
                                th = th;
                                if (parcelFileDescriptor != null) {
                                    parcelFileDescriptor.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            parcelFileDescriptor = null;
                        }
                }
            }
        });
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                jp.c(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0077, code lost:
    
        if (r1 == r6) goto L38;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b5 A[Catch: all -> 0x00b9, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x00b9, blocks: (B:16:0x00b5, B:30:0x00d3, B:31:0x00d6), top: B:7:0x0022, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d3 A[Catch: all -> 0x00b9, TRY_ENTER, TryCatch #4 {all -> 0x00b9, blocks: (B:16:0x00b5, B:30:0x00d3, B:31:0x00d6), top: B:7:0x0022, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [k93] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [bg1, java.io.Closeable, java.lang.Object] */
    @Override // defpackage.e92
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.bg1 r9, defpackage.pe0 r10) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b73.a(bg1, pe0):java.lang.Object");
    }

    @Override // defpackage.e92
    public final Object b(pe0 pe0Var) {
        gr4 gr4Var = this.i;
        if (gr4Var.a()) {
            wf4 wf4Var = (wf4) ((xf4) gr4Var.getValue());
            return new Integer(wf4Var.b.nativeGetCounterValue(wf4Var.c));
        }
        return kp0.Z(this.a, new y63(this, null, (byte) 0), pe0Var);
    }

    @Override // defpackage.e92
    public final Object c(dp0 dp0Var) {
        gr4 gr4Var = this.i;
        if (gr4Var.a()) {
            wf4 wf4Var = (wf4) ((xf4) gr4Var.getValue());
            return new Integer(wf4Var.b.nativeIncrementAndGetCounterValue(wf4Var.c));
        }
        return kp0.Z(this.a, new y63(this, null, (byte) 1), dp0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00de A[Catch: all -> 0x00e2, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e2, blocks: (B:15:0x00de, B:31:0x00f9, B:32:0x00fc), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f9 A[Catch: all -> 0x00e2, TRY_ENTER, TryCatch #2 {all -> 0x00e2, blocks: (B:15:0x00de, B:31:0x00f9, B:32:0x00fc), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r18v0, types: [pg1] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2, types: [a73, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [k93] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // defpackage.e92
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.pg1 r18, defpackage.pe0 r19) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b73.d(pg1, pe0):java.lang.Object");
    }

    @Override // defpackage.e92
    public final ha1 e() {
        return this.c;
    }
}
