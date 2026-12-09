package defpackage;

import android.os.Parcel;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nz6 extends yl5 {
    public final k32 M(jc3 jc3Var, String str, int i) {
        Parcel I = I();
        i06.b(I, jc3Var);
        I.writeString(str);
        I.writeInt(i);
        Parcel b = b(I, 2);
        k32 K = jc3.K(b.readStrongBinder());
        b.recycle();
        return K;
    }

    public final k32 N(jc3 jc3Var, String str, int i) {
        Parcel I = I();
        i06.b(I, jc3Var);
        I.writeString(str);
        I.writeInt(i);
        Parcel b = b(I, 4);
        k32 K = jc3.K(b.readStrongBinder());
        b.recycle();
        return K;
    }

    public final k32 O(jc3 jc3Var, String str, boolean z, long j) {
        Parcel I = I();
        i06.b(I, jc3Var);
        I.writeString(str);
        I.writeInt(z ? 1 : 0);
        I.writeLong(j);
        Parcel b = b(I, 7);
        k32 K = jc3.K(b.readStrongBinder());
        b.recycle();
        return K;
    }

    public final k32 P(jc3 jc3Var, String str, int i, jc3 jc3Var2) {
        Parcel I = I();
        i06.b(I, jc3Var);
        I.writeString(str);
        I.writeInt(i);
        i06.b(I, jc3Var2);
        Parcel b = b(I, 8);
        k32 K = jc3.K(b.readStrongBinder());
        b.recycle();
        return K;
    }
}
