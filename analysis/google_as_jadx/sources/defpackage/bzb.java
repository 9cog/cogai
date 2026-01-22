package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: bzb  reason: default package */
/* loaded from: classes.dex */
public final class bzb implements jad, byt {
    public static final lph a = flb.a;
    public final byt b;
    public final okh c;
    public final okh d;
    public final maq e;
    public final obx f;
    public final obx g;
    public olm h;
    private final Set i;

    public bzb(iys iysVar, jay jayVar, byt bytVar, okh okhVar, okh okhVar2, maq maqVar) {
        ogo.e(iysVar, "chronicle");
        ogo.e(jayVar, "policy");
        ogo.e(bytVar, "listener");
        ogo.e(okhVar, "publishScope");
        ogo.e(okhVar2, "subscribeScope");
        this.b = bytVar;
        this.c = okhVar;
        this.d = okhVar2;
        this.e = maqVar;
        this.i = obr.aW(new Class[]{jch.class, jcm.class});
        this.f = new ocf(new byz(iysVar, this, jayVar, 1));
        this.g = new ocf(new byz(iysVar, this, jayVar, 0));
    }

    @Override // defpackage.jad
    public final /* synthetic */ Set c() {
        return hjl.x(this);
    }

    @Override // defpackage.jad
    public final Set d() {
        return this.i;
    }
}
