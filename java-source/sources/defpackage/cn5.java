package defpackage;

import android.os.Parcel;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class cn5 implements k04 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ jh p;

    public /* synthetic */ cn5(en5 en5Var, jh jhVar, byte b) {
        this.o = b;
        this.p = jhVar;
    }

    @Override // defpackage.k04
    public final void accept(Object obj, Object obj2) {
        byte b = this.o;
        jh jhVar = this.p;
        ln5 ln5Var = (ln5) obj;
        ms4 ms4Var = (ms4) obj2;
        switch (b) {
            case u42.s /* 0 */:
                hn5 hn5Var = new hn5(ms4Var, (byte) 0);
                um5 um5Var = (um5) ln5Var.s();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(um5Var.f);
                int i = jm5.a;
                obtain.writeStrongBinder(hn5Var);
                jm5.c(obtain, jhVar);
                um5Var.a(obtain, 1);
                break;
            default:
                hn5 hn5Var2 = new hn5(ms4Var, (byte) 1);
                um5 um5Var2 = (um5) ln5Var.s();
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(um5Var2.f);
                int i2 = jm5.a;
                obtain2.writeStrongBinder(hn5Var2);
                jm5.c(obtain2, jhVar);
                obtain2.writeStrongBinder(null);
                um5Var2.a(obtain2, 2);
                break;
        }
    }
}
