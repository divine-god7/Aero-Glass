package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ot6 extends dz5 {
    public final /* synthetic */ byte d = 0;
    public final Object e;

    public ot6(ms4 ms4Var) {
        super("com.google.android.gms.phenotype.internal.IPhenotypeCallbacks");
        this.e = ms4Var;
    }

    @Override // defpackage.dz5
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        switch (this.d) {
            case u42.s /* 0 */:
                if (i == 2) {
                    Status status = (Status) gz5.a(parcel, Status.CREATOR);
                    byte[] createByteArray = parcel.createByteArray();
                    gz5.d(parcel);
                    ms4 ms4Var = (ms4) this.e;
                    if (status.o <= 0) {
                        try {
                            wr5 wr5Var = wr5.a;
                            int i2 = dr5.a;
                            bh6.a(status, r07.v(createByteArray, wr5.b), ms4Var);
                        } catch (rs5 e) {
                            ms4Var.a(e);
                        }
                    } else {
                        bh6.a(status, null, ms4Var);
                    }
                    break;
                }
                break;
            case 1:
                ms4 ms4Var2 = (ms4) this.e;
                switch (i) {
                    case 1:
                        Status status2 = (Status) gz5.a(parcel, Status.CREATOR);
                        gz5.d(parcel);
                        bh6.a(status2, null, ms4Var2);
                        break;
                    case su3.FLOAT_FIELD_NUMBER /* 2 */:
                        Status status3 = (Status) gz5.a(parcel, Status.CREATOR);
                        gz5.d(parcel);
                        bh6.a(status3, null, ms4Var2);
                        break;
                    case su3.INTEGER_FIELD_NUMBER /* 3 */:
                        Status status4 = (Status) gz5.a(parcel, Status.CREATOR);
                        gz5.d(parcel);
                        bh6.a(status4, null, ms4Var2);
                        break;
                    case su3.LONG_FIELD_NUMBER /* 4 */:
                        Status status5 = (Status) gz5.a(parcel, Status.CREATOR);
                        qr6 qr6Var = (qr6) gz5.a(parcel, qr6.CREATOR);
                        gz5.d(parcel);
                        bh6.a(status5, qr6Var, ms4Var2);
                        break;
                    case 5:
                        Status status6 = (Status) gz5.a(parcel, Status.CREATOR);
                        gz5.d(parcel);
                        bh6.a(status6, null, ms4Var2);
                        break;
                    case 6:
                        Status status7 = (Status) gz5.a(parcel, Status.CREATOR);
                        ds6 ds6Var = (ds6) gz5.a(parcel, ds6.CREATOR);
                        gz5.d(parcel);
                        bh6.a(status7, ds6Var, ms4Var2);
                        break;
                    case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                        Status status8 = (Status) gz5.a(parcel, Status.CREATOR);
                        xr6 xr6Var = (xr6) gz5.a(parcel, xr6.CREATOR);
                        gz5.d(parcel);
                        bh6.a(status8, xr6Var, ms4Var2);
                        break;
                    case su3.BYTES_FIELD_NUMBER /* 8 */:
                        Status status9 = (Status) gz5.a(parcel, Status.CREATOR);
                        gz5.d(parcel);
                        bh6.a(status9, null, ms4Var2);
                        break;
                    case 9:
                        Status status10 = (Status) gz5.a(parcel, Status.CREATOR);
                        ls6 ls6Var = (ls6) gz5.a(parcel, ls6.CREATOR);
                        gz5.d(parcel);
                        bh6.a(status10, ls6Var, ms4Var2);
                        break;
                    case 10:
                        Status status11 = (Status) gz5.a(parcel, Status.CREATOR);
                        qr6 qr6Var2 = (qr6) gz5.a(parcel, qr6.CREATOR);
                        gz5.d(parcel);
                        bh6.a(status11, qr6Var2, ms4Var2);
                        break;
                    case 11:
                        Status status12 = (Status) gz5.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        gz5.d(parcel);
                        bh6.a(status12, null, ms4Var2);
                        break;
                    case w17.c /* 12 */:
                        Status status13 = (Status) gz5.a(parcel, Status.CREATOR);
                        gz5.d(parcel);
                        bh6.a(status13, null, ms4Var2);
                        break;
                    case 13:
                        Status status14 = (Status) gz5.a(parcel, Status.CREATOR);
                        ys6 ys6Var = (ys6) gz5.a(parcel, ys6.CREATOR);
                        gz5.d(parcel);
                        bh6.a(status14, ys6Var, ms4Var2);
                        break;
                    case 14:
                        Status status15 = (Status) gz5.a(parcel, Status.CREATOR);
                        gz5.d(parcel);
                        bh6.a(status15, null, ms4Var2);
                        break;
                    case ho4.e /* 15 */:
                        Status status16 = (Status) gz5.a(parcel, Status.CREATOR);
                        gz5.d(parcel);
                        bh6.a(status16, null, ms4Var2);
                        break;
                    case 16:
                        Status status17 = (Status) gz5.a(parcel, Status.CREATOR);
                        long readLong = parcel.readLong();
                        gz5.d(parcel);
                        bh6.a(status17, Long.valueOf(readLong), ms4Var2);
                        break;
                }
                break;
            default:
                if (i == 2) {
                    byte[] createByteArray2 = parcel.createByteArray();
                    gz5.d(parcel);
                    qh6 qh6Var = new qh6(this, createByteArray2);
                    w73 w73Var = (w73) this.e;
                    ((ru1) w73Var.c).execute(new m30((Object) w73Var, (Object) qh6Var, (byte) 5));
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ot6(ju6 ju6Var, w73 w73Var) {
        super("com.google.android.gms.phenotype.internal.IFlagUpdateListener");
        this.e = w73Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ot6(ju6 ju6Var, ms4 ms4Var) {
        super("com.google.android.gms.phenotype.internal.IGetStorageInfoCallbacks");
        this.e = ms4Var;
    }
}
