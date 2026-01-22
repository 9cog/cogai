package defpackage;

import j$.nio.file.Files;
import j$.nio.file.LinkOption;
import j$.nio.file.Path;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: csn  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class csn implements kza {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ csn(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                csy csyVar = (csy) obj;
                if (!Files.isDirectory(Path.CC.of(csyVar.a, "langid"), new LinkOption[0])) {
                    ((lpe) csz.a.l().j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl", "getModelInfoWithLangIdDirectory", 285, "CaptionsResourceManagerImpl.java")).s("getModelInfoWithLangIdDirectory(): lang-id is not supported");
                    return Optional.empty();
                }
                Object obj2 = this.a;
                ((lpe) csz.a.l().j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl", "getModelInfoWithLangIdDirectory", 288, "CaptionsResourceManagerImpl.java")).t("getModelInfoWithLangIdDirectory(): model version with lang-id is: %s", csyVar.b);
                return Optional.of(((csz) obj2).i(csyVar));
            }
            csy csyVar2 = (csy) obj;
            ((lpe) ((lpe) csz.a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl", "getAsrModelInfo", 240, "CaptionsResourceManagerImpl.java")).t("getAsrModelInfo(): model version is: %s", csyVar2.b);
            return ((csz) this.a).i(csyVar2);
        }
        Void r6 = (Void) obj;
        lph lphVar = csz.a;
        return this.a;
    }
}
