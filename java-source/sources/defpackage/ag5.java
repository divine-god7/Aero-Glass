package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ag5 implements zq2 {
    public final /* synthetic */ me0 o;
    public final /* synthetic */ md p;
    public final /* synthetic */ ly3 q;
    public final /* synthetic */ ez3 r;

    public ag5(me0 me0Var, md mdVar, ly3 ly3Var, ez3 ez3Var) {
        this.o = me0Var;
        this.p = mdVar;
        this.q = ly3Var;
        this.r = ez3Var;
    }

    @Override // defpackage.zq2
    public final void l(br2 br2Var, qq2 qq2Var) {
        boolean z;
        w30 w30Var = null;
        switch (zf5.a[qq2Var.ordinal()]) {
            case 1:
                kp0.M(this.o, null, new t4((Object) this.r, (Object) this.q, (Object) br2Var, (Object) this, (ne0) null, (byte) 7), 1);
                return;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                md mdVar = this.p;
                if (mdVar != null) {
                    zd2 zd2Var = (zd2) mdVar.q;
                    synchronized (zd2Var.b) {
                        try {
                            synchronized (zd2Var.b) {
                                z = zd2Var.a;
                            }
                            if (!z) {
                                ArrayList arrayList = (ArrayList) zd2Var.c;
                                zd2Var.c = (ArrayList) zd2Var.d;
                                zd2Var.d = arrayList;
                                zd2Var.a = true;
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    ((ne0) arrayList.get(i)).h(t45.a);
                                }
                                arrayList.clear();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                ly3 ly3Var = this.q;
                synchronized (ly3Var.c) {
                    if (ly3Var.t) {
                        ly3Var.t = false;
                        w30Var = ly3Var.C();
                    }
                }
                if (w30Var != null) {
                    ((x30) w30Var).h(t45.a);
                    return;
                }
                return;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ly3 ly3Var2 = this.q;
                synchronized (ly3Var2.c) {
                    ly3Var2.t = true;
                }
                return;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                this.q.A();
                return;
            case 5:
            case 6:
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return;
            default:
                kp.r();
                return;
        }
    }
}
