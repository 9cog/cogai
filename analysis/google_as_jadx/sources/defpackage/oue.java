package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadFactory;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: oue  reason: default package */
/* loaded from: classes.dex */
public final class oue {
    public static final oue a = new oue(new ftc((ThreadFactory) new otx(String.valueOf(oty.e).concat(" TaskRunner"), true)));
    public static final Logger b;
    public boolean c;
    public long d;
    public final ftc h;
    private int i = 10000;
    public final List e = new ArrayList();
    public final List f = new ArrayList();
    public final Runnable g = new oud(this);

    static {
        Logger logger = Logger.getLogger(oue.class.getName());
        ogo.d(logger, "getLogger(...)");
        b = logger;
    }

    public oue(ftc ftcVar) {
        this.h = ftcVar;
    }

    public final ouc a() {
        int i;
        synchronized (this) {
            i = this.i;
            this.i = i + 1;
        }
        return new ouc(this, a.ak(i, "Q"));
    }

    public final void b(oua ouaVar, long j) {
        byte[] bArr = oty.a;
        ouc oucVar = ouaVar.b;
        ogo.b(oucVar);
        if (oucVar.d == ouaVar) {
            boolean z = oucVar.f;
            oucVar.f = false;
            oucVar.d = null;
            this.e.remove(oucVar);
            if (j != -1 && !z && !oucVar.c) {
                oucVar.d(ouaVar, j, true);
            }
            if (!oucVar.e.isEmpty()) {
                this.f.add(oucVar);
                return;
            }
            return;
        }
        throw new IllegalStateException("Check failed.");
    }

    public final void c(ouc oucVar) {
        byte[] bArr = oty.a;
        if (oucVar.d == null) {
            if (!oucVar.e.isEmpty()) {
                List list = this.f;
                if (!list.contains(oucVar)) {
                    list.add(oucVar);
                }
            } else {
                this.f.remove(oucVar);
            }
        }
        if (this.c) {
            notify();
        } else {
            this.h.R(this.g);
        }
    }
}
