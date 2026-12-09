package defpackage;

import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class q71 {
    public Object a;
    public Object b;
    public Object c;
    public Object d = new ij3(this, false);
    public Object e = new ij3(this, true);
    public Object f = new kd1();
    public Object g = new AtomicMarkableReference(null, false);

    public q71(String str, q71 q71Var, ki0 ki0Var) {
        this.a = str;
        this.b = new j43(q71Var);
        this.c = ki0Var;
    }

    public static synchronized void c(File file) {
        synchronized (q71.class) {
            try {
                if (file.exists()) {
                    if (file.isDirectory()) {
                        return;
                    }
                    String str = "Unexpected non-directory file: " + file + "; deleting file and creating new directory.";
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str, null);
                    }
                    file.delete();
                }
                if (!file.mkdirs()) {
                    Log.e("FirebaseCrashlytics", "Could not create Crashlytics-specific directory: " + file, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean d(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                d(file2);
            }
        }
        return file.delete();
    }

    public static List e(Object[] objArr) {
        return objArr == null ? Collections.EMPTY_LIST : Arrays.asList(objArr);
    }

    public void a(String str) {
        File file = new File((File) this.b, str);
        if (file.exists() && d(file)) {
            String str2 = "Deleted previous Crashlytics file system: " + file.getPath();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str2, null);
            }
        }
    }

    public File b(String str, String str2) {
        File file = new File((File) this.d, str);
        file.mkdirs();
        return new File(file, str2);
    }

    public void f(String str) {
        ij3 ij3Var = (ij3) this.e;
        synchronized (ij3Var) {
            try {
                if (((pd2) ((AtomicMarkableReference) ij3Var.b).getReference()).b(str)) {
                    AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) ij3Var.b;
                    atomicMarkableReference.set((pd2) atomicMarkableReference.getReference(), true);
                    pc pcVar = new pc(ij3Var, (byte) 9);
                    AtomicReference atomicReference = (AtomicReference) ij3Var.c;
                    while (!atomicReference.compareAndSet(null, pcVar)) {
                        if (atomicReference.get() != null) {
                            return;
                        }
                    }
                    ((ik0) ((ki0) ((q71) ij3Var.d).c).q).a(pcVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
