package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class ea0 implements g64 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ea0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.g64
    public final Bundle a() {
        dm3[] dm3VarArr;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case u42.s /* 0 */:
                Bundle bundle = new Bundle();
                ja0 ja0Var = ((la0) obj).w;
                ja0Var.getClass();
                LinkedHashMap linkedHashMap = ja0Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(ja0Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(ja0Var.g));
                return bundle;
            case 1:
                Map e = ((x54) obj).e();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : e.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle2.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle2;
            default:
                k5 k5Var = (k5) obj;
                for (Map.Entry entry2 : v23.c0((LinkedHashMap) k5Var.d).entrySet()) {
                    k5Var.k(((kn4) entry2.getValue()).getValue(), (String) entry2.getKey());
                }
                for (Map.Entry entry3 : v23.c0((LinkedHashMap) k5Var.b).entrySet()) {
                    k5Var.k(((g64) entry3.getValue()).a(), (String) entry3.getKey());
                }
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) k5Var.a;
                if (linkedHashMap2.isEmpty()) {
                    dm3VarArr = new dm3[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap2.size());
                    for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
                        arrayList.add(new dm3((String) entry4.getKey(), entry4.getValue()));
                    }
                    dm3VarArr = (dm3[]) arrayList.toArray(new dm3[0]);
                }
                return x92.m((dm3[]) Arrays.copyOf(dm3VarArr, dm3VarArr.length));
        }
    }
}
