package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class mx6 {
    public static final h36 a;
    public static final h36 b;
    public static volatile gq5 c;
    public static final Object d;
    public static Context e;

    static {
        new h36(tk6.M("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"), (byte) 0);
        new h36(tk6.M("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"), (byte) 1);
        new h36(tk6.M("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"), (byte) 2);
        new h36(tk6.M("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"), (byte) 3);
        a = new h36(tk6.M("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"), (byte) 4);
        b = new h36(tk6.M("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"), (byte) 5);
        d = new Object();
    }

    public static void a() {
        gq5 to5Var;
        if (c != null) {
            return;
        }
        o35.t(e);
        synchronized (d) {
            try {
                if (c == null) {
                    IBinder b2 = z11.c(e, z11.e, "com.google.android.gms.googlecertificates").b("com.google.android.gms.common.GoogleCertificatesImpl");
                    int i = jp5.e;
                    if (b2 == null) {
                        to5Var = null;
                    } else {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                        to5Var = queryLocalInterface instanceof gq5 ? (gq5) queryLocalInterface : new to5(b2, "com.google.android.gms.common.internal.IGoogleCertificatesApi", (byte) 1);
                    }
                    c = to5Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static h77 b(String str, un6 un6Var, boolean z, boolean z2) {
        try {
            a();
            o35.t(e);
            try {
                gq5 gq5Var = c;
                jc3 jc3Var = new jc3(e.getPackageManager());
                to5 to5Var = (to5) gq5Var;
                Parcel I = to5Var.I();
                int i = i06.a;
                boolean z3 = true;
                I.writeInt(1);
                int n = m36.n(I, 20293);
                m36.j(I, 1, str);
                m36.f(I, 2, un6Var);
                m36.m(I, 3, 4);
                I.writeInt(z ? 1 : 0);
                m36.m(I, 4, 4);
                I.writeInt(z2 ? 1 : 0);
                m36.o(I, n);
                i06.b(I, jc3Var);
                Parcel b2 = to5Var.b(I, 5);
                if (b2.readInt() == 0) {
                    z3 = false;
                }
                b2.recycle();
                return z3 ? h77.e : new z67(new oq6(z, str, un6Var));
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                return h77.j("module call", e2);
            }
        } catch (v11 e3) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            return h77.j("module init: ".concat(String.valueOf(e3.getMessage())), e3);
        }
    }
}
