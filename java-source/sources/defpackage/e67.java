package defpackage;

import android.os.Parcel;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class e67 extends yl5 {
    public final k67 M(jc3 jc3Var, z57 z57Var) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f);
        int i = k06.a;
        obtain.writeStrongBinder(jc3Var);
        obtain.writeInt(1);
        z57Var.writeToParcel(obtain, 0);
        Parcel J = J(obtain, 3);
        k67 createFromParcel = J.readInt() == 0 ? null : k67.CREATOR.createFromParcel(J);
        J.recycle();
        return createFromParcel;
    }
}
