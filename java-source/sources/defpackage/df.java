package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class df extends td2 implements bg1 {
    public final /* synthetic */ byte p;
    public final /* synthetic */ ef q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ df(ef efVar, byte b) {
        super(1);
        this.p = b;
        this.q = efVar;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        char c;
        long j;
        byte b = this.p;
        t45 t45Var = t45.a;
        int i = 0;
        ef efVar = this.q;
        char c2 = ' ';
        long j2 = 4294967295L;
        switch (b) {
            case u42.s /* 0 */:
                zq3 zq3Var = (zq3) obj;
                ar3[] ar3VarArr = efVar.c;
                ar3VarArr.getClass();
                int i2 = efVar.e;
                int i3 = efVar.g;
                int length = ar3VarArr.length;
                while (i < length) {
                    ar3 ar3Var = ar3VarArr[i];
                    if (ar3Var != null) {
                        long j3 = (ar3Var.o << 32) | (ar3Var.p & 4294967295L);
                        long j4 = (i2 << 32) | (i3 & 4294967295L);
                        float f = (1.0f - 1.0f) * ((((int) (j4 >> 32)) - ((int) (j3 >> 32))) / 2.0f);
                        float f2 = (1.0f - 1.0f) * ((((int) (j4 & 4294967295L)) - ((int) (j3 & 4294967295L))) / 2.0f);
                        long round = (Math.round(f) << 32) | (Math.round(f2) & 4294967295L);
                        zq3.i(zq3Var, ar3Var, (int) (round >> 32), (int) (round & 4294967295L));
                    }
                    i++;
                }
                break;
            default:
                zq3 zq3Var2 = (zq3) obj;
                ar3[] ar3VarArr2 = efVar.b;
                ar3VarArr2.getClass();
                int i4 = efVar.d;
                int i5 = efVar.f;
                int length2 = ar3VarArr2.length;
                while (i < length2) {
                    ar3 ar3Var2 = ar3VarArr2[i];
                    if (ar3Var2 != null) {
                        long j5 = (ar3Var2.o << c2) | (ar3Var2.p & j2);
                        c = c2;
                        j = j2;
                        long j6 = (i5 & j) | (i4 << c2);
                        float f3 = (((int) (j6 >> c)) - ((int) (j5 >> c))) / 2.0f;
                        float f4 = (1.0f - 1.0f) * ((((int) (j6 & j)) - ((int) (j5 & j))) / 2.0f);
                        int round2 = Math.round((1.0f - 1.0f) * f3);
                        long round3 = (Math.round(f4) & j) | (round2 << c);
                        zq3.i(zq3Var2, ar3Var2, (int) (round3 >> c), (int) (round3 & j));
                    } else {
                        c = c2;
                        j = j2;
                    }
                    i++;
                    c2 = c;
                    j2 = j;
                }
                break;
        }
        return t45Var;
    }
}
