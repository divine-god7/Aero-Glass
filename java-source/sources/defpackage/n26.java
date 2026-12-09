package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n26 extends yl5 implements s26 {
    public n26(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy", (byte) 3);
    }

    @Override // defpackage.s26
    public final int e() {
        Parcel c = c(I(), 2);
        int readInt = c.readInt();
        c.recycle();
        return readInt;
    }

    @Override // defpackage.s26
    public final void i(String str, String str2, Bundle bundle, long j) {
        Parcel I = I();
        I.writeString(str);
        I.writeString(str2);
        gz5.b(I, bundle);
        I.writeLong(j);
        K(I, 1);
    }
}
