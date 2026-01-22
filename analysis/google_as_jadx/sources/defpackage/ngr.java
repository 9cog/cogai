package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ngr  reason: default package */
/* loaded from: classes.dex */
public final class ngr {
    static final ngs a;

    static {
        ngs nkmVar;
        AtomicReference atomicReference = new AtomicReference();
        try {
            nkmVar = (ngs) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(ngs.class).getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            atomicReference.set(e);
            nkmVar = new nkm();
        } catch (Exception e2) {
            throw new RuntimeException("Storage override failed to initialize", e2);
        }
        a = nkmVar;
        Throwable th = (Throwable) atomicReference.get();
        if (th != null) {
            ngt.c.logp(Level.FINE, "io.grpc.Context$LazyStorage", "<clinit>", "Storage override doesn't exist. Using default", th);
        }
    }
}
