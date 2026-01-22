package defpackage;

import j$.util.Optional;
import java.util.Locale;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: gvk  reason: default package */
/* loaded from: classes.dex */
public final class gvk implements clw {
    final /* synthetic */ gvl a;

    public gvk(gvl gvlVar) {
        this.a = gvlVar;
    }

    @Override // defpackage.clo
    public final void aY(final lgy lgyVar) {
        ((lpe) gvl.a.l().j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$LanguagesModelChangedListener", "onLanguageStatesChanged", 397, "LiveCaptionSettingPortalViewModelImpl.java")).v("Captions onLanguageStatesChanged(), map : [%s]", lgyVar);
        mgb.L(new Runnable() { // from class: gvj
            @Override // java.lang.Runnable
            public final void run() {
                gvk gvkVar = gvk.this;
                gvkVar.a.o.clear();
                gvkVar.a.o.putAll(lgyVar);
                for (Map.Entry entry : gvkVar.a.o.entrySet()) {
                    if (((cll) entry.getValue()).equals(cll.DOWNLOADING)) {
                        gvkVar.a.g.i((Object) false);
                        return;
                    }
                }
                gvkVar.a.g.i((Object) true);
            }
        }, this.a.b);
    }

    @Override // defpackage.clw
    public final /* synthetic */ void a() {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void f() {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void g() {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void i() {
    }

    @Override // defpackage.clo
    public final /* synthetic */ void c(boolean z) {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void d(Locale locale) {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void j(Locale locale) {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void k(Optional optional, dzi dziVar) {
    }
}
