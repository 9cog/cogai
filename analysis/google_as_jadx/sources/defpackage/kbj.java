package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.speech.RecognitionService;
import java.io.File;
/* compiled from: PG */
/* renamed from: kbj  reason: default package */
/* loaded from: classes.dex */
public final class kbj {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public kbj() {
    }

    public static final void c(jvu jvuVar) {
        try {
            jvuVar.a();
        } catch (RemoteException e) {
            ((lnz) ((lnz) ((lnz) jvv.a.g()).i(e)).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceWrapper$1", "logIfThrows", 203, "RecognitionServiceWrapper.java")).q();
        }
    }

    public final void a(final int i) {
        final RecognitionService.Callback callback = (RecognitionService.Callback) this.a;
        c(new jvu() { // from class: jvr
            @Override // defpackage.jvu
            public final void a() {
                callback.error(i);
            }
        });
        ((jvv) this.b).b.remove(this.a);
    }

    public final void b(Bundle bundle) {
        ((jvv) this.b).a();
        c(new jvs((RecognitionService.Callback) this.a, bundle, 3));
    }

    public final void d(final String str, File file, final Exception exc) {
        final ily o = ((ino) this.c).o();
        ikq ikqVar = (ikq) o;
        String str2 = ikqVar.a;
        final inc e = ((ino) this.c).e();
        exc.getMessage();
        file.length();
        ilh.a();
        String str3 = ikqVar.b;
        ((irh) this.a).i.d.c(new ihn() { // from class: irf
            @Override // defpackage.ihn
            public final void a(Object obj) {
                ((irj) obj).g(ily.this, str, e, exc);
            }
        });
    }

    public final void e(String str, File file) {
        ily o = ((ino) this.c).o();
        ikq ikqVar = (ikq) o;
        String str2 = ikqVar.a;
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/DownloadFetcher$DownloadState$1", "onSuccess", 385, "DownloadFetcher.java")).K("Download of %s for pack %s succeeded (%s bytes)", ina.k(str2, str), o.e(), ina.k(str2, Long.toString(((File) this.b).length())));
        long length = file.length();
        ilh.a();
        String str3 = ikqVar.b;
        ((irh) this.a).i.d.c(new irg(o, str, this.c, length, 0));
    }

    public final void f(final String str, final imf imfVar) {
        final ily o = ((ino) this.c).o();
        ikq ikqVar = (ikq) o;
        String str2 = ikqVar.a;
        final inc e = ((ino) this.c).e();
        final long length = ((File) this.b).length();
        ilh.a();
        String str3 = ikqVar.b;
        ((irh) this.a).i.d.c(new ihn() { // from class: ire
            @Override // defpackage.ihn
            public final void a(Object obj) {
                ((irj) obj).h(ily.this, str, e, length, imfVar);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [cji, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [dki, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [dki, java.lang.Object] */
    public final dki g() {
        lph lphVar = dno.a;
        if (this.b.T()) {
            ?? r5 = this.a;
            ((lpe) dno.a.l().j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsUiModule", "provideLayoutHelper", 29, "MultilangCaptionsUiModule.java")).s("provideLayoutHelper(): multilang enabled");
            return r5;
        }
        ?? r52 = this.c;
        ((lpe) dno.a.l().j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsUiModule", "provideLayoutHelper", 32, "MultilangCaptionsUiModule.java")).s("provideLayoutHelper(): multilang disabled, injecting EnglishOnly");
        return r52;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public kbj(ac acVar, bd bdVar, Activity activity) {
        this();
        this.c = acVar;
        this.a = bdVar;
        this.b = activity;
    }

    public /* synthetic */ kbj(cji cjiVar, dnn dnnVar, dlq dlqVar) {
        this.b = cjiVar;
        this.a = dnnVar;
        this.c = dlqVar;
    }

    public kbj(irh irhVar, ino inoVar, File file) {
        this.c = inoVar;
        this.b = file;
        this.a = irhVar;
    }

    public kbj(jvv jvvVar, RecognitionService.Callback callback, Intent intent) {
        this.a = callback;
        this.c = intent;
        this.b = jvvVar;
    }

    public kbj(kbk kbkVar, mpe mpeVar, kcj kcjVar) {
        this.c = mpeVar;
        this.a = kcjVar;
        this.b = kbkVar;
    }
}
