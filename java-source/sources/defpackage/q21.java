package defpackage;

import android.os.Build;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class q21 extends fv6 {
    public final /* synthetic */ r21 a;

    public q21(r21 r21Var) {
        this.a = r21Var;
    }

    @Override // defpackage.fv6
    public final void a(Throwable th) {
        this.a.a.f(th);
    }

    @Override // defpackage.fv6
    public final void b(y8 y8Var) {
        r21 r21Var = this.a;
        r21Var.c = y8Var;
        y8 y8Var2 = r21Var.c;
        w21 w21Var = r21Var.a;
        c53 c53Var = w21Var.g;
        up0 up0Var = w21Var.i;
        Set<int[]> a = Build.VERSION.SDK_INT >= 34 ? d31.a() : x92.y();
        sk skVar = new sk();
        skVar.o = c53Var;
        skVar.p = y8Var2;
        skVar.q = up0Var;
        if (!a.isEmpty()) {
            for (int[] iArr : a) {
                String str = new String(iArr, 0, iArr.length);
                skVar.y(str, 0, str.length(), 1, true, new p37(str));
            }
        }
        r21Var.b = skVar;
        w21 w21Var2 = r21Var.a;
        ArrayList arrayList = new ArrayList();
        w21Var2.a.writeLock().lock();
        try {
            w21Var2.c = (byte) 1;
            arrayList.addAll(w21Var2.b);
            w21Var2.b.clear();
            w21Var2.a.writeLock().unlock();
            w21Var2.d.post(new u21(arrayList, w21Var2.c, null));
        } catch (Throwable th) {
            w21Var2.a.writeLock().unlock();
            throw th;
        }
    }
}
