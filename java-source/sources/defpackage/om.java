package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class om implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zf1 b;

    public /* synthetic */ om(zf1 zf1Var, byte b) {
        this.a = b;
        this.b = zf1Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 6;
        byte b4 = 2;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        zf1 zf1Var = this.b;
        switch (b) {
            case u42.s /* 0 */:
                Object d = gs4.d(ct3Var, null, null, null, new al(zf1Var, b4), ne0Var, 7);
                return d == bi0Var ? d : t45Var;
            case 1:
                Object d2 = gs4.d(ct3Var, null, null, null, new al(zf1Var, b3), ne0Var, 7);
                return d2 == bi0Var ? d2 : t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Object d3 = gs4.d(ct3Var, null, null, null, new al(zf1Var, (byte) 7), ne0Var, 7);
                return d3 == bi0Var ? d3 : t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                Object d4 = gs4.d(ct3Var, null, null, null, new al(zf1Var, (byte) 13), ne0Var, 7);
                return d4 == bi0Var ? d4 : t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                Object d5 = gs4.d(ct3Var, null, null, null, new al(zf1Var, (byte) 14), ne0Var, 7);
                return d5 == bi0Var ? d5 : t45Var;
            case 5:
                Object d6 = gs4.d(ct3Var, null, null, null, new al(zf1Var, (byte) 15), ne0Var, 7);
                return d6 == bi0Var ? d6 : t45Var;
            case 6:
                Object d7 = gs4.d(ct3Var, null, null, null, new al(zf1Var, (byte) 16), ne0Var, 7);
                return d7 == bi0Var ? d7 : t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                Object d8 = gs4.d(ct3Var, null, null, null, new al(zf1Var, (byte) 18), ne0Var, 7);
                return d8 == bi0Var ? d8 : t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                Object b5 = jy6.b(ct3Var, new az1(zf1Var, null), ne0Var);
                return b5 == bi0Var ? b5 : t45Var;
            case 9:
                Object d9 = gs4.d(ct3Var, null, null, null, new al(zf1Var, (byte) 20), ne0Var, 7);
                return d9 == bi0Var ? d9 : t45Var;
            case 10:
                Object d10 = gs4.d(ct3Var, null, null, null, new al(zf1Var, (byte) 21), ne0Var, 7);
                return d10 == bi0Var ? d10 : t45Var;
            case 11:
                Object d11 = gs4.d(ct3Var, null, null, null, new al(zf1Var, (byte) 22), ne0Var, 7);
                return d11 == bi0Var ? d11 : t45Var;
            case w17.c /* 12 */:
                Object d12 = gs4.d(ct3Var, null, null, null, new al(zf1Var, (byte) 23), ne0Var, 7);
                return d12 == bi0Var ? d12 : t45Var;
            case 13:
                Object d13 = gs4.d(ct3Var, null, null, null, new al(zf1Var, (byte) 25), ne0Var, 7);
                return d13 == bi0Var ? d13 : t45Var;
            case 14:
                Object d14 = gs4.d(ct3Var, null, null, null, new al(zf1Var, (byte) 26), ne0Var, 7);
                return d14 == bi0Var ? d14 : t45Var;
            case ho4.e /* 15 */:
                bz3 bz3Var = new bz3();
                Object k = rz0.k(ct3Var, new wf0(bz3Var, (byte) 2), new c((Object) bz3Var, (Object) ct3Var, (Object) zf1Var, (byte) 27), new kz0(bz3Var, (byte) 3), ne0Var, 4);
                return k == bi0Var ? k : t45Var;
            case 16:
                Object d15 = gs4.d(ct3Var, null, null, null, new al(zf1Var, (byte) 28), ne0Var, 7);
                return d15 == bi0Var ? d15 : t45Var;
            case 17:
                Object d16 = gs4.d(ct3Var, null, null, null, new eg3(zf1Var, b4), ne0Var, 7);
                return d16 == bi0Var ? d16 : t45Var;
            case 18:
                Object d17 = gs4.d(ct3Var, null, null, null, new eg3(zf1Var, b2), ne0Var, 7);
                return d17 == bi0Var ? d17 : t45Var;
            case 19:
                Object d18 = gs4.d(ct3Var, null, null, null, new eg3(zf1Var, (byte) 4), ne0Var, 7);
                return d18 == bi0Var ? d18 : t45Var;
            case 20:
                Object d19 = gs4.d(ct3Var, null, null, null, new eg3(zf1Var, (byte) 5), ne0Var, 7);
                return d19 == bi0Var ? d19 : t45Var;
            default:
                Object d20 = gs4.d(ct3Var, null, null, null, new eg3(zf1Var, b3), ne0Var, 7);
                return d20 == bi0Var ? d20 : t45Var;
        }
    }
}
