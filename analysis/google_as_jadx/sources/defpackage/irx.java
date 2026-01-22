package defpackage;

import java.io.File;
import java.io.IOException;
/* compiled from: PG */
/* renamed from: irx  reason: default package */
/* loaded from: classes.dex */
final class irx implements ixx {
    final /* synthetic */ mbc a;
    final /* synthetic */ String b;
    final /* synthetic */ File c;
    final /* synthetic */ kbj d;

    public irx(mbc mbcVar, String str, kbj kbjVar, File file) {
        this.a = mbcVar;
        this.b = str;
        this.d = kbjVar;
        this.c = file;
    }

    @Override // defpackage.ixx
    public final void a(File file, ixw ixwVar) {
        irz irzVar = new irz(this.b, ixwVar);
        this.d.d(this.b, this.c, irzVar);
        this.a.n(irzVar);
    }

    @Override // defpackage.ixx
    public final void b(File file) {
        if (file.exists()) {
            this.a.d(new ini(this.b));
            this.d.e(this.b, this.c);
            return;
        }
        IOException iOException = new IOException("Downloaded file does not exist.");
        this.a.n(iOException);
        this.d.d(this.b, this.c, iOException);
    }
}
