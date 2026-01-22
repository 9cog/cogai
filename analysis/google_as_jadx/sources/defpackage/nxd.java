package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: nxd  reason: default package */
/* loaded from: classes.dex */
public final class nxd extends ogl {
    public static final Logger a = Logger.getLogger(nxd.class.getName());
    public static final nud b = new nxq(nrh.n);
    public static final nhf c = new nxc();
    private static final ngx u = ngx.b;
    private static final ngg v = ngg.a;
    private static final long w = TimeUnit.SECONDS.toMillis(120);
    public final nxb g;
    public final nzl r = new nzl((char[]) null);
    final List d = new ArrayList();
    public final List e = new ArrayList();
    public final List f = new ArrayList();
    public nhf h = c;
    public nud i = b;
    public ngx j = u;
    public ngg k = v;
    public long l = w;
    ogl s = ngu.c;
    public boolean m = true;
    public boolean n = true;
    public boolean o = true;
    public boolean p = true;
    nhl q = nhl.b;

    public nxd(nxb nxbVar) {
        this.g = nxbVar;
        for (ngh nghVar : nzl.f().b()) {
            nghVar.b();
        }
    }
}
