package defpackage;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: hcb  reason: default package */
/* loaded from: classes.dex */
public final class hcb implements jad {
    public static final lph a = fmi.a;
    public final okh b;
    public final maq c;
    public final obx d;
    public final obx e;
    public final Map f;
    public final Set g;
    private final Set h;

    public hcb(iys iysVar, jay jayVar, okh okhVar, maq maqVar) {
        ogo.e(iysVar, "chronicle");
        ogo.e(jayVar, "policy");
        ogo.e(okhVar, "vcScope");
        this.b = okhVar;
        this.c = maqVar;
        this.h = obr.aW(new Class[]{jea.class, jef.class});
        this.d = new ocf(new hbz(iysVar, this, jayVar, 1));
        this.e = new ocf(new hbz(iysVar, this, jayVar, 0));
        this.f = new LinkedHashMap();
        this.g = new LinkedHashSet();
    }

    @Override // defpackage.jad
    public final /* synthetic */ Set c() {
        return hjl.x(this);
    }

    @Override // defpackage.jad
    public final Set d() {
        return this.h;
    }
}
