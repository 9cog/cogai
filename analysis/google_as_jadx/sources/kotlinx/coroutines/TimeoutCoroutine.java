package kotlinx.coroutines;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class TimeoutCoroutine extends oro implements Runnable {
    public final long b;

    public TimeoutCoroutine(long j, oei oeiVar) {
        super(oeiVar.e(), oeiVar);
        this.b = j;
    }

    @Override // defpackage.oje, defpackage.olt
    public final String b() {
        String b = super.b();
        return b + "(timeMillis=" + this.b + ")";
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
        if (r0 == null) goto L11;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        okp okpVar;
        String str;
        oko f = okl.f(((oje) this).a);
        if (f instanceof okp) {
            okpVar = (okp) f;
        } else {
            okpVar = null;
        }
        long j = this.b;
        if (okpVar != null) {
            int i = oiw.b;
            ogy.i(j, oiy.c);
            str = okpVar.a();
        }
        str = "Timed out waiting for " + j + " ms";
        L(new omi(str, this));
    }
}
