package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class g67 extends yl5 implements i67 {
    public final e67 M(jc3 jc3Var, m67 m67Var) {
        e67 e67Var;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f);
        int i = k06.a;
        obtain.writeStrongBinder(jc3Var);
        obtain.writeInt(1);
        m67Var.writeToParcel(obtain, 0);
        Parcel J = J(obtain, 1);
        IBinder readStrongBinder = J.readStrongBinder();
        if (readStrongBinder == null) {
            e67Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            e67Var = queryLocalInterface instanceof e67 ? (e67) queryLocalInterface : new e67(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 2);
        }
        J.recycle();
        return e67Var;
    }
}
