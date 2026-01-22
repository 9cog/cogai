package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ngw  reason: default package */
/* loaded from: classes.dex */
public final class ngw {
    public final boolean a;
    public final Object b;

    public ngw(ngv ngvVar, boolean z) {
        this.b = ngvVar;
        this.a = z;
    }

    public final man a(Callable callable, Executor executor) {
        return new lzi((lgh) this.b, this.a, executor, callable);
    }

    public final man b(lzb lzbVar, Executor executor) {
        return new lzi((lgh) this.b, this.a, executor, lzbVar);
    }

    public ngw(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public ngw(boolean z, lgq lgqVar) {
        this.a = z;
        this.b = lgqVar;
    }
}
