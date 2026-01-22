package defpackage;

import java.io.IOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
/* compiled from: PG */
/* renamed from: hwn  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hwn implements Runnable {
    public final /* synthetic */ hxj a;
    public final /* synthetic */ lwo b;
    public final /* synthetic */ man c;
    public final /* synthetic */ hxh d;
    public final /* synthetic */ hxi e;
    public final /* synthetic */ long f;
    public final /* synthetic */ int g;
    private final /* synthetic */ int h;

    public /* synthetic */ hwn(hxj hxjVar, long j, lwo lwoVar, man manVar, hxh hxhVar, hxi hxiVar, int i, int i2) {
        this.h = i2;
        this.a = hxjVar;
        this.f = j;
        this.b = lwoVar;
        this.c = manVar;
        this.d = hxhVar;
        this.e = hxiVar;
        this.g = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f6  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object obj;
        int i;
        mns createBuilder;
        mnz mnzVar;
        moo mooVar;
        if (this.h != 0) {
            long a = hqu.a() - this.f;
            hxj hxjVar = this.a;
            knj.A(new hwn(hxjVar, this.b, this.c, this.d, this.e, this.g, a, 0), hxjVar.e);
            return;
        }
        hxh hxhVar = this.d;
        try {
            obj = mgb.P(this.c);
            try {
                i = hxhVar.a(obj);
            } catch (Throwable th) {
                th = th;
                if (th instanceof ExecutionException) {
                    th = th.getCause();
                }
                if (th instanceof CancellationException) {
                    i = 5;
                } else if (th instanceof InterruptedException) {
                    i = 6;
                } else if (th instanceof IOException) {
                    i = 7;
                } else if (th instanceof IllegalStateException) {
                    i = 8;
                } else if (th instanceof IllegalArgumentException) {
                    i = 9;
                } else if (th instanceof UnsupportedOperationException) {
                    i = 10;
                } else if (th instanceof huu) {
                    i = 11;
                } else {
                    i = 4;
                }
                lwo lwoVar = this.b;
                if (obj != null) {
                }
                createBuilder = lwx.a.createBuilder();
                if (!createBuilder.b.isMutable()) {
                }
                int i2 = this.g;
                lwx lwxVar = (lwx) createBuilder.b;
                lwxVar.c = lre.n(i2);
                lwxVar.b |= 1;
                if (!createBuilder.b.isMutable()) {
                }
                lwx lwxVar2 = (lwx) createBuilder.b;
                lwxVar2.d = mgb.al(i);
                lwxVar2.b |= 2;
                if (!createBuilder.b.isMutable()) {
                }
                long j = this.f;
                mnzVar = createBuilder.b;
                lwx lwxVar3 = (lwx) mnzVar;
                lwxVar3.b = 4 | lwxVar3.b;
                lwxVar3.f = j;
                if (!mnzVar.isMutable()) {
                }
                lwx lwxVar4 = (lwx) createBuilder.b;
                lwoVar.getClass();
                mooVar = lwxVar4.e;
                if (!mooVar.c()) {
                }
                hxj hxjVar2 = this.a;
                lwxVar4.e.add(lwoVar);
                hxjVar2.b.g((lwx) createBuilder.m());
            }
        } catch (Throwable th2) {
            th = th2;
            obj = null;
        }
        lwo lwoVar2 = this.b;
        if (obj != null) {
            hxi hxiVar = this.e;
            mns builder = lwoVar2.toBuilder();
            builder.q(hxiVar.a(obj));
            lwoVar2 = (lwo) builder.m();
        }
        createBuilder = lwx.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        int i22 = this.g;
        lwx lwxVar5 = (lwx) createBuilder.b;
        lwxVar5.c = lre.n(i22);
        lwxVar5.b |= 1;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        lwx lwxVar22 = (lwx) createBuilder.b;
        lwxVar22.d = mgb.al(i);
        lwxVar22.b |= 2;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        long j2 = this.f;
        mnzVar = createBuilder.b;
        lwx lwxVar32 = (lwx) mnzVar;
        lwxVar32.b = 4 | lwxVar32.b;
        lwxVar32.f = j2;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        lwx lwxVar42 = (lwx) createBuilder.b;
        lwoVar2.getClass();
        mooVar = lwxVar42.e;
        if (!mooVar.c()) {
            lwxVar42.e = mnz.mutableCopy(mooVar);
        }
        hxj hxjVar22 = this.a;
        lwxVar42.e.add(lwoVar2);
        hxjVar22.b.g((lwx) createBuilder.m());
    }

    public /* synthetic */ hwn(hxj hxjVar, lwo lwoVar, man manVar, hxh hxhVar, hxi hxiVar, int i, long j, int i2) {
        this.h = i2;
        this.a = hxjVar;
        this.b = lwoVar;
        this.c = manVar;
        this.d = hxhVar;
        this.e = hxiVar;
        this.g = i;
        this.f = j;
    }
}
