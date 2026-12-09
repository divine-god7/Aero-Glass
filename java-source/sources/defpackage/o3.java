package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class o3 extends u42 {
    public final /* synthetic */ byte u;
    public final /* synthetic */ ja0 v;
    public final /* synthetic */ String w;
    public final /* synthetic */ d7 x;

    public /* synthetic */ o3(ja0 ja0Var, String str, d7 d7Var, byte b) {
        this.u = b;
        this.v = ja0Var;
        this.w = str;
        this.x = d7Var;
    }

    public final void X(Object obj) {
        byte b = this.u;
        d7 d7Var = this.x;
        String str = this.w;
        ja0 ja0Var = this.v;
        switch (b) {
            case u42.s /* 0 */:
                LinkedHashMap linkedHashMap = ja0Var.b;
                ArrayList arrayList = ja0Var.d;
                Object obj2 = linkedHashMap.get(str);
                if (obj2 == null) {
                    kp.j("Attempting to launch an unregistered ActivityResultLauncher with contract ", d7Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int intValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    ja0Var.b(intValue, d7Var, obj);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                LinkedHashMap linkedHashMap2 = ja0Var.b;
                ArrayList arrayList2 = ja0Var.d;
                Object obj3 = linkedHashMap2.get(str);
                if (obj3 == null) {
                    kp.j("Attempting to launch an unregistered ActivityResultLauncher with contract ", d7Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int intValue2 = ((Number) obj3).intValue();
                arrayList2.add(str);
                try {
                    ja0Var.b(intValue2, d7Var, obj);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str);
                    throw e2;
                }
        }
    }
}
