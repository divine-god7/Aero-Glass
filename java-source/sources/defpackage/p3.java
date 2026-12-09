package defpackage;

import android.os.Bundle;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class p3 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Serializable r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ p3(Object obj, Object obj2, Serializable serializable, Object obj3, Object obj4, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = serializable;
        this.s = obj3;
        this.t = obj4;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        byte b2 = 0;
        Object obj2 = this.t;
        Object obj3 = this.s;
        Serializable serializable = this.r;
        Object obj4 = this.q;
        Object obj5 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                j3 j3Var = (j3) obj5;
                ja0 ja0Var = (ja0) obj4;
                String str = (String) serializable;
                d7 d7Var = (d7) obj3;
                q3 q3Var = new q3((w83) obj2);
                Bundle bundle = ja0Var.g;
                str.getClass();
                ja0Var.c(str);
                ja0Var.e.put(str, new m3(q3Var, d7Var));
                LinkedHashMap linkedHashMap = ja0Var.f;
                if (linkedHashMap.containsKey(str)) {
                    Object obj6 = linkedHashMap.get(str);
                    linkedHashMap.remove(str);
                    q3Var.b(obj6);
                }
                b3 b3Var = (b3) w70.H(bundle, str, b3.class);
                if (b3Var != null) {
                    bundle.remove(str);
                    q3Var.b(d7Var.G(b3Var.p, b3Var.o));
                }
                j3Var.a = new o3(ja0Var, str, d7Var, (byte) 1);
                return new r3(j3Var, b2);
            default:
                List list = (List) obj5;
                y02 y02Var = (y02) obj4;
                HashSet hashSet = (HashSet) serializable;
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) obj3;
                jz1 jz1Var = (jz1) obj;
                jz1Var.getClass();
                c00 c00Var = new c00(obj2, (Object) linkedHashMap2, (byte) 3);
                ArrayList c = jz1Var.c();
                int size = c.size();
                int i = 0;
                while (i < size) {
                    Object obj7 = c.get(i);
                    i++;
                    gz1 gz1Var = (gz1) obj7;
                    if (gz1Var instanceof tk) {
                        uk ukVar = ((tk) gz1Var).b;
                        ukVar.getClass();
                        if (!y02.f(linkedHashMap2, ukVar.c) && !hashSet.contains(ukVar)) {
                            jz1Var = jz1Var.v(gz1Var.getId());
                        }
                    } else if (gz1Var instanceof wg4) {
                        xg4 xg4Var = ((wg4) gz1Var).b;
                        if (!((Boolean) c00Var.f(xg4Var.b(), Long.valueOf(xg4Var.c()))).booleanValue()) {
                            jz1Var = jz1Var.v(gz1Var.getId());
                        }
                    } else if (gz1Var instanceof jc5) {
                        fd5 fd5Var = ((jc5) gz1Var).c;
                        if (!((Boolean) c00Var.f(fd5Var.b(), Long.valueOf(fd5Var.c()))).booleanValue()) {
                            jz1Var = jz1Var.v(gz1Var.getId());
                        }
                    } else if (!(gz1Var instanceof id1) && !(gz1Var instanceof tq1) && !(gz1Var instanceof pd5) && !(gz1Var instanceof m61)) {
                        kp.r();
                        return null;
                    }
                }
                return jz1Var.r(list, (cu1) y02Var.q.o.getValue(), 0);
        }
    }
}
