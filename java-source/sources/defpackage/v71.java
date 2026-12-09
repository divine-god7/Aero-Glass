package defpackage;

import java.io.File;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class v71 extends h0 {
    public final ArrayDeque q;
    public final /* synthetic */ ox0 r;

    public v71(ox0 ox0Var) {
        this.r = ox0Var;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.q = arrayDeque;
        File file = (File) ox0Var.b;
        if (file.isDirectory()) {
            arrayDeque.push(b(file));
        } else if (!file.isFile()) {
            this.o = (byte) 2;
        } else {
            file.getClass();
            arrayDeque.push(new t71(file));
        }
    }

    @Override // defpackage.h0
    public final void a() {
        File file;
        File a;
        while (true) {
            ArrayDeque arrayDeque = this.q;
            w71 w71Var = (w71) arrayDeque.peek();
            if (w71Var == null) {
                file = null;
                break;
            }
            a = w71Var.a();
            if (a == null) {
                arrayDeque.pop();
            } else if (a.equals(w71Var.a) || !a.isDirectory() || arrayDeque.size() >= Integer.MAX_VALUE) {
                break;
            } else {
                arrayDeque.push(b(a));
            }
        }
        file = a;
        if (file == null) {
            this.o = (byte) 2;
        } else {
            this.p = file;
            this.o = (byte) 1;
        }
    }

    public final r71 b(File file) {
        int ordinal = ((x71) this.r.c).ordinal();
        if (ordinal == 0) {
            file.getClass();
            return new u71(file);
        }
        if (ordinal == 1) {
            file.getClass();
            return new s71(file);
        }
        g24.c();
        return null;
    }
}
