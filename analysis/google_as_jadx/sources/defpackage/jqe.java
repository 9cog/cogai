package defpackage;
/* compiled from: PG */
/* renamed from: jqe  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jqe implements lzb {
    public final /* synthetic */ jqk a;
    private final /* synthetic */ int b;

    public /* synthetic */ jqe(jqk jqkVar, int i) {
        this.b = i;
        this.a = jqkVar;
    }

    @Override // defpackage.lzb
    public final man a() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                jqk jqkVar = this.a;
                if (!jqkVar.h) {
                    jqkVar.h = true;
                    jkw jkwVar = jqkVar.b;
                    ((lnz) ((lnz) jqk.a.f().h(lpi.a, "ModelDownloadCallback")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelDownloadCallback", "onComplete", 122, "ModelDownloadCallback.java")).E("Language pack %s[%s] download MDD complete", jkwVar.a, jkwVar.b);
                    jqkVar.e("onComplete", 2);
                    jqkVar.d.ifPresent(new jqf(2));
                }
                return mai.a;
            }
            jqk jqkVar2 = this.a;
            if (!jqkVar2.h) {
                jqkVar2.h = true;
                long j = jqkVar2.c;
                jqkVar2.e("onSchedule: " + (j / 1000) + " sec timeout.", 1);
                jqkVar2.d.ifPresent(new jqf(0));
            }
            return mai.a;
        }
        jqk jqkVar3 = this.a;
        if (!jqkVar3.h) {
            jqkVar3.h = true;
            jkw jkwVar2 = jqkVar3.b;
            ((lnz) ((lnz) jqk.a.f().h(lpi.a, "ModelDownloadCallback")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelDownloadCallback", "pausedForConnectivity", 160, "ModelDownloadCallback.java")).E("Language pack %s[%s] download MDD paused for connectivity", jkwVar2.a, jkwVar2.b);
            jqkVar3.e("onSchedule", 4);
            jqkVar3.d.ifPresent(new jqf(0));
        }
        return mai.a;
    }
}
