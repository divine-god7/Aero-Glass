package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kg5 {
    public static final kg5 o;
    public static final kg5 p;
    public static final kg5 q;
    public static final kg5 r;
    public static final kg5 s;
    public static final kg5 t;
    public static final kg5 u;
    public static final kg5 v;
    public static final kg5 w;
    public static final /* synthetic */ kg5[] x;

    static {
        kg5 kg5Var = new kg5("INT", 0);
        o = kg5Var;
        kg5 kg5Var2 = new kg5("LONG", 1);
        p = kg5Var2;
        kg5 kg5Var3 = new kg5("FLOAT", 2);
        q = kg5Var3;
        kg5 kg5Var4 = new kg5("DOUBLE", 3);
        r = kg5Var4;
        kg5 kg5Var5 = new kg5("BOOLEAN", 4);
        s = kg5Var5;
        kg5 kg5Var6 = new kg5("STRING", 5);
        t = kg5Var6;
        i20 i20Var = i20.q;
        kg5 kg5Var7 = new kg5("BYTE_STRING", 6);
        u = kg5Var7;
        kg5 kg5Var8 = new kg5("ENUM", 7);
        v = kg5Var8;
        kg5 kg5Var9 = new kg5("MESSAGE", 8);
        w = kg5Var9;
        x = new kg5[]{kg5Var, kg5Var2, kg5Var3, kg5Var4, kg5Var5, kg5Var6, kg5Var7, kg5Var8, kg5Var9};
    }

    public static kg5 valueOf(String str) {
        return (kg5) Enum.valueOf(kg5.class, str);
    }

    public static kg5[] values() {
        return (kg5[]) x.clone();
    }
}
