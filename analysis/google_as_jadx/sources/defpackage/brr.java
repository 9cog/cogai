package defpackage;

import android.service.contentcapture.SnapshotData;
import android.view.contentcapture.ContentCaptureContext;
import android.view.contentcapture.ContentCaptureEvent;
import android.view.contentcapture.ContentCaptureSessionId;
import android.view.contentcapture.DataShareRequest;
import android.view.contentcapture.ViewNode;
import com.google.android.apps.miphone.aiai.app.AiAiContentCaptureService;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: brr  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class brr implements Runnable {
    public final /* synthetic */ AiAiContentCaptureService a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ brr(AiAiContentCaptureService aiAiContentCaptureService, Object obj, ContentCaptureSessionId contentCaptureSessionId, int i) {
        this.d = i;
        this.a = aiAiContentCaptureService;
        this.b = obj;
        this.c = contentCaptureSessionId;
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object, android.service.contentcapture.DataShareCallback] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    hcj hcjVar = (hcj) this.a.c.a();
                    hcjVar.c.execute(new hch(hcjVar, new hcf((DataShareRequest) this.c, this.b), 1));
                    return;
                }
                final Object obj = this.b;
                ContentCaptureContext contentCaptureContext = (ContentCaptureContext) obj;
                ContentCaptureSessionId parentSessionId = contentCaptureContext.getParentSessionId();
                loc locVar = new loc() { // from class: brs
                    @Override // defpackage.loc
                    public final Object a() {
                        String str;
                        int i2 = r2;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    lph lphVar = AiAiContentCaptureService.a;
                                    CharSequence text = ((ContentCaptureEvent) obj).getText();
                                    if (text != null) {
                                        return text.toString();
                                    }
                                    return null;
                                }
                                lph lphVar2 = AiAiContentCaptureService.a;
                                ViewNode viewNode = ((ContentCaptureEvent) obj).getViewNode();
                                if (viewNode == null) {
                                    return "[node data not available]";
                                }
                                int left = viewNode.getLeft();
                                int top = viewNode.getTop();
                                int left2 = viewNode.getLeft() + viewNode.getWidth();
                                int top2 = viewNode.getTop() + viewNode.getHeight();
                                String idEntry = viewNode.getIdEntry();
                                CharSequence text2 = viewNode.getText();
                                if (text2 != null) {
                                    str = text2.toString();
                                } else {
                                    str = "";
                                }
                                return String.format(Locale.US, "[left=%d, top=%d, right=%d, bottom=%d text=%s resourceId=%s]", Integer.valueOf(left), Integer.valueOf(top), Integer.valueOf(left2), Integer.valueOf(top2), str, idEntry);
                            }
                            return AiAiContentCaptureService.a((ContentCaptureContext) obj);
                        }
                        lph lphVar3 = AiAiContentCaptureService.a;
                        return AiAiContentCaptureService.a(((ContentCaptureEvent) obj).getContentCaptureContext());
                    }
                };
                Object obj2 = this.c;
                ((lpe) AiAiContentCaptureService.a.l().j("com/google/android/apps/miphone/aiai/app/AiAiContentCaptureService", "onCreateContentCaptureSession", 121, "AiAiContentCaptureService.java")).K("Created AiAiContentCaptureService session %s [parent=%s] with [locusId=%s].", obj2, parentSessionId, locVar);
                ((boy) this.a.b.a()).c(contentCaptureContext, (ContentCaptureSessionId) obj2);
                return;
            }
            lpe lpeVar = (lpe) AiAiContentCaptureService.a.m().j("com/google/android/apps/miphone/aiai/app/AiAiContentCaptureService", "onContentCaptureEvent", 142, "AiAiContentCaptureService.java");
            final Object obj3 = this.b;
            lpeVar.L(" -- Received event %s [locusId=%s] [viewNode=%s] with [text=%s]", obj3, new loc() { // from class: brs
                @Override // defpackage.loc
                public final Object a() {
                    String str;
                    int i2 = r2;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                lph lphVar = AiAiContentCaptureService.a;
                                CharSequence text = ((ContentCaptureEvent) obj3).getText();
                                if (text != null) {
                                    return text.toString();
                                }
                                return null;
                            }
                            lph lphVar2 = AiAiContentCaptureService.a;
                            ViewNode viewNode = ((ContentCaptureEvent) obj3).getViewNode();
                            if (viewNode == null) {
                                return "[node data not available]";
                            }
                            int left = viewNode.getLeft();
                            int top = viewNode.getTop();
                            int left2 = viewNode.getLeft() + viewNode.getWidth();
                            int top2 = viewNode.getTop() + viewNode.getHeight();
                            String idEntry = viewNode.getIdEntry();
                            CharSequence text2 = viewNode.getText();
                            if (text2 != null) {
                                str = text2.toString();
                            } else {
                                str = "";
                            }
                            return String.format(Locale.US, "[left=%d, top=%d, right=%d, bottom=%d text=%s resourceId=%s]", Integer.valueOf(left), Integer.valueOf(top), Integer.valueOf(left2), Integer.valueOf(top2), str, idEntry);
                        }
                        return AiAiContentCaptureService.a((ContentCaptureContext) obj3);
                    }
                    lph lphVar3 = AiAiContentCaptureService.a;
                    return AiAiContentCaptureService.a(((ContentCaptureEvent) obj3).getContentCaptureContext());
                }
            }, new loc() { // from class: brs
                @Override // defpackage.loc
                public final Object a() {
                    String str;
                    int i2 = r2;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                lph lphVar = AiAiContentCaptureService.a;
                                CharSequence text = ((ContentCaptureEvent) obj3).getText();
                                if (text != null) {
                                    return text.toString();
                                }
                                return null;
                            }
                            lph lphVar2 = AiAiContentCaptureService.a;
                            ViewNode viewNode = ((ContentCaptureEvent) obj3).getViewNode();
                            if (viewNode == null) {
                                return "[node data not available]";
                            }
                            int left = viewNode.getLeft();
                            int top = viewNode.getTop();
                            int left2 = viewNode.getLeft() + viewNode.getWidth();
                            int top2 = viewNode.getTop() + viewNode.getHeight();
                            String idEntry = viewNode.getIdEntry();
                            CharSequence text2 = viewNode.getText();
                            if (text2 != null) {
                                str = text2.toString();
                            } else {
                                str = "";
                            }
                            return String.format(Locale.US, "[left=%d, top=%d, right=%d, bottom=%d text=%s resourceId=%s]", Integer.valueOf(left), Integer.valueOf(top), Integer.valueOf(left2), Integer.valueOf(top2), str, idEntry);
                        }
                        return AiAiContentCaptureService.a((ContentCaptureContext) obj3);
                    }
                    lph lphVar3 = AiAiContentCaptureService.a;
                    return AiAiContentCaptureService.a(((ContentCaptureEvent) obj3).getContentCaptureContext());
                }
            }, new loc() { // from class: brs
                @Override // defpackage.loc
                public final Object a() {
                    String str;
                    int i2 = r2;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                lph lphVar = AiAiContentCaptureService.a;
                                CharSequence text = ((ContentCaptureEvent) obj3).getText();
                                if (text != null) {
                                    return text.toString();
                                }
                                return null;
                            }
                            lph lphVar2 = AiAiContentCaptureService.a;
                            ViewNode viewNode = ((ContentCaptureEvent) obj3).getViewNode();
                            if (viewNode == null) {
                                return "[node data not available]";
                            }
                            int left = viewNode.getLeft();
                            int top = viewNode.getTop();
                            int left2 = viewNode.getLeft() + viewNode.getWidth();
                            int top2 = viewNode.getTop() + viewNode.getHeight();
                            String idEntry = viewNode.getIdEntry();
                            CharSequence text2 = viewNode.getText();
                            if (text2 != null) {
                                str = text2.toString();
                            } else {
                                str = "";
                            }
                            return String.format(Locale.US, "[left=%d, top=%d, right=%d, bottom=%d text=%s resourceId=%s]", Integer.valueOf(left), Integer.valueOf(top), Integer.valueOf(left2), Integer.valueOf(top2), str, idEntry);
                        }
                        return AiAiContentCaptureService.a((ContentCaptureContext) obj3);
                    }
                    lph lphVar3 = AiAiContentCaptureService.a;
                    return AiAiContentCaptureService.a(((ContentCaptureEvent) obj3).getContentCaptureContext());
                }
            });
            ((boy) this.a.b.a()).b((ContentCaptureSessionId) this.c, (ContentCaptureEvent) obj3);
            return;
        }
        Object obj4 = this.b;
        if (obj4 != null) {
            SnapshotData snapshotData = (SnapshotData) obj4;
            if (snapshotData.getAssistContent() != null && snapshotData.getAssistContent().getExtras().containsKey("activity_start_assist_content")) {
                ((lpe) ((lpe) AiAiContentCaptureService.a.e()).j("com/google/android/apps/miphone/aiai/app/AiAiContentCaptureService", "onActivitySnapshot", 208, "AiAiContentCaptureService.java")).s("Activity snapshot obtained.");
                return;
            }
        }
        Object obj5 = this.c;
        AiAiContentCaptureService aiAiContentCaptureService = this.a;
        ((lpe) AiAiContentCaptureService.a.l().j("com/google/android/apps/miphone/aiai/app/AiAiContentCaptureService", "onActivitySnapshot", 211, "AiAiContentCaptureService.java")).s("Activity snapshot obtained.");
        ((boy) aiAiContentCaptureService.b.a()).h((ContentCaptureSessionId) obj5);
    }

    public /* synthetic */ brr(AiAiContentCaptureService aiAiContentCaptureService, Object obj, Object obj2, int i) {
        this.d = i;
        this.a = aiAiContentCaptureService;
        this.c = obj;
        this.b = obj2;
    }
}
