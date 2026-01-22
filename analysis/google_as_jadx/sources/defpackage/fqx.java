package defpackage;

import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: fqx  reason: default package */
/* loaded from: classes.dex */
final class fqx {
    public static final Pattern a = Pattern.compile("[{}]");

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final foc a(foc focVar, foz fozVar, Collection collection) {
        fok fokVar;
        fnw fnwVar;
        int ad = dor.ad(focVar.c);
        if (ad != 0) {
            int i = ad - 1;
            if (i != 1) {
                if (i != 2) {
                    return focVar;
                }
                mns createBuilder = foc.a.createBuilder();
                if (focVar.c == 8) {
                    fnwVar = (fnw) focVar.d;
                } else {
                    fnwVar = fnw.a;
                }
                mns createBuilder2 = fnw.a.createBuilder(fnwVar);
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                mnz mnzVar = createBuilder2.b;
                fnw fnwVar2 = (fnw) mnzVar;
                fnwVar2.i = null;
                fnwVar2.b &= -33;
                if (!mnzVar.isMutable()) {
                    createBuilder2.o();
                }
                mnz mnzVar2 = createBuilder2.b;
                fnw fnwVar3 = (fnw) mnzVar2;
                fnwVar3.f = null;
                fnwVar3.b &= -5;
                if (!mnzVar2.isMutable()) {
                    createBuilder2.o();
                }
                ((fnw) createBuilder2.b).e = fnw.emptyProtobufList();
                if ((fnwVar.b & 2) != 0) {
                    final foz fozVar2 = fnwVar.d;
                    if (fozVar2 == null) {
                        fozVar2 = foz.a;
                    }
                    foj d = d(fozVar2, fozVar);
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    fnw fnwVar4 = (fnw) createBuilder2.b;
                    d.getClass();
                    fnwVar4.i = d;
                    fnwVar4.b |= 32;
                    List list = (List) Collection.EL.stream(collection).map(new Function() { // from class: fqw
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo39andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return fqx.b((fou) obj, foz.this);
                        }

                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).collect(Collectors.toList());
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    fnw fnwVar5 = (fnw) createBuilder2.b;
                    fnwVar5.a();
                    mmh.addAll(list, fnwVar5.e);
                    if ((fnwVar.b & 4) != 0 && (!c(fnwVar) || collection.isEmpty())) {
                        fou fouVar = fnwVar.f;
                        if (fouVar == null) {
                            fouVar = fou.a;
                        }
                        if (fnwVar.e.size() > 0 && fouVar.c.equals(((fou) fnwVar.e.get(0)).c)) {
                            mns builder = fouVar.toBuilder();
                            if (!builder.b.isMutable()) {
                                builder.o();
                            }
                            fou fouVar2 = (fou) builder.b;
                            fouVar2.b = 2 | fouVar2.b;
                            fouVar2.d = "SMART SHARE";
                            fouVar = (fou) builder.m();
                        }
                        fou b = b(fouVar, fozVar2);
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        fnw fnwVar6 = (fnw) createBuilder2.b;
                        b.getClass();
                        fnwVar6.f = b;
                        fnwVar6.b |= 4;
                    }
                }
                fnw fnwVar7 = (fnw) createBuilder2.m();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                mnz mnzVar3 = createBuilder.b;
                foc focVar2 = (foc) mnzVar3;
                fnwVar7.getClass();
                focVar2.d = fnwVar7;
                focVar2.c = 8;
                String str = focVar.e;
                if (!mnzVar3.isMutable()) {
                    createBuilder.o();
                }
                foc focVar3 = (foc) createBuilder.b;
                str.getClass();
                focVar3.b |= 1;
                focVar3.e = str;
                return (foc) createBuilder.m();
            }
            mns createBuilder3 = foc.a.createBuilder();
            if (focVar.c == 7) {
                fokVar = (fok) focVar.d;
            } else {
                fokVar = fok.a;
            }
            mns createBuilder4 = fok.a.createBuilder(fokVar);
            if (!createBuilder4.b.isMutable()) {
                createBuilder4.o();
            }
            fok fokVar2 = (fok) createBuilder4.b;
            fokVar2.e = null;
            fokVar2.b &= -5;
            if ((fokVar.b & 2) != 0) {
                foz fozVar3 = fokVar.d;
                if (fozVar3 == null) {
                    fozVar3 = foz.a;
                }
                foj d2 = d(fozVar3, fozVar);
                if (!createBuilder4.b.isMutable()) {
                    createBuilder4.o();
                }
                fok fokVar3 = (fok) createBuilder4.b;
                d2.getClass();
                fokVar3.e = d2;
                fokVar3.b |= 4;
            }
            fok fokVar4 = (fok) createBuilder4.m();
            if (!createBuilder3.b.isMutable()) {
                createBuilder3.o();
            }
            mnz mnzVar4 = createBuilder3.b;
            foc focVar4 = (foc) mnzVar4;
            fokVar4.getClass();
            focVar4.d = fokVar4;
            focVar4.c = 7;
            String str2 = focVar.e;
            if (!mnzVar4.isMutable()) {
                createBuilder3.o();
            }
            foc focVar5 = (foc) createBuilder3.b;
            str2.getClass();
            focVar5.b |= 1;
            focVar5.e = str2;
            return (foc) createBuilder3.m();
        }
        throw null;
    }

