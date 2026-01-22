package com.google.android.libraries.speech.modeldownload.languagepacks.backgroundtask.workmanager;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class LanguagePackAutoUpdateWorker extends Worker {
    private static final lph a = lph.o("LPAutoUpdateWorker");
    private final jmd f;

    public LanguagePackAutoUpdateWorker(Context context, WorkerParameters workerParameters, jmd jmdVar) {
        super(context, workerParameters);
        this.f = jmdVar;
    }

    @Override // androidx.work.Worker
    public final yf b() {
        ((lpe) ((lpe) a.f()).j("com/google/android/libraries/speech/modeldownload/languagepacks/backgroundtask/workmanager/LanguagePackAutoUpdateWorker", "doWork", 33, "LanguagePackAutoUpdateWorker.java")).s("#doWork");
        jmd jmdVar = this.f;
        jmdVar.d.a(jjc.H);
        kxc.d(jmdVar.c.a()).f(new jlx(jmdVar, 0), jmdVar.e).g(new jmc(jmdVar), jmdVar.e);
        return new apr();
    }
}
