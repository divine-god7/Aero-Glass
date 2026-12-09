package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Process;
import android.util.Log;
import java.util.function.Function;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pt1 {
    public static pt1 c;
    public volatile Object a;
    public Object b;

    public static pt1 a(Context context) {
        pt1 pt1Var;
        o35.t(context);
        synchronized (pt1.class) {
            pt1Var = c;
            if (pt1Var == null) {
                h36 h36Var = mx6.a;
                synchronized (mx6.class) {
                    if (mx6.e == null) {
                        mx6.e = context.getApplicationContext();
                    } else {
                        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                }
                pt1Var = new pt1();
                pt1Var.b = context.getApplicationContext();
                c = pt1Var;
            }
        }
        return pt1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c5, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009b A[Catch: IllegalArgumentException -> 0x00cf, TryCatch #0 {IllegalArgumentException -> 0x00cf, blocks: (B:17:0x002b, B:18:0x0030, B:20:0x0034, B:22:0x003a, B:25:0x0041, B:27:0x004f, B:34:0x0078, B:35:0x0074, B:37:0x0061, B:39:0x0067, B:43:0x007e, B:44:0x0085, B:48:0x0088, B:49:0x0095, B:51:0x009b, B:53:0x00a6, B:54:0x00b0, B:56:0x00b8, B:65:0x00c7, B:66:0x00ce, B:67:0x008b, B:68:0x0091, B:69:0x002e), top: B:15:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c7 A[Catch: IllegalArgumentException -> 0x00cf, TryCatch #0 {IllegalArgumentException -> 0x00cf, blocks: (B:17:0x002b, B:18:0x0030, B:20:0x0034, B:22:0x003a, B:25:0x0041, B:27:0x004f, B:34:0x0078, B:35:0x0074, B:37:0x0061, B:39:0x0067, B:43:0x007e, B:44:0x0085, B:48:0x0088, B:49:0x0095, B:51:0x009b, B:53:0x00a6, B:54:0x00b0, B:56:0x00b8, B:65:0x00c7, B:66:0x00ce, B:67:0x008b, B:68:0x0091, B:69:0x002e), top: B:15:0x0029 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean d(android.content.pm.PackageInfo r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pt1.d(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static tk6 e(PackageInfo packageInfo, tk6... tk6VarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            un6 un6Var = new un6(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < tk6VarArr.length; i++) {
                if (tk6VarArr[i].equals(un6Var)) {
                    return tk6VarArr[i];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean b(int r18) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pt1.b(int):boolean");
    }

    public e37 c(final ow6 ow6Var) {
        final c27 c27Var = (c27) this.a;
        c27 c27Var2 = e37.i;
        if (c27Var != c27Var2) {
            pv0 pv0Var = e37.h;
            pv0Var.getClass();
            final boolean[] zArr = new boolean[1];
            Context context = ow6Var.b;
            String str = c27Var.d;
            if (str == null) {
                str = (String) c27Var.a.apply(context);
                c27Var.d = str;
            }
            e27 e27Var = (e27) pv0Var.a.computeIfAbsent(str, new Function() { // from class: z27
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    e27 e27Var2 = new e27(new e37(ow6.this, c27Var));
                    zArr[0] = true;
                    return e27Var2;
                }
            });
            if (zArr[0]) {
                u57 u57Var = ow6Var.f;
                ar5 ar5Var = ar5.s;
                Boolean bool = gw6.a;
                if (bool == null) {
                    bool = Boolean.valueOf(Process.isIsolated());
                    gw6.a = bool;
                }
                byte b = 6;
                if (!bool.booleanValue()) {
                    h07 d = u57Var.d();
                    if (!d.v() || !d.A().contains(ar5Var) || !d.G()) {
                        q47.a(context, new y37(pv0Var), new cb6(b));
                    }
                }
                q47.a(context, null, new ya6(b));
            }
            this.b = e27Var.a;
            this.a = c27Var2;
        }
        return (e37) this.b;
    }
}
