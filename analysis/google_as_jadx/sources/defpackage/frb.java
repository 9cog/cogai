package defpackage;

import j$.time.Duration;
/* compiled from: PG */
/* renamed from: frb  reason: default package */
/* loaded from: classes.dex */
public final class frb implements fra {
    private static final lph a = flr.a;
    private final egz b;

    public frb(egz egzVar) {
        this.b = egzVar;
    }

    @Override // defpackage.fra
    public final void a(Duration duration, int i, boolean z, String str) {
        msg msgVar;
        msg msgVar2;
        if (z) {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/matchmaker/ocr/logging/impl/WestworldOcrEngineLogger", "logOcrEngineEvent", 34, "WestworldOcrEngineLogger.java")).s("WestworldOcrEngineLogger: Skip logging for the first OCR call after initialization.");
        } else if (i == 2) {
            egz egzVar = this.b;
            if (!str.contains("latin_and_japanese_script") && !str.contains("_and_")) {
                msgVar2 = msg.OCR_ENGINE_DETECTION_STAGE;
            } else {
                msgVar2 = msg.OCR_ENGINE_DETECTION_STAGE_WITH_SCRIPT_DETECTION;
            }
            egzVar.a(msgVar2, duration.toMillis()).e();
        } else {
            egz egzVar2 = this.b;
            if (str.contains("latin_and_japanese_script")) {
                msgVar = msg.OCR_ENGINE_LATIN_AND_JAPANESE_RECOGNITION_STAGE;
            } else {
                msgVar = msg.OCR_ENGINE_RECOGNITION_STAGE;
            }
            egzVar2.a(msgVar, duration.toMillis()).e();
        }
    }
}
