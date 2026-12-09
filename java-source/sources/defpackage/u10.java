package defpackage;

import android.content.Context;
import android.content.res.Resources;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.zip.ZipOutputStream;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class u10 extends rq4 implements pg1 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte s = 1;
    public boolean t;
    public String u;
    public Object v;
    public Object w;
    public Object x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u10(ns3 ns3Var, Resources resources, Context context, String str, bg1 bg1Var, w83 w83Var, w83 w83Var2, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = ns3Var;
        this.w = resources;
        this.x = context;
        this.u = str;
        this.y = bg1Var;
        this.z = w83Var;
        this.A = w83Var2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((u10) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.A;
        switch (b) {
            case u42.s /* 0 */:
                return new u10((x10) obj2, ne0Var);
            default:
                return new u10((ns3) this.v, (Resources) this.w, (Context) this.x, this.u, (bg1) this.y, (w83) this.z, (w83) obj2, ne0Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        x10 x10Var;
        Throwable th;
        ZipOutputStream zipOutputStream;
        ZipOutputStream zipOutputStream2;
        File file;
        String str;
        ZipOutputStream zipOutputStream3;
        String str2;
        switch (this.s) {
            case u42.s /* 0 */:
                bi0 bi0Var = bi0.o;
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    File file2 = new File(((x10) this.A).a.getCacheDir(), "reports");
                    a81.O(file2);
                    file2.mkdirs();
                    String format = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
                    format.getClass();
                    File file3 = new File(file2, ru3.o("liquid-os-report-", format, ".zip"));
                    ZipOutputStream zipOutputStream4 = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file3), 8192));
                    x10Var = (x10) this.A;
                    try {
                        byte[] bytes = x10Var.a().getBytes(c60.a);
                        bytes.getClass();
                        d7.d(zipOutputStream4, "about.txt", new ByteArrayInputStream(bytes));
                        this.v = file3;
                        this.w = zipOutputStream4;
                        this.z = x10Var;
                        this.x = zipOutputStream4;
                        this.u = "state.txt";
                        this.y = zipOutputStream4;
                        this.t = true;
                        Object i = x10Var.i(this);
                        if (i == bi0Var) {
                            return bi0Var;
                        }
                        zipOutputStream2 = zipOutputStream4;
                        zipOutputStream = zipOutputStream2;
                        obj = i;
                        file = file3;
                        str = "state.txt";
                        zipOutputStream3 = zipOutputStream;
                    } catch (Throwable th2) {
                        th = th2;
                        zipOutputStream = zipOutputStream4;
                        throw th;
                    }
                } else {
                    if (!z) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zipOutputStream2 = (ZipOutputStream) this.y;
                    str = this.u;
                    zipOutputStream3 = (ZipOutputStream) this.x;
                    x10Var = (x10) this.z;
                    zipOutputStream = (ZipOutputStream) this.w;
                    file = (File) this.v;
                    try {
                        u42.R(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            kp0.w(zipOutputStream, th);
                            throw th4;
                        }
                    }
                }
                byte[] bytes2 = ((String) obj).getBytes(c60.a);
                bytes2.getClass();
                d7.d(zipOutputStream2, str, new ByteArrayInputStream(bytes2));
                synchronized (x10Var.d) {
                    try {
                        Object[] listFiles = x10Var.c.listFiles();
                        if (listFiles == null) {
                            listFiles = new File[0];
                        }
                        cd1 cd1Var = new cd1((byte) 17);
                        if (listFiles.length != 0) {
                            listFiles = Arrays.copyOf(listFiles, listFiles.length);
                            if (listFiles.length > 1) {
                                Arrays.sort(listFiles, cd1Var);
                            }
                        }
                        List<File> asList = Arrays.asList(listFiles);
                        asList.getClass();
                        for (File file4 : asList) {
                            file4.getClass();
                            FileInputStream fileInputStream = new FileInputStream(file4);
                            try {
                                d7.d(zipOutputStream3, "logs/" + file4.getName(), fileInputStream);
                                fileInputStream.close();
                            } catch (Throwable th5) {
                                try {
                                    throw th5;
                                } catch (Throwable th6) {
                                    kp0.w(fileInputStream, th5);
                                    throw th6;
                                }
                            }
                        }
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
                d7.d(zipOutputStream3, "logcat.txt", x10.e());
                kp0.w(zipOutputStream, null);
                return file;
            default:
                t45 t45Var = t45.a;
                w83 w83Var = (w83) this.z;
                bi0 bi0Var2 = bi0.o;
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    ns3 ns3Var = (ns3) this.v;
                    if (ns3Var == null) {
                        w83Var.setValue(null);
                        return t45Var;
                    }
                    String string = ((Resources) this.w).getString(2131755182, new Integer(ns3Var.a));
                    string.getClass();
                    long longValue = ((Number) ((bg1) ((w83) this.A).getValue()).k((Context) this.x)).longValue();
                    if (longValue <= 0) {
                        str2 = null;
                    } else if (longValue >= 3600000) {
                        str2 = this.u;
                    } else {
                        bg1 bg1Var = (bg1) this.y;
                        long j = longValue / 60000;
                        if (j < 1) {
                            j = 1;
                        }
                        str2 = (String) bg1Var.k(new Long(j));
                    }
                    w83Var.setValue(v70.A0(aq.u0(new String[]{string, str2}), " · ", null, null, null, 62));
                    this.t = true;
                    if (w70.y(5000L, this) == bi0Var2) {
                        return bi0Var2;
                    }
                } else {
                    if (!z2) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                w83Var.setValue(null);
                return t45Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u10(x10 x10Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.A = x10Var;
    }
}
