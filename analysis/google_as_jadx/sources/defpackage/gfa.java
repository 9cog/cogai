package defpackage;
/* compiled from: PG */
/* renamed from: gfa  reason: default package */
/* loaded from: classes.dex */
public final class gfa implements gcb {
    private static final lph a = flx.a;
    private static final lgy b;
    private final ehd c;
    private final egr d;
    private final fqf e;

    static {
        lgu lguVar = new lgu();
        lguVar.h(foh.REQUEST_SMART_ACTIONS, msg.SCREENSHOT_INTELLIGENCE_REQUEST_SMART_ACTIONS);
        lguVar.h(foh.RETRIEVE_SMART_ACTIONS, msg.SCREENSHOT_INTELLIGENCE_RETRIEVE_SMART_ACTIONS);
        lguVar.h(foh.WAIT_FOR_SMART_ACTIONS, msg.SCREENSHOT_INTELLIGENCE_WAIT_FOR_SMART_ACTIONS);
        b = lguVar.b();
    }

    public gfa(ehd ehdVar, egr egrVar, fqf fqfVar) {
        this.c = ehdVar;
        this.d = egrVar;
        this.e = fqfVar;
    }

    @Override // defpackage.gcb
    public final /* synthetic */ gcc a() {
        return gbs.b();
    }

    @Override // defpackage.gcb
    public final String b() {
        return "ScreenshotLoggingScreenProcessor";
    }

    @Override // defpackage.gcb
    public final void c(egz egzVar, foc focVar) {
        fog fogVar;
        fog fogVar2;
        foi foiVar;
        fog fogVar3;
        fog fogVar4;
        fof fofVar;
        fog fogVar5;
        fof fofVar2;
        int i;
        fog fogVar6;
        int i2 = focVar.c;
        if (dor.ad(i2) == 6) {
            if (i2 == 11) {
                fogVar3 = (fog) focVar.d;
            } else {
                fogVar3 = fog.a;
            }
            if (fogVar3.c == 3) {
                if (focVar.c == 11) {
                    fogVar4 = (fog) focVar.d;
                } else {
                    fogVar4 = fog.a;
                }
                if (fogVar4.c == 3) {
                    fofVar = (fof) fogVar4.d;
                } else {
                    fofVar = fof.a;
                }
                if (fofVar.d) {
                    new egy(egzVar, msg.SCREENSHOT_INTELLIGENCE_REQUEST_SMART_ACTIONS, null).a();
                    if (focVar.c == 11) {
                        fogVar5 = (fog) focVar.d;
                    } else {
                        fogVar5 = fog.a;
                    }
                    if (fogVar5.c == 3) {
                        fofVar2 = (fof) fogVar5.d;
                    } else {
                        fofVar2 = fof.a;
                    }
                    gez gezVar = gez.SHARE;
                    String str = fofVar2.c;
                    gez[] values = gez.values();
                    int length = values.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            gez gezVar2 = values[i3];
                            if (str.equals(gezVar2.g)) {
                                i = gezVar2.h;
                                break;
                            }
                            i3++;
                        } else {
                            ((lpe) ((lpe) gez.f.h()).j("com/google/android/apps/miphone/aiai/screenshot/logging/impl/ScreenshotActionType", "getScreenshotAction", 33, "ScreenshotActionType.java")).v("Unknown Screenshot Action %s:", str);
                            if (fofVar2.d) {
                                i = 2;
                            } else {
                                i = 1;
                            }
                        }
                    }
                    mns createBuilder = bgt.a.createBuilder();
                    if (focVar.c == 11) {
                        fogVar6 = (fog) focVar.d;
                    } else {
                        fogVar6 = fog.a;
                    }
                    String str2 = fogVar6.e;
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    mnz mnzVar = createBuilder.b;
                    bgt bgtVar = (bgt) mnzVar;
                    str2.getClass();
                    bgtVar.b = 1 | bgtVar.b;
                    bgtVar.c = str2;
                    if (!mnzVar.isMutable()) {
                        createBuilder.o();
                    }
                    bgt bgtVar2 = (bgt) createBuilder.b;
                    int i4 = i - 1;
                    if (i != 0) {
                        bgtVar2.d = i4;
                        bgtVar2.b |= 2;
                        this.d.w((bgt) createBuilder.m());
                        return;
                    }
                    throw null;
                }
            }
        }
        int i5 = focVar.c;
        if (dor.ad(i5) == 6) {
            if (i5 == 11) {
                fogVar = (fog) focVar.d;
            } else {
                fogVar = fog.a;
            }
            if (fogVar.c == 2) {
                if (focVar.c == 11) {
                    fogVar2 = (fog) focVar.d;
                } else {
                    fogVar2 = fog.a;
                }
                if (fogVar2.c == 2) {
                    foiVar = (foi) fogVar2.d;
                } else {
                    foiVar = foi.a;
                }
                lph lphVar = a;
                ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/screenshot/logging/impl/ScreenshotLoggingScreenProcessor", "notifyInteraction", 106, "ScreenshotLoggingScreenProcessor.java")).v("ScreenshotOpFeedback received: %s", foiVar);
                if ((foiVar.b & 1) != 0) {
                    lgy lgyVar = b;
                    foh b2 = foh.b(foiVar.c);
                    if (b2 == null) {
                        b2 = foh.OP_UNKNOWN;
                    }
                    egy a2 = egzVar.a((msg) lgyVar.getOrDefault(b2, msg.OPERATION_UNKNOWN), foiVar.e);
                    int i6 = foiVar.d;
                    int B = dor.B(i6);
                    if (B != 0 && B == 2) {
                        a2.e();
                        return;
                    }
                    int B2 = dor.B(i6);
                    if (B2 != 0 && B2 == 3) {
                        a2.c();
                        return;
                    }
                    int B3 = dor.B(i6);
                    if (B3 != 0 && B3 == 4) {
                        a2.f(8);
                        return;
                    } else {
                        a2.d();
                        return;
                    }
                }
                ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/screenshot/logging/impl/ScreenshotLoggingScreenProcessor", "notifyInteraction", 108, "ScreenshotLoggingScreenProcessor.java")).s("Screenshot Op not provided in the feedback.");
            }
        }
    }

    @Override // defpackage.gcb
    public final /* synthetic */ lgq d(gca gcaVar) {
        int i = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.gcb
    public final lgq e(nzn nznVar, gca gcaVar, foo fooVar) {
        if (this.e.c(gcaVar.i)) {
            mns createBuilder = bgs.a.createBuilder();
            String str = gcaVar.d;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            bgs bgsVar = (bgs) mnzVar;
            str.getClass();
            bgsVar.b |= 1;
            bgsVar.c = str;
            String str2 = gcaVar.i;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar2 = createBuilder.b;
            bgs bgsVar2 = (bgs) mnzVar2;
            str2.getClass();
            bgsVar2.b |= 4;
            bgsVar2.e = str2;
            if (!mnzVar2.isMutable()) {
                createBuilder.o();
            }
            bgs bgsVar3 = (bgs) createBuilder.b;
            bgsVar3.d = 1;
            bgsVar3.b |= 2;
            this.d.v((bgs) createBuilder.m());
        }
        this.c.b(ehc.SCREENSHOT);
        int i = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.gcb
    public final /* synthetic */ lgq f(nzn nznVar, fnq fnqVar, gca gcaVar, foo fooVar) {
        int i = lgq.d;
        return lmc.a;
    }
}
