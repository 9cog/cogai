package defpackage;

import com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib;
/* compiled from: PG */
/* renamed from: grm  reason: default package */
/* loaded from: classes.dex */
final class grm implements maa {
    final /* synthetic */ grn a;

    public grm(grn grnVar) {
        this.a = grnVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) grn.a.h()).j("com/google/android/apps/miphone/aiai/textclassifier/tclib/impl/TextClassifierLibProviderImpl$1", "onFailure", 126, "TextClassifierLibProviderImpl.java")).s("[TextClassifierLibProviderImpl]: setTcLibModelDownloadListener: Failed to initialize TcLib model download.");
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        TextClassifierLib textClassifierLib = (TextClassifierLib) obj;
        synchronized (this.a) {
            grn grnVar = this.a;
            grnVar.c.a(grnVar.f, grnVar.b, grnVar.d, grnVar.e);
        }
    }
}
