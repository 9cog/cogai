package defpackage;

import java.net.SocketAddress;
import java.net.URI;
import java.util.Collection;
import java.util.Collections;
/* compiled from: PG */
/* renamed from: ntk  reason: default package */
/* loaded from: classes.dex */
final class ntk extends njk {
    final SocketAddress a;
    final String b;
    final Collection c;

    public ntk(SocketAddress socketAddress, String str) {
        this.a = socketAddress;
        this.b = str;
        this.c = Collections.singleton(socketAddress.getClass());
    }

    @Override // defpackage.njf
    public final njj a(URI uri, njd njdVar) {
        return new ntj(this);
    }

    @Override // defpackage.njf
    public final String b() {
        return "directaddress";
    }

    @Override // defpackage.njk
    public final Collection c() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.njk
    public final void d() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.njk
    public final void e() {
    }
}
