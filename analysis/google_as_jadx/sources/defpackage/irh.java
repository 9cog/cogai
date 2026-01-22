package defpackage;

import java.io.Closeable;
import java.io.File;
/* compiled from: PG */
/* renamed from: irh  reason: default package */
/* loaded from: classes.dex */
public final class irh implements Closeable {
    public final irk a;
    public final ino b;
    public final inh c;
    public final File d;
    public final kzk e;
    public int f;
    public mbc g;
    public man h;
    public final /* synthetic */ iri i;
    public final kbj j;
    private final Runnable k;

    public irh(final iri iriVar, final irk irkVar, final ino inoVar, inh inhVar, File file) {
        this.i = iriVar;
        this.a = irkVar;
        Runnable runnable = new Runnable() { // from class: ira
            @Override // java.lang.Runnable
            public final void run() {
                final ino inoVar2 = inoVar;
                final irk irkVar2 = irkVar;
                iri.this.d.c(new ihn() { // from class: irc
                    @Override // defpackage.ihn
                    public final void a(Object obj) {
                        ((irj) obj).t(ino.this.o(), irkVar2.d());
                    }
                });
            }
        };
        this.k = runnable;
        irkVar.a().a(runnable);
        this.b = inoVar;
        this.c = inhVar;
        this.d = file;
        this.e = new kzk() { // from class: irb
            @Override // defpackage.kzk
            public final boolean a(Object obj) {
                mbc mbcVar;
                Exception exc = (Exception) obj;
                irh irhVar = irh.this;
                synchronized (irhVar) {
                    mbcVar = irhVar.g;
                }
                if (mbcVar == null) {
                    return true;
                }
                return false;
            }
        };
        this.f = 0;
        this.g = null;
        this.j = new kbj(this, inoVar, file);
    }

    public final String a() {
        String str;
        synchronized (this) {
            ino inoVar = this.b;
            str = (String) inoVar.g().get(Math.min(this.f, ((lmc) inoVar.g()).c - 1));
        }
        return str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.a().b(this.k);
    }

    public final String toString() {
        String obj = this.b.toString();
        String a = a();
        return obj + ":" + a;
    }
}
