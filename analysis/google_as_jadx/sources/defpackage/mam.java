package defpackage;

import java.io.InputStream;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: mam  reason: default package */
/* loaded from: classes.dex */
public final class mam {
    private final Object a;
    private volatile Object b;
    private final Object c;

    public mam(nit nitVar, Object obj) {
        this.c = nitVar;
        this.a = obj;
    }

    public static nit b(niu niuVar) {
        Object obj;
        if (nit.class.isInstance(niuVar.c)) {
            obj = nit.class.cast(niuVar.c);
        } else {
            obj = null;
        }
        return (nit) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Logger a() {
        Object obj = this.b;
        if (obj != null) {
            return (Logger) obj;
        }
        synchronized (this.c) {
            Object obj2 = this.b;
            if (obj2 != null) {
                return (Logger) obj2;
            }
            Logger logger = Logger.getLogger((String) this.a);
            this.b = logger;
            return logger;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [nit, java.lang.Object] */
    public final InputStream c() {
        return this.c.a(this.a);
    }

    public final byte[] d() {
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    this.b = niy.h(c());
                }
            }
        }
        return (byte[]) this.b;
    }

    public mam(Class cls) {
        this.c = new luy(null, null);
        this.a = cls.getName();
    }
}
