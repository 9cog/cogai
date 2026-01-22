package defpackage;

import java.util.List;
import java.util.concurrent.ExecutorService;
/* compiled from: PG */
/* renamed from: hrl  reason: default package */
/* loaded from: classes.dex */
public final class hrl extends hrn {
    final /* synthetic */ mar a;
    final /* synthetic */ obt b;

    public hrl(mar marVar, obt obtVar) {
        this.a = marVar;
        this.b = obtVar;
    }

    @Override // defpackage.lzv, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(new hrm(runnable, this.b));
    }

    @Override // defpackage.hrn, defpackage.lzz
    public final /* synthetic */ maq h() {
        return this.a;
    }

    @Override // defpackage.lfv
    public final /* synthetic */ Object i() {
        return this.a;
    }

    @Override // defpackage.lzz, defpackage.lzv
    public final /* synthetic */ ExecutorService j() {
        return this.a;
    }

    @Override // defpackage.hrn
    public final mar k() {
        return this.a;
    }

    @Override // defpackage.lzv, java.util.concurrent.ExecutorService
    public final void shutdown() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lzv, java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lfv
    public final String toString() {
        String hrnVar = super.toString();
        return "ExceptionHandling[" + hrnVar + "]";
    }
}
