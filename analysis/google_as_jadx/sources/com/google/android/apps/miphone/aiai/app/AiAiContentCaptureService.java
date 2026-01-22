package com.google.android.apps.miphone.aiai.app;

import android.content.LocusId;
import android.service.contentcapture.ActivityEvent;
import android.service.contentcapture.DataShareCallback;
import android.service.contentcapture.SnapshotData;
import android.view.contentcapture.ContentCaptureContext;
import android.view.contentcapture.ContentCaptureEvent;
import android.view.contentcapture.ContentCaptureSessionId;
import android.view.contentcapture.DataRemovalRequest;
import android.view.contentcapture.DataShareRequest;
import java.io.FileDescriptor;
import java.io.PrintWriter;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AiAiContentCaptureService extends bsr {
    public static final lph a = fmi.a;
    public nco b;
    public nco c;
    public nco d;
    public nco e;
    public eqg f;
    public final pac g = new pac(this);

    public static String a(ContentCaptureContext contentCaptureContext) {
        LocusId locusId;
        if (contentCaptureContext != null && (locusId = contentCaptureContext.getLocusId()) != null) {
            return locusId.getId();
        }
        return null;
    }

    protected final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(fileDescriptor, printWriter, strArr);
        eqg eqgVar = this.f;
        eqgVar.a("AiAiContentCaptureService", "dump");
        eqgVar.h(new brq(this, printWriter, 0));
    }

    public final void onActivityEvent(ActivityEvent activityEvent) {
        eqg eqgVar = this.f;
        eqgVar.a("AiAiContentCaptureService", "onActivityEvent");
        eqgVar.h(new brq(this, activityEvent, 2));
    }

    public final void onActivitySnapshot(ContentCaptureSessionId contentCaptureSessionId, SnapshotData snapshotData) {
        eqg eqgVar = this.f;
        eqgVar.a("AiAiContentCaptureService", "onActivitySnapshot");
        eqgVar.h(new brr(this, (Object) snapshotData, contentCaptureSessionId, 0));
    }

    public final void onConnected() {
        eqg eqgVar = this.f;
        eqgVar.a("AiAiContentCaptureService", "onConnected");
        eqgVar.h(new brt(this, 1));
    }

    public final void onContentCaptureEvent(ContentCaptureSessionId contentCaptureSessionId, ContentCaptureEvent contentCaptureEvent) {
        eqg eqgVar = this.f;
        eqgVar.a("AiAiContentCaptureService", "onContentCaptureEvent");
        eqgVar.h(new brr(this, (Object) contentCaptureEvent, contentCaptureSessionId, 1));
    }

    @Override // defpackage.bsr
    public final void onCreate() {
        super.onCreate();
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/app/AiAiContentCaptureService", "onCreate", 95, "AiAiContentCaptureService.java")).s("Created AiAiContentCaptureService.");
    }

    public final void onCreateContentCaptureSession(ContentCaptureContext contentCaptureContext, ContentCaptureSessionId contentCaptureSessionId) {
        eqg eqgVar = this.f;
        eqgVar.a("AiAiContentCaptureService", "onCreateContentCaptureSession");
        eqgVar.h(new brr(this, contentCaptureSessionId, contentCaptureContext, 2));
    }

    public final void onDataRemovalRequest(DataRemovalRequest dataRemovalRequest) {
        eqg eqgVar = this.f;
        eqgVar.a("AiAiContentCaptureService", "onDataRemovalRequest");
        eqgVar.h(new brq(this, dataRemovalRequest, 1));
    }

    public final void onDataShareRequest(DataShareRequest dataShareRequest, DataShareCallback dataShareCallback) {
        eqg eqgVar = this.f;
        eqgVar.a("AiAiContentCaptureService", "onDataShareRequest");
        eqgVar.h(new brr(this, dataShareRequest, dataShareCallback, 3));
    }

    public final void onDestroyContentCaptureSession(ContentCaptureSessionId contentCaptureSessionId) {
        eqg eqgVar = this.f;
        eqgVar.a("AiAiContentCaptureService", "onDestroyContentCaptureSession");
        eqgVar.h(new brq(this, contentCaptureSessionId, 4));
    }

    public final void onDisconnected() {
        eqg eqgVar = this.f;
        eqgVar.a("AiAiContentCaptureService", "onDisconnected");
        eqgVar.h(new brt(this, 0));
    }
}
