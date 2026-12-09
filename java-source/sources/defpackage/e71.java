package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class e71 {
    public static final e71 p;
    public static final e71 q;
    public static final e71[] r;
    public static final /* synthetic */ e71[] s;
    public final byte o;

    /* JADX INFO: Fake field, exist only in values array */
    e71 EF0;

    static {
        xb2 xb2Var = xb2.DOUBLE;
        e71 e71Var = new e71("DOUBLE", 0, 0, 1, xb2Var);
        xb2 xb2Var2 = xb2.FLOAT;
        e71 e71Var2 = new e71("FLOAT", 1, 1, 1, xb2Var2);
        xb2 xb2Var3 = xb2.LONG;
        e71 e71Var3 = new e71("INT64", 2, 2, 1, xb2Var3);
        e71 e71Var4 = new e71("UINT64", 3, 3, 1, xb2Var3);
        xb2 xb2Var4 = xb2.INT;
        e71 e71Var5 = new e71("INT32", 4, 4, 1, xb2Var4);
        e71 e71Var6 = new e71("FIXED64", 5, 5, 1, xb2Var3);
        e71 e71Var7 = new e71("FIXED32", 6, 6, 1, xb2Var4);
        xb2 xb2Var5 = xb2.BOOLEAN;
        e71 e71Var8 = new e71("BOOL", 7, 7, 1, xb2Var5);
        xb2 xb2Var6 = xb2.STRING;
        e71 e71Var9 = new e71("STRING", 8, 8, 1, xb2Var6);
        xb2 xb2Var7 = xb2.MESSAGE;
        e71 e71Var10 = new e71("MESSAGE", 9, 9, 1, xb2Var7);
        xb2 xb2Var8 = xb2.BYTE_STRING;
        e71 e71Var11 = new e71("BYTES", 10, 10, 1, xb2Var8);
        e71 e71Var12 = new e71("UINT32", 11, 11, 1, xb2Var4);
        xb2 xb2Var9 = xb2.ENUM;
        e71 e71Var13 = new e71("ENUM", 12, 12, 1, xb2Var9);
        e71 e71Var14 = new e71("SFIXED32", 13, 13, 1, xb2Var4);
        e71 e71Var15 = new e71("SFIXED64", 14, 14, 1, xb2Var3);
        e71 e71Var16 = new e71("SINT32", 15, 15, 1, xb2Var4);
        e71 e71Var17 = new e71("SINT64", 16, 16, 1, xb2Var3);
        e71 e71Var18 = new e71("GROUP", 17, 17, 1, xb2Var7);
        e71 e71Var19 = new e71("DOUBLE_LIST", 18, 18, 2, xb2Var);
        e71 e71Var20 = new e71("FLOAT_LIST", 19, 19, 2, xb2Var2);
        e71 e71Var21 = new e71("INT64_LIST", 20, 20, 2, xb2Var3);
        e71 e71Var22 = new e71("UINT64_LIST", 21, 21, 2, xb2Var3);
        e71 e71Var23 = new e71("INT32_LIST", 22, 22, 2, xb2Var4);
        e71 e71Var24 = new e71("FIXED64_LIST", 23, 23, 2, xb2Var3);
        e71 e71Var25 = new e71("FIXED32_LIST", 24, 24, 2, xb2Var4);
        e71 e71Var26 = new e71("BOOL_LIST", 25, 25, 2, xb2Var5);
        e71 e71Var27 = new e71("STRING_LIST", 26, 26, 2, xb2Var6);
        e71 e71Var28 = new e71("MESSAGE_LIST", 27, 27, 2, xb2Var7);
        e71 e71Var29 = new e71("BYTES_LIST", 28, 28, 2, xb2Var8);
        e71 e71Var30 = new e71("UINT32_LIST", 29, 29, 2, xb2Var4);
        e71 e71Var31 = new e71("ENUM_LIST", 30, 30, 2, xb2Var9);
        e71 e71Var32 = new e71("SFIXED32_LIST", 31, 31, 2, xb2Var4);
        e71 e71Var33 = new e71("SFIXED64_LIST", 32, 32, 2, xb2Var3);
        e71 e71Var34 = new e71("SINT32_LIST", 33, 33, 2, xb2Var4);
        e71 e71Var35 = new e71("SINT64_LIST", 34, 34, 2, xb2Var3);
        e71 e71Var36 = new e71("DOUBLE_LIST_PACKED", 35, 35, 3, xb2Var);
        p = e71Var36;
        e71 e71Var37 = new e71("FLOAT_LIST_PACKED", 36, 36, 3, xb2Var2);
        e71 e71Var38 = new e71("INT64_LIST_PACKED", 37, 37, 3, xb2Var3);
        e71 e71Var39 = new e71("UINT64_LIST_PACKED", 38, 38, 3, xb2Var3);
        e71 e71Var40 = new e71("INT32_LIST_PACKED", 39, 39, 3, xb2Var4);
        e71 e71Var41 = new e71("FIXED64_LIST_PACKED", 40, 40, 3, xb2Var3);
        e71 e71Var42 = new e71("FIXED32_LIST_PACKED", 41, 41, 3, xb2Var4);
        e71 e71Var43 = new e71("BOOL_LIST_PACKED", 42, 42, 3, xb2Var5);
        e71 e71Var44 = new e71("UINT32_LIST_PACKED", 43, 43, 3, xb2Var4);
        e71 e71Var45 = new e71("ENUM_LIST_PACKED", 44, 44, 3, xb2Var9);
        e71 e71Var46 = new e71("SFIXED32_LIST_PACKED", 45, 45, 3, xb2Var4);
        e71 e71Var47 = new e71("SFIXED64_LIST_PACKED", 46, 46, 3, xb2Var3);
        e71 e71Var48 = new e71("SINT32_LIST_PACKED", 47, 47, 3, xb2Var4);
        e71 e71Var49 = new e71("SINT64_LIST_PACKED", 48, 48, 3, xb2Var3);
        q = e71Var49;
        s = new e71[]{e71Var, e71Var2, e71Var3, e71Var4, e71Var5, e71Var6, e71Var7, e71Var8, e71Var9, e71Var10, e71Var11, e71Var12, e71Var13, e71Var14, e71Var15, e71Var16, e71Var17, e71Var18, e71Var19, e71Var20, e71Var21, e71Var22, e71Var23, e71Var24, e71Var25, e71Var26, e71Var27, e71Var28, e71Var29, e71Var30, e71Var31, e71Var32, e71Var33, e71Var34, e71Var35, e71Var36, e71Var37, e71Var38, e71Var39, e71Var40, e71Var41, e71Var42, e71Var43, e71Var44, e71Var45, e71Var46, e71Var47, e71Var48, e71Var49, new e71("GROUP_LIST", 49, 49, 2, xb2Var7), new e71("MAP", 50, 50, 4, xb2.VOID)};
        e71[] values = values();
        r = new e71[values.length];
        for (e71 e71Var50 : values) {
            r[e71Var50.o] = e71Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e71(String str, int i, int i2, int i3, xb2 xb2Var) {
        this.o = i2;
        int D = ru3.D(i3);
        if (D == 1) {
            Class cls = xb2Var.o;
        } else if (D == 3) {
            Class cls2 = xb2Var.o;
        }
        if (i3 == 1) {
            xb2Var.ordinal();
        }
    }

    public static e71 valueOf(String str) {
        return (e71) Enum.valueOf(e71.class, str);
    }

    public static e71[] values() {
        return (e71[]) s.clone();
    }

    public final int a() {
        return this.o;
    }
}
