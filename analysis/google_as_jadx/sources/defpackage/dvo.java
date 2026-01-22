package defpackage;

import java.util.concurrent.ThreadFactory;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dvo  reason: default package */
/* loaded from: classes.dex */
public final class dvo implements ThreadFactory {
    public static final lph a = fkx.a;
    public final String b;
    public final int c;

    public dvo(String str, int i) {
        this.b = str;
        this.c = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(new dvn(this, runnable, 0));
    }
}
