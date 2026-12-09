package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n67 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case u42.s /* 0 */:
                int q = j36.q(parcel);
                boolean z = false;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                while (parcel.dataPosition() < q) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        z = j36.k(parcel, readInt);
                    } else if (c == 2) {
                        z2 = j36.k(parcel, readInt);
                    } else if (c == 3) {
                        z3 = j36.k(parcel, readInt);
                    } else if (c == 4) {
                        z4 = j36.k(parcel, readInt);
                    } else if (c != 5) {
                        j36.p(parcel, readInt);
                    } else {
                        z5 = j36.k(parcel, readInt);
                    }
                }
                j36.i(parcel, q);
                return new m67(z, z2, z3, z4, z5);
            default:
                int q2 = j36.q(parcel);
                boolean z6 = false;
                String str = null;
                String str2 = null;
                ky6 ky6Var = null;
                String str3 = null;
                ey5 ey5Var = null;
                ey5 ey5Var2 = null;
                ey5 ey5Var3 = null;
                long j = 0;
                long j2 = 0;
                long j3 = 0;
                while (parcel.dataPosition() < q2) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            str = j36.f(parcel, readInt2);
                            break;
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            str2 = j36.f(parcel, readInt2);
                            break;
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            ky6Var = (ky6) j36.e(parcel, readInt2, ky6.CREATOR);
                            break;
                        case 5:
                            j = j36.n(parcel, readInt2);
                            break;
                        case 6:
                            z6 = j36.k(parcel, readInt2);
                            break;
                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                            str3 = j36.f(parcel, readInt2);
                            break;
                        case su3.BYTES_FIELD_NUMBER /* 8 */:
                            ey5Var = (ey5) j36.e(parcel, readInt2, ey5.CREATOR);
                            break;
                        case '\t':
                            j2 = j36.n(parcel, readInt2);
                            break;
                        case '\n':
                            ey5Var2 = (ey5) j36.e(parcel, readInt2, ey5.CREATOR);
                            break;
                        case 11:
                            j3 = j36.n(parcel, readInt2);
                            break;
                        case w17.c /* 12 */:
                            ey5Var3 = (ey5) j36.e(parcel, readInt2, ey5.CREATOR);
                            break;
                        default:
                            j36.p(parcel, readInt2);
                            break;
                    }
                }
                j36.i(parcel, q2);
                return new at5(str, str2, ky6Var, j, z6, str3, ey5Var, j2, ey5Var2, j3, ey5Var3);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case u42.s /* 0 */:
                return new m67[i];
            default:
                return new at5[i];
        }
    }
}
