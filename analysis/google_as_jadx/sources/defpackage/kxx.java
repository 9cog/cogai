package defpackage;

import com.google.android.libraries.speech.modelmanager.languagepack.ui.DownloadActivity;
import com.google.protobuf.contrib.android.ProtoParsers$InternalDontUse;
/* compiled from: PG */
/* renamed from: kxx  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class kxx implements Runnable {
    public final /* synthetic */ kye a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ kxx(Object obj, kye kyeVar, Object obj2, int i) {
        this.d = i;
        this.b = obj;
        this.a = kyeVar;
        this.c = obj2;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.lang.Runnable] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ProtoParsers$InternalDontUse protoParsers$InternalDontUse = (ProtoParsers$InternalDontUse) this.a.b;
                        ((lnz) ((lnz) ((lnz) DownloadActivity.p.h()).i((Throwable) this.c)).j("com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity$1", "onFailure", 130, "DownloadActivity.java")).s("#onFailure");
                        ((DownloadActivity) ((pac) this.b).a).finish();
                        return;
                    }
                    kye kyeVar = this.a;
                    kyb kybVar = (kyb) this.b;
                    kybVar.a(new kxx((pac) qc.a(kybVar.a, kyeVar.a), kyeVar, this.c, 1));
                    return;
                }
                kye kyeVar2 = this.a;
                kyb kybVar2 = (kyb) this.b;
                kybVar2.a(new kxx((pac) qc.a(kybVar2.a, kyeVar2.a), kyeVar2, this.c, 4));
                return;
            }
            ProtoParsers$InternalDontUse protoParsers$InternalDontUse2 = (ProtoParsers$InternalDontUse) this.a.b;
            ((lnz) ((lnz) DownloadActivity.p.f()).j("com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity$1", "onSuccess", 123, "DownloadActivity.java")).v("#onSuccess: %s", (ProtoParsers$InternalDontUse) this.c);
            ((DownloadActivity) ((pac) this.b).a).finish();
            return;
        }
        kyb kybVar3 = (kyb) this.b;
        bd bdVar = kybVar3.c;
        if (bdVar != null) {
            if (!bdVar.Y()) {
                if (!bdVar.t) {
                    if (kybVar3.b.remove(this.a)) {
                        this.c.run();
                        return;
                    }
                    return;
                }
                return;
            }
            kybVar3.e = true;
        }
    }
}
