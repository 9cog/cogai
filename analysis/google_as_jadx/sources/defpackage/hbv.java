package defpackage;

import android.app.assist.ActivityId;
import android.content.ComponentName;
import android.content.LocusId;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Trace;
import android.service.contentcapture.ActivityEvent;
import android.util.LruCache;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureContext;
import android.view.contentcapture.ContentCaptureEvent;
import android.view.contentcapture.ContentCaptureSessionId;
import android.view.contentcapture.DataRemovalRequest;
import android.view.contentcapture.ViewNode;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.io.PrintWriter;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: hbv  reason: default package */
/* loaded from: classes.dex */
public final class hbv implements boy {
    public static final lph a = fmi.a;
    public final nco b;
    public boolean c;
    public long d;
    private final mar e;
    private final hcc f;
    private final LruCache g = new hbu();

    public hbv(final nco ncoVar, hdy hdyVar, mar marVar, hcc hccVar) {
        this.b = ncoVar;
        this.e = marVar;
        this.f = hccVar;
        hdyVar.g(new hel() { // from class: hbo
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                hba hbaVar = (hba) obj;
                boolean z = hbaVar.a;
                hba hbaVar2 = (hba) obj2;
                hbv hbvVar = hbv.this;
                hbvVar.c = z;
                hbvVar.d = hbaVar.f;
                synchronized (hbvVar) {
                    boolean z2 = hbaVar.b;
                    boolean z3 = hbaVar2.b;
                    nco ncoVar2 = ncoVar;
                    if (z2 != z3 || hbaVar.e != hbaVar2.e || !hbaVar.d.equals(hbaVar2.d) || !hie.T(hbaVar.c, hbaVar2.c)) {
                        ((hcl) ncoVar2.a()).d();
                    }
                    if (!hbaVar.a) {
                        ((hcl) ncoVar2.a()).a();
                    }
                }
            }
        });
        this.d = ((hba) hdyVar.f()).f;
        this.c = ((hba) hdyVar.f()).a;
    }

    public static final bqh j(ContentCaptureContext contentCaptureContext) {
        bqu a2 = bqu.a((ComponentName) Optional.ofNullable(contentCaptureContext.getActivityComponent()).orElse(new ComponentName("", "")), contentCaptureContext.getTaskId());
        int i = us.a;
        ActivityId activityId = contentCaptureContext.getActivityId();
        bqh bqhVar = bqh.b;
        return new bqf(a2, activityId);
    }

    @Override // defpackage.boy
    public final void a(ActivityEvent activityEvent) {
        if (!this.c) {
            return;
        }
        this.e.execute(new hbn(this, activityEvent, hnd.K().toEpochMilli(), 1));
    }

    @Override // defpackage.boy
    public final synchronized void b(ContentCaptureSessionId contentCaptureSessionId, final ContentCaptureEvent contentCaptureEvent) {
        bqw bqwVar;
        if (this.c) {
            int type = contentCaptureEvent.getType();
            switch (type) {
                case 1:
                    bqwVar = bqw.VIEW_ADDED;
                    break;
                case 2:
                    bqwVar = bqw.VIEW_REMOVED;
                    break;
                case 3:
                    bqwVar = bqw.VIEW_TEXT_CHANGED;
                    break;
                case 4:
                    bqwVar = bqw.VIEW_TREE_APPEARING;
                    break;
                case Barcode.PRODUCT /* 5 */:
                    bqwVar = bqw.VIEW_TREE_APPEARED;
                    break;
                case Barcode.SMS /* 6 */:
                    bqwVar = bqw.CONTEXT_UPDATED;
                    break;
                case Barcode.TEXT /* 7 */:
                    bqwVar = bqw.SESSION_RESUMED;
                    break;
                case 8:
                    bqwVar = bqw.SESSION_PAUSED;
                    break;
                case Barcode.WIFI /* 9 */:
                    bqwVar = bqw.VIEW_INSETS_CHANGED;
                    break;
                case Barcode.GEO /* 10 */:
                    bqwVar = bqw.VIEW_BOUNDS_CHANGED;
                    break;
                default:
                    ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/visualcortex/connector/PipelineConnectorImpl", "captureTypeToEventType", 440, "PipelineConnectorImpl.java")).t("Unexpected capture event type: %d", type);
                    bqwVar = bqw.EMPTY;
                    break;
            }
            if (bqwVar != bqw.EMPTY) {
                final String str = (String) this.g.get(contentCaptureSessionId);
                if (str == null) {
                    ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/visualcortex/connector/PipelineConnectorImpl", "onContentCaptureEvent", 142, "PipelineConnectorImpl.java")).s("Session id string is null!");
                    return;
                }
                final long epochMilli = hnd.K().toEpochMilli();
                if (bqwVar == bqw.VIEW_TREE_APPEARED) {
                    Trace.beginAsyncSection("onContentCaptureEvent ViewTreeAppeared", (int) epochMilli);
                }
                final bqw bqwVar2 = bqwVar;
                Runnable runnable = new Runnable() { // from class: hbr
                    @Override // java.lang.Runnable
                    public final void run() {
                        long j;
                        long j2;
                        String b;
                        lgq m;
                        String str2;
                        lgq j3;
                        final ContentCaptureEvent contentCaptureEvent2 = contentCaptureEvent;
                        bqw bqwVar3 = bqwVar2;
                        if (bqwVar3 == bqw.VIEW_REMOVED) {
                            AutofillId id = contentCaptureEvent2.getId();
                            if (id != null) {
                                j3 = lgq.m(id);
                            } else if (contentCaptureEvent2.getIds() != null) {
                                j3 = lgq.j(contentCaptureEvent2.getIds());
                            } else {
                                int i = lgq.d;
                                m = lmc.a;
                            }
                            m = (lgq) Collection.EL.stream(j3).map(new Function() { // from class: hbt
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo39andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    lph lphVar = hbv.a;
                                    bqv a2 = bqx.a();
                                    a2.c(bqw.VIEW_REMOVED);
                                    a2.b(contentCaptureEvent2.getEventTime());
                                    a2.d(bqi.a((AutofillId) obj));
                                    return a2.a();
                                }

                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }).collect(led.a);
                        } else {
                            bqv a2 = bqx.a();
                            a2.c(bqwVar3);
                            a2.b(contentCaptureEvent2.getEventTime());
                            int ordinal = bqwVar3.ordinal();
                            if (ordinal != 11) {
                                if (ordinal != 13) {
                                    if (ordinal != 16) {
                                        if (ordinal != 18) {
                                            if (ordinal == 19) {
                                                a2.i = contentCaptureEvent2.getBounds();
                                            }
                                        } else {
                                            a2.h = contentCaptureEvent2.getInsets();
                                        }
                                    } else {
                                        ContentCaptureContext contentCaptureContext = contentCaptureEvent2.getContentCaptureContext();
                                        if (contentCaptureContext == null) {
                                            ((lpe) ((lpe) hbv.a.h()).j("com/google/android/apps/miphone/aiai/visualcortex/connector/PipelineConnectorImpl", "updateFromCapture", 385, "PipelineConnectorImpl.java")).s("Capture event has no associated context");
                                        } else {
                                            LocusId locusId = contentCaptureContext.getLocusId();
                                            if (locusId != null) {
                                                str2 = locusId.getId();
                                            } else {
                                                str2 = "";
                                            }
                                            bqh j4 = hbv.j(contentCaptureContext);
                                            IBinder windowToken = contentCaptureContext.getWindowToken();
                                            bqo a3 = bqp.a();
                                            a3.a = str2;
                                            a3.b = contentCaptureContext.getExtras();
                                            a3.c(j4);
                                            a3.b(contentCaptureEvent2.getEventTime());
                                            a3.c = windowToken;
                                            a2.a = a3.a();
                                        }
                                    }
                                } else {
                                    AutofillId id2 = contentCaptureEvent2.getId();
                                    CharSequence text = contentCaptureEvent2.getText();
                                    if (id2 != null && text != null) {
                                        a2.d(new bqm(id2));
                                        a2.g = new bqz(text.toString(), contentCaptureEvent2.getEventTime());
                                    }
                                }
                            } else {
                                ViewNode viewNode = contentCaptureEvent2.getViewNode();
                                if (viewNode == null) {
                                    ((lpe) ((lpe) hbv.a.h()).j("com/google/android/apps/miphone/aiai/visualcortex/connector/PipelineConnectorImpl", "updateFromCapture", 320, "PipelineConnectorImpl.java")).s("Capture event has no associated view node");
                                } else {
                                    Bundle extras = viewNode.getExtras();
                                    if (extras != null) {
                                        j = extras.getLong("android.view.contentcapture.EventTimestamp");
                                        Long valueOf = Long.valueOf(j);
                                        ((lpe) hbv.a.l().j("com/google/android/apps/miphone/aiai/visualcortex/connector/PipelineConnectorImpl", "updateFromCapture", 347, "PipelineConnectorImpl.java")).G("received event with Compose event timestamp. node id=%s, timestamp=%d", viewNode.getAutofillId(), valueOf);
                                        valueOf.getClass();
                                    } else {
                                        j = 0;
                                    }
                                    if (j == 0) {
                                        j = contentCaptureEvent2.getEventTime();
                                        j2 = 0;
                                    } else {
                                        j2 = j;
                                    }
                                    ere ereVar = new ere(viewNode, j);
                                    a2.d(bqi.a(viewNode.getAutofillId()));
                                    bqi a4 = bqi.a(viewNode.getParentAutofillId());
                                    a2.e = a4;
                                    if (a4 == null) {
                                        b = null;
                                    } else {
                                        b = a4.b();
                                    }
                                    a2.d = b;
                                    a2.f = ereVar;
                                    CharSequence text2 = viewNode.getText();
                                    if (text2 != null) {
                                        String charSequence = text2.toString();
                                        if (j2 == 0) {
                                            j2 = contentCaptureEvent2.getEventTime();
                                        }
                                        a2.g = new bqz(charSequence, j2);
                                    }
                                }
                            }
                            m = lgq.m(a2.a());
                        }
                        long j5 = epochMilli;
                        String str3 = str;
                        hbv hbvVar = hbv.this;
                        htg a5 = bqy.a(str3);
                        a5.d(j5);
                        a5.e(m);
                        ((hcl) hbvVar.b.a()).c(a5.c());
                    }
                };
                hcc hccVar = this.f;
                long j = this.d;
                mar marVar = this.e;
                if (bqwVar == bqw.VIEW_TREE_APPEARED || bqwVar == bqw.VIEW_TREE_APPEARING) {
                    hccVar.a(str);
                }
                if (j != 0 && bqwVar == bqw.VIEW_TREE_APPEARED) {
                    ((lpe) hcc.a.l().j("com/google/android/apps/miphone/aiai/visualcortex/connector/ViewTreeEventProcessor", "process", 50, "ViewTreeEventProcessor.java")).s("ViewTreeEventProcessor delay processing view tree appeared event");
                    hccVar.b.put(str, marVar.d(runnable, j, TimeUnit.MILLISECONDS));
                    return;
                }
                this.e.execute(runnable);
            }
        }
    }

    @Override // defpackage.boy
    public final synchronized void c(final ContentCaptureContext contentCaptureContext, final ContentCaptureSessionId contentCaptureSessionId) {
        if (!this.c) {
            return;
        }
        final long epochMilli = hnd.K().toEpochMilli();
        this.e.execute(new Runnable() { // from class: hbs
            @Override // java.lang.Runnable
            public final void run() {
                String str;
                String contentCaptureSessionId2;
                ContentCaptureContext contentCaptureContext2 = contentCaptureContext;
                LocusId locusId = contentCaptureContext2.getLocusId();
                if (locusId != null) {
                    str = locusId.getId();
                } else {
                    str = "";
                }
                long j = epochMilli;
                ContentCaptureSessionId contentCaptureSessionId3 = contentCaptureSessionId;
                bqh j2 = hbv.j(contentCaptureContext2);
                IBinder windowToken = contentCaptureContext2.getWindowToken();
                htg a2 = bqy.a(contentCaptureSessionId3.toString());
                a2.d(j);
                bqv a3 = bqx.a();
                a3.c(bqw.SESSION_CREATED);
                a3.b(-1L);
                bqo a4 = bqp.a();
                a4.a = str;
                a4.c(hbv.j(contentCaptureContext2));
                a4.b = contentCaptureContext2.getExtras();
                a4.b(j);
                a4.c = windowToken;
                a3.a = a4.a();
                if (contentCaptureContext2.getParentSessionId() == null) {
                    contentCaptureSessionId2 = null;
                } else {
                    contentCaptureSessionId2 = ((ContentCaptureSessionId) Objects.requireNonNull(contentCaptureContext2.getParentSessionId())).toString();
                }
                hbv hbvVar = hbv.this;
                a3.b = contentCaptureSessionId2;
                a2.e(lgq.m(a3.a()));
                a2.a = ((bqf) j2).a;
                ((hcl) hbvVar.b.a()).c(a2.c());
            }
        });
    }

    @Override // defpackage.boy
    public final void d(DataRemovalRequest dataRemovalRequest) {
        this.e.execute(new hbq(this, dataRemovalRequest, 0));
    }

    @Override // defpackage.boy
    public final synchronized void e(ContentCaptureSessionId contentCaptureSessionId) {
        if (!this.c) {
            return;
        }
        this.f.a(contentCaptureSessionId.toString());
        this.e.execute(new hbn(this, contentCaptureSessionId, hnd.K().toEpochMilli(), 0));
    }

    @Override // defpackage.boy
    public final void f() {
        this.e.execute(new Runnable() { // from class: hbp
            @Override // java.lang.Runnable
            public final void run() {
                hbv hbvVar = hbv.this;
                ((hcl) hbvVar.b.a()).h(null);
                ((hcl) hbvVar.b.a()).a();
            }
        });
    }

    @Override // defpackage.boy
    public final void g(PrintWriter printWriter) {
        String str;
        if (true != this.c) {
            str = "disabled";
        } else {
            str = "enabled";
        }
        printWriter.printf("AiAi Visual Cortex Pipeline is %s in AiAi settings.\n\n", str);
        ((hcl) this.b.a()).g(printWriter);
    }

    @Override // defpackage.boy
    public final void h(ContentCaptureSessionId contentCaptureSessionId) {
        this.e.execute(new hbn(this, contentCaptureSessionId, hnd.K().toEpochMilli(), 2));
    }

    @Override // defpackage.boy
    public final void i(pac pacVar) {
        this.e.execute(new hbq(this, pacVar, 1));
    }
}
