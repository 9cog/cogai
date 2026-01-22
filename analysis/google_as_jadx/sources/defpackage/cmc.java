package defpackage;

import j$.util.Iterator$EL;
import java.util.List;
import java.util.Locale;
import java.util.Map;
/* compiled from: PG */
/* renamed from: cmc  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cmc implements kza {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ cmc(cmw cmwVar, ckc ckcVar, int i) {
        this.c = i;
        this.b = cmwVar;
        this.a = ckcVar;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        Void r8 = (Void) obj;
                        cmw cmwVar = (cmw) this.b;
                        List list = cmwVar.o;
                        Object obj2 = this.a;
                        list.add(obj2);
                        if (!cmwVar.f.S()) {
                            ((ckc) obj2).f(cmwVar.g());
                        }
                        ckc ckcVar = (ckc) obj2;
                        ckcVar.aY(cmwVar.o());
                        if (cmwVar.f.S()) {
                            ckcVar.c(cmwVar.t());
                        } else {
                            if (!cmwVar.s()) {
                                cmwVar.d.p(false);
                            }
                            if (cmwVar.d.v()) {
                                ckcVar.d();
                            } else {
                                ckcVar.e();
                            }
                            ckcVar.c(cmwVar.t());
                        }
                        return null;
                    }
                    Void r82 = (Void) obj;
                    cmw cmwVar2 = (cmw) this.a;
                    Map map = cmwVar2.n;
                    Object obj3 = this.b;
                    cll cllVar = (cll) map.get(obj3);
                    if (cllVar == null) {
                        ((lpe) ((lpe) cmw.a.g()).j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl", "triggerLanguageResourcesDownload", 291, "PersistentLanguageManagerImpl.java")).v("triggerLanguageResourcesDownload(): resources for %s do not exist.", obj3);
                        return false;
                    } else if (cllVar == cll.DOWNLOADED) {
                        ((lpe) ((lpe) cmw.a.f()).j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl", "triggerLanguageResourcesDownload", 297, "PersistentLanguageManagerImpl.java")).v("triggerLanguageResourcesDownload(): resources for %s are already available on the device.", obj3);
                        return false;
                    } else {
                        cmwVar2.r((Locale) obj3, cll.DOWNLOADING);
                        return true;
                    }
                }
                if (Boolean.TRUE.equals((Boolean) obj)) {
                    Locale locale = (Locale) this.b;
                    if (cmw.b.equals(locale.toLanguageTag()) || ((cmw) this.a).d.f().contains(locale.toLanguageTag())) {
                        return cll.DOWNLOADED;
                    }
                }
                return cll.AVAILABLE_FOR_DOWNLOAD;
            }
            ((cmw) this.a).n.put(this.b, (cll) obj);
            return null;
        }
        Void r83 = (Void) obj;
        cmw cmwVar3 = (cmw) this.a;
        Map map2 = cmwVar3.n;
        Object obj4 = this.b;
        if (map2.get(obj4) != cll.DOWNLOADED) {
            ((lpe) ((lpe) cmw.a.f()).j("com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl", "setActiveLanguageAndUpdateListeners", 139, "PersistentLanguageManagerImpl.java")).v("setActiveLanguageAndUpdateListeners(): %s resources are missing, not set as active.", obj4);
        } else {
            cmwVar3.j.set(obj4);
            cmwVar3.d.n(((Locale) obj4).toLanguageTag());
            Iterator$EL.forEachRemaining(cmwVar3.o.iterator(), new cmf(obj4, 3));
            if (cmwVar3.d.v() && !cmwVar3.s()) {
                cmwVar3.j();
            }
        }
        return null;
    }

    public /* synthetic */ cmc(cmw cmwVar, Locale locale, int i) {
        this.c = i;
        this.a = cmwVar;
        this.b = locale;
    }
}
