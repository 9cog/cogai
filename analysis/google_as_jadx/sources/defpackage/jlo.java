package defpackage;

import j$.util.Optional;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: jlo  reason: default package */
/* loaded from: classes.dex */
public final class jlo extends ogp implements oft {
    final /* synthetic */ String a;
    final /* synthetic */ int b;
    final /* synthetic */ jlp c;
    final /* synthetic */ Optional d;
    final /* synthetic */ kzi e;
    final /* synthetic */ Optional f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jlo(String str, int i, jlp jlpVar, Optional optional, kzi kziVar, Optional optional2) {
        super(1);
        this.a = str;
        this.b = i;
        this.c = jlpVar;
        this.d = optional;
        this.e = kziVar;
        this.f = optional2;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        jlg jlgVar = (jlg) obj;
        ogo.e(jlgVar, "allPacks");
        lgq lgqVar = jlgVar.c;
        lph lphVar = jlp.a;
        kzi j = jro.j(this.a, this.b, lgqVar);
        if (j.e()) {
            ((lpe) jlp.a.f()).E("LanguagePack [%s %d] already installed. Skipping download.", this.a, this.b);
            return mgb.I(new ict(bjs.ENQUEUE_STATUS_ALREADY_INSTALLED, j.a(new jld(jln.a, 4))));
        }
        kzi j2 = jro.j(this.a, this.b, jlgVar.a);
        if (!j2.e()) {
            ((lpe) jlp.a.f()).E("LanguagePack [%s %d] not found in downloadable set. Skipping download request.", this.a, this.b);
            return mgb.I(new ict(bjs.ENQUEUE_STATUS_NOT_DOWNLOADABLE, (kzi) kyi.a));
        } else if (jro.j(this.a, this.b, jlgVar.b).e()) {
            ((lpe) jlp.a.f()).E("LanguagePack [%s %d] already being installed. Retriggering download request.", this.a, this.b);
            return jlp.d(this.c, bjs.ENQUEUE_STATUS_ALREADY_DOWNLOADING, this.a, this.d, (jkw) j2.b(), this.e, this.f);
        } else {
            ((lpe) jlp.a.f()).E("Starting new LanguagePack download [%s %d]", this.a, this.b);
            return jlp.d(this.c, bjs.ENQUEUE_STATUS_SUCCESS, this.a, this.d, (jkw) j2.b(), this.e, this.f);
        }
    }
}
