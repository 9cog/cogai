package defpackage;

import java.net.InetSocketAddress;
import java.net.URI;
import java.util.Collection;
import java.util.Collections;
/* compiled from: PG */
/* renamed from: nqq  reason: default package */
/* loaded from: classes.dex */
public final class nqq extends njk {
    private static final boolean a = nxl.r(nqq.class.getClassLoader());

    @Override // defpackage.njf
    public final njj a(URI uri, njd njdVar) {
        if ("dns".equals(uri.getScheme())) {
            String path = uri.getPath();
            a.x(path, "targetPath");
            hgz.ak(path.startsWith("/"), "the path component (%s) of the target (%s) must start with '/'", path, uri);
            String substring = path.substring(1);
            uri.getAuthority();
            return new nqp(substring, njdVar, nrh.n, new kzz(), a);
        }
        return null;
    }

    @Override // defpackage.njf
    public final String b() {
        return "dns";
    }

    @Override // defpackage.njk
    public final Collection c() {
        return Collections.singleton(InetSocketAddress.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.njk
    public final void d() {
    }

    @Override // defpackage.njk
    public final void e() {
    }
}
