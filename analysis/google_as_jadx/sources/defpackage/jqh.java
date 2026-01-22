package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: jqh  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jqh implements lzb {
    public final /* synthetic */ jqk a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ jqh(jqk jqkVar, Object obj, int i) {
        this.c = i;
        this.a = jqkVar;
        this.b = obj;
    }

    @Override // defpackage.lzb
    public final man a() {
        if (this.c != 0) {
            jqk jqkVar = this.a;
            if (!jqkVar.h) {
                Object obj = this.b;
                jqkVar.h = true;
                jkw jkwVar = jqkVar.b;
                ((lnz) ((lnz) jqk.a.g().h(lpi.a, "ModelDownloadCallback")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelDownloadCallback", "onFailure", 140, "ModelDownloadCallback.java")).K("Language pack %s[%s] download MDD failure: %s", jkwVar.a, Integer.valueOf(jkwVar.b), ((Throwable) obj).getMessage());
                jqkVar.e("onSchedule", 3);
                jqkVar.d.ifPresent(new jqf(0));
            }
            return mai.a;
        }
        jqk jqkVar2 = this.a;
        if (!jqkVar2.h) {
            Object obj2 = this.b;
            jqkVar2.h = true;
            long j = jqkVar2.c;
            jqkVar2.e("onSchedule: " + (j / 1000) + " sec timeout.", 1);
            ((Optional) obj2).ifPresent(new jqf(0));
        }
        return mai.a;
    }
}
