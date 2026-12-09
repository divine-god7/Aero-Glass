package defpackage;

import java.util.Comparator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class cb implements Comparator {
    public final /* synthetic */ byte o;

    public /* synthetic */ cb(byte b) {
        this.o = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.o) {
            case u42.s /* 0 */:
                return x92.p(((lv3) obj2).a ? 1 : 0, ((lv3) obj).a ? 1 : 0);
            case 1:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    byte b2 = bArr2[i];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return x92.p(((ia2) obj).b, ((ia2) obj2).b);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                w82 w82Var = (w82) obj;
                w82 w82Var2 = (w82) obj2;
                return (w82Var.p - w82Var.o) - (w82Var2.p - w82Var2.o);
            default:
                gl2 gl2Var = (gl2) obj;
                gl2 gl2Var2 = (gl2) obj2;
                float f = gl2Var.U.p.S;
                float f2 = gl2Var2.U.p.S;
                return f == f2 ? x92.p(gl2Var.v(), gl2Var2.v()) : Float.compare(f, f2);
        }
    }
}
