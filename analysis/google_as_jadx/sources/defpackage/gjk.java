package defpackage;

import com.google.android.apps.miphone.aiai.speech.languagepacks.SpeechSuperpackDirGenerator;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: gjk  reason: default package */
/* loaded from: classes.dex */
public final class gjk implements maa {
    final /* synthetic */ String a;
    final /* synthetic */ SpeechSuperpackDirGenerator b;

    public gjk(SpeechSuperpackDirGenerator speechSuperpackDirGenerator, String str) {
        this.a = str;
        this.b = speechSuperpackDirGenerator;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) SpeechSuperpackDirGenerator.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator$1", "onFailure", (char) 130, "SpeechSuperpackDirGenerator.java")).s("Failed to check Speech Superpacks");
        this.b.g();
    }

    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        this.b.g();
        if (((Optional) obj).isPresent()) {
            SpeechSuperpackDirGenerator speechSuperpackDirGenerator = this.b;
            if (speechSuperpackDirGenerator.b() != ((gjm) speechSuperpackDirGenerator.b.f()).f) {
                this.b.i();
                return;
            } else {
                ((lpe) ((lpe) SpeechSuperpackDirGenerator.a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator$1", "onSuccess", 120, "SpeechSuperpackDirGenerator.java")).v("Language pack in system locale [%s] is up-to-date", this.a);
                return;
            }
        }
        ((lpe) ((lpe) SpeechSuperpackDirGenerator.a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator$1", "onSuccess", 123, "SpeechSuperpackDirGenerator.java")).v("Pre-download language pack in system locale [%s]", this.a);
        this.b.e(this.a, false);
    }
}
