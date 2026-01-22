package defpackage;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: llb  reason: default package */
/* loaded from: classes.dex */
public abstract class llb extends AbstractMap {
    private transient Set a;
    private transient Set b;
    private transient Collection c;

    public abstract Set a();

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.a;
        if (set == null) {
            Set a = a();
            this.a = a;
            return a;
        }
        return set;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.b;
        if (set == null) {
            lky lkyVar = new lky(this);
            this.b = lkyVar;
            return lkyVar;
        }
        return set;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.c;
        if (collection == null) {
            lla llaVar = new lla(this);
            this.c = llaVar;
            return llaVar;
        }
        return collection;
    }
}
