package defpackage;

import java.net.SocketAddress;
/* compiled from: PG */
/* renamed from: nlw  reason: default package */
/* loaded from: classes.dex */
public final class nlw extends SocketAddress {
    private static final long serialVersionUID = 0;
    private final int a;

    public nlw(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nlw) || this.a != ((nlw) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "BoundClientAddress[" + this.a + "]";
    }
}
