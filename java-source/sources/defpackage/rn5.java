package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.logging.Level;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class rn5 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public rn5(xx6 xx6Var, k57 k57Var) {
        this.a = (byte) 3;
        this.b = k57Var;
        Objects.requireNonNull(xx6Var);
        this.c = xx6Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ct6 ct6Var;
        File file;
        File file2;
        FileOutputStream fileOutputStream;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case u42.s /* 0 */:
                a36 a36Var = (a36) obj2;
                p72 p72Var = (p72) obj;
                HashMap hashMap = ct6.t;
                av6.s();
                int i = xu6.a;
                av6.s();
                if (Boolean.parseBoolean("")) {
                    HashMap hashMap2 = ct6.t;
                    if (hashMap2.get("detectorTaskWithResource#run") == null) {
                        hashMap2.put("detectorTaskWithResource#run", new ct6("detectorTaskWithResource#run"));
                    }
                    ct6Var = (ct6) hashMap2.get("detectorTaskWithResource#run");
                } else {
                    ct6Var = zs6.u;
                }
                ct6Var.b();
                try {
                    qp4 c = a36Var.p.c(p72Var);
                    ct6Var.close();
                    return c;
                } catch (Throwable th) {
                    try {
                        ct6Var.close();
                    } catch (Throwable th2) {
                        try {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        } catch (Exception unused) {
                        }
                    }
                    throw th;
                }
            case 1:
                xx6 xx6Var = ((ul6) obj).d;
                xx6Var.W();
                return new dw5(xx6Var.q0(((k57) obj2).o));
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                xx6 xx6Var2 = ((ul6) obj).d;
                xx6Var2.W();
                da6 da6Var = xx6Var2.q;
                xx6.V(da6Var);
                return da6Var.R0((String) obj2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                k57 k57Var = (k57) obj2;
                String str = k57Var.o;
                o35.t(str);
                xx6 xx6Var3 = (xx6) obj;
                c96 c2 = xx6Var3.c(str);
                z86 z86Var = z86.q;
                if (c2.i(z86Var) && c96.c(100, k57Var.G).i(z86Var)) {
                    return xx6Var3.d0(k57Var).I();
                }
                xx6Var3.d().B.a("Analytics storage consent denied. Returning null app instance id");
                return null;
            default:
                au6 au6Var = (au6) obj2;
                g57 g57Var = (g57) obj;
                try {
                    file2 = new File((String) ((bq4) au6Var.r).get());
                    ww6.a(file2);
                    file = File.createTempFile("snapshot", ".pb", file2.getParentFile());
                } catch (IOException | RuntimeException e) {
                    e = e;
                    file = null;
                }
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (IOException | RuntimeException e2) {
                    e = e2;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (SecurityException e3) {
                            e.addSuppressed(e3);
                        }
                    }
                    ms6.b(Level.WARNING, ((ow6) au6Var.p).a(), e, "Failed to update snapshot for %s flags may be stale.", (String) au6Var.q);
                    return null;
                }
                try {
                    g57Var.b(fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.getFD().sync();
                    fileOutputStream.close();
                    if (file.renameTo(file2)) {
                        return null;
                    }
                    String valueOf = String.valueOf(file);
                    String obj3 = file2.toString();
                    StringBuilder sb = new StringBuilder(valueOf.length() + 25 + obj3.length());
                    sb.append(valueOf);
                    sb.append(" could not be renamed to ");
                    sb.append(obj3);
                    throw new IOException(sb.toString());
                } catch (Throwable th3) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
        }
    }

    public /* synthetic */ rn5(ul6 ul6Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
        this.c = ul6Var;
    }

    public /* synthetic */ rn5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
