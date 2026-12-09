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
public final class yr5 {
    public static final yr5 p;
    public static final yr5 q;
    public static final yr5[] r;
    public static final /* synthetic */ yr5[] s;
    public final byte o;

    /* JADX INFO: Fake field, exist only in values array */
    yr5 EF0;

    static {
        ss5 ss5Var = ss5.DOUBLE;
        yr5 yr5Var = new yr5("DOUBLE", 0, 0, 1, ss5Var);
        ss5 ss5Var2 = ss5.FLOAT;
        yr5 yr5Var2 = new yr5("FLOAT", 1, 1, 1, ss5Var2);
        ss5 ss5Var3 = ss5.LONG;
        yr5 yr5Var3 = new yr5("INT64", 2, 2, 1, ss5Var3);
        yr5 yr5Var4 = new yr5("UINT64", 3, 3, 1, ss5Var3);
        ss5 ss5Var4 = ss5.INT;
        yr5 yr5Var5 = new yr5("INT32", 4, 4, 1, ss5Var4);
        yr5 yr5Var6 = new yr5("FIXED64", 5, 5, 1, ss5Var3);
        yr5 yr5Var7 = new yr5("FIXED32", 6, 6, 1, ss5Var4);
        ss5 ss5Var5 = ss5.BOOLEAN;
        yr5 yr5Var8 = new yr5("BOOL", 7, 7, 1, ss5Var5);
        ss5 ss5Var6 = ss5.STRING;
        yr5 yr5Var9 = new yr5("STRING", 8, 8, 1, ss5Var6);
        ss5 ss5Var7 = ss5.MESSAGE;
        yr5 yr5Var10 = new yr5("MESSAGE", 9, 9, 1, ss5Var7);
        ss5 ss5Var8 = ss5.BYTE_STRING;
        yr5 yr5Var11 = new yr5("BYTES", 10, 10, 1, ss5Var8);
        yr5 yr5Var12 = new yr5("UINT32", 11, 11, 1, ss5Var4);
        ss5 ss5Var9 = ss5.ENUM;
        yr5 yr5Var13 = new yr5("ENUM", 12, 12, 1, ss5Var9);
        yr5 yr5Var14 = new yr5("SFIXED32", 13, 13, 1, ss5Var4);
        yr5 yr5Var15 = new yr5("SFIXED64", 14, 14, 1, ss5Var3);
        yr5 yr5Var16 = new yr5("SINT32", 15, 15, 1, ss5Var4);
        yr5 yr5Var17 = new yr5("SINT64", 16, 16, 1, ss5Var3);
        yr5 yr5Var18 = new yr5("GROUP", 17, 17, 1, ss5Var7);
        yr5 yr5Var19 = new yr5("DOUBLE_LIST", 18, 18, 2, ss5Var);
        yr5 yr5Var20 = new yr5("FLOAT_LIST", 19, 19, 2, ss5Var2);
        yr5 yr5Var21 = new yr5("INT64_LIST", 20, 20, 2, ss5Var3);
        yr5 yr5Var22 = new yr5("UINT64_LIST", 21, 21, 2, ss5Var3);
        yr5 yr5Var23 = new yr5("INT32_LIST", 22, 22, 2, ss5Var4);
        yr5 yr5Var24 = new yr5("FIXED64_LIST", 23, 23, 2, ss5Var3);
        yr5 yr5Var25 = new yr5("FIXED32_LIST", 24, 24, 2, ss5Var4);
        yr5 yr5Var26 = new yr5("BOOL_LIST", 25, 25, 2, ss5Var5);
        yr5 yr5Var27 = new yr5("STRING_LIST", 26, 26, 2, ss5Var6);
        yr5 yr5Var28 = new yr5("MESSAGE_LIST", 27, 27, 2, ss5Var7);
        yr5 yr5Var29 = new yr5("BYTES_LIST", 28, 28, 2, ss5Var8);
        yr5 yr5Var30 = new yr5("UINT32_LIST", 29, 29, 2, ss5Var4);
        yr5 yr5Var31 = new yr5("ENUM_LIST", 30, 30, 2, ss5Var9);
        yr5 yr5Var32 = new yr5("SFIXED32_LIST", 31, 31, 2, ss5Var4);
        yr5 yr5Var33 = new yr5("SFIXED64_LIST", 32, 32, 2, ss5Var3);
        yr5 yr5Var34 = new yr5("SINT32_LIST", 33, 33, 2, ss5Var4);
        yr5 yr5Var35 = new yr5("SINT64_LIST", 34, 34, 2, ss5Var3);
        yr5 yr5Var36 = new yr5("DOUBLE_LIST_PACKED", 35, 35, 3, ss5Var);
        p = yr5Var36;
        yr5 yr5Var37 = new yr5("FLOAT_LIST_PACKED", 36, 36, 3, ss5Var2);
        yr5 yr5Var38 = new yr5("INT64_LIST_PACKED", 37, 37, 3, ss5Var3);
        yr5 yr5Var39 = new yr5("UINT64_LIST_PACKED", 38, 38, 3, ss5Var3);
        yr5 yr5Var40 = new yr5("INT32_LIST_PACKED", 39, 39, 3, ss5Var4);
        yr5 yr5Var41 = new yr5("FIXED64_LIST_PACKED", 40, 40, 3, ss5Var3);
        yr5 yr5Var42 = new yr5("FIXED32_LIST_PACKED", 41, 41, 3, ss5Var4);
        yr5 yr5Var43 = new yr5("BOOL_LIST_PACKED", 42, 42, 3, ss5Var5);
        yr5 yr5Var44 = new yr5("UINT32_LIST_PACKED", 43, 43, 3, ss5Var4);
        yr5 yr5Var45 = new yr5("ENUM_LIST_PACKED", 44, 44, 3, ss5Var9);
        yr5 yr5Var46 = new yr5("SFIXED32_LIST_PACKED", 45, 45, 3, ss5Var4);
        yr5 yr5Var47 = new yr5("SFIXED64_LIST_PACKED", 46, 46, 3, ss5Var3);
        yr5 yr5Var48 = new yr5("SINT32_LIST_PACKED", 47, 47, 3, ss5Var4);
        yr5 yr5Var49 = new yr5("SINT64_LIST_PACKED", 48, 48, 3, ss5Var3);
        q = yr5Var49;
        s = new yr5[]{yr5Var, yr5Var2, yr5Var3, yr5Var4, yr5Var5, yr5Var6, yr5Var7, yr5Var8, yr5Var9, yr5Var10, yr5Var11, yr5Var12, yr5Var13, yr5Var14, yr5Var15, yr5Var16, yr5Var17, yr5Var18, yr5Var19, yr5Var20, yr5Var21, yr5Var22, yr5Var23, yr5Var24, yr5Var25, yr5Var26, yr5Var27, yr5Var28, yr5Var29, yr5Var30, yr5Var31, yr5Var32, yr5Var33, yr5Var34, yr5Var35, yr5Var36, yr5Var37, yr5Var38, yr5Var39, yr5Var40, yr5Var41, yr5Var42, yr5Var43, yr5Var44, yr5Var45, yr5Var46, yr5Var47, yr5Var48, yr5Var49, new yr5("GROUP_LIST", 49, 49, 2, ss5Var7), new yr5("MAP", 50, 50, 4, ss5.VOID)};
        yr5[] values = values();
        r = new yr5[values.length];
        for (yr5 yr5Var50 : values) {
            r[yr5Var50.o] = yr5Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public yr5(String str, int i, int i2, int i3, ss5 ss5Var) {
        this.o = i2;
        int i4 = i3 - 1;
        if (i4 == 1) {
            Class cls = ss5Var.o;
        } else if (i4 == 3) {
            Class cls2 = ss5Var.o;
        }
        if (i3 == 1) {
            ss5 ss5Var2 = ss5.VOID;
            ss5Var.ordinal();
        }
    }

    public static yr5[] values() {
        return (yr5[]) s.clone();
    }
}
