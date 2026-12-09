package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class o72 {
    public final /* synthetic */ byte a;
    public final e22 b;
    public final e22 c;
    public final e22 d;
    public final e22 e;
    public final Serializable f;

    /* JADX WARN: Multi-variable type inference failed */
    public o72(o72[] o72VarArr) {
        final byte b = 0;
        this.a = (byte) 0;
        this.f = o72VarArr;
        int length = o72VarArr.length;
        final e22[] e22VarArr = new e22[length];
        for (int i = 0; i < length; i++) {
            e22VarArr[i] = ((o72[]) this.f)[i].b();
        }
        final byte b2 = 1;
        this.b = new e22(new pg1() { // from class: k75
            @Override // defpackage.pg1
            public final Object f(Object obj, Object obj2) {
                float a;
                byte b3 = b2;
                e22[] e22VarArr2 = e22VarArr;
                zq3 zq3Var = (zq3) obj;
                float floatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case u42.s /* 0 */:
                        a = r26.a(zq3Var, false, e22VarArr2, floatValue);
                        break;
                    default:
                        a = r26.a(zq3Var, true, e22VarArr2, floatValue);
                        break;
                }
                return Float.valueOf(a);
            }
        }, (byte) 1);
        int length2 = ((o72[]) this.f).length;
        final e22[] e22VarArr2 = new e22[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            e22VarArr2[i2] = ((o72[]) this.f)[i2].d();
        }
        this.c = new e22(new pg1() { // from class: d22
            @Override // defpackage.pg1
            public final Object f(Object obj, Object obj2) {
                float a;
                byte b3 = b2;
                e22[] e22VarArr3 = e22VarArr2;
                zq3 zq3Var = (zq3) obj;
                float floatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case u42.s /* 0 */:
                        a = r26.a(zq3Var, false, e22VarArr3, floatValue);
                        break;
                    default:
                        a = r26.a(zq3Var, true, e22VarArr3, floatValue);
                        break;
                }
                return Float.valueOf(a);
            }
        }, (byte) 0);
        int length3 = ((o72[]) this.f).length;
        final e22[] e22VarArr3 = new e22[length3];
        for (int i3 = 0; i3 < length3; i3++) {
            e22VarArr3[i3] = ((o72[]) this.f)[i3].c();
        }
        this.d = new e22(new pg1() { // from class: k75
            @Override // defpackage.pg1
            public final Object f(Object obj, Object obj2) {
                float a;
                byte b3 = b;
                e22[] e22VarArr22 = e22VarArr3;
                zq3 zq3Var = (zq3) obj;
                float floatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case u42.s /* 0 */:
                        a = r26.a(zq3Var, false, e22VarArr22, floatValue);
                        break;
                    default:
                        a = r26.a(zq3Var, true, e22VarArr22, floatValue);
                        break;
                }
                return Float.valueOf(a);
            }
        }, (byte) 1);
        int length4 = ((o72[]) this.f).length;
        final e22[] e22VarArr4 = new e22[length4];
        for (int i4 = 0; i4 < length4; i4++) {
            e22VarArr4[i4] = ((o72[]) this.f)[i4].a();
        }
        this.e = new e22(new pg1() { // from class: d22
            @Override // defpackage.pg1
            public final Object f(Object obj, Object obj2) {
                float a;
                byte b3 = b;
                e22[] e22VarArr32 = e22VarArr4;
                zq3 zq3Var = (zq3) obj;
                float floatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case u42.s /* 0 */:
                        a = r26.a(zq3Var, false, e22VarArr32, floatValue);
                        break;
                    default:
                        a = r26.a(zq3Var, true, e22VarArr32, floatValue);
                        break;
                }
                return Float.valueOf(a);
            }
        }, (byte) 0);
    }

    public final e22 a() {
        byte b = this.a;
        return this.e;
    }

    public final e22 b() {
        byte b = this.a;
        return this.b;
    }

    public final e22 c() {
        byte b = this.a;
        return this.d;
    }

    public final e22 d() {
        byte b = this.a;
        return this.c;
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case u42.s /* 0 */:
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) "innermostOf(");
                int i = 0;
                for (o72 o72Var : (o72[]) obj) {
                    i++;
                    if (i > 1) {
                        sb.append((CharSequence) ", ");
                    }
                    lo4.a(sb, o72Var, null);
                }
                sb.append((CharSequence) ")");
                return sb.toString();
            default:
                return ru3.o("RectRulers(", (String) obj, ")");
        }
    }

    public o72(String str) {
        this.a = (byte) 1;
        this.f = str;
        this.b = new e22(null, (byte) 1);
        this.c = new e22(null, (byte) 0);
        this.d = new e22(null, (byte) 1);
        this.e = new e22(null, (byte) 0);
    }
}
