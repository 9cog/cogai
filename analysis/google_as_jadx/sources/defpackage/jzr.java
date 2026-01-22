package defpackage;

import android.net.Uri;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: jzr  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jzr implements lzb {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ jzr(jzx jzxVar, Uri uri, bdy bdyVar, int i) {
        this.d = i;
        this.a = jzxVar;
        this.b = uri;
        this.c = bdyVar;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v11, types: [lzc, java.lang.Object] */
    @Override // defpackage.lzb
    public final man a() {
        man y;
        man h;
        if (this.d != 0) {
            Object obj = this.b;
            jzx jzxVar = (jzx) obj;
            Uri uri = (Uri) mgb.P(jzxVar.a);
            ?? r4 = this.a;
            ?? r9 = this.c;
            try {
                jxx jxxVar = new jxx((Closeable) ((jzx) obj).i.j(uri, new jyo(false)));
                try {
                    try {
                        h = mgb.I(((jzx) obj).c(uri));
                    } catch (IOException e) {
                        if (!((jzx) obj).c.e()) {
                            h = mgb.H(e);
                        } else if (jzx.g(e)) {
                            h = mgb.H(e);
                        } else {
                            h = lys.h(((bdy) ((jzx) obj).c.b()).y(e, ((jzx) obj).g), kwy.c(new jzq((jzx) obj, uri, 1)), ((jzx) obj).b);
                        }
                    }
                    man b = jzx.b(lys.h(lys.h(maf.q(h), kwy.c(r9), r4), kwy.c(new jzq((jzx) obj, h, 0)), ((jzx) obj).b), jxxVar.a(), ((jzx) obj).b);
                    jxxVar.close();
                    return b;
                } catch (Throwable th) {
                    try {
                        jxxVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException e2) {
                throw hfc.G(jzxVar.i, hfc.y(uri, ".lock"), e2, jzxVar.f);
            }
        }
        jyo jyoVar = new jyo(false);
        Object obj2 = this.a;
        nzn nznVar = ((jzx) obj2).i;
        Object obj3 = this.b;
        jxx jxxVar2 = new jxx((Closeable) nznVar.j((Uri) obj3, jyoVar));
        Object obj4 = this.c;
        try {
            try {
                ((jzx) obj2).c((Uri) obj3);
                y = mai.a;
            } catch (Throwable th3) {
                try {
                    jxxVar2.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException e3) {
            if (jzx.g(e3)) {
                y = mgb.H(e3);
            } else {
                y = ((bdy) obj4).y(e3, ((jzx) obj2).g);
            }
        }
        man z = hfc.z(jzx.b(y, jxxVar2.a(), ((jzx) obj2).b));
        jxxVar2.close();
        return z;
    }

    public /* synthetic */ jzr(jzx jzxVar, lzc lzcVar, Executor executor, int i) {
        this.d = i;
        this.b = jzxVar;
        this.c = lzcVar;
        this.a = executor;
    }
}
