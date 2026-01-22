package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
/* compiled from: PG */
/* renamed from: lzz  reason: default package */
/* loaded from: classes.dex */
public abstract class lzz extends lzv implements maq {
    @Override // defpackage.lzv, java.util.concurrent.ExecutorService
    /* renamed from: a */
    public final man submit(Runnable runnable) {
        return h().a(runnable);
    }

    @Override // defpackage.lzv, java.util.concurrent.ExecutorService
    /* renamed from: b */
    public final man submit(Callable callable) {
        return h().b(callable);
    }

    @Override // defpackage.lzv, java.util.concurrent.ExecutorService
    /* renamed from: c */
    public final man submit(Runnable runnable, Object obj) {
        return h().c(runnable, obj);
    }

    protected abstract maq h();

    @Override // defpackage.lzv
    protected /* bridge */ /* synthetic */ ExecutorService j() {
        throw null;
    }
}
