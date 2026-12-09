package defpackage;

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class m90 {
    public static final m90 o;
    public static final HashMap p;
    public static final /* synthetic */ m90[] q;

    /* JADX INFO: Fake field, exist only in values array */
    m90 EF0;

    static {
        m90 m90Var = new m90("X86_32", 0);
        m90 m90Var2 = new m90("X86_64", 1);
        m90 m90Var3 = new m90("ARM_UNKNOWN", 2);
        m90 m90Var4 = new m90("PPC", 3);
        m90 m90Var5 = new m90("PPC64", 4);
        m90 m90Var6 = new m90("ARMV6", 5);
        m90 m90Var7 = new m90("ARMV7", 6);
        m90 m90Var8 = new m90("UNKNOWN", 7);
        o = m90Var8;
        m90 m90Var9 = new m90("ARMV7S", 8);
        m90 m90Var10 = new m90("ARM64", 9);
        q = new m90[]{m90Var, m90Var2, m90Var3, m90Var4, m90Var5, m90Var6, m90Var7, m90Var8, m90Var9, m90Var10};
        HashMap hashMap = new HashMap(4);
        p = hashMap;
        hashMap.put("armeabi-v7a", m90Var7);
        hashMap.put("armeabi", m90Var6);
        hashMap.put("arm64-v8a", m90Var10);
        hashMap.put("x86", m90Var);
    }

    public static m90 valueOf(String str) {
        return (m90) Enum.valueOf(m90.class, str);
    }

    public static m90[] values() {
        return (m90[]) q.clone();
    }
}
