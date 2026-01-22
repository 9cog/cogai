package defpackage;
/* compiled from: PG */
/* renamed from: ity  reason: default package */
/* loaded from: classes.dex */
public final class ity {
    public iom a;
    public imh b;
    public itq c = itq.DOWNLOAD_STOP_REASON_UNSPECIFIED;
    private final iri d;
    private man e;

    public ity(iom iomVar, iri iriVar) {
        this.a = iomVar;
        this.b = ivp.a(iomVar);
        this.d = iriVar;
    }

    public final void a(final itq itqVar, ilm ilmVar) {
        final String str;
        if (!b()) {
            try {
                ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/scheduling/ActiveDownloads$DownloadContext", "pause", 268, "ActiveDownloads.java")).G("Pausing download %s, reason: %s", this.a.f().e(), itqVar.name());
                ily d = ily.d(this.a.l());
                iri iriVar = this.d;
                synchronized (iriVar) {
                    irh irhVar = (irh) iriVar.e.get(d);
                    if (irhVar != null) {
                        str = irhVar.a();
                    } else {
                        str = null;
                    }
                }
                ilmVar.c(new ihn() { // from class: itx
                    @Override // defpackage.ihn
                    public final void a(Object obj) {
                        ity ityVar = ity.this;
                        ((ivg) obj).x(str, ityVar.a.g(), itqVar, ityVar.a.j().length());
                    }
                });
                this.c = itqVar;
                this.e = this.d.c(d);
            } catch (IllegalStateException e) {
                ((lpe) ((lpe) ((lpe) ilj.a.g()).i(e)).j("com/google/android/libraries/micore/superpacks/scheduling/ActiveDownloads$DownloadContext", "pause", 292, "ActiveDownloads.java")).v("Failed to parse download %s for canceling", this.a.f().e());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean b() {
        if (this.e != null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String l = this.a.l();
        String valueOf = String.valueOf(this.b);
        return "{" + l + ", " + valueOf + "}";
    }
}
