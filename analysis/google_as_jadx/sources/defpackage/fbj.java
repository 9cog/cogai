package defpackage;

import j$.util.Collection;
import j$.util.stream.Stream;
/* compiled from: PG */
/* renamed from: fbj  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class fbj implements Runnable {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ fbj(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            fbo fboVar = (fbo) this.a;
            fboVar.c.clear();
            Stream map = Collection.EL.stream(fboVar.a.c()).filter(new fbe(0)).map(new fbf(1));
            int i = lgq.d;
            fboVar.c.addAll((java.util.Collection) map.collect(led.a));
            ((lpe) ((lpe) flu.a.f()).j("com/google/android/apps/miphone/aiai/echo/people/sharesheet/EchoSharesheetPredictorImpl", "reloadEventCache", 358, "EchoSharesheetPredictorImpl.java")).s("EchoSharesheetPredictorImpl reloadEventCache");
            return;
        }
        this.a.clear();
    }
}
