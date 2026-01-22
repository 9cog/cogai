package defpackage;

import android.content.Context;
import android.content.Intent;
import com.google.android.libraries.speech.modelmanager.languagepack.ui.DownloadActivity;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
/* compiled from: PG */
/* renamed from: jrq  reason: default package */
/* loaded from: classes.dex */
public final class jrq extends jrm {
    private static final lph a = lph.q();
    private final ConcurrentHashMap b = new ConcurrentHashMap();
    private final Context c;

    public jrq(Context context) {
        this.c = context;
    }

    @Override // defpackage.jrm
    public final void a(jrs jrsVar, obe obeVar) {
        long j;
        ((lpe) ((lpe) a.f()).j("com/google/android/libraries/speech/modelmanager/languagepack/ui/grpc/DownloadActivityStarterServiceImpl", "showDownloadDialog", 37, "DownloadActivityStarterServiceImpl.java")).s("#showDownloadDialog");
        long hashCode = obeVar.hashCode();
        this.b.put(Long.valueOf(hashCode), obeVar);
        String str = jrsVar.c;
        long j2 = jrsVar.d;
        Context context = this.c;
        Intent intent = new Intent(context, DownloadActivity.class);
        intent.setFlags(268435456);
        intent.putExtra("com.google.recognition.extra.DISPLAY_NAME", str);
        intent.putExtra("com.google.recognition.extra.DOWNLOAD_SIZE", j2);
        intent.putExtra("com.google.recognition.extra.REQUEST_ID", hashCode);
        long j3 = kwy.a;
        ogo.e(context, "context");
        Intent intent2 = new Intent(intent);
        ogo.e(kxa.a, "restricted");
        kwl b = kvr.b();
        kwl a2 = kvr.a();
        if (a2 != null) {
            knj knjVar = kvg.a;
            if (a2.h(kvg.a).a != 1) {
                synchronized (a2) {
                    a2.h(kvg.a);
                }
            }
        }
        synchronized (kwy.b) {
            j = kwy.a;
            kwy.a = 1 + j;
            kwl kwlVar = (kwl) kwy.b.put(Long.valueOf(j), b);
        }
        intent2.putExtra("tracing_intent_id", j);
        kwr kwrVar = new kwr(j);
        try {
            context.startActivity(intent2);
            ogl.B(kwrVar, null);
        } finally {
        }
    }

    @Override // defpackage.jrm
    public final void b(jru jruVar, obe obeVar) {
        ((lpe) ((lpe) a.f()).j("com/google/android/libraries/speech/modelmanager/languagepack/ui/grpc/DownloadActivityStarterServiceImpl", "updateDownloadConfirmation", 49, "DownloadActivityStarterServiceImpl.java")).s("#updateDownloadConfirmation");
        Long valueOf = Long.valueOf(jruVar.c);
        if (this.b.containsKey(valueOf)) {
            obe obeVar2 = (obe) Objects.requireNonNull((obe) this.b.get(valueOf));
            mns createBuilder = jrt.a.createBuilder();
            int C = a.C(jruVar.d);
            if (C == 0) {
                C = 1;
            }
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            jrt jrtVar = (jrt) createBuilder.b;
            jrtVar.c = C - 1;
            jrtVar.b |= 1;
            obeVar2.d((jrt) createBuilder.m());
            ((obe) Objects.requireNonNull((obe) this.b.get(valueOf))).b();
            obeVar.d(jrv.a);
            obeVar.b();
            this.b.remove(valueOf);
            return;
        }
        obeVar.c(new Throwable("No matching request"));
    }
}
