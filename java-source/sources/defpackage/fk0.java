package defpackage;

import android.os.Build;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.Optional;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fk0 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final ck0 g = new ck0();
    public static final ji0 h = new ji0(1);
    public static final ii0 i = new ii0((byte) 3);
    public final AtomicInteger a = new AtomicInteger(0);
    public final q71 b;
    public final fi c;
    public final li0 d;

    public fk0(q71 q71Var, fi fiVar, li0 li0Var) {
        this.b = q71Var;
        this.c = fiVar;
        this.d = li0Var;
    }

    public static void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public static String f(File file) {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int read = fileInputStream.read(bArr);
                if (read <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public static void g(File file, String str) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final wj0 a(String str, final pt ptVar) {
        String str2 = ptVar.b;
        return (Build.VERSION.SDK_INT < 37 || !(str2.equals("crash") || str2.equals("ndk-crash"))) ? ptVar : (wj0) Optional.of(this.b.b(str, "profiling-manager-info")).filter(new ni0((byte) 2)).flatMap(new dk0()).map(new Function() { // from class: ek0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                fj0 fj0Var = (fj0) obj;
                pt ptVar2 = pt.this;
                ot a = ptVar2.a();
                qj0 qj0Var = ptVar2.c;
                qt a2 = qj0Var.a();
                st stVar = (st) ((rt) qj0Var).a;
                List list = stVar.a;
                kj0 kj0Var = stVar.b;
                aj0 aj0Var = stVar.c;
                vt vtVar = stVar.e;
                List list2 = stVar.f;
                if (list2 != null) {
                    a2.a = new st(list, kj0Var, aj0Var, fj0Var, vtVar, list2);
                    a.c = a2.a();
                    return a.a();
                }
                StringBuilder sb = new StringBuilder();
                if (list2 == null) {
                    sb.append(" binaries");
                }
                kp.w(ge.i("Missing required properties:", sb));
                return null;
            }
        }).orElse(ptVar);
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        q71 q71Var = this.b;
        arrayList.addAll(q71.e(((File) q71Var.f).listFiles()));
        arrayList.addAll(q71.e(((File) q71Var.g).listFiles()));
        ji0 ji0Var = h;
        Collections.sort(arrayList, ji0Var);
        List e2 = q71.e(((File) q71Var.e).listFiles());
        Collections.sort(e2, ji0Var);
        arrayList.addAll(e2);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(q71.e(((File) this.b.d).list())).descendingSet();
    }

    public final void e(wj0 wj0Var, String str, boolean z) {
        q71 q71Var = this.b;
        int i2 = this.c.d().a.o;
        g.getClass();
        try {
            g(q71Var.b(str, ru3.o("event", String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement())), z ? "_" : "")), ck0.a.f(wj0Var));
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        ii0 ii0Var = new ii0((byte) 4);
        File file = new File((File) q71Var.d, str);
        file.mkdirs();
        List<File> e3 = q71.e(file.listFiles(ii0Var));
        Collections.sort(e3, new ji0((byte) 2));
        int size = e3.size();
        for (File file2 : e3) {
            if (size <= i2) {
                return;
            }
            q71.d(file2);
            size--;
        }
    }
}
