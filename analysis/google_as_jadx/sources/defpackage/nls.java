package defpackage;

import android.util.StateSet;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: nls  reason: default package */
/* loaded from: classes.dex */
public final class nls {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;

    public nls(kob kobVar) {
        this.a = kobVar.a;
        this.d = kobVar.b;
        this.c = kobVar.c;
        this.b = kobVar.d;
    }

    public final int a(int[] iArr) {
        for (int i = 0; i < this.a; i++) {
            if (StateSet.stateSetMatches(((int[][]) this.c)[i], iArr)) {
                return i;
            }
        }
        return -1;
    }

    public nls(int i, pac pacVar, Executor executor) {
        this.a = i;
        this.d = pacVar;
        this.c = executor;
        this.b = new ConcurrentHashMap(8);
    }
}
