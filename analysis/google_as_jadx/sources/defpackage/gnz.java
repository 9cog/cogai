package defpackage;

import android.service.textclassifier.TextClassifierService;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationSessionId;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: gnz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gnz implements Runnable {
    public final /* synthetic */ goe a;
    public final /* synthetic */ TextClassifierService.Callback b;
    public final /* synthetic */ TextClassificationSessionId c;
    public final /* synthetic */ Object d;
    private final /* synthetic */ int e;

    public /* synthetic */ gnz(goe goeVar, TextClassifierService.Callback callback, TextClassificationSessionId textClassificationSessionId, Object obj, int i) {
        this.e = i;
        this.a = goeVar;
        this.b = callback;
        this.c = textClassificationSessionId;
        this.d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.e != 0) {
            final Object obj = this.d;
            final TextClassificationSessionId textClassificationSessionId = this.c;
            final goe goeVar = this.a;
            goeVar.q(this.b, new Callable() { // from class: goa
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    TextClassificationContext textClassificationContext;
                    if (r4 != 0) {
                        final goe goeVar2 = goeVar;
                        dwy.f(new Runnable() { // from class: gob
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i = r2;
                                bko bkoVar = goeVar2.d;
                                if (i != 0) {
                                    bkoVar.a();
                                } else {
                                    bkoVar.a();
                                }
                            }
                        });
                        bpp b = goeVar2.b.b((bpn) obj, false);
                        goeVar2.k.z(b.e, textClassificationSessionId);
                        ((lpe) goe.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "classifyText", 168, "AiaiTextClassifierServiceConnectorImpl.java")).v("AiaiTextClassifierServiceConnector.onClassifyText %s", b);
                        goeVar2.j.l(b);
                        return b;
                    }
                    final goe goeVar3 = goeVar;
                    boolean z = true;
                    dwy.f(new Runnable() { // from class: gob
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i = r2;
                            bko bkoVar = goeVar3.d;
                            if (i != 0) {
                                bkoVar.a();
                            } else {
                                bkoVar.a();
                            }
                        }
                    });
                    bqa bqaVar = (bqa) obj;
                    bpz bpzVar = new bpz(bqaVar);
                    if (((gnm) goeVar3.f.f()).b == -1) {
                        z = false;
                    }
                    bpzVar.c(z);
                    TextClassificationSessionId textClassificationSessionId2 = textClassificationSessionId;
                    if (textClassificationSessionId2 == null) {
                        textClassificationContext = null;
                    } else {
                        textClassificationContext = (TextClassificationContext) goeVar3.i.a(textClassificationSessionId2);
                    }
                    bpq bpqVar = goeVar3.b;
                    bpzVar.f = textClassificationContext;
                    bqc e = bpqVar.e(bpzVar.a(), false);
                    goeVar3.k.z(e.c, textClassificationSessionId2);
                    ((lpe) goe.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "suggestSelection", 127, "AiaiTextClassifierServiceConnectorImpl.java")).v("AiaiTextClassifierServiceConnector.onSuggestSelection %s", e);
                    CharSequence charSequence = bqaVar.a;
                    if (charSequence != null) {
                        goeVar3.j.k(e.c, charSequence.toString().substring(e.a, e.b));
                    }
                    return e;
                }
            }, "onClassifyText");
            return;
        }
        final Object obj2 = this.d;
        final TextClassificationSessionId textClassificationSessionId2 = this.c;
        final goe goeVar2 = this.a;
        goeVar2.q(this.b, new Callable() { // from class: goa
            @Override // java.util.concurrent.Callable
            public final Object call() {
                TextClassificationContext textClassificationContext;
                if (r4 != 0) {
                    final goe goeVar22 = goeVar2;
                    dwy.f(new Runnable() { // from class: gob
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i = r2;
                            bko bkoVar = goeVar22.d;
                            if (i != 0) {
                                bkoVar.a();
                            } else {
                                bkoVar.a();
                            }
                        }
                    });
                    bpp b = goeVar22.b.b((bpn) obj2, false);
                    goeVar22.k.z(b.e, textClassificationSessionId2);
                    ((lpe) goe.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "classifyText", 168, "AiaiTextClassifierServiceConnectorImpl.java")).v("AiaiTextClassifierServiceConnector.onClassifyText %s", b);
                    goeVar22.j.l(b);
                    return b;
                }
                final goe goeVar3 = goeVar2;
                boolean z = true;
                dwy.f(new Runnable() { // from class: gob
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i = r2;
                        bko bkoVar = goeVar3.d;
                        if (i != 0) {
                            bkoVar.a();
                        } else {
                            bkoVar.a();
                        }
                    }
                });
                bqa bqaVar = (bqa) obj2;
                bpz bpzVar = new bpz(bqaVar);
                if (((gnm) goeVar3.f.f()).b == -1) {
                    z = false;
                }
                bpzVar.c(z);
                TextClassificationSessionId textClassificationSessionId22 = textClassificationSessionId2;
                if (textClassificationSessionId22 == null) {
                    textClassificationContext = null;
                } else {
                    textClassificationContext = (TextClassificationContext) goeVar3.i.a(textClassificationSessionId22);
                }
                bpq bpqVar = goeVar3.b;
                bpzVar.f = textClassificationContext;
                bqc e = bpqVar.e(bpzVar.a(), false);
                goeVar3.k.z(e.c, textClassificationSessionId22);
                ((lpe) goe.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl", "suggestSelection", 127, "AiaiTextClassifierServiceConnectorImpl.java")).v("AiaiTextClassifierServiceConnector.onSuggestSelection %s", e);
                CharSequence charSequence = bqaVar.a;
                if (charSequence != null) {
                    goeVar3.j.k(e.c, charSequence.toString().substring(e.a, e.b));
                }
                return e;
            }
        }, "onSuggestSelection");
    }
}