    public static fou b(fou fouVar, foz fozVar) {
        fou fouVar2;
        String str;
        if ((fouVar.b & 2) == 0 || fouVar.d.isEmpty()) {
            for (fov fovVar : fozVar.d) {
                if ((fovVar.b & 4) != 0) {
                    String str2 = fouVar.c;
                    fou fouVar3 = fovVar.e;
                    if (fouVar3 == null) {
                        fouVar3 = fou.a;
                    }
                    if (str2.equals(fouVar3.c)) {
                        mns createBuilder = fou.a.createBuilder(fouVar);
                        fou fouVar4 = fovVar.e;
                        if (fouVar4 == null) {
                            fouVar2 = fou.a;
                        } else {
                            fouVar2 = fouVar4;
                        }
                        if ((fouVar2.b & 2) != 0) {
                            if (fouVar4 == null) {
                                fouVar4 = fou.a;
                            }
                            str = fouVar4.d;
                        } else if ((fovVar.b & 2) != 0) {
                            str = fovVar.d;
                        } else {
                            str = "";
                        }
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        fou fouVar5 = (fou) createBuilder.b;
                        str.getClass();
                        fouVar5.b |= 2;
                        fouVar5.d = str;
                        return (fou) createBuilder.m();
                    }
                }
            }
            return fouVar;
        }
        return fouVar;
    }

    public static final boolean c(fnw fnwVar) {
        int E = a.E(fnwVar.g);
        if (E != 0 && E == 2 && (fnwVar.b & 4) != 0) {
            return true;
        }
        return false;
    }

    private static final foj d(foz fozVar, foz fozVar2) {
        boolean z;
        mns createBuilder = foj.a.createBuilder();
        boolean z2 = false;
        if (fozVar2 != null) {
            int i = fozVar2.p;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            foj fojVar = (foj) mnzVar;
            fojVar.b |= 8;
            fojVar.f = i;
            int i2 = fozVar2.q;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar2 = createBuilder.b;
            foj fojVar2 = (foj) mnzVar2;
            fojVar2.b |= 16;
            fojVar2.g = i2;
            if (fozVar2.o == 1) {
                z = true;
            } else {
                z = false;
            }
            if (!mnzVar2.isMutable()) {
                createBuilder.o();
            }
            foj fojVar3 = (foj) createBuilder.b;
            fojVar3.b |= 1;
            fojVar3.c = z;
        }
        if (fozVar2 == null || !fozVar.c.equals(fozVar2.c)) {
            int i3 = fozVar.p;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar3 = createBuilder.b;
            foj fojVar4 = (foj) mnzVar3;
            fojVar4.b |= 32;
            fojVar4.h = i3;
            int i4 = fozVar.q;
            if (!mnzVar3.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar4 = createBuilder.b;
            foj fojVar5 = (foj) mnzVar4;
            fojVar5.b |= 64;
            fojVar5.i = i4;
            if (fozVar.o == 1) {
                z2 = true;
            }
            if (!mnzVar4.isMutable()) {
                createBuilder.o();
            }
            foj fojVar6 = (foj) createBuilder.b;
            fojVar6.b |= 2;
            fojVar6.d = z2;
        }
        return (foj) createBuilder.m();
    }
}
