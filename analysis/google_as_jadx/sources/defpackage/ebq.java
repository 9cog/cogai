package defpackage;

import java.util.List;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: ebq  reason: default package */
/* loaded from: classes.dex */
final class ebq extends ogp implements oft {
    final /* synthetic */ List a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ebq(List list, int i) {
        super(1);
        this.b = i;
        this.a = list;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                String str = (String) obj;
                ogo.e(str, "v");
                Object obj2 = this.a.get(3);
                ogo.d(obj2, "get(...)");
                Locale locale = Locale.US;
                ogo.d(locale, "US");
                String upperCase = ((String) obj2).toUpperCase(locale);
                ogo.d(upperCase, "toUpperCase(...)");
                return Boolean.valueOf(ogo.i(str, upperCase));
            }
            String str2 = (String) obj;
            ogo.e(str2, "v");
            Object obj3 = this.a.get(0);
            ogo.d(obj3, "get(...)");
            Locale locale2 = Locale.US;
            ogo.d(locale2, "US");
            String upperCase2 = ((String) obj3).toUpperCase(locale2);
            ogo.d(upperCase2, "toUpperCase(...)");
            return Boolean.valueOf(ogo.i(str2, upperCase2));
        }
        String str3 = (String) obj;
        ogo.e(str3, "v");
        Object obj4 = this.a.get(2);
        ogo.d(obj4, "get(...)");
        Locale locale3 = Locale.US;
        ogo.d(locale3, "US");
        String lowerCase = ((String) obj4).toLowerCase(locale3);
        ogo.d(lowerCase, "toLowerCase(...)");
        return Boolean.valueOf(ogo.i(str3, lowerCase));
    }
}
