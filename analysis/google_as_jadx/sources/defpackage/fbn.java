package defpackage;

import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: fbn  reason: default package */
/* loaded from: classes.dex */
final class fbn implements maa {
    final /* synthetic */ Consumer a;

    public fbn(Consumer consumer) {
        this.a = consumer;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) flu.a.h()).i(th)).j("com/google/android/apps/miphone/aiai/echo/people/sharesheet/EchoSharesheetPredictorImpl$3", "onFailure", (char) 280, "EchoSharesheetPredictorImpl.java")).s("Failed to get prediction update from both paths.");
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        this.a.accept((ewx) obj);
    }
}
