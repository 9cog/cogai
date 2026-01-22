package defpackage;

import android.net.Uri;
/* compiled from: PG */
/* renamed from: iem  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iem implements lzc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ iem(Object obj, Object obj2, int i) {
        this.c = i;
        this.a = obj;
        this.b = obj2;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [iep, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [iep, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object, man] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        huu a;
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    Void r4 = (Void) obj;
                    ((mao) this.a).run();
                    return this.b;
                }
                final Exception exc = (Exception) obj;
                if (exc instanceof huu) {
                    a = (huu) exc;
                } else {
                    kob a2 = huu.a();
                    a2.b = exc;
                    a2.d = hut.UNKNOWN_ERROR;
                    a = a2.a();
                }
                return knj.D(this.b.b(a), new lzc() { // from class: iek
                    @Override // defpackage.lzc
                    public final man a(Object obj2) {
                        Void r1 = (Void) obj2;
                        throw exc;
                    }
                }, ((ieq) this.a).f);
            }
            kzi kziVar = (kzi) obj;
            if (kziVar.e()) {
                Object obj2 = this.b;
                Object obj3 = this.a;
                int i2 = iey.a;
                ((man) kziVar.b()).cancel(true);
                return ((ieq) obj3).c((Uri) obj2);
            }
            iey.h("%s: stopDownloading on non-existent download", "MddFileDownloader");
            return mai.a;
        }
        Void r42 = (Void) obj;
        return this.a.a((Uri) this.b);
    }
}
