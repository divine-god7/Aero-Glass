package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.StrictMode;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class u57 {
    public static final Object i = new Object();
    public static final Object j = new Object();
    public final Context a;
    public final bq4 b;
    public final bq4 c;
    public final bq4 d;
    public final bq4 e;
    public final bq4 f;
    public volatile h07 g;
    public final bq4 h;

    public u57(Context context, bq4 bq4Var, bq4 bq4Var2) {
        this.a = context;
        this.c = bq4Var;
        this.b = bq4Var2;
        byte b = 10;
        this.f = eg6.a(new lx5(context, "storage-info.pb", b));
        this.h = eg6.a(new lx5(context.isDeviceProtectedStorage() ? context : context.createDeviceProtectedStorageContext(), "device-encrypted-storage-info.pb", b));
        this.d = eg6.a(new tz5(this, (byte) 26));
        this.e = eg6.a(new qh6((Object) bq4Var, (byte) 8));
    }

    public static void c(String str, ds5 ds5Var, String str2) {
        File file = new File(str);
        ww6.a(file);
        File createTempFile = File.createTempFile(str2, ".pb", file.getParentFile());
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            try {
                ds5Var.b(fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                if (createTempFile.renameTo(file)) {
                    return;
                }
                String valueOf = String.valueOf(createTempFile);
                String obj = file.toString();
                StringBuilder sb = new StringBuilder(valueOf.length() + 25 + obj.length());
                sb.append(valueOf);
                sb.append(" could not be renamed to ");
                sb.append(obj);
                throw new IOException(sb.toString());
            } finally {
            }
        } catch (IOException e) {
            createTempFile.delete();
            throw e;
        }
    }

    public final void a() {
        if (!sv6.h(this.a) || d().x() + 86400000 >= System.currentTimeMillis()) {
            k52 k52Var = k52.p;
            return;
        }
        u53 u53Var = (u53) this.c.get();
        u53Var.getClass();
        bt2 b = ny6.b((bt2) this.e.get());
        int i2 = xb1.s;
        p1.y(b instanceof xb1 ? (xb1) b : new ye1(b), new c37(this, (byte) 1), u53Var);
    }

    public final u47 b() {
        h07 d = d();
        return new u47(d.v(), t52.o(d.A()), d.u(), d.w(), (d.B() && d.C().u() == ((long) Build.VERSION.SDK_INT)) ? d.C().t() : "", t52.o(d.y()), t52.o(d.z()), d.t(), d.E(), d.D(), d.F());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.os.StrictMode$ThreadPolicy] */
    public final h07 d() {
        h07 h07Var;
        h07 J;
        FileInputStream fileInputStream;
        h07 h07Var2 = this.g;
        if (h07Var2 != null) {
            return h07Var2;
        }
        synchronized (i) {
            h07Var = this.g;
            if (h07Var == null) {
                StrictMode.ThreadPolicy h = sv6.h(this.a);
                if (h != 0) {
                    try {
                        h = StrictMode.allowThreadDiskWrites();
                        try {
                            fileInputStream = new FileInputStream((String) this.f.get());
                        } catch (IOException | IllegalStateException unused) {
                            J = h07.J();
                        }
                        try {
                            wr5 wr5Var = wr5.a;
                            int i2 = dr5.a;
                            J = h07.H(fileInputStream, wr5.b);
                            fileInputStream.close();
                            h07Var = J;
                            this.g = h07Var;
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } finally {
                        StrictMode.setThreadPolicy(h);
                    }
                } else {
                    h07Var = h07.J();
                }
            }
        }
        return h07Var;
    }
}
