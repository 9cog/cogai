package androidx.work;

import java.util.Collection;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class WorkerParameters {
    public final UUID a;
    public final apa b;
    public final Executor c;
    public final oeo d;
    public final aql e;
    public final api f;
    public final anm g;

    public WorkerParameters(UUID uuid, apa apaVar, Collection collection, Executor executor, oeo oeoVar, anm anmVar, aql aqlVar, api apiVar) {
        this.a = uuid;
        this.b = apaVar;
        new HashSet(collection);
        this.c = executor;
        this.d = oeoVar;
        this.g = anmVar;
        this.e = aqlVar;
        this.f = apiVar;
    }
}
