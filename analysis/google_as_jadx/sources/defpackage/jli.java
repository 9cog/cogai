package defpackage;

import android.content.Context;
import android.content.Intent;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: jli  reason: default package */
/* loaded from: classes.dex */
public final class jli implements maa {
    private final Context a;
    private final String b;
    private final int c;

    public jli(Context context, String str, int i) {
        ogo.e(context, "context");
        ogo.e(str, "locale");
        this.a = context;
        this.b = str;
        this.c = i;
    }

    private final void c(int i) {
        Intent intent = new Intent("com.google.recognition.action.LANGUAGE_DOWNLOAD_COMPLETE");
        mns createBuilder = jpx.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        jpx jpxVar = (jpx) createBuilder.b;
        jpxVar.c = i - 1;
        jpxVar.b |= 1;
        Intent putExtra = intent.putExtra("com.google.recognition.extra.LANGUAGE_DOWNLOAD_RESULT", ((jpx) createBuilder.m()).toByteArray()).putExtra("android.speech.extra.LANGUAGE", this.b);
        ogo.d(putExtra, "putExtra(...)");
        this.a.sendBroadcast(putExtra);
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ogo.e(th, "throwable");
        ((lpe) ((lpe) jlp.a.g()).i(th)).E("LanguagePack [%s %d] download threw error.", this.b, this.c);
        c(3);
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        jkw jkwVar = (jkw) obj;
        ((lpe) jlp.a.f()).E("LanguagePack [%s %d] completely downloaded.", this.b, this.c);
        c(2);
    }
}
