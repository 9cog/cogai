package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.service.textclassifier.TextClassifierService;
import android.view.textclassifier.SelectionEvent;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationSessionId;
import j$.util.Optional;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: goe  reason: default package */
/* loaded from: classes.dex */
public final class goe implements gnv, ekd {
    public static final lph a = fmf.a;
    public final bpq b;
    public final egv c;
    public final bko d;
    public final bkp e;
    public final hdy f;
    public final lgq g;
    public final lgq h;
    public final pz i = new pz(20);
    public final icq j;
    public final nzn k;
    public final nzn l;
    private final Optional m;
    private final Executor n;
    private final nzn o;

    public goe(bpq bpqVar, egv egvVar, nzn nznVar, nzn nznVar2, bkp bkpVar, bko bkoVar, hdy hdyVar, Set set, Set set2, Optional optional, icq icqVar, Executor executor, nzn nznVar3) {
        this.b = bpqVar;
        this.c = egvVar;
        this.k = nznVar;
        this.l = nznVar2;
        this.e = bkpVar;
        this.d = bkoVar;
        this.f = hdyVar;
        this.g = lgq.j(set);
        this.h = lgq.j(set2);
        this.m = optional;
        this.j = icqVar;
        this.n = executor;
        this.o = nznVar3;
    }

