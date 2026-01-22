package defpackage;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;
/* compiled from: PG */
/* renamed from: lfn  reason: default package */
/* loaded from: classes.dex */
public final class lfn extends lfw implements Serializable {
    private static final long serialVersionUID = 0;
    private final Queue a;

    public lfn() {
        hgz.ad(true, "maxSize (%s) must >= 0", 10);
        this.a = new ArrayDeque(10);
    }

    @Override // defpackage.lfw, defpackage.lfr
    protected final /* synthetic */ Collection a() {
        return this.a;
    }

    @Override // defpackage.lfr, java.util.Collection, java.util.Queue
    public final boolean add(Object obj) {
        hgz.at(obj);
        if (size() == 10) {
            this.a.remove();
        }
        this.a.add(obj);
        return true;
    }

    @Override // defpackage.lfr, java.util.Collection
    public final boolean addAll(Collection collection) {
        int size = collection.size();
        if (size >= 10) {
            clear();
            hgz.at(collection);
            hgz.ab(true, "number to skip cannot be negative");
            return hgz.z(this, new lil(collection, size - 10));
        }
        return hie.X(this, collection.iterator());
    }

    @Override // defpackage.lfw
    protected final Queue b() {
        return this.a;
    }

    @Override // defpackage.lfv
    protected final /* synthetic */ Object i() {
        return this.a;
    }

    @Override // defpackage.lfw, java.util.Queue
    public final boolean offer(Object obj) {
        add(obj);
        return true;
    }
}
