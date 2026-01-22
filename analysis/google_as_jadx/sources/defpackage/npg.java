package defpackage;

import java.io.Closeable;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: PG */
/* renamed from: npg  reason: default package */
/* loaded from: classes.dex */
public interface npg extends Closeable {
    npn a(SocketAddress socketAddress, npf npfVar, nfy nfyVar);

    Collection b();

    ScheduledExecutorService c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();
}
