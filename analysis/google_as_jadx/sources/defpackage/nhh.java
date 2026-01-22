package defpackage;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
/* compiled from: PG */
/* renamed from: nhh  reason: default package */
/* loaded from: classes.dex */
public final class nhh {
    public Object a;
    public Object b;
    public Object c;
    private Object d;

    public nhh() {
    }

    public static String f(String str, Object... objArr) {
        return String.format(Locale.ROOT, str, objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.concurrent.ThreadFactory] */
    public static ThreadFactory j(nhh nhhVar) {
        AtomicLong atomicLong;
        Object obj = nhhVar.d;
        Object obj2 = nhhVar.b;
        Object obj3 = nhhVar.a;
        Object obj4 = nhhVar.c;
        ThreadFactory threadFactory = obj4;
        if (obj4 == null) {
            threadFactory = Executors.defaultThreadFactory();
        }
        ?? r4 = threadFactory;
        if (obj != null) {
            atomicLong = new AtomicLong(0L);
        } else {
            atomicLong = null;
        }
        return new mbd(r4, (String) obj, atomicLong, (Boolean) obj2, (Integer) obj3);
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, nht] */
    public final nhj a() {
        a.x(this.a, "description");
        a.x(this.b, "severity");
        a.x(this.d, "timestampNanos");
        hgz.an(true, "at least one of channelRef and subchannelRef must be null");
        Object obj = this.a;
        return new nhj((String) obj, (nhi) this.b, ((Long) this.d).longValue(), this.c);
    }

    public final void b(long j) {
        this.d = Long.valueOf(j);
    }

    public final nhg c() {
        Object obj = this.c;
        Object obj2 = this.d;
        return new nhg((SocketAddress) obj, (InetSocketAddress) obj2, (String) this.a, (String) this.b);
    }

    public final void d(SocketAddress socketAddress) {
        a.x(socketAddress, "proxyAddress");
        this.c = socketAddress;
    }

    public final void e(InetSocketAddress inetSocketAddress) {
        a.x(inetSocketAddress, "targetAddress");
        this.d = inetSocketAddress;
    }

    public final void g() {
        this.b = true;
    }

    public final void h(String str) {
        f(str, 0);
        this.d = str;
    }

    public final void i(int i) {
        hgz.ah(true, "Thread priority (%s) must be >= %s", i, 1);
        hgz.ah(true, "Thread priority (%s) must be <= %s", i, 10);
        this.a = Integer.valueOf(i);
    }

    public nhh(byte[] bArr, byte[] bArr2) {
        this.d = null;
        this.b = null;
        this.a = null;
        this.c = null;
    }
}
