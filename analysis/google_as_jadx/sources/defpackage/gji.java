package defpackage;

import com.google.android.apps.miphone.aiai.speech.languagepacks.SpeechSuperpackDirGenerator;
import j$.util.Optional;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: gji  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gji implements Callable {
    public final /* synthetic */ SpeechSuperpackDirGenerator a;
    public final /* synthetic */ String b;
    private final /* synthetic */ int c;

    public /* synthetic */ gji(SpeechSuperpackDirGenerator speechSuperpackDirGenerator, String str, int i) {
        this.c = i;
        this.a = speechSuperpackDirGenerator;
        this.b = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        if (this.c != 0) {
            return Optional.ofNullable(this.a.c(this.b));
        }
        return Optional.ofNullable(this.a.c(this.b));
    }
}
