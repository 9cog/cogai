package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: efx  reason: default package */
/* loaded from: classes.dex */
public final class efx {
    public static final String a;
    public static final String[] b;

    static {
        String lowerCase = Locale.JAPANESE.getLanguage().toLowerCase(Locale.ENGLISH);
        a = lowerCase;
        b = new String[]{Locale.ENGLISH.getLanguage().toLowerCase(Locale.ENGLISH), "pr", Locale.FRENCH.getLanguage().toLowerCase(Locale.ENGLISH), Locale.ITALIAN.getLanguage().toLowerCase(Locale.ENGLISH), Locale.GERMAN.getLanguage().toLowerCase(Locale.ENGLISH), "es", lowerCase, Locale.SIMPLIFIED_CHINESE.getLanguage().toLowerCase(Locale.ENGLISH), Locale.CHINESE.getLanguage().toLowerCase(Locale.ENGLISH), Locale.KOREAN.getLanguage().toLowerCase(Locale.ENGLISH)};
    }

    public static Locale a(String str) {
        String[] split = str.split("-", -1);
        int length = split.length;
        if (length == 1) {
            return new Locale(split[0]);
        }
        if (length == 2) {
            return new Locale(split[0], split[1]);
        }
        return Locale.ROOT;
    }
}
