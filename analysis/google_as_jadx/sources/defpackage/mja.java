package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: mja  reason: default package */
/* loaded from: classes.dex */
public final class mja {
    final pt a;
    private final ArrayList b;

    public mja(Map map) {
        pt ptVar = new pt();
        this.a = ptVar;
        this.b = new ArrayList();
        ptVar.g(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (((Float) entry.getValue()).floatValue() > 0.0f) {
                this.a.put((String) entry.getKey(), Float.valueOf(Math.min(1.0f, ((Float) entry.getValue()).floatValue())));
            }
        }
        this.b.clear();
        this.b.ensureCapacity(this.a.f);
        this.b.addAll(this.a.keySet());
        Collections.sort(this.b, new miz(this));
    }

    public final float a(String str) {
        if (this.a.containsKey(str)) {
            return ((Float) this.a.get(str)).floatValue();
        }
        return 0.0f;
    }

    public final List b() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public final String toString() {
        return this.a.toString();
    }
}
