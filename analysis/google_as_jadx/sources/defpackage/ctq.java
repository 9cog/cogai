package defpackage;

import android.util.Pair;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ctq  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ctq implements lzc {
    public final /* synthetic */ ctx a;
    private final /* synthetic */ int b;

    public /* synthetic */ ctq(ctx ctxVar, int i) {
        this.b = i;
        this.a = ctxVar;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [dgf, java.lang.Object] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        man a;
        if (this.b != 0) {
            final Set set = (Set) obj;
            ctx ctxVar = this.a;
            ctxVar.h.isPresent();
            ((lpe) ((lpe) ctx.a.e()).j("com/google/android/apps/miphone/aiai/captions/resources/trigger/impl/CaptionsDownloadTriggerImpl", "maybeFetchTtsLangModels", 295, "CaptionsDownloadTriggerImpl.java")).v("CaptionsDownloadTriggerImpl::maybeFetchTtsLangModels(): Fetcher provided: %s", true);
            if (ctxVar.h.isEmpty()) {
                a = mgb.I(false);
            } else {
                a = ctxVar.h.get().a(set);
            }
            return lys.g(lys.h(maf.q(a), new ctq(ctxVar, 0), ctxVar.d), new kza() { // from class: ctr
                @Override // defpackage.kza
                public final Object a(Object obj2) {
                    lph lphVar = ctx.a;
                    return new Pair(set, (Set) obj2);
                }
            }, ctxVar.d);
        }
        Boolean bool = (Boolean) obj;
        return this.a.e.g();
    }
}
