package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ij3 {
    public boolean a;
    public final Object b;
    public Object c;
    public final Object d;

    public ij3(q71 q71Var, boolean z) {
        this.d = q71Var;
        this.c = new AtomicReference(null);
        this.a = z;
        this.b = new AtomicMarkableReference(new pd2(z ? 8192 : 1024), false);
    }

    public void a(Runnable runnable, Executor executor) {
        synchronized (this.b) {
            try {
                if (this.a) {
                    ((ArrayDeque) this.c).add(new r67(runnable, executor));
                } else {
                    this.a = true;
                    e(runnable, executor);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String b() {
        if (!this.a) {
            this.a = true;
            zg6 zg6Var = (zg6) this.d;
            this.c = zg6Var.W().getString((String) this.b, null);
        }
        return (String) this.c;
    }

    public void c(String str) {
        SharedPreferences.Editor edit = ((zg6) this.d).W().edit();
        edit.putString((String) this.b, str);
        edit.apply();
        this.c = str;
    }

    public void d() {
        synchronized (this.b) {
            try {
                if (((ArrayDeque) this.c).isEmpty()) {
                    this.a = false;
                    return;
                }
                r67 r67Var = (r67) ((ArrayDeque) this.c).remove();
                e(r67Var.b, r67Var.a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(new p27(this, runnable, (byte) 2));
        } catch (RejectedExecutionException unused) {
            d();
        }
    }

    public ij3() {
        this.b = new Object();
        this.c = new ArrayDeque();
        this.d = new AtomicReference();
    }

    public ij3(zg6 zg6Var, String str) {
        this.d = zg6Var;
        o35.q(str);
        this.b = str;
    }

    public ij3(jz3 jz3Var, w73 w73Var, j61[] j61VarArr, boolean z) {
        this.d = jz3Var;
        this.b = w73Var;
        this.c = j61VarArr;
        this.a = z;
    }

    public ij3(boolean z, zf1 zf1Var, zf1 zf1Var2, zf1 zf1Var3) {
        zf1Var.getClass();
        zf1Var2.getClass();
        zf1Var3.getClass();
        this.a = z;
        this.b = zf1Var;
        this.c = zf1Var2;
        this.d = zf1Var3;
    }
}