    @Override // defpackage.gnu
    public final void a(TextClassificationSessionId textClassificationSessionId, bpn bpnVar, TextClassifierService.Callback callback) {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "onClassifyText", 150, "AiaiTextClassifierServiceConnectorImpl.java")).s("AiaiTextClassifierServiceConnector.onClassifyText");
        dwy.h(new gnz(this, callback, textClassificationSessionId, bpnVar, 1));
    }

    @Override // defpackage.gnu
    public final void b(TextClassificationSessionId textClassificationSessionId, bpr bprVar, TextClassifierService.Callback callback) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "onDetectLanguage", 263, "AiaiTextClassifierServiceConnectorImpl.java")).s("AiaiTextClassifierServiceConnector.onDetectLanguage");
        dwy.h(new gny(this, callback, bprVar, 5));
    }

    @Override // defpackage.gnu
    public final void c(TextClassificationSessionId textClassificationSessionId, bpx bpxVar, TextClassifierService.Callback callback) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "onGenerateLinks", 184, "AiaiTextClassifierServiceConnectorImpl.java")).s("AiaiTextClassifierServiceConnector.onGenerateLinks");
        dwy.h(new gny(this, callback, bpxVar, 6));
    }

    @Override // defpackage.ekd
    public final man d(int i) {
        return mgb.I(true);
    }

    @Override // defpackage.ekd
    public final man e(int i, long j, long j2) {
        return d(i);
    }

    @Override // defpackage.ekd
    public final /* synthetic */ Optional f() {
        return Optional.empty();
    }

    @Override // defpackage.gnu
    public final void g(TextClassificationSessionId textClassificationSessionId, bpc bpcVar, TextClassifierService.Callback callback) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "onSuggestConversationActions", 232, "AiaiTextClassifierServiceConnectorImpl.java")).s("AiaiTextClassifierServiceConnector.onSuggestConversationActions");
        dwy.h(new gny(this, callback, bpcVar, 4));
    }

    @Override // defpackage.gnu
    public final void h(TextClassificationSessionId textClassificationSessionId, bqa bqaVar, TextClassifierService.Callback callback) {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "onSuggestSelection", 104, "AiaiTextClassifierServiceConnectorImpl.java")).s("AiaiTextClassifierServiceConnector.onSuggestSelection");
        dwy.h(new gnz(this, callback, textClassificationSessionId, bqaVar, 0));
    }

    @Override // defpackage.ekd
    public final boolean i(int i) {
        if (i != 5 && i != 6) {
            return false;
        }
        return true;
    }

    @Override // defpackage.gnv
    public final void j() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "onCreate", 86, "AiaiTextClassifierServiceConnectorImpl.java")).s("AiaiTextClassifierServiceConnector.onCreate()");
        this.d.a();
        r();
    }

    @Override // defpackage.gnv
    public final void k() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "onDestroy", 95, "AiaiTextClassifierServiceConnectorImpl.java")).s("AiaiTextClassifierServiceConnector.onDestroy()");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ekz, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [ege, java.lang.Object] */
    @Override // defpackage.gnv
    public final void l(PrintWriter printWriter) {
        String str;
        nzn nznVar = this.o;
        final boolean z = !((eeb) nznVar.b.d()).a;
        Object obj = ((ggp) nznVar.a).a;
        lub lubVar = new lub();
        try {
            StringWriter stringWriter = new StringWriter();
            lubVar.c(stringWriter);
            final PrintWriter printWriter2 = new PrintWriter(stringWriter);
            lubVar.c(printWriter2);
            final ikf ikfVar = (ikf) obj;
            ((ikf) obj).f.b(new Callable() { // from class: ijy
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String str2;
                    ikf ikfVar2 = ikf.this;
                    ikfVar2.g();
                    PrintWriter printWriter3 = printWriter2;
                    printWriter3.println("# Superpacks status report");
                    printWriter3.printf(Locale.US, "- manifest keep count: %d\n", Integer.valueOf(ikfVar2.k));
                    SQLiteDatabase readableDatabase = ikfVar2.g.getReadableDatabase();
                    if (readableDatabase != null) {
                        printWriter3.printf(Locale.US, "- db version: %d\n", Integer.valueOf(readableDatabase.getVersion()));
                        printWriter3.printf(Locale.US, "- db path: %s\n", readableDatabase.getPath());
                    } else {
                        printWriter3.printf(Locale.US, "<no database>\n", new Object[0]);
                    }
                    try {
                        printWriter3.printf(Locale.US, "- all known superpacks: %s\n", ikfVar2.f());
                    } catch (IOException e) {
                        printWriter3.printf(Locale.US, "Failed to get all known superpacks: %s\n", e);
                    }
                    Locale locale = Locale.US;
                    Context context = ikfVar2.a;
                    int i = ina.a;
                    ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo == null) {
                        str2 = "No active network available";
                    } else {
                        str2 = "{" + activeNetworkInfo.getTypeName() + ", state: " + String.valueOf(activeNetworkInfo.getState()) + ", connected: " + activeNetworkInfo.isConnected() + ", metered: " + connectivityManager.isActiveNetworkMetered() + "}";
                    }
                    printWriter3.printf(locale, "- network: %s\n", str2);
                    PowerManager powerManager = (PowerManager) ikfVar2.a.getSystemService("power");
                    if (powerManager != null) {
                        printWriter3.printf(Locale.US, "- power save mode: %b\n", Boolean.valueOf(powerManager.isPowerSaveMode()));
                    }
                    boolean z2 = z;
                    printWriter3.println();
                    ikfVar2.e.v(printWriter3, z2);
                    printWriter3.println();
                    ikfVar2.d.v(printWriter3, z2);
                    printWriter3.println();
                    ikfVar2.l.v(printWriter3, z2);
                    ikfVar2.m.v(printWriter3, z2);
                    printWriter3.println();
                    ((iob) ikfVar2.h).a.v(printWriter3, z2);
                    printWriter3.println();
                    ((ipg) ikfVar2.b).b.v(printWriter3, z2);
                    printWriter3.println();
                    ivl.e.v(printWriter3, z2);
                    printWriter3.println();
                    ilh.a.v(printWriter3, z2);
                    return null;
                }
            }).get();
            str = stringWriter.toString();
            lubVar.close();
        } catch (IOException e) {
            ((lpe) ((lpe) ((lpe) ilj.a.h()).i(e)).j("com/google/android/libraries/micore/superpacks/Superpacks", "getStatusReport", 1407, "Superpacks.java")).v("%s", "IOException triggered when printing the status report.");
            str = "IOException triggered when printing the status report.";
        }
        printWriter.print(str);
        printWriter.println();
        nznVar.c.c(printWriter, z);
    }

    @Override // defpackage.gnw
    public final void m(TextClassificationContext textClassificationContext, TextClassificationSessionId textClassificationSessionId) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "onCreateTextClassificationSession", 293, "AiaiTextClassifierServiceConnectorImpl.java")).v("onCreateTextClassificationSession = %s", textClassificationSessionId);
        dwy.h(new gny(this, textClassificationSessionId, textClassificationContext, 2, null));
    }

    @Override // defpackage.gnw
    public final void n(TextClassificationSessionId textClassificationSessionId) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "onDestroyTextClassificationSession", 312, "AiaiTextClassifierServiceConnectorImpl.java")).v("onDestroyTextClassificationSession = %s", textClassificationSessionId);
        dwy.h(new god(this, textClassificationSessionId, 0));
    }

    @Override // defpackage.gnw
    public final void o(TextClassificationSessionId textClassificationSessionId, SelectionEvent selectionEvent) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "onSelectionEvent", 201, "AiaiTextClassifierServiceConnectorImpl.java")).v("onSelectionEvent = %s", selectionEvent);
        dwy.h(new gny(this, textClassificationSessionId, selectionEvent, 0, null));
    }

    @Override // defpackage.gnw
    public final void p(TextClassificationSessionId textClassificationSessionId, Object obj) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "onTextClassifierEvent", 279, "AiaiTextClassifierServiceConnectorImpl.java")).G("onTextClassifierEvent = %s for session = %s", obj, textClassificationSessionId);
        dwy.h(new gny(this, textClassificationSessionId, obj, 3));
    }

    public final void q(TextClassifierService.Callback callback, Callable callable, String str) {
        try {
            callback.onSuccess(callable.call());
            this.n.execute(new god(this, a.am(str, "AiaiTextClassifier.", ".Succeeded"), 1));
        } catch (Throwable th) {
            ((lpe) ((lpe) ((lpe) a.g()).i(th)).j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "invokeCallback", 380, "AiaiTextClassifierServiceConnectorImpl.java")).v("%s caught exception.", str);
            callback.onFailure(th.toString());
            this.n.execute(new gny(this, str, th, 1));
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [ehd, java.lang.Object] */
    public final void r() {
        this.m.isPresent();
        this.m.get().b(ehc.TEXT_CLASSIFIER);
    }
}
