package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ja3 {
    public static final SparseArray o;
    public static final /* synthetic */ ja3[] p;

    /* JADX INFO: Fake field, exist only in values array */
    ja3 EF1;

    static {
        ja3 ja3Var = new ja3("MOBILE", 0);
        ja3 ja3Var2 = new ja3("WIFI", 1);
        ja3 ja3Var3 = new ja3("MOBILE_MMS", 2);
        ja3 ja3Var4 = new ja3("MOBILE_SUPL", 3);
        ja3 ja3Var5 = new ja3("MOBILE_DUN", 4);
        ja3 ja3Var6 = new ja3("MOBILE_HIPRI", 5);
        ja3 ja3Var7 = new ja3("WIMAX", 6);
        ja3 ja3Var8 = new ja3("BLUETOOTH", 7);
        ja3 ja3Var9 = new ja3("DUMMY", 8);
        ja3 ja3Var10 = new ja3("ETHERNET", 9);
        ja3 ja3Var11 = new ja3("MOBILE_FOTA", 10);
        ja3 ja3Var12 = new ja3("MOBILE_IMS", 11);
        ja3 ja3Var13 = new ja3("MOBILE_CBS", 12);
        ja3 ja3Var14 = new ja3("WIFI_P2P", 13);
        ja3 ja3Var15 = new ja3("MOBILE_IA", 14);
        ja3 ja3Var16 = new ja3("MOBILE_EMERGENCY", 15);
        ja3 ja3Var17 = new ja3("PROXY", 16);
        ja3 ja3Var18 = new ja3("VPN", 17);
        ja3 ja3Var19 = new ja3("NONE", 18);
        p = new ja3[]{ja3Var, ja3Var2, ja3Var3, ja3Var4, ja3Var5, ja3Var6, ja3Var7, ja3Var8, ja3Var9, ja3Var10, ja3Var11, ja3Var12, ja3Var13, ja3Var14, ja3Var15, ja3Var16, ja3Var17, ja3Var18, ja3Var19};
        SparseArray sparseArray = new SparseArray();
        o = sparseArray;
        sparseArray.put(0, ja3Var);
        sparseArray.put(1, ja3Var2);
        sparseArray.put(2, ja3Var3);
        sparseArray.put(3, ja3Var4);
        sparseArray.put(4, ja3Var5);
        sparseArray.put(5, ja3Var6);
        sparseArray.put(6, ja3Var7);
        sparseArray.put(7, ja3Var8);
        sparseArray.put(8, ja3Var9);
        sparseArray.put(9, ja3Var10);
        sparseArray.put(10, ja3Var11);
        sparseArray.put(11, ja3Var12);
        sparseArray.put(12, ja3Var13);
        sparseArray.put(13, ja3Var14);
        sparseArray.put(14, ja3Var15);
        sparseArray.put(15, ja3Var16);
        sparseArray.put(16, ja3Var17);
        sparseArray.put(17, ja3Var18);
        sparseArray.put(-1, ja3Var19);
    }

    public static ja3 valueOf(String str) {
        return (ja3) Enum.valueOf(ja3.class, str);
    }

    public static ja3[] values() {
        return (ja3[]) p.clone();
    }
}
