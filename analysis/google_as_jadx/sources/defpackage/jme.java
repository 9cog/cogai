package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.google.android.libraries.speech.modeldownload.languagepacks.backgroundtask.workmanager.LanguagePackAutoUpdateWorker;
/* compiled from: PG */
/* renamed from: jme  reason: default package */
/* loaded from: classes.dex */
public final class jme extends aql {
    final /* synthetic */ jmd a;

    public jme(jmd jmdVar) {
        this.a = jmdVar;
    }

    @Override // defpackage.aql
    public final /* bridge */ /* synthetic */ aps a(Context context, String str, WorkerParameters workerParameters) {
        if (str.equals(LanguagePackAutoUpdateWorker.class.getName())) {
            return new LanguagePackAutoUpdateWorker(context, workerParameters, this.a);
        }
        return null;
    }
}
