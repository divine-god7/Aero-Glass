package defpackage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y71 extends rq4 implements bg1 {
    public FileOutputStream s;
    public FileOutputStream t;
    public boolean u;
    public final /* synthetic */ z71 v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y71(z71 z71Var, Object obj, ne0 ne0Var) {
        super(1, ne0Var);
        this.v = z71Var;
        this.w = obj;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        return new y71(this.v, this.w, (ne0) obj).t(t45.a);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        Throwable th;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        z71 z71Var = this.v;
        File file = z71Var.a;
        boolean z = this.u;
        t45 t45Var = t45.a;
        try {
            if (!z) {
                u42.R(obj);
                FileOutputStream fileOutputStream3 = new FileOutputStream(file);
                Object obj2 = this.w;
                try {
                    cc4 cc4Var = z71Var.b;
                    l45 l45Var = new l45(fileOutputStream3);
                    this.s = fileOutputStream3;
                    this.t = fileOutputStream3;
                    this.u = true;
                    cc4Var.l(obj2, l45Var);
                    bi0 bi0Var = bi0.o;
                    if (t45Var == bi0Var) {
                        return bi0Var;
                    }
                    fileOutputStream = fileOutputStream3;
                    fileOutputStream2 = fileOutputStream;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream3;
                    throw th;
                }
            } else {
                if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fileOutputStream2 = this.t;
                fileOutputStream = this.s;
                try {
                    u42.R(obj);
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        kp0.w(fileOutputStream, th);
                        throw th4;
                    }
                }
            }
            fileOutputStream2.getFD().sync();
            kp0.w(fileOutputStream, null);
            return t45Var;
        } catch (Exception e) {
            if (e instanceof FileNotFoundException) {
                throw zt6.a(file.getParent(), (FileNotFoundException) e);
            }
            throw e;
        }
    }
}
