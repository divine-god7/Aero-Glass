package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wv extends bc2 {
    public static final /* synthetic */ long v = cq.a.objectFieldOffset(wv.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;
    public final x30 s;
    public gx0 t;
    public final /* synthetic */ yv u;

    public wv(yv yvVar, x30 x30Var) {
        this.u = yvVar;
        this.s = x30Var;
    }

    @Override // defpackage.bc2
    public final void n(Throwable th) {
        x30 x30Var = this.s;
        if (th != null) {
            m04 G = x30Var.G(new t90(th, false), null);
            if (G != null) {
                x30Var.F(G);
                xv xvVar = (xv) cq.a.getObjectVolatile(this, v);
                if (xvVar != null) {
                    xvVar.a();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = yv.b;
        yv yvVar = this.u;
        if (atomicIntegerFieldUpdater.decrementAndGet(yvVar) == 0) {
            br0[] br0VarArr = yvVar.a;
            ArrayList arrayList = new ArrayList(br0VarArr.length);
            for (br0 br0Var : br0VarArr) {
                arrayList.add(br0Var.f());
            }
            x30Var.h(arrayList);
        }
    }
}
