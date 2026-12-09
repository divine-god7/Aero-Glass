package defpackage;

import android.os.LocaleList;
import android.text.style.LocaleSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class r37 {
    public static LocaleSpan a(du2 du2Var) {
        ArrayList arrayList = new ArrayList(w70.s(du2Var, 10));
        Iterator it = du2Var.o.iterator();
        while (it.hasNext()) {
            arrayList.add(((cu2) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    public static void b(wc wcVar, du2 du2Var) {
        ArrayList arrayList = new ArrayList(w70.s(du2Var, 10));
        Iterator it = du2Var.o.iterator();
        while (it.hasNext()) {
            arrayList.add(((cu2) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        wcVar.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}
