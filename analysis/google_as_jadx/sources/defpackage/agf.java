package defpackage;

import java.util.concurrent.locks.ReentrantLock;
/* compiled from: PG */
/* renamed from: agf  reason: default package */
/* loaded from: classes.dex */
public final class agf {
    public final ReentrantLock a = new ReentrantLock();
    public final long[] b;
    public final boolean[] c;
    public boolean d;

    public agf(int i) {
        this.b = new long[i];
        this.c = new boolean[i];
    }
}
