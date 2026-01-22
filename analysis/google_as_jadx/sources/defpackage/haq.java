package defpackage;
/* compiled from: PG */
/* renamed from: haq  reason: default package */
/* loaded from: classes.dex */
public final class haq {
    public static final lph a = fmh.a;

    public static mns a(mns mnsVar) {
        mns createBuilder = kgs.a.createBuilder();
        mnu mnuVar = (mnu) kgw.a.createBuilder();
        if (!mnuVar.b.isMutable()) {
            mnuVar.o();
        }
        kgw kgwVar = (kgw) mnuVar.b;
        kha khaVar = (kha) mnsVar.m();
        khaVar.getClass();
        kgwVar.c = khaVar;
        kgwVar.b |= 256;
        mns createBuilder2 = kgx.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        kgx kgxVar = (kgx) createBuilder2.b;
        kgxVar.b |= 16;
        kgxVar.d = true;
        mns createBuilder3 = khe.a.createBuilder();
        mns createBuilder4 = khd.a.createBuilder();
        if (!createBuilder4.b.isMutable()) {
            createBuilder4.o();
        }
        mnz mnzVar = createBuilder4.b;
        khd khdVar = (khd) mnzVar;
        khdVar.b |= 1;
        khdVar.c = "ScreenOcr";
        if (!mnzVar.isMutable()) {
            createBuilder4.o();
        }
        khd khdVar2 = (khd) createBuilder4.b;
        moo mooVar = khdVar2.d;
        if (!mooVar.c()) {
            khdVar2.d = mnz.mutableCopy(mooVar);
        }
        khdVar2.d.add("ScreenOcr");
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        khe kheVar = (khe) createBuilder3.b;
        khd khdVar3 = (khd) createBuilder4.m();
        khdVar3.getClass();
        kheVar.a();
        kheVar.b.add(khdVar3);
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        kgx kgxVar2 = (kgx) createBuilder2.b;
        khe kheVar2 = (khe) createBuilder3.m();
        kheVar2.getClass();
        kgxVar2.c = kheVar2;
        kgxVar2.b |= 8;
        if (!mnuVar.b.isMutable()) {
            mnuVar.o();
        }
        kgw kgwVar2 = (kgw) mnuVar.b;
        kgx kgxVar3 = (kgx) createBuilder2.m();
        kgxVar3.getClass();
        kgwVar2.d = kgxVar3;
        kgwVar2.b |= 32768;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        kgs kgsVar = (kgs) createBuilder.b;
        kgw kgwVar3 = (kgw) mnuVar.m();
        kgwVar3.getClass();
        kgsVar.e = kgwVar3;
        kgsVar.b |= 1;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        kgs kgsVar2 = (kgs) createBuilder.b;
        kgsVar2.c = 6;
        kgsVar2.d = true;
        return createBuilder;
    }

    public static mns b(String str, String str2, boolean z, mns mnsVar) {
        mns createBuilder = kha.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        kha khaVar = (kha) createBuilder.b;
        khaVar.b |= 8;
        khaVar.d = true;
        mns createBuilder2 = kgi.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar = createBuilder2.b;
        kgi kgiVar = (kgi) mnzVar;
        str.getClass();
        kgiVar.b |= 1;
        kgiVar.c = str;
        if (!mnzVar.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar2 = createBuilder2.b;
        kgi kgiVar2 = (kgi) mnzVar2;
        kgiVar2.b |= 2;
        kgiVar2.d = str2;
        if (!mnzVar2.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar3 = createBuilder2.b;
        kgi kgiVar3 = (kgi) mnzVar3;
        kgiVar3.b |= 2048;
        kgiVar3.e = z;
        if (!mnzVar3.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar4 = createBuilder2.b;
        kgi kgiVar4 = (kgi) mnzVar4;
        kgiVar4.b |= 4194304;
        kgiVar4.f = 1000;
        if (!mnzVar4.isMutable()) {
            createBuilder2.o();
        }
        kgi kgiVar5 = (kgi) createBuilder2.b;
        kgh kghVar = (kgh) mnsVar.m();
        kghVar.getClass();
        kgiVar5.g = kghVar;
        kgiVar5.b |= 16777216;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        kha khaVar2 = (kha) createBuilder.b;
        kgi kgiVar6 = (kgi) createBuilder2.m();
        kgiVar6.getClass();
        khaVar2.c = kgiVar6;
        khaVar2.b |= 1;
        return createBuilder;
    }
}
