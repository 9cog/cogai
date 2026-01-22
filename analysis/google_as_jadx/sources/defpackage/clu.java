package defpackage;

import android.os.LocaleList;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: clu  reason: default package */
/* loaded from: classes.dex */
public final class clu {
    public static final lph a = flc.a;
    public static final Locale b;
    public static final Locale c;
    public static final Locale d;
    public static final Locale e;
    public static final Locale f;
    public static final Locale g;
    public static final Locale h;
    public static final Locale i;
    public static final Locale j;
    public static final Locale k;
    public static final Locale l;
    public static final Locale m;
    public static final Locale n;
    public static final lgy o;
    private static final lgy p;
    private static final lgy q;
    private static final lgy r;

    static {
        Locale forLanguageTag = Locale.forLanguageTag("zh-Hant-TW");
        b = forLanguageTag;
        Locale forLanguageTag2 = Locale.forLanguageTag("zh-Hans-CN");
        c = forLanguageTag2;
        Locale forLanguageTag3 = Locale.forLanguageTag("zh");
        d = forLanguageTag3;
        Locale forLanguageTag4 = Locale.forLanguageTag("cmn-Hant-TW");
        e = forLanguageTag4;
        Locale forLanguageTag5 = Locale.forLanguageTag("cmn-Hans-CN");
        f = forLanguageTag5;
        Locale forLanguageTag6 = Locale.forLanguageTag("zh-Hant");
        g = forLanguageTag6;
        Locale forLanguageTag7 = Locale.forLanguageTag("zh-Hans");
        h = forLanguageTag7;
        Locale forLanguageTag8 = Locale.forLanguageTag("cmn-Hant");
        i = forLanguageTag8;
        Locale forLanguageTag9 = Locale.forLanguageTag("cmn-Hans");
        j = forLanguageTag9;
        Locale forLanguageTag10 = Locale.forLanguageTag("ar-x-gulf");
        k = forLanguageTag10;
        Locale forLanguageTag11 = Locale.forLanguageTag("ar");
        l = forLanguageTag11;
        Locale forLanguageTag12 = Locale.forLanguageTag("no-NO");
        m = forLanguageTag12;
        Locale forLanguageTag13 = Locale.forLanguageTag("nb-NO");
        n = forLanguageTag13;
        p = lgy.l(forLanguageTag4, forLanguageTag, forLanguageTag5, forLanguageTag3, forLanguageTag13, forLanguageTag12);
        q = lgy.l(forLanguageTag4, Locale.TRADITIONAL_CHINESE, forLanguageTag5, Locale.SIMPLIFIED_CHINESE, forLanguageTag10, forLanguageTag11);
        r = lgy.j(forLanguageTag5, lgq.n(new kzj(forLanguageTag5, lgq.n(forLanguageTag7, forLanguageTag9)), new kzj(forLanguageTag4, lgq.n(forLanguageTag6, forLanguageTag8))));
        o = lgy.n(forLanguageTag6, forLanguageTag4, forLanguageTag, forLanguageTag4, forLanguageTag8, forLanguageTag4, forLanguageTag7, forLanguageTag5, forLanguageTag2, forLanguageTag5, forLanguageTag9, forLanguageTag5);
    }

    public static lhz a(lgy lgyVar) {
        return (lhz) Collection.EL.stream(lgyVar.entrySet()).filter(new Predicate() { // from class: cls
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                lph lphVar = clu.a;
                if (((Map.Entry) obj).getValue() == cll.DOWNLOADED) {
                    return true;
                }
                return false;
            }
        }).map(new Function() { // from class: clt
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (Locale) ((Map.Entry) obj).getKey();
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(led.b);
    }

    public static String b(Locale locale) {
        return gvo.c(c(locale));
    }

    public static String c(Locale locale) {
        String language;
        Locale locale2 = (Locale) p.getOrDefault(locale, locale);
        if (locale2.getLanguage().equals("in")) {
            language = "id";
        } else {
            language = locale2.getLanguage();
        }
        if (locale2.getScript().isEmpty()) {
            return language;
        }
        return String.format("%s_%s", language, locale2.getScript());
    }

    public static Locale d(Locale locale, LocaleList localeList, cji cjiVar) {
        lgy lgyVar = r;
        int i2 = lgq.d;
        for (kzj kzjVar : (List) lgyVar.getOrDefault(locale, lmc.a)) {
            if (cjiVar.v().contains(kzjVar.a)) {
                for (Locale locale2 : (List) kzjVar.b) {
                    int size = localeList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        Locale locale3 = localeList.get(i3);
                        if (g(locale2, locale3)) {
                            lph lphVar = a;
                            ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/captions/language/LanguageUtils", "isLanguageInSystemLocaleList", 251, "LanguageUtils.java")).v("isLanguageInSystemLocaleList(): find matched locale %s", locale3);
                            Locale locale4 = (Locale) kzjVar.a;
                            ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/captions/language/LanguageUtils", "getSubstitutionLangIdLocaleBySystemLocales", 235, "LanguageUtils.java")).G("getSubstitutionLangIdLocaleBySystemLocales(): switch from %s to %s", locale, locale4);
                            return locale4;
                        }
                    }
                }
                continue;
            }
        }
        return locale;
    }

    public static Locale e(Locale locale) {
        return (Locale) q.getOrDefault(locale, locale);
    }

    public static Locale f(Locale locale) {
        return (Locale) q.getOrDefault(locale, locale);
    }

    public static boolean g(Locale locale, Locale locale2) {
        String language = locale.getLanguage();
        String country = locale.getCountry();
        String script = locale.getScript();
        String variant = locale.getVariant();
        if (!knj.u(language, locale2.getLanguage())) {
            return false;
        }
        if (!country.isEmpty() && !country.equals(locale2.getCountry())) {
            return false;
        }
        if (!script.isEmpty() && !knj.u(script, locale2.getScript())) {
            return false;
        }
        if (!variant.isEmpty() && !knj.u(variant, locale2.getVariant())) {
            return false;
        }
        return true;
    }
}
