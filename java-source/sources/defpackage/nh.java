package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class nh {
    public static final mh f;
    public final List a;
    public final List b;
    public final boolean c;
    public final gr4 d;
    public final gr4 e;

    static {
        String.CASE_INSENSITIVE_ORDER.getClass();
        f = new mh(new mh(new mh(new qd3((byte) 2), (byte) 0), (byte) 1), (byte) 2);
    }

    public nh(List list, List list2, boolean z) {
        list.getClass();
        this.a = list;
        this.b = list2;
        this.c = z;
        final byte b = 0;
        this.d = new gr4(new zf1(this) { // from class: lh
            public final /* synthetic */ nh p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b2 = b;
                int i = 0;
                nh nhVar = this.p;
                switch (b2) {
                    case u42.s /* 0 */:
                        List list3 = nhVar.a;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list3) {
                            if (((aw3) obj).a()) {
                                arrayList.add(obj);
                            }
                        }
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            hashSet.add(Long.valueOf(((aw3) obj2).a));
                        }
                        List list4 = nhVar.b;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : list4) {
                            bk bkVar = (bk) obj3;
                            if (hashSet.contains(Long.valueOf(bkVar.a.c)) && !bkVar.i) {
                                arrayList2.add(obj3);
                            }
                        }
                        return arrayList2;
                    default:
                        List list5 = nhVar.a;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj4 : list5) {
                            if (((aw3) obj4).a()) {
                                arrayList3.add(obj4);
                            }
                        }
                        HashSet hashSet2 = new HashSet();
                        int size2 = arrayList3.size();
                        while (i < size2) {
                            Object obj5 = arrayList3.get(i);
                            i++;
                            hashSet2.add(Long.valueOf(((aw3) obj5).a));
                        }
                        List list6 = nhVar.b;
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj6 : list6) {
                            bk bkVar2 = (bk) obj6;
                            if (hashSet2.contains(Long.valueOf(bkVar2.a.c)) && bkVar2.i) {
                                arrayList4.add(obj6);
                            }
                        }
                        return arrayList4;
                }
            }
        });
        final byte b2 = 1;
        this.e = new gr4(new zf1(this) { // from class: lh
            public final /* synthetic */ nh p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b22 = b2;
                int i = 0;
                nh nhVar = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        List list3 = nhVar.a;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list3) {
                            if (((aw3) obj).a()) {
                                arrayList.add(obj);
                            }
                        }
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            hashSet.add(Long.valueOf(((aw3) obj2).a));
                        }
                        List list4 = nhVar.b;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : list4) {
                            bk bkVar = (bk) obj3;
                            if (hashSet.contains(Long.valueOf(bkVar.a.c)) && !bkVar.i) {
                                arrayList2.add(obj3);
                            }
                        }
                        return arrayList2;
                    default:
                        List list5 = nhVar.a;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj4 : list5) {
                            if (((aw3) obj4).a()) {
                                arrayList3.add(obj4);
                            }
                        }
                        HashSet hashSet2 = new HashSet();
                        int size2 = arrayList3.size();
                        while (i < size2) {
                            Object obj5 = arrayList3.get(i);
                            i++;
                            hashSet2.add(Long.valueOf(((aw3) obj5).a));
                        }
                        List list6 = nhVar.b;
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj6 : list6) {
                            bk bkVar2 = (bk) obj6;
                            if (hashSet2.contains(Long.valueOf(bkVar2.a.c)) && bkVar2.i) {
                                arrayList4.add(obj6);
                            }
                        }
                        return arrayList4;
                }
            }
        });
    }

    public final List a() {
        return (List) this.d.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nh)) {
            return false;
        }
        nh nhVar = (nh) obj;
        return x92.j(this.a, nhVar.a) && this.b.equals(nhVar.b) && this.c == nhVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + yk2.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppCatalog(profiles=");
        sb.append(this.a);
        sb.append(", apps=");
        sb.append(this.b);
        sb.append(", isLive=");
        return yk2.g(sb, this.c, ")");
    }
}
