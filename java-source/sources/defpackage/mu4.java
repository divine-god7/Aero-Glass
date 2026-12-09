package defpackage;

import android.content.ClipData;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Spanned;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mu4 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public byte t;
    public final /* synthetic */ tu4 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mu4(tu4 tu4Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = tu4Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                long j = ((qc3) obj).a;
                return new mu4(this.u, (ne0) obj2, (byte) 0).t(t45Var);
            default:
                return ((mu4) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        tu4 tu4Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new mu4(tu4Var, ne0Var, (byte) 0);
            default:
                return new mu4(tu4Var, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        Object a70Var;
        Object obj2;
        CharSequence text;
        int i;
        int i2;
        rg rgVar;
        byte b = this.s;
        bi0 bi0Var = bi0.o;
        byte b2 = 1;
        tu4 tu4Var = this.u;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                byte b3 = this.t;
                if (b3 != 0) {
                    if (b3 != 1) {
                        if (b3 == 2) {
                            u42.R(obj);
                            break;
                        } else {
                            kp.w("call to 'resume' before 'invoke' with coroutine");
                            break;
                        }
                    } else {
                        u42.R(obj);
                    }
                } else {
                    u42.R(obj);
                    this.t = (byte) 1;
                    if (tu4Var.t(this) == bi0Var) {
                    }
                }
                dm3 f = tu4Var.f();
                if (f != null) {
                    String str = (String) f.o;
                    long j = ((aw4) f.p).a;
                    rr3 rr3Var = tu4Var.i;
                    if (rr3Var != null) {
                        this.t = (byte) 2;
                        Object Z = (str.length() == 0 || aw4.c(j)) ? t45Var : kp0.Z(rr3Var.a, new en0((Object) rr3Var, (Object) new fg2(j, (ne0) null, rr3Var, str), (ne0) null, (byte) 5), this);
                        if (Z != bi0Var) {
                            Z = t45Var;
                        }
                        if (Z == bi0Var) {
                        }
                    }
                }
                break;
            default:
                byte b4 = this.t;
                if (b4 != 0) {
                    if (b4 != 1) {
                        if (b4 == 2) {
                            u42.R(obj);
                            obj2 = obj;
                            rgVar = (rg) obj2;
                            if (rgVar != null && tu4Var.h()) {
                                pg pgVar = new pg(ii6.c(tu4Var.l(), tu4Var.l().a.p.length()));
                                pgVar.a(rgVar);
                                rg c = pgVar.c();
                                rg b5 = ii6.b(tu4Var.l(), tu4Var.l().a.p.length());
                                pg pgVar2 = new pg(c);
                                pgVar2.a(b5);
                                rg c2 = pgVar2.c();
                                int length = rgVar.p.length() + aw4.f(tu4Var.l().b);
                                tu4Var.c.k(tu4.b(c2, im4.a(length, length)));
                                tu4Var.r(nu1.o);
                                tu4Var.a.e = true;
                            }
                            break;
                        } else {
                            kp.w("call to 'resume' before 'invoke' with coroutine");
                            break;
                        }
                    } else {
                        u42.R(obj);
                        a70Var = obj;
                    }
                } else {
                    u42.R(obj);
                    b70 b70Var = tu4Var.g;
                    if (b70Var != null) {
                        this.t = (byte) 1;
                        ClipData primaryClip = ((r5) b70Var).a.r().getPrimaryClip();
                        a70Var = primaryClip != null ? new a70(primaryClip) : null;
                        if (a70Var == bi0Var) {
                        }
                    }
                }
                a70 a70Var2 = (a70) a70Var;
                if (a70Var2 != null) {
                    this.t = (byte) 2;
                    int i3 = 0;
                    ClipData.Item itemAt = a70Var2.a.getItemAt(0);
                    if (itemAt == null || (text = itemAt.getText()) == null) {
                        obj2 = null;
                    } else if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
                        ArrayList arrayList = new ArrayList();
                        annotationArr.getClass();
                        int length2 = annotationArr.length - 1;
                        if (length2 >= 0) {
                            int i4 = 0;
                            while (true) {
                                Annotation annotation = annotationArr[i4];
                                if (x92.j(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                                    int spanStart = spanned.getSpanStart(annotation);
                                    int spanEnd = spanned.getSpanEnd(annotation);
                                    String value = annotation.getValue();
                                    Parcel obtain = Parcel.obtain();
                                    byte[] decode = Base64.decode(value, i3);
                                    obtain.unmarshall(decode, i3, decode.length);
                                    obtain.setDataPosition(i3);
                                    long j2 = b80.l;
                                    long j3 = j2;
                                    long j4 = lw4.c;
                                    long j5 = j4;
                                    qe1 qe1Var = null;
                                    me1 me1Var = null;
                                    ne1 ne1Var = null;
                                    String str2 = null;
                                    jx jxVar = null;
                                    dv4 dv4Var = null;
                                    yt4 yt4Var = null;
                                    mf4 mf4Var = null;
                                    while (obtain.dataAvail() > b2) {
                                        byte readByte = obtain.readByte();
                                        if (readByte != b2) {
                                            i = i3;
                                            Parcel parcel = obtain;
                                            if (readByte == 2) {
                                                if (parcel.dataAvail() >= 5) {
                                                    byte readByte2 = parcel.readByte();
                                                    long j6 = readByte2 == b2 ? 4294967296L : readByte2 == 2 ? 8589934592L : 0L;
                                                    j4 = mw4.a(j6, 0L) ? lw4.c : wn4.j(parcel.readFloat(), j6);
                                                    i3 = i;
                                                    obtain = parcel;
                                                    b2 = 1;
                                                } else {
                                                    arrayList.add(new qg(spanStart, spanEnd, new kk4(j2, j4, qe1Var, me1Var, ne1Var, (pd1) null, str2, j5, jxVar, dv4Var, (du2) null, j3, yt4Var, mf4Var, 49152)));
                                                }
                                            } else if (readByte == 3) {
                                                if (parcel.dataAvail() >= 4) {
                                                    obtain = parcel;
                                                    qe1Var = new qe1(parcel.readInt());
                                                    b2 = 1;
                                                    i3 = i;
                                                } else {
                                                    arrayList.add(new qg(spanStart, spanEnd, new kk4(j2, j4, qe1Var, me1Var, ne1Var, (pd1) null, str2, j5, jxVar, dv4Var, (du2) null, j3, yt4Var, mf4Var, 49152)));
                                                }
                                            } else if (readByte == 4) {
                                                if (parcel.dataAvail() >= 1) {
                                                    byte readByte3 = parcel.readByte();
                                                    me1 me1Var2 = new me1((readByte3 != 0 && readByte3 == 1) ? 1 : i);
                                                    i3 = i;
                                                    me1Var = me1Var2;
                                                    b2 = 1;
                                                    obtain = parcel;
                                                } else {
                                                    arrayList.add(new qg(spanStart, spanEnd, new kk4(j2, j4, qe1Var, me1Var, ne1Var, (pd1) null, str2, j5, jxVar, dv4Var, (du2) null, j3, yt4Var, mf4Var, 49152)));
                                                }
                                            } else if (readByte != 5) {
                                                if (readByte == 6) {
                                                    str2 = parcel.readString();
                                                } else if (readByte != 7) {
                                                    if (readByte == 8) {
                                                        if (parcel.dataAvail() >= 4) {
                                                            i3 = i;
                                                            jxVar = new jx(parcel.readFloat());
                                                            b2 = 1;
                                                            obtain = parcel;
                                                        }
                                                    } else if (readByte == 9) {
                                                        if (parcel.dataAvail() >= 8) {
                                                            obtain = parcel;
                                                            dv4Var = new dv4(parcel.readFloat(), parcel.readFloat());
                                                            b2 = 1;
                                                            i3 = i;
                                                        }
                                                    } else if (readByte == 10) {
                                                        if (parcel.dataAvail() >= 8) {
                                                            int i5 = b80.m;
                                                            long readLong = parcel.readLong();
                                                            long j7 = readLong & 63;
                                                            if (j7 >= 16) {
                                                                readLong = (readLong & (-64)) | (j7 + 1);
                                                            }
                                                            j3 = readLong;
                                                        }
                                                    } else if (readByte == 11) {
                                                        if (parcel.dataAvail() >= 4) {
                                                            int readInt = parcel.readInt();
                                                            int i6 = (readInt & 2) != 0 ? 1 : i;
                                                            int i7 = (readInt & 1) != 0 ? 1 : i;
                                                            yt4 yt4Var2 = yt4.d;
                                                            yt4 yt4Var3 = yt4.c;
                                                            if (i6 == 0 || i7 == 0) {
                                                                yt4Var = i6 != 0 ? yt4Var2 : i7 != 0 ? yt4Var3 : yt4.b;
                                                            } else {
                                                                List R = w70.R(yt4Var2, yt4Var3);
                                                                Integer valueOf = Integer.valueOf(i);
                                                                int size = R.size();
                                                                for (int i8 = i; i8 < size; i8++) {
                                                                    valueOf = Integer.valueOf(valueOf.intValue() | ((yt4) R.get(i8)).a);
                                                                }
                                                                yt4Var = new yt4(valueOf.intValue());
                                                            }
                                                        }
                                                    } else if (readByte == 12) {
                                                        if (parcel.dataAvail() >= 20) {
                                                            int i9 = b80.m;
                                                            long readLong2 = parcel.readLong();
                                                            long j8 = readLong2 & 63;
                                                            if (j8 >= 16) {
                                                                readLong2 = (readLong2 & (-64)) | (j8 + 1);
                                                            }
                                                            i3 = i;
                                                            obtain = parcel;
                                                            mf4Var = new mf4(readLong2, (Float.floatToRawIntBits(parcel.readFloat()) << 32) | (Float.floatToRawIntBits(parcel.readFloat()) & 4294967295L), parcel.readFloat());
                                                            b2 = 1;
                                                        }
                                                    }
                                                    arrayList.add(new qg(spanStart, spanEnd, new kk4(j2, j4, qe1Var, me1Var, ne1Var, (pd1) null, str2, j5, jxVar, dv4Var, (du2) null, j3, yt4Var, mf4Var, 49152)));
                                                } else if (parcel.dataAvail() >= 5) {
                                                    byte readByte4 = parcel.readByte();
                                                    long j9 = readByte4 == 1 ? 4294967296L : readByte4 == 2 ? 8589934592L : 0L;
                                                    j5 = mw4.a(j9, 0L) ? lw4.c : wn4.j(parcel.readFloat(), j9);
                                                } else {
                                                    arrayList.add(new qg(spanStart, spanEnd, new kk4(j2, j4, qe1Var, me1Var, ne1Var, (pd1) null, str2, j5, jxVar, dv4Var, (du2) null, j3, yt4Var, mf4Var, 49152)));
                                                }
                                                i3 = i;
                                                obtain = parcel;
                                                b2 = 1;
                                            } else if (parcel.dataAvail() >= 1) {
                                                byte readByte5 = parcel.readByte();
                                                if (readByte5 != 0) {
                                                    if (readByte5 == 1) {
                                                        i2 = 65535;
                                                    } else if (readByte5 == 3) {
                                                        i2 = 2;
                                                    } else if (readByte5 == 2) {
                                                        i2 = 1;
                                                    }
                                                    ne1 ne1Var2 = new ne1(i2);
                                                    i3 = i;
                                                    ne1Var = ne1Var2;
                                                    b2 = 1;
                                                    obtain = parcel;
                                                }
                                                i2 = i;
                                                ne1 ne1Var22 = new ne1(i2);
                                                i3 = i;
                                                ne1Var = ne1Var22;
                                                b2 = 1;
                                                obtain = parcel;
                                            } else {
                                                arrayList.add(new qg(spanStart, spanEnd, new kk4(j2, j4, qe1Var, me1Var, ne1Var, (pd1) null, str2, j5, jxVar, dv4Var, (du2) null, j3, yt4Var, mf4Var, 49152)));
                                            }
                                        } else if (obtain.dataAvail() >= 8) {
                                            int i10 = b80.m;
                                            long readLong3 = obtain.readLong();
                                            long j10 = readLong3 & 63;
                                            j2 = j10 < 16 ? readLong3 : (readLong3 & (-64)) | (j10 + 1);
                                        } else {
                                            i = i3;
                                            arrayList.add(new qg(spanStart, spanEnd, new kk4(j2, j4, qe1Var, me1Var, ne1Var, (pd1) null, str2, j5, jxVar, dv4Var, (du2) null, j3, yt4Var, mf4Var, 49152)));
                                        }
                                    }
                                    i = i3;
                                    arrayList.add(new qg(spanStart, spanEnd, new kk4(j2, j4, qe1Var, me1Var, ne1Var, (pd1) null, str2, j5, jxVar, dv4Var, (du2) null, j3, yt4Var, mf4Var, 49152)));
                                } else {
                                    i = i3;
                                }
                                if (i4 != length2) {
                                    i4++;
                                    i3 = i;
                                    b2 = 1;
                                }
                            }
                        }
                        String obj3 = text.toString();
                        rg rgVar2 = sg.a;
                        obj2 = new rg(arrayList.isEmpty() ? null : arrayList, obj3);
                    } else {
                        obj2 = new rg(text.toString());
                    }
                    if (obj2 == bi0Var) {
                    }
                    rgVar = (rg) obj2;
                    if (rgVar != null) {
                        pg pgVar3 = new pg(ii6.c(tu4Var.l(), tu4Var.l().a.p.length()));
                        pgVar3.a(rgVar);
                        rg c3 = pgVar3.c();
                        rg b52 = ii6.b(tu4Var.l(), tu4Var.l().a.p.length());
                        pg pgVar22 = new pg(c3);
                        pgVar22.a(b52);
                        rg c22 = pgVar22.c();
                        int length3 = rgVar.p.length() + aw4.f(tu4Var.l().b);
                        tu4Var.c.k(tu4.b(c22, im4.a(length3, length3)));
                        tu4Var.r(nu1.o);
                        tu4Var.a.e = true;
                    }
                }
                break;
        }
        return t45Var;
    }
}
