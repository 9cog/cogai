package defpackage;

import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: hdf  reason: default package */
/* loaded from: classes.dex */
public final class hdf implements bra {
    private static final lph a = fmi.a;
    private final Map b = new HashMap();

    @Override // defpackage.bra
    public final Collection a() {
        return DesugarCollections.unmodifiableCollection(this.b.values());
    }

    @Override // defpackage.bra
    public final hdg b(bqi bqiVar, bqz bqzVar) {
        hdg hdgVar = (hdg) this.b.get(bqiVar.b());
        if (hdgVar == null) {
            return null;
        }
        hdgVar.d = bqzVar;
        return hdgVar;
    }

    @Override // defpackage.bra
    public final hdg c(String str) {
        return (hdg) this.b.get(str);
    }

    @Override // defpackage.bra
    public final hdg d(bqi bqiVar) {
        hdg hdgVar = (hdg) this.b.get(bqiVar.b());
        if (hdgVar == null) {
            return null;
        }
        String c = hdgVar.c();
        if (c != null) {
            hdg hdgVar2 = (hdg) this.b.get(c);
            if (hdgVar2 != null) {
                hdgVar2.f(bqiVar);
            } else {
                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/VisualHierarchyImplV2", "removeNode", 130, "VisualHierarchyImplV2.java")).v("Parent node not found for node %s.", bqiVar.b());
            }
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.offer(bqiVar.b());
        while (!arrayDeque.isEmpty()) {
            hdg hdgVar3 = (hdg) this.b.remove((String) arrayDeque.poll());
            if (hdgVar3 != null) {
                for (String str : DesugarCollections.unmodifiableSet(hdgVar3.e)) {
                    arrayDeque.offer(str);
                }
            }
        }
        return hdgVar;
    }

    @Override // defpackage.bra
    public final /* bridge */ /* synthetic */ void e(bqi bqiVar, bqi bqiVar2, brb brbVar, bqz bqzVar) {
        String c;
        hdg hdgVar;
        hgz.ab(!TextUtils.isEmpty(bqiVar.b()), "Node id cannot be empty or null");
        hdg hdgVar2 = (hdg) this.b.remove(bqiVar.b());
        if (brbVar == null) {
            brbVar = brb.a;
        }
        if (hdgVar2 != null && (c = hdgVar2.c()) != null && (hdgVar = (hdg) this.b.get(c)) != null) {
            hdgVar.f(bqiVar);
        }
        hdg hdgVar3 = new hdg(bqiVar, bqiVar2, brbVar, bqzVar);
        if (hdgVar2 != null) {
            hdgVar3.e = hdgVar2.e;
            hdgVar3.f = hdgVar2.f;
        }
        if (bqiVar2 != null && !hgz.ay(bqiVar2.b())) {
            hdg hdgVar4 = (hdg) this.b.get(bqiVar2.b());
            if (hdgVar4 != null) {
                hdgVar4.e(bqiVar);
            } else {
                hdg hdgVar5 = new hdg(bqiVar2, null, brb.a, null);
                hdgVar5.e(bqiVar);
                this.b.put(bqiVar2.b(), hdgVar5);
            }
        } else {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/VisualHierarchyImplV2", "createNode", 85, "VisualHierarchyImplV2.java")).v("Parent id is null for node %s.", bqiVar.b());
        }
        this.b.put(bqiVar.b(), hdgVar3);
    }
}
