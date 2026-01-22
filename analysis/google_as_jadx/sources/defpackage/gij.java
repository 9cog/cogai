package defpackage;

import java.io.IOException;
import java.io.InputStream;
/* compiled from: PG */
/* renamed from: gij  reason: default package */
/* loaded from: classes.dex */
final class gij implements maa {
    final /* synthetic */ gil a;

    public gij(gil gilVar) {
        this.a = gilVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) gil.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/speech/audio/AiAiAudioController$2", "onFailure", (char) 235, "AiAiAudioController.java")).s("Failed to get input stream");
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        try {
            ((InputStream) obj).close();
        } catch (IOException e) {
            ((lpe) ((lpe) ((lpe) gil.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/speech/audio/AiAiAudioController$2", "onSuccess", (char) 228, "AiAiAudioController.java")).s("Failed to close input stream");
        }
        this.a.c.b();
    }
}
