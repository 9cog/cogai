package defpackage;

import com.google.android.apps.miphone.aiai.translate.settings.settingsui.captions.LiveCaptionLanguagePortalActivity;
import j$.util.Comparator;
import j$.util.List;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.function.Consumer;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: guh  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class guh implements Consumer {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ guh(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    kp kpVar = (kp) obj;
                    boolean z = kpVar instanceof gup;
                    lph lphVar = LiveCaptionLanguagePortalActivity.q;
                    if (z) {
                        Object obj2 = this.a;
                        gup gupVar = (gup) kpVar;
                        gupVar.f.clear();
                        gupVar.f.addAll(obj2);
                        List.EL.sort(gupVar.f, Comparator.CC.comparing(new Function() { // from class: gul
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo39andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            @Override // java.util.function.Function
                            public final Object apply(Object obj3) {
                                return gvo.c(((gsf) obj3).a);
                            }

                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }));
                        gupVar.o();
                        return;
                    }
                    return;
                }
                gsf gsfVar = (gsf) obj;
                ((lpe) LiveCaptionLanguagePortalActivity.q.l().j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "onCancelDownloadLanguage", 371, "LiveCaptionLanguagePortalActivity.java")).v("onCancelDownloadLanguage %s", gsfVar.a);
                ((LiveCaptionLanguagePortalActivity) this.a).u.a(gsfVar.a);
                return;
            }
            gsf gsfVar2 = (gsf) obj;
            ((lpe) LiveCaptionLanguagePortalActivity.q.l().j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "onDeleteLanguage", 376, "LiveCaptionLanguagePortalActivity.java")).v("onDeleteLanguage %s", gsfVar2.a);
            ((LiveCaptionLanguagePortalActivity) this.a).u.l(gsfVar2.a);
            return;
        }
        kp kpVar2 = (kp) obj;
        lph lphVar2 = LiveCaptionLanguagePortalActivity.q;
        if (kpVar2 instanceof gup) {
            gup gupVar2 = (gup) kpVar2;
            for (int i2 = 0; i2 < gupVar2.f.size(); i2++) {
                Object obj3 = this.a;
                if (((gsf) obj3).a.equals(((gsf) gupVar2.f.get(i2)).a)) {
                    gupVar2.f.set(i2, obj3);
                    gupVar2.p(i2);
                }
            }
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
