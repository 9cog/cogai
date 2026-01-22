package defpackage;

import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Locale;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: jre  reason: default package */
/* loaded from: classes.dex */
public final class jre {
    public static final lob a = lob.m("com/google/android/libraries/speech/modelmanager/languagepack/ScheduleDownloadHelper");
    public final Optional b;
    private final jqb c;
    private final mar d;
    private final ggp e;

    public jre(jqb jqbVar, ggp ggpVar, mar marVar, Optional optional) {
        this.e = ggpVar;
        this.c = jqbVar;
        this.d = marVar;
        this.b = optional;
    }

    public static final void b(Optional optional, final int i) {
        optional.ifPresent(new Consumer() { // from class: jqz
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((bdy) obj).B(i);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    public final void a(String str, Locale locale, jkw jkwVar, Optional optional, boolean z) {
        hun hunVar;
        ((lnz) ((lnz) a.f().h(lpi.a, "ScheduleDownloadHelper")).j("com/google/android/libraries/speech/modelmanager/languagepack/ScheduleDownloadHelper", "scheduleDownload", 53, "ScheduleDownloadHelper.java")).s("start scheduling languagePack download");
        this.b.ifPresent(new jra(1));
        jqk jqkVar = new jqk(optional, this.b, jkwVar, this.d, this.e);
        String languageTag = locale.toLanguageTag();
        Optional of = Optional.of(jqkVar);
        int i = jkwVar.b;
        ((lpe) ((lpe) jqb.a.b()).j("com/google/android/libraries/speech/modelmanager/languagepack/LanguagePackChooser", "scheduleInstall", 134, "LanguagePackChooser.java")).E("#scheduleInstall [%s, %d]", languageTag, i);
        Optional empty = Optional.empty();
        of.isPresent();
        kzi h = kzi.h(of.get());
        if (z) {
            hunVar = hun.DOWNLOAD_ONLY_ON_WIFI;
        } else {
            hunVar = hun.DOWNLOAD_ON_ANY_NETWORK;
        }
        jqb jqbVar = this.c;
        knj.E(knj.C(jqbVar.b.e(languageTag, i, empty, h, Optional.of(hunVar)), new kza() { // from class: jpy
            @Override // defpackage.kza
            public final Object a(Object obj) {
                return ((ict) obj).a;
            }
        }, jqbVar.c), new jrd(this, optional), this.d);
    }
}
