package defpackage;

import java.net.URI;
import java.util.Collection;
/* compiled from: PG */
/* renamed from: mca  reason: default package */
/* loaded from: classes.dex */
public final class mca extends njk {
    public final lab a;

    public mca(lab labVar) {
        this.a = hgz.W(labVar);
    }

    @Override // defpackage.njf
    public final njj a(URI uri, njd njdVar) {
        if (uri.getScheme().equals("lazyserver")) {
            return new mbz(this);
        }
        return null;
    }

    @Override // defpackage.njf
    public final String b() {
        return "lazyserver";
    }

    @Override // defpackage.njk
    public final /* synthetic */ Collection c() {
        int i = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.njk
    public final void d() {
    }

    @Override // defpackage.njk
    public final void e() {
    }
}
