package defpackage;

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dx5 extends yl6 {
    public long q;
    public String r;

    @Override // defpackage.yl6
    public final boolean S() {
        Calendar calendar = Calendar.getInstance();
        this.q = (calendar.get(16) + calendar.get(15)) / 60000;
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        StringBuilder sb = new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length());
        sb.append(lowerCase);
        sb.append('-');
        sb.append(lowerCase2);
        this.r = sb.toString();
        return false;
    }

    public final long V() {
        T();
        return this.q;
    }

    public final String W() {
        T();
        return this.r;
    }
}
