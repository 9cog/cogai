package defpackage;

import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: jqk  reason: default package */
/* loaded from: classes.dex */
public final class jqk implements hux {
    public static final lob a = lob.m("com/google/android/libraries/speech/modelmanager/languagepack/ModelDownloadCallback");
    public final jkw b;
    public final long c;
    public final Optional d;
    public final mar e;
    public final Optional f;
    public int g;
    public map i;
    public final bdy k = new bdy((char[]) null, (byte[]) null);
    public boolean h = false;
    public boolean j = false;

    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, hdy] */
    public jqk(final Optional optional, Optional optional2, jkw jkwVar, final mar marVar, ggp ggpVar) {
        this.d = optional;
        this.b = jkwVar;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        mns createBuilder = mnj.a.createBuilder();
        long j = ((git) ggpVar.a.f()).u;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        ((mnj) createBuilder.b).b = j;
        long millis = timeUnit.toMillis(((mnj) createBuilder.m()).b);
        this.c = millis;
        this.e = marVar;
        this.f = optional2;
        this.i = marVar.d(kwy.d(new Runnable() { // from class: jqg
            @Override // java.lang.Runnable
            public final void run() {
                jqk jqkVar = jqk.this;
                jqkVar.k.p(new jqh(jqkVar, optional, 0), marVar);
            }
        }), millis, TimeUnit.MILLISECONDS);
    }

    @Override // defpackage.hux
    public final void a(hug hugVar) {
        this.k.p(new jqe(this, 2), this.e);
    }

    @Override // defpackage.hux
    public final void b(Throwable th) {
        this.k.p(new jqh(this, th, 1), this.e);
    }

    @Override // defpackage.hux
    public final void c(final long j) {
        this.k.p(new lzb() { // from class: jqj
            @Override // defpackage.lzb
            public final man a() {
                final jqk jqkVar = jqk.this;
                if (!jqkVar.h) {
                    jqkVar.i.cancel(false);
                    jqkVar.i = jqkVar.e.d(kwy.d(new Runnable() { // from class: jqi
                        @Override // java.lang.Runnable
                        public final void run() {
                            jqk jqkVar2 = jqk.this;
                            jqkVar2.k.p(new jqe(jqkVar2, 1), jqkVar2.e);
                        }
                    }), jqkVar.c, TimeUnit.MILLISECONDS);
                    if (!jqkVar.j) {
                        jqkVar.f.ifPresent(new jqf(1));
                        jqkVar.j = true;
                    }
                    jqkVar.g = (int) ((j * 100) / jqkVar.b.e);
                    ((lnz) ((lnz) jqk.a.f().h(lpi.a, "ModelDownloadCallback")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelDownloadCallback", "onProgress", 106, "ModelDownloadCallback.java")).t("onProgress: %s", jqkVar.g);
                    jqkVar.d.ifPresent(new Consumer() { // from class: jqd
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ((Optional) ((bdy) obj).a).ifPresent(new jqu(jqk.this.g, 0));
                        }

                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
                return mai.a;
            }
        }, this.e);
    }

    @Override // defpackage.hux
    public final void d() {
        this.k.p(new jqe(this, 0), this.e);
        ((lnz) ((lnz) a.f().h(lpi.a, "ModelDownloadCallback")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelDownloadCallback", "pausedForConnectivity", 169, "ModelDownloadCallback.java")).s("onPause: scheduled download in the background.");
    }

    public final void e(String str, final int i) {
        this.i.cancel(false);
        this.f.ifPresent(new Consumer() { // from class: jqc
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                jrf jrfVar = (jrf) obj;
                if (jqk.this.j) {
                    jrfVar.e();
                }
                int i2 = i - 1;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            jrfVar.b(myf.ERRORTYPE_DOWNLOAD_CONDITION_NOT_ALLOWED);
                            return;
                        } else {
                            jrfVar.b(myf.ERRORTYPE_DOWNLOAD_ERROR);
                            return;
                        }
                    }
                    jrfVar.a();
                    return;
                }
                jrfVar.b(myf.ERRORTYPE_DOWNLOAD_TIMEOUT);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        ((lnz) ((lnz) a.f().h(lpi.a, "ModelDownloadCallback")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelDownloadCallback", "endEventHelper", 222, "ModelDownloadCallback.java")).v("%s", str);
    }
}
