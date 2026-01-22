package defpackage;

import java.net.SocketAddress;
import java.util.List;
/* compiled from: PG */
/* renamed from: nsb  reason: default package */
/* loaded from: classes.dex */
final class nsb {
    public List a;
    public int b;
    public int c;

    public nsb(List list) {
        this.a = list;
    }

    public final nfs a() {
        return ((ngy) this.a.get(this.b)).c;
    }

    public final SocketAddress b() {
        return (SocketAddress) ((ngy) this.a.get(this.b)).b.get(this.c);
    }

    public final void c() {
        this.b = 0;
        this.c = 0;
    }
}
