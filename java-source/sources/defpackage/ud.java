package defpackage;

import android.os.Parcelable;
import android.util.SparseArray;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ud implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ y75 p;

    public /* synthetic */ ud(y75 y75Var, byte b) {
        this.o = b;
        this.p = y75Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        y75 y75Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                zd.i(y75Var);
                break;
            case 1:
                y75Var.N.C();
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                y75Var.P.saveHierarchyState(sparseArray);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                y75.j(y75Var);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                y75Var.T.k(y75Var.P);
                break;
            default:
                y75Var.S.k(y75Var.P);
                break;
        }
        return t45Var;
    }
}
