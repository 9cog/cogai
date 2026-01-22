package defpackage;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
/* compiled from: PG */
/* renamed from: csp  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class csp implements lzc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ csp(csz cszVar, crj crjVar, int i) {
        this.c = i;
        this.b = cszVar;
        this.a = crjVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, crj] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2, types: [iwa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8, types: [iwa, java.lang.Object] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        if (this.c != 0) {
            ?? r0 = this.a;
            csz cszVar = (csz) this.b;
            csu csuVar = new csu(cszVar, r0);
            ((csx) obj).b.g(csuVar);
            cszVar.i.put(r0, csuVar);
            return mai.a;
        }
        ?? r9 = ((csx) obj).b;
        csz cszVar2 = (csz) this.a;
        boolean z = true;
        final boolean n = cszVar2.n(r9, true);
        if (!n) {
            ((lpe) ((lpe) csz.a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl", "areResourcesAvailableOnDeviceInternal", 481, "CaptionsResourceManagerImpl.java")).s("areResourcesAvailableOnDevice(): Missing mandatory resources");
        }
        if (cszVar2.d.aj()) {
            return lys.g(((crl) cszVar2.e.get()).c(), new kza() { // from class: csl
                @Override // defpackage.kza
                public final Object a(Object obj2) {
                    lph lphVar = csz.a;
                    boolean z2 = false;
                    if (((Boolean) obj2).booleanValue() && n) {
                        z2 = true;
                    }
                    return Boolean.valueOf(z2);
                }
            }, cszVar2.g);
        }
        ?? r8 = this.b;
        HashSet hashSet = new HashSet();
        for (Locale locale : r8) {
            if (!cszVar2.p(r9, locale, true)) {
                hashSet.add(locale);
            }
        }
        if (!hashSet.isEmpty()) {
            ((lpe) ((lpe) csz.a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl", "areSuperpacksLanguageResourcesAvailable", 742, "CaptionsResourceManagerImpl.java")).v("areSuperpacksLanguageResourcesAvailable(): Missing language resources of locales: %s", hashSet);
        }
        return mgb.I(Boolean.valueOf((hashSet.isEmpty() && n) ? false : false));
    }

    public /* synthetic */ csp(csz cszVar, Set set, int i) {
        this.c = i;
        this.a = cszVar;
        this.b = set;
    }
}
