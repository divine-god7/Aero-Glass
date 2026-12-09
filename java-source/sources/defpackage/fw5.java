package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fw5 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ fw5(byte b) {
        this.a = b;
    }

    public static void a(pi1 pi1Var, Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        int i2 = pi1Var.o;
        m36.m(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = pi1Var.p;
        m36.m(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = pi1Var.q;
        m36.m(parcel, 3, 4);
        parcel.writeInt(i4);
        m36.j(parcel, 4, pi1Var.r);
        m36.f(parcel, 5, pi1Var.s);
        m36.k(parcel, 6, pi1Var.t, i);
        m36.c(parcel, 7, pi1Var.u);
        m36.i(parcel, 8, pi1Var.v, i);
        m36.k(parcel, 10, pi1Var.w, i);
        m36.k(parcel, 11, pi1Var.x, i);
        boolean z = pi1Var.y;
        m36.m(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = pi1Var.z;
        m36.m(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = pi1Var.A;
        m36.m(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        m36.j(parcel, 15, pi1Var.B);
        m36.o(parcel, n);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Bundle bundle = null;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        String str = null;
        byte[] bArr = null;
        Bundle bundle2 = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Bundle bundle3 = null;
        switch (this.a) {
            case u42.s /* 0 */:
                int q = j36.q(parcel);
                while (parcel.dataPosition() < q) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        j36.p(parcel, readInt);
                    } else {
                        bundle = j36.a(parcel, readInt);
                    }
                }
                j36.i(parcel, q);
                return new dw5(bundle);
            case 1:
                int q2 = j36.q(parcel);
                long j = 0;
                String str5 = null;
                String str6 = null;
                int i = 0;
                while (parcel.dataPosition() < q2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        str5 = j36.f(parcel, readInt2);
                    } else if (c == 3) {
                        str6 = j36.f(parcel, readInt2);
                    } else if (c == 4) {
                        i = j36.m(parcel, readInt2);
                    } else if (c != 5) {
                        j36.p(parcel, readInt2);
                    } else {
                        j = j36.n(parcel, readInt2);
                    }
                }
                j36.i(parcel, q2);
                return new vw5(i, j, str5, str6);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                int q3 = j36.q(parcel);
                while (parcel.dataPosition() < q3) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 2) {
                        j36.p(parcel, readInt3);
                    } else {
                        bundle3 = j36.a(parcel, readInt3);
                    }
                }
                j36.i(parcel, q3);
                return new rx5(bundle3);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new pn5((PendingIntent) parcel.readParcelable(z24.class.getClassLoader()), parcel.readInt() != 0);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                int q4 = j36.q(parcel);
                long j2 = -1;
                String str7 = null;
                int i2 = 0;
                boolean z = false;
                while (parcel.dataPosition() < q4) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 1) {
                        str7 = j36.f(parcel, readInt4);
                    } else if (c2 == 2) {
                        i2 = j36.m(parcel, readInt4);
                    } else if (c2 == 3) {
                        j2 = j36.n(parcel, readInt4);
                    } else if (c2 != 4) {
                        j36.p(parcel, readInt4);
                    } else {
                        z = j36.k(parcel, readInt4);
                    }
                }
                j36.i(parcel, q4);
                return new j61(str7, i2, j2, z);
            case 5:
                int q5 = j36.q(parcel);
                long j3 = 0;
                long j4 = 0;
                String str8 = null;
                rx5 rx5Var = null;
                String str9 = null;
                while (parcel.dataPosition() < q5) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        str8 = j36.f(parcel, readInt5);
                    } else if (c3 == 3) {
                        rx5Var = (rx5) j36.e(parcel, readInt5, rx5.CREATOR);
                    } else if (c3 == 4) {
                        str9 = j36.f(parcel, readInt5);
                    } else if (c3 == 5) {
                        j3 = j36.n(parcel, readInt5);
                    } else if (c3 != 6) {
                        j36.p(parcel, readInt5);
                    } else {
                        j4 = j36.n(parcel, readInt5);
                    }
                }
                j36.i(parcel, q5);
                return new ey5(str8, rx5Var, str9, j3, j4);
            case 6:
                int q6 = j36.q(parcel);
                int i3 = 0;
                while (parcel.dataPosition() < q6) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 1) {
                        i3 = j36.m(parcel, readInt6);
                    } else if (c4 != 2) {
                        j36.p(parcel, readInt6);
                    } else {
                        str4 = j36.f(parcel, readInt6);
                    }
                }
                j36.i(parcel, q6);
                return new Scope(i3, str4);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                int q7 = j36.q(parcel);
                long j5 = 0;
                long j6 = 0;
                Bundle bundle4 = null;
                String str10 = null;
                boolean z2 = false;
                while (parcel.dataPosition() < q7) {
                    int readInt7 = parcel.readInt();
                    char c5 = (char) readInt7;
                    if (c5 == 1) {
                        j5 = j36.n(parcel, readInt7);
                    } else if (c5 == 2) {
                        j6 = j36.n(parcel, readInt7);
                    } else if (c5 == 3) {
                        z2 = j36.k(parcel, readInt7);
                    } else if (c5 == 7) {
                        bundle4 = j36.a(parcel, readInt7);
                    } else if (c5 != '\b') {
                        j36.p(parcel, readInt7);
                    } else {
                        str10 = j36.f(parcel, readInt7);
                    }
                }
                j36.i(parcel, q7);
                return new n36(j5, j6, z2, bundle4, str10);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                int q8 = j36.q(parcel);
                Intent intent = null;
                int i4 = 0;
                while (parcel.dataPosition() < q8) {
                    int readInt8 = parcel.readInt();
                    char c6 = (char) readInt8;
                    if (c6 == 1) {
                        i4 = j36.m(parcel, readInt8);
                    } else if (c6 == 2) {
                        str3 = j36.f(parcel, readInt8);
                    } else if (c6 != 3) {
                        j36.p(parcel, readInt8);
                    } else {
                        intent = (Intent) j36.e(parcel, readInt8, Intent.CREATOR);
                    }
                }
                j36.i(parcel, q8);
                return new s36(i4, str3, intent);
            case 9:
                int q9 = j36.q(parcel);
                PendingIntent pendingIntent = null;
                ed0 ed0Var = null;
                int i5 = 0;
                while (parcel.dataPosition() < q9) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        i5 = j36.m(parcel, readInt9);
                    } else if (c7 == 2) {
                        str2 = j36.f(parcel, readInt9);
                    } else if (c7 == 3) {
                        pendingIntent = (PendingIntent) j36.e(parcel, readInt9, PendingIntent.CREATOR);
                    } else if (c7 != 4) {
                        j36.p(parcel, readInt9);
                    } else {
                        ed0Var = (ed0) j36.e(parcel, readInt9, ed0.CREATOR);
                    }
                }
                j36.i(parcel, q9);
                return new Status(i5, str2, pendingIntent, ed0Var);
            case 10:
                int q10 = j36.q(parcel);
                j61[] j61VarArr = null;
                fd0 fd0Var = null;
                int i6 = 0;
                while (parcel.dataPosition() < q10) {
                    int readInt10 = parcel.readInt();
                    char c8 = (char) readInt10;
                    if (c8 == 1) {
                        bundle2 = j36.a(parcel, readInt10);
                    } else if (c8 == 2) {
                        j61VarArr = (j61[]) j36.g(parcel, readInt10, j61.CREATOR);
                    } else if (c8 == 3) {
                        i6 = j36.m(parcel, readInt10);
                    } else if (c8 != 4) {
                        j36.p(parcel, readInt10);
                    } else {
                        fd0Var = (fd0) j36.e(parcel, readInt10, fd0.CREATOR);
                    }
                }
                j36.i(parcel, q10);
                ok6 ok6Var = new ok6();
                ok6Var.o = bundle2;
                ok6Var.p = j61VarArr;
                ok6Var.q = i6;
                ok6Var.r = fd0Var;
                return ok6Var;
            case 11:
                int q11 = j36.q(parcel);
                l44 l44Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                boolean z3 = false;
                boolean z4 = false;
                int i7 = 0;
                while (parcel.dataPosition() < q11) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 1:
                            l44Var = (l44) j36.e(parcel, readInt11, l44.CREATOR);
                            break;
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            z3 = j36.k(parcel, readInt11);
                            break;
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            z4 = j36.k(parcel, readInt11);
                            break;
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            iArr = j36.d(parcel, readInt11);
                            break;
                        case 5:
                            i7 = j36.m(parcel, readInt11);
                            break;
                        case 6:
                            iArr2 = j36.d(parcel, readInt11);
                            break;
                        default:
                            j36.p(parcel, readInt11);
                            break;
                    }
                }
                j36.i(parcel, q11);
                return new fd0(l44Var, z3, z4, iArr, i7, iArr2);
            case w17.c /* 12 */:
                int q12 = j36.q(parcel);
                ls6[] ls6VarArr = null;
                String[] strArr = null;
                int i8 = 0;
                while (parcel.dataPosition() < q12) {
                    int readInt12 = parcel.readInt();
                    char c9 = (char) readInt12;
                    if (c9 == 2) {
                        i8 = j36.m(parcel, readInt12);
                    } else if (c9 == 3) {
                        ls6VarArr = (ls6[]) j36.g(parcel, readInt12, ls6.CREATOR);
                    } else if (c9 != 4) {
                        j36.p(parcel, readInt12);
                    } else {
                        int o = j36.o(parcel, readInt12);
                        int dataPosition = parcel.dataPosition();
                        if (o == 0) {
                            strArr = null;
                        } else {
                            String[] createStringArray = parcel.createStringArray();
                            parcel.setDataPosition(dataPosition + o);
                            strArr = createStringArray;
                        }
                    }
                }
                j36.i(parcel, q12);
                return new jr6(i8, ls6VarArr, strArr);
            case 13:
                int q13 = j36.q(parcel);
                long j7 = 0;
                String str11 = null;
                String str12 = null;
                jr6[] jr6VarArr = null;
                byte[] bArr2 = null;
                boolean z5 = false;
                while (parcel.dataPosition() < q13) {
                    int readInt13 = parcel.readInt();
                    switch ((char) readInt13) {
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            str11 = j36.f(parcel, readInt13);
                            break;
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            str12 = j36.f(parcel, readInt13);
                            break;
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            jr6VarArr = (jr6[]) j36.g(parcel, readInt13, jr6.CREATOR);
                            break;
                        case 5:
                            z5 = j36.k(parcel, readInt13);
                            break;
                        case 6:
                            bArr2 = j36.b(parcel, readInt13);
                            break;
                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                            j7 = j36.n(parcel, readInt13);
                            break;
                        default:
                            j36.p(parcel, readInt13);
                            break;
                    }
                }
                j36.i(parcel, q13);
                return new qr6(str11, str12, jr6VarArr, z5, bArr2, j7);
            case 14:
                int q14 = j36.q(parcel);
                while (parcel.dataPosition() < q14) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 2) {
                        j36.p(parcel, readInt14);
                    } else {
                        bArr = j36.b(parcel, readInt14);
                    }
                }
                j36.i(parcel, q14);
                return new xr6(bArr);
            case ho4.e /* 15 */:
                int q15 = j36.q(parcel);
                String str13 = null;
                byte[] bArr3 = null;
                byte[][] bArr4 = null;
                byte[][] bArr5 = null;
                byte[][] bArr6 = null;
                byte[][] bArr7 = null;
                int[] iArr3 = null;
                byte[][] bArr8 = null;
                int[] iArr4 = null;
                byte[][] bArr9 = null;
                while (parcel.dataPosition() < q15) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            str13 = j36.f(parcel, readInt15);
                            break;
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            bArr3 = j36.b(parcel, readInt15);
                            break;
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            bArr4 = j36.c(parcel, readInt15);
                            break;
                        case 5:
                            bArr5 = j36.c(parcel, readInt15);
                            break;
                        case 6:
                            bArr6 = j36.c(parcel, readInt15);
                            break;
                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                            bArr7 = j36.c(parcel, readInt15);
                            break;
                        case su3.BYTES_FIELD_NUMBER /* 8 */:
                            iArr3 = j36.d(parcel, readInt15);
                            break;
                        case '\t':
                            bArr8 = j36.c(parcel, readInt15);
                            break;
                        case '\n':
                            iArr4 = j36.d(parcel, readInt15);
                            break;
                        case 11:
                            bArr9 = j36.c(parcel, readInt15);
                            break;
                        default:
                            j36.p(parcel, readInt15);
                            break;
                    }
                }
                j36.i(parcel, q15);
                return new ds6(str13, bArr3, bArr4, bArr5, bArr6, bArr7, iArr3, bArr8, iArr4, bArr9);
            case 16:
                int q16 = j36.q(parcel);
                double d = 0.0d;
                long j8 = 0;
                String str14 = null;
                String str15 = null;
                byte[] bArr10 = null;
                boolean z6 = false;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                while (parcel.dataPosition() < q16) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            str14 = j36.f(parcel, readInt16);
                            break;
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            j8 = j36.n(parcel, readInt16);
                            break;
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            z6 = j36.k(parcel, readInt16);
                            break;
                        case 5:
                            j36.r(parcel, readInt16, 8);
                            d = parcel.readDouble();
                            break;
                        case 6:
                            str15 = j36.f(parcel, readInt16);
                            break;
                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                            bArr10 = j36.b(parcel, readInt16);
                            break;
                        case su3.BYTES_FIELD_NUMBER /* 8 */:
                            i9 = j36.m(parcel, readInt16);
                            break;
                        case '\t':
                            i10 = j36.m(parcel, readInt16);
                            break;
                        case '\n':
                            i11 = j36.m(parcel, readInt16);
                            break;
                        default:
                            j36.p(parcel, readInt16);
                            break;
                    }
                }
                j36.i(parcel, q16);
                return new ls6(str14, j8, z6, d, str15, bArr10, i9, i10, i11);
            case 17:
                int q17 = j36.q(parcel);
                String str16 = null;
                ls6 ls6Var = null;
                boolean z7 = false;
                while (parcel.dataPosition() < q17) {
                    int readInt17 = parcel.readInt();
                    char c10 = (char) readInt17;
                    if (c10 == 2) {
                        str = j36.f(parcel, readInt17);
                    } else if (c10 == 3) {
                        str16 = j36.f(parcel, readInt17);
                    } else if (c10 == 4) {
                        ls6Var = (ls6) j36.e(parcel, readInt17, ls6.CREATOR);
                    } else if (c10 != 5) {
                        j36.p(parcel, readInt17);
                    } else {
                        z7 = j36.k(parcel, readInt17);
                    }
                }
                j36.i(parcel, q17);
                return new rs6(str, str16, ls6Var, z7);
            case 18:
                int q18 = j36.q(parcel);
                while (parcel.dataPosition() < q18) {
                    int readInt18 = parcel.readInt();
                    if (((char) readInt18) != 2) {
                        j36.p(parcel, readInt18);
                    } else {
                        arrayList2 = j36.h(parcel, readInt18, rs6.CREATOR);
                    }
                }
                j36.i(parcel, q18);
                return new ys6(arrayList2);
            case 19:
                int q19 = j36.q(parcel);
                int i12 = 0;
                int i13 = 0;
                while (parcel.dataPosition() < q19) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        i13 = j36.m(parcel, readInt19);
                    } else if (c11 != 2) {
                        j36.p(parcel, readInt19);
                    } else {
                        i12 = j36.m(parcel, readInt19);
                    }
                }
                j36.i(parcel, q19);
                return new bt6(i13, i12);
            case 20:
                int q20 = j36.q(parcel);
                Bundle bundle5 = new Bundle();
                Scope[] scopeArr = pi1.C;
                j61[] j61VarArr2 = pi1.D;
                j61[] j61VarArr3 = j61VarArr2;
                String str17 = null;
                IBinder iBinder = null;
                Account account = null;
                String str18 = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z8 = false;
                int i17 = 0;
                boolean z9 = false;
                while (parcel.dataPosition() < q20) {
                    int readInt20 = parcel.readInt();
                    switch ((char) readInt20) {
                        case 1:
                            i14 = j36.m(parcel, readInt20);
                            break;
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            i15 = j36.m(parcel, readInt20);
                            break;
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            i16 = j36.m(parcel, readInt20);
                            break;
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            str17 = j36.f(parcel, readInt20);
                            break;
                        case 5:
                            iBinder = j36.l(parcel, readInt20);
                            break;
                        case 6:
                            scopeArr = (Scope[]) j36.g(parcel, readInt20, Scope.CREATOR);
                            break;
                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                            bundle5 = j36.a(parcel, readInt20);
                            break;
                        case su3.BYTES_FIELD_NUMBER /* 8 */:
                            account = (Account) j36.e(parcel, readInt20, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            j36.p(parcel, readInt20);
                            break;
                        case '\n':
                            j61VarArr2 = (j61[]) j36.g(parcel, readInt20, j61.CREATOR);
                            break;
                        case 11:
                            j61VarArr3 = (j61[]) j36.g(parcel, readInt20, j61.CREATOR);
                            break;
                        case w17.c /* 12 */:
                            z8 = j36.k(parcel, readInt20);
                            break;
                        case '\r':
                            i17 = j36.m(parcel, readInt20);
                            break;
                        case 14:
                            z9 = j36.k(parcel, readInt20);
                            break;
                        case ho4.e /* 15 */:
                            str18 = j36.f(parcel, readInt20);
                            break;
                    }
                }
                j36.i(parcel, q20);
                return new pi1(i14, i15, i16, str17, iBinder, scopeArr, bundle5, account, j61VarArr2, j61VarArr3, z8, i17, z9, str18);
            case 21:
                int q21 = j36.q(parcel);
                long j9 = 0;
                long j10 = 0;
                byte[] bArr11 = null;
                String str19 = null;
                Bundle bundle6 = null;
                String str20 = null;
                int i18 = 0;
                while (parcel.dataPosition() < q21) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 1:
                            j9 = j36.n(parcel, readInt21);
                            break;
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            bArr11 = j36.b(parcel, readInt21);
                            break;
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            str19 = j36.f(parcel, readInt21);
                            break;
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            bundle6 = j36.a(parcel, readInt21);
                            break;
                        case 5:
                            i18 = j36.m(parcel, readInt21);
                            break;
                        case 6:
                            j10 = j36.n(parcel, readInt21);
                            break;
                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                            str20 = j36.f(parcel, readInt21);
                            break;
                        default:
                            j36.p(parcel, readInt21);
                            break;
                    }
                }
                j36.i(parcel, q21);
                return new kw6(j9, bArr11, str19, bundle6, i18, j10, str20);
            case 22:
                int q22 = j36.q(parcel);
                while (true) {
                    ArrayList arrayList3 = null;
                    while (parcel.dataPosition() < q22) {
                        int readInt22 = parcel.readInt();
                        if (((char) readInt22) != 1) {
                            j36.p(parcel, readInt22);
                        } else {
                            int o2 = j36.o(parcel, readInt22);
                            int dataPosition2 = parcel.dataPosition();
                            if (o2 == 0) {
                                break;
                            }
                            ArrayList arrayList4 = new ArrayList();
                            int readInt23 = parcel.readInt();
                            for (int i19 = 0; i19 < readInt23; i19++) {
                                arrayList4.add(Integer.valueOf(parcel.readInt()));
                            }
                            parcel.setDataPosition(dataPosition2 + o2);
                            arrayList3 = arrayList4;
                        }
                    }
                    j36.i(parcel, q22);
                    return new nw6(arrayList3);
                    break;
                }
            case 23:
                int q23 = j36.q(parcel);
                while (parcel.dataPosition() < q23) {
                    int readInt24 = parcel.readInt();
                    if (((char) readInt24) != 1) {
                        j36.p(parcel, readInt24);
                    } else {
                        arrayList = j36.h(parcel, readInt24, kw6.CREATOR);
                    }
                }
                j36.i(parcel, q23);
                return new qw6(arrayList);
            case 24:
                int q24 = j36.q(parcel);
                long j11 = 0;
                String str21 = null;
                Long l = null;
                Float f = null;
                String str22 = null;
                String str23 = null;
                Double d2 = null;
                int i20 = 0;
                while (parcel.dataPosition() < q24) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            i20 = j36.m(parcel, readInt25);
                            break;
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            str21 = j36.f(parcel, readInt25);
                            break;
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            j11 = j36.n(parcel, readInt25);
                            break;
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            int o3 = j36.o(parcel, readInt25);
                            if (o3 == 0) {
                                l = null;
                                break;
                            } else {
                                j36.s(parcel, o3, 8);
                                l = Long.valueOf(parcel.readLong());
                                break;
                            }
                        case 5:
                            int o4 = j36.o(parcel, readInt25);
                            if (o4 == 0) {
                                f = null;
                                break;
                            } else {
                                j36.s(parcel, o4, 4);
                                f = Float.valueOf(parcel.readFloat());
                                break;
                            }
                        case 6:
                            str22 = j36.f(parcel, readInt25);
                            break;
                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                            str23 = j36.f(parcel, readInt25);
                            break;
                        case su3.BYTES_FIELD_NUMBER /* 8 */:
                            int o5 = j36.o(parcel, readInt25);
                            if (o5 == 0) {
                                d2 = null;
                                break;
                            } else {
                                j36.s(parcel, o5, 8);
                                d2 = Double.valueOf(parcel.readDouble());
                                break;
                            }
                        default:
                            j36.p(parcel, readInt25);
                            break;
                    }
                }
                j36.i(parcel, q24);
                return new ky6(i20, str21, j11, l, f, str22, str23, d2);
            case 25:
                int q25 = j36.q(parcel);
                long j12 = -1;
                String str24 = null;
                boolean z10 = false;
                int i21 = 0;
                int i22 = 0;
                while (parcel.dataPosition() < q25) {
                    int readInt26 = parcel.readInt();
                    char c12 = (char) readInt26;
                    if (c12 == 1) {
                        z10 = j36.k(parcel, readInt26);
                    } else if (c12 == 2) {
                        str24 = j36.f(parcel, readInt26);
                    } else if (c12 == 3) {
                        i21 = j36.m(parcel, readInt26);
                    } else if (c12 == 4) {
                        i22 = j36.m(parcel, readInt26);
                    } else if (c12 != 5) {
                        j36.p(parcel, readInt26);
                    } else {
                        j12 = j36.n(parcel, readInt26);
                    }
                }
                j36.i(parcel, q25);
                return new x27(z10, str24, i21, i22, j12);
            case 26:
                int q26 = j36.q(parcel);
                String str25 = "";
                String str26 = str25;
                String str27 = str26;
                String str28 = str27;
                int i23 = 100;
                long j13 = -2147483648L;
                long j14 = 0;
                long j15 = 0;
                long j16 = 0;
                long j17 = 0;
                long j18 = 0;
                long j19 = 0;
                long j20 = 0;
                long j21 = 0;
                long j22 = 0;
                long j23 = 0;
                boolean z11 = true;
                boolean z12 = true;
                String str29 = null;
                String str30 = null;
                String str31 = null;
                String str32 = null;
                String str33 = null;
                String str34 = null;
                Boolean bool = null;
                ArrayList<String> arrayList5 = null;
                String str35 = null;
                String str36 = null;
                boolean z13 = false;
                int i24 = 0;
                boolean z14 = false;
                boolean z15 = false;
                int i25 = 0;
                int i26 = 0;
                boolean z16 = false;
                while (parcel.dataPosition() < q26) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            str29 = j36.f(parcel, readInt27);
                            break;
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            str30 = j36.f(parcel, readInt27);
                            break;
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            str31 = j36.f(parcel, readInt27);
                            break;
                        case 5:
                            str32 = j36.f(parcel, readInt27);
                            break;
                        case 6:
                            j14 = j36.n(parcel, readInt27);
                            break;
                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                            j15 = j36.n(parcel, readInt27);
                            break;
                        case su3.BYTES_FIELD_NUMBER /* 8 */:
                            str33 = j36.f(parcel, readInt27);
                            break;
                        case '\t':
                            z11 = j36.k(parcel, readInt27);
                            break;
                        case '\n':
                            z13 = j36.k(parcel, readInt27);
                            break;
                        case 11:
                            j13 = j36.n(parcel, readInt27);
                            break;
                        case w17.c /* 12 */:
                            str34 = j36.f(parcel, readInt27);
                            break;
                        case '\r':
                        case 17:
                        case 19:
                        case 20:
                        case 24:
                        case '!':
                        default:
                            j36.p(parcel, readInt27);
                            break;
                        case 14:
                            j16 = j36.n(parcel, readInt27);
                            break;
                        case ho4.e /* 15 */:
                            i24 = j36.m(parcel, readInt27);
                            break;
                        case 16:
                            z12 = j36.k(parcel, readInt27);
                            break;
                        case 18:
                            z14 = j36.k(parcel, readInt27);
                            break;
                        case 21:
                            int o6 = j36.o(parcel, readInt27);
                            if (o6 == 0) {
                                bool = null;
                                break;
                            } else {
                                j36.s(parcel, o6, 4);
                                bool = Boolean.valueOf(parcel.readInt() != 0);
                                break;
                            }
                        case 22:
                            j17 = j36.n(parcel, readInt27);
                            break;
                        case 23:
                            int o7 = j36.o(parcel, readInt27);
                            int dataPosition3 = parcel.dataPosition();
                            if (o7 == 0) {
                                arrayList5 = null;
                                break;
                            } else {
                                ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                                parcel.setDataPosition(dataPosition3 + o7);
                                arrayList5 = createStringArrayList;
                                break;
                            }
                        case 25:
                            str25 = j36.f(parcel, readInt27);
                            break;
                        case 26:
                            str26 = j36.f(parcel, readInt27);
                            break;
                        case 27:
                            str35 = j36.f(parcel, readInt27);
                            break;
                        case 28:
                            z15 = j36.k(parcel, readInt27);
                            break;
                        case 29:
                            j18 = j36.n(parcel, readInt27);
                            break;
                        case 30:
                            i23 = j36.m(parcel, readInt27);
                            break;
                        case 31:
                            str27 = j36.f(parcel, readInt27);
                            break;
                        case ' ':
                            i25 = j36.m(parcel, readInt27);
                            break;
                        case '\"':
                            j19 = j36.n(parcel, readInt27);
                            break;
                        case '#':
                            str36 = j36.f(parcel, readInt27);
                            break;
                        case '$':
                            str28 = j36.f(parcel, readInt27);
                            break;
                        case '%':
                            j20 = j36.n(parcel, readInt27);
                            break;
                        case '&':
                            i26 = j36.m(parcel, readInt27);
                            break;
                        case '\'':
                            j21 = j36.n(parcel, readInt27);
                            break;
                        case '(':
                            j22 = j36.n(parcel, readInt27);
                            break;
                        case ')':
                            z16 = j36.k(parcel, readInt27);
                            break;
                        case '*':
                            j23 = j36.n(parcel, readInt27);
                            break;
                    }
                }
                j36.i(parcel, q26);
                return new k57(str29, str30, str31, str32, j14, j15, str33, z11, z13, j13, str34, j16, i24, z12, z14, bool, j17, arrayList5, str25, str26, str35, z15, j18, i23, str27, i25, j19, str36, str28, j20, i26, j21, j22, z16, j23);
            case 27:
                int q27 = j36.q(parcel);
                long j24 = 0;
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                int i30 = 0;
                while (parcel.dataPosition() < q27) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 1) {
                        i27 = j36.m(parcel, readInt28);
                    } else if (c13 == 2) {
                        i28 = j36.m(parcel, readInt28);
                    } else if (c13 == 3) {
                        i29 = j36.m(parcel, readInt28);
                    } else if (c13 == 4) {
                        i30 = j36.m(parcel, readInt28);
                    } else if (c13 != 5) {
                        j36.p(parcel, readInt28);
                    } else {
                        j24 = j36.n(parcel, readInt28);
                    }
                }
                j36.i(parcel, q27);
                return new z57(i27, i28, i29, i30, j24);
            case 28:
                int q28 = j36.q(parcel);
                float[] fArr = null;
                Bitmap bitmap = null;
                int i31 = 0;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                int i35 = 0;
                while (parcel.dataPosition() < q28) {
                    int readInt29 = parcel.readInt();
                    switch ((char) readInt29) {
                        case 1:
                            int o8 = j36.o(parcel, readInt29);
                            int dataPosition4 = parcel.dataPosition();
                            if (o8 == 0) {
                                fArr = null;
                                break;
                            } else {
                                float[] createFloatArray = parcel.createFloatArray();
                                parcel.setDataPosition(dataPosition4 + o8);
                                fArr = createFloatArray;
                                break;
                            }
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            bitmap = (Bitmap) j36.e(parcel, readInt29, Bitmap.CREATOR);
                            break;
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            i31 = j36.m(parcel, readInt29);
                            break;
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            i32 = j36.m(parcel, readInt29);
                            break;
                        case 5:
                            i33 = j36.m(parcel, readInt29);
                            break;
                        case 6:
                            i34 = j36.m(parcel, readInt29);
                            break;
                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                            i35 = j36.m(parcel, readInt29);
                            break;
                        default:
                            j36.p(parcel, readInt29);
                            break;
                    }
                }
                j36.i(parcel, q28);
                return new j67(fArr, bitmap, i31, i32, i33, i34, i35);
            default:
                int q29 = j36.q(parcel);
                ArrayList arrayList6 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < q29) {
                    int readInt30 = parcel.readInt();
                    char c14 = (char) readInt30;
                    if (c14 == 1) {
                        arrayList6 = j36.h(parcel, readInt30, j67.CREATOR);
                    } else if (c14 == 2) {
                        int o9 = j36.o(parcel, readInt30);
                        int dataPosition5 = parcel.dataPosition();
                        if (o9 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition5 + o9);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c14 == 3) {
                        bitmap2 = (Bitmap) j36.e(parcel, readInt30, Bitmap.CREATOR);
                    } else if (c14 != 4) {
                        j36.p(parcel, readInt30);
                    } else {
                        int o10 = j36.o(parcel, readInt30);
                        int dataPosition6 = parcel.dataPosition();
                        if (o10 == 0) {
                            arrayList7 = null;
                        } else {
                            ArrayList arrayList8 = new ArrayList();
                            int readInt31 = parcel.readInt();
                            for (int i36 = 0; i36 < readInt31; i36++) {
                                arrayList8.add(Float.valueOf(parcel.readFloat()));
                            }
                            parcel.setDataPosition(dataPosition6 + o10);
                            arrayList7 = arrayList8;
                        }
                    }
                }
                j36.i(parcel, q29);
                return new k67(arrayList6, fArr2, bitmap2, arrayList7);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case u42.s /* 0 */:
                return new dw5[i];
            case 1:
                return new vw5[i];
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new rx5[i];
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new z24[i];
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new j61[i];
            case 5:
                return new ey5[i];
            case 6:
                return new Scope[i];
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new n36[i];
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return new s36[i];
            case 9:
                return new Status[i];
            case 10:
                return new ok6[i];
            case 11:
                return new fd0[i];
            case w17.c /* 12 */:
                return new jr6[i];
            case 13:
                return new qr6[i];
            case 14:
                return new xr6[i];
            case ho4.e /* 15 */:
                return new ds6[i];
            case 16:
                return new ls6[i];
            case 17:
                return new rs6[i];
            case 18:
                return new ys6[i];
            case 19:
                return new bt6[i];
            case 20:
                return new pi1[i];
            case 21:
                return new kw6[i];
            case 22:
                return new nw6[i];
            case 23:
                return new qw6[i];
            case 24:
                return new ky6[i];
            case 25:
                return new x27[i];
            case 26:
                return new k57[i];
            case 27:
                return new z57[i];
            case 28:
                return new j67[i];
            default:
                return new k67[i];
        }
    }
}
