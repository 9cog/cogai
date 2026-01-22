package defpackage;
/* compiled from: PG */
/* renamed from: ejv  reason: default package */
/* loaded from: classes.dex */
public final class ejv implements ejd {
    private static final lph a = ilj.d;
    private final nco b;
    private final hdy c;

    public ejv(hdy hdyVar, nco ncoVar) {
        this.b = ncoVar;
        this.c = hdyVar;
    }

    @Override // defpackage.ejd
    public final void a(lwl lwlVar) {
        lwi lwiVar;
        int i;
        lwe lweVar;
        lvz lvzVar;
        lvv lvvVar;
        lvv lvvVar2;
        lvs lvsVar;
        lvv lvvVar3;
        lvv lvvVar4;
        lvs lvsVar2;
        lvv lvvVar5;
        lvs lvsVar3;
        lvp lvpVar;
        int i2;
        lvv lvvVar6;
        lvs lvsVar4;
        lvp lvpVar2;
        lvv lvvVar7;
        lvs lvsVar5;
        lvp lvpVar3;
        lvv lvvVar8;
        lvs lvsVar6;
        lvv lvvVar9;
        lvn lvnVar;
        lvv lvvVar10;
        lvv lvvVar11;
        lvn lvnVar2;
        lvv lvvVar12;
        lvn lvnVar3;
        lvk lvkVar;
        int i3;
        int i4;
        lvv lvvVar13;
        lvn lvnVar4;
        lvk lvkVar2;
        lvv lvvVar14;
        lvn lvnVar5;
        lvk lvkVar3;
        lvv lvvVar15;
        lvn lvnVar6;
        if (!((gnm) this.c.f()).H) {
            ((lpe) ((lpe) a.d()).j("com/google/android/apps/miphone/aiai/common/pir/logging/impl/WestworldPirEventLogger", "log", 87, "WestworldPirEventLogger.java")).s("Westworld logging is disabled, skipping.");
        } else if (lwlVar.b == 1) {
            lwk lwkVar = (lwk) lwlVar.c;
            int i5 = lwkVar.c;
            int t = lre.t(i5);
            if (t == 0) {
                throw null;
            }
            int i6 = t - 1;
            if (i6 == 0) {
                egr egrVar = (egr) this.b.a();
                mns createBuilder = bhj.a.createBuilder();
                if ((lwkVar.b & 1) != 0) {
                    String str = lwkVar.e;
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    bhj bhjVar = (bhj) createBuilder.b;
                    str.getClass();
                    bhjVar.b |= 1;
                    bhjVar.c = str;
                }
                if ((lwkVar.b & 2) != 0) {
                    String str2 = lwkVar.f;
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    bhj bhjVar2 = (bhj) createBuilder.b;
                    str2.getClass();
                    bhjVar2.b |= 2;
                    bhjVar2.d = str2;
                }
                if ((lwkVar.b & 4) != 0) {
                    long j = lwkVar.g;
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    bhj bhjVar3 = (bhj) createBuilder.b;
                    bhjVar3.b |= 4;
                    bhjVar3.e = j;
                }
                if ((lwkVar.b & 8) != 0) {
                    long j2 = lwkVar.h;
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    bhj bhjVar4 = (bhj) createBuilder.b;
                    bhjVar4.b |= 8;
                    bhjVar4.f = j2;
                }
                egrVar.J((bhj) createBuilder.m());
                return;
            }
            int i7 = 0;
            if (i6 == 1) {
                if (i5 == 7) {
                    lwiVar = (lwi) lwkVar.d;
                } else {
                    lwiVar = lwi.a;
                }
                int i8 = lwiVar.b;
                i = i8 != 0 ? i8 != 1 ? i8 != 2 ? 0 : 2 : 1 : 3;
                int i9 = i - 1;
                if (i == 0) {
                    throw null;
                }
                if (i9 != 0) {
                    if (i9 == 1) {
                        ((egr) this.b.a()).N(ejn.b(lwkVar));
                        return;
                    } else if (i9 != 2) {
                        return;
                    } else {
                        ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/common/pir/logging/impl/WestworldPirEventLogger", "log", 117, "WestworldPirEventLogger.java")).s("PirDownloadTaskEvent.TaskCompleted.Outcome case not set. Dropping PirEvent without converting to Westworld Atom.");
                        return;
                    }
                }
                egr egrVar2 = (egr) this.b.a();
                mns createBuilder2 = bhq.a.createBuilder();
                if ((lwkVar.b & 1) != 0) {
                    String str3 = lwkVar.e;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    bhq bhqVar = (bhq) createBuilder2.b;
                    str3.getClass();
                    bhqVar.b |= 1;
                    bhqVar.c = str3;
                }
                if ((lwkVar.b & 2) != 0) {
                    String str4 = lwkVar.f;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    bhq bhqVar2 = (bhq) createBuilder2.b;
                    str4.getClass();
                    bhqVar2.b |= 2;
                    bhqVar2.d = str4;
                }
                if ((lwkVar.b & 4) != 0) {
                    long j3 = lwkVar.g;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    bhq bhqVar3 = (bhq) createBuilder2.b;
                    bhqVar3.b |= 4;
                    bhqVar3.e = j3;
                }
                if ((lwkVar.b & 8) != 0) {
                    long j4 = lwkVar.h;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    bhq bhqVar4 = (bhq) createBuilder2.b;
                    bhqVar4.b |= 8;
                    bhqVar4.f = j4;
                }
                if ((lwkVar.b & 16) != 0) {
                    long j5 = lwkVar.i;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    bhq bhqVar5 = (bhq) createBuilder2.b;
                    bhqVar5.b |= 16;
                    bhqVar5.g = j5;
                }
                egrVar2.Q((bhq) createBuilder2.m());
            } else if (i6 == 2) {
                if (i5 == 8) {
                    lweVar = (lwe) lwkVar.d;
                } else {
                    lweVar = lwe.a;
                }
                int i10 = lweVar.b;
                i = i10 != 0 ? i10 != 1 ? i10 != 2 ? 0 : 2 : 1 : 3;
                int i11 = i - 1;
                if (i == 0) {
                    throw null;
                }
                if (i11 == 0) {
                    ((egr) this.b.a()).O(ejo.b(lwkVar));
                } else if (i11 == 1) {
                    ((egr) this.b.a()).P(ejp.b(lwkVar));
                } else if (i11 != 2) {
                } else {
                    ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/common/pir/logging/impl/WestworldPirEventLogger", "log", 140, "WestworldPirEventLogger.java")).s("PirDownloadTaskEvent.StateTransition.Kind case not set. Dropping PirEvent without converting to Westworld Atom.");
                }
            } else if (i6 == 3) {
                if (i5 == 9) {
                    lvzVar = (lvz) lwkVar.d;
                } else {
                    lvzVar = lvz.a;
                }
                int u = lre.u(lvzVar.c);
                int i12 = u - 1;
                if (u == 0) {
                    throw null;
                }
                if (i12 == 0) {
                    ((egr) this.b.a()).K(ejk.b(lwkVar));
                } else if (i12 == 1) {
                    ((egr) this.b.a()).L(ejl.b(lwkVar));
                } else if (i12 == 2) {
                    ((egr) this.b.a()).M(ejm.b(lwkVar));
                } else if (i12 != 3) {
                } else {
                    ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/common/pir/logging/impl/WestworldPirEventLogger", "log", 169, "WestworldPirEventLogger.java")).s("PirDownloadTaskEvent.CryptoOperation.Operation case not set. Dropping PirEvent without converting to Westworld Atom.");
                }
            } else if (i6 != 4) {
                if (i6 != 5) {
                    return;
                }
                ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/common/pir/logging/impl/WestworldPirEventLogger", "log", 267, "WestworldPirEventLogger.java")).s("PirDownloadTaskEvent.Kind case not set. Dropping PirEvent without converting to Westworld Atom.");
            } else {
                if (i5 == 10) {
                    lvvVar = (lvv) lwkVar.d;
                } else {
                    lvvVar = lvv.a;
                }
                int w = lre.w(lvvVar.b);
                int i13 = w - 1;
                if (w == 0) {
                    throw null;
                }
                if (i13 == 0) {
                    if (lwkVar.c == 10) {
                        lvvVar2 = (lvv) lwkVar.d;
                    } else {
                        lvvVar2 = lvv.a;
                    }
                    if (lvvVar2.b == 1) {
                        lvsVar = (lvs) lvvVar2.c;
                    } else {
                        lvsVar = lvs.a;
                    }
                    int v = lre.v(lvsVar.c);
                    int i14 = v - 1;
                    if (v == 0) {
                        throw null;
                    }
                    if (i14 == 0) {
                        ((egr) this.b.a()).E(ejf.b(lwkVar));
                    } else if (i14 == 1) {
                        ((egr) this.b.a()).G(ejh.b(lwkVar));
                    } else if (i14 != 2) {
                        if (i14 != 3) {
                            return;
                        }
                        ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/common/pir/logging/impl/WestworldPirEventLogger", "log", 206, "WestworldPirEventLogger.java")).s("PirDownloadTaskEvent.Communication.MessageSent.Kind case not set. Dropping PirEvent without converting to Westworld Atom.");
                    } else {
                        hgz.aa(lwkVar.c == 10);
                        if (lwkVar.c == 10) {
                            lvvVar3 = (lvv) lwkVar.d;
                        } else {
                            lvvVar3 = lvv.a;
                        }
                        hgz.aa(lvvVar3.b == 1);
                        if (lwkVar.c == 10) {
                            lvvVar4 = (lvv) lwkVar.d;
                        } else {
                            lvvVar4 = lvv.a;
                        }
                        if (lvvVar4.b == 1) {
                            lvsVar2 = (lvs) lvvVar4.c;
                        } else {
                            lvsVar2 = lvs.a;
                        }
                        hgz.aa(lvsVar2.c == 4);
                        lgl lglVar = new lgl();
                        int i15 = 0;
                        while (true) {
                            if (lwkVar.c == 10) {
                                lvvVar5 = (lvv) lwkVar.d;
                            } else {
                                lvvVar5 = lvv.a;
                            }
                            if (lvvVar5.b == 1) {
                                lvsVar3 = (lvs) lvvVar5.c;
                            } else {
                                lvsVar3 = lvs.a;
                            }
                            if (lvsVar3.c == 4) {
                                lvpVar = (lvp) lvsVar3.d;
                            } else {
                                lvpVar = lvp.a;
                            }
                            if (i15 >= lvpVar.b.size()) {
                                break;
                            }
                            mns createBuilder3 = bhc.a.createBuilder();
                            String str5 = lwkVar.e;
                            if (!createBuilder3.b.isMutable()) {
                                createBuilder3.o();
                            }
                            mnz mnzVar = createBuilder3.b;
                            bhc bhcVar = (bhc) mnzVar;
                            str5.getClass();
                            bhcVar.b |= 1;
                            bhcVar.c = str5;
                            String str6 = lwkVar.f;
                            if (!mnzVar.isMutable()) {
                                createBuilder3.o();
                            }
                            mnz mnzVar2 = createBuilder3.b;
                            bhc bhcVar2 = (bhc) mnzVar2;
                            str6.getClass();
                            bhcVar2.b |= 2;
                            bhcVar2.d = str6;
                            long j6 = lwkVar.g;
                            if (!mnzVar2.isMutable()) {
                                createBuilder3.o();
                            }
                            mnz mnzVar3 = createBuilder3.b;
                            bhc bhcVar3 = (bhc) mnzVar3;
                            bhcVar3.b |= 4;
                            bhcVar3.e = j6;
                            long j7 = lwkVar.h;
                            if (!mnzVar3.isMutable()) {
                                createBuilder3.o();
                            }
                            mnz mnzVar4 = createBuilder3.b;
                            bhc bhcVar4 = (bhc) mnzVar4;
                            bhcVar4.b |= 8;
                            bhcVar4.f = j7;
                            long j8 = lwkVar.i;
                            if (!mnzVar4.isMutable()) {
                                createBuilder3.o();
                            }
                            mnz mnzVar5 = createBuilder3.b;
                            bhc bhcVar5 = (bhc) mnzVar5;
                            bhcVar5.b |= 16;
                            bhcVar5.g = j8;
                            if (i15 == 0) {
                                if (lwkVar.c == 10) {
                                    lvvVar8 = (lvv) lwkVar.d;
                                } else {
                                    lvvVar8 = lvv.a;
                                }
                                if (lvvVar8.b == 1) {
                                    lvsVar6 = (lvs) lvvVar8.c;
                                } else {
                                    lvsVar6 = lvs.a;
                                }
                                i2 = (int) lvsVar6.e;
                                i15 = 0;
                            } else {
                                i2 = 0;
                            }
                            if (!mnzVar5.isMutable()) {
                                createBuilder3.o();
                            }
                            mnz mnzVar6 = createBuilder3.b;
                            bhc bhcVar6 = (bhc) mnzVar6;
                            bhcVar6.b |= 32;
                            bhcVar6.h = i2;
                            long j9 = i15;
                            if (!mnzVar6.isMutable()) {
                                createBuilder3.o();
                            }
                            bhc bhcVar7 = (bhc) createBuilder3.b;
                            bhcVar7.b |= 64;
                            bhcVar7.i = j9;
                            if (lwkVar.c == 10) {
                                lvvVar6 = (lvv) lwkVar.d;
                            } else {
                                lvvVar6 = lvv.a;
                            }
                            if (lvvVar6.b == 1) {
                                lvsVar4 = (lvs) lvvVar6.c;
                            } else {
                                lvsVar4 = lvs.a;
                            }
                            if (lvsVar4.c == 4) {
                                lvpVar2 = (lvp) lvsVar4.d;
                            } else {
                                lvpVar2 = lvp.a;
                            }
                            long j10 = ((lvo) lvpVar2.b.get(i15)).c;
                            if (!createBuilder3.b.isMutable()) {
                                createBuilder3.o();
                            }
                            bhc bhcVar8 = (bhc) createBuilder3.b;
                            bhcVar8.b |= 128;
                            bhcVar8.j = j10;
                            if (lwkVar.c == 10) {
                                lvvVar7 = (lvv) lwkVar.d;
                            } else {
                                lvvVar7 = lvv.a;
                            }
                            if (lvvVar7.b == 1) {
                                lvsVar5 = (lvs) lvvVar7.c;
                            } else {
                                lvsVar5 = lvs.a;
                            }
                            if (lvsVar5.c == 4) {
                                lvpVar3 = (lvp) lvsVar5.d;
                            } else {
                                lvpVar3 = lvp.a;
                            }
                            int i16 = ((lvo) lvpVar3.b.get(i15)).d;
                            if (!createBuilder3.b.isMutable()) {
                                createBuilder3.o();
                            }
                            bhc bhcVar9 = (bhc) createBuilder3.b;
                            bhcVar9.b |= 256;
                            bhcVar9.k = i16;
                            lglVar.h((bhc) createBuilder3.m());
                            i15++;
                        }
                        lgq f = lglVar.f();
                        int i17 = ((lmc) f).c;
                        while (i7 < i17) {
                            ((egr) this.b.a()).C((bhc) f.get(i7));
                            i7++;
                        }
                    }
                } else if (i13 != 1) {
                    if (i13 == 2) {
                        ((egr) this.b.a()).I(ejj.b(lwkVar));
                    } else if (i13 != 3) {
                    } else {
                        ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/common/pir/logging/impl/WestworldPirEventLogger", "log", 259, "WestworldPirEventLogger.java")).s("PirDownloadTaskEvent.Communication.Kind case not set. Dropping PirEvent without converting to Westworld Atom.");
                    }
                } else {
                    if (lwkVar.c == 10) {
                        lvvVar9 = (lvv) lwkVar.d;
                    } else {
                        lvvVar9 = lvv.a;
                    }
                    if (lvvVar9.b == 2) {
                        lvnVar = (lvn) lvvVar9.c;
                    } else {
                        lvnVar = lvn.a;
                    }
                    int F = a.F(lvnVar.c);
                    int i18 = F - 1;
                    if (F == 0) {
                        throw null;
                    }
                    if (i18 == 0) {
                        ((egr) this.b.a()).F(ejg.b(lwkVar));
                    } else if (i18 == 1) {
                        ((egr) this.b.a()).H(eji.b(lwkVar));
                    } else if (i18 != 2) {
                        if (i18 == 3) {
                            ((egr) this.b.a()).B(eje.b(lwkVar));
                        } else if (i18 != 4) {
                        } else {
                            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/common/pir/logging/impl/WestworldPirEventLogger", "log", 244, "WestworldPirEventLogger.java")).s("PirDownloadTaskEvent.Communication.MessageReceived.Kind case not set. Dropping PirEvent without converting to Westworld Atom.");
                        }
                    } else {
                        hgz.aa(lwkVar.c == 10);
                        if (lwkVar.c == 10) {
                            lvvVar10 = (lvv) lwkVar.d;
                        } else {
                            lvvVar10 = lvv.a;
                        }
                        hgz.aa(lvvVar10.b == 2);
                        if (lwkVar.c == 10) {
                            lvvVar11 = (lvv) lwkVar.d;
                        } else {
                            lvvVar11 = lvv.a;
                        }
                        if (lvvVar11.b == 2) {
                            lvnVar2 = (lvn) lvvVar11.c;
                        } else {
                            lvnVar2 = lvn.a;
                        }
                        hgz.aa(lvnVar2.c == 4);
                        lgl lglVar2 = new lgl();
                        int i19 = 0;
                        while (true) {
                            if (lwkVar.c == 10) {
                                lvvVar12 = (lvv) lwkVar.d;
                            } else {
                                lvvVar12 = lvv.a;
                            }
                            if (lvvVar12.b == 2) {
                                lvnVar3 = (lvn) lvvVar12.c;
                            } else {
                                lvnVar3 = lvn.a;
                            }
                            if (lvnVar3.c == 4) {
                                lvkVar = (lvk) lvnVar3.d;
                            } else {
                                lvkVar = lvk.a;
                            }
                            if (i19 >= lvkVar.b.size()) {
                                break;
                            }
                            mns createBuilder4 = bhd.a.createBuilder();
                            String str7 = lwkVar.e;
                            if (!createBuilder4.b.isMutable()) {
                                createBuilder4.o();
                            }
                            mnz mnzVar7 = createBuilder4.b;
                            bhd bhdVar = (bhd) mnzVar7;
                            str7.getClass();
                            bhdVar.b |= 1;
                            bhdVar.c = str7;
                            String str8 = lwkVar.f;
                            if (!mnzVar7.isMutable()) {
                                createBuilder4.o();
                            }
                            mnz mnzVar8 = createBuilder4.b;
                            bhd bhdVar2 = (bhd) mnzVar8;
                            str8.getClass();
                            bhdVar2.b |= 2;
                            bhdVar2.d = str8;
                            long j11 = lwkVar.g;
                            if (!mnzVar8.isMutable()) {
                                createBuilder4.o();
                            }
                            mnz mnzVar9 = createBuilder4.b;
                            bhd bhdVar3 = (bhd) mnzVar9;
                            bhdVar3.b |= 4;
                            bhdVar3.e = j11;
                            long j12 = lwkVar.h;
                            if (!mnzVar9.isMutable()) {
                                createBuilder4.o();
                            }
                            mnz mnzVar10 = createBuilder4.b;
                            bhd bhdVar4 = (bhd) mnzVar10;
                            bhdVar4.b |= 8;
                            bhdVar4.f = j12;
                            long j13 = lwkVar.i;
                            if (!mnzVar10.isMutable()) {
                                createBuilder4.o();
                            }
                            mnz mnzVar11 = createBuilder4.b;
                            bhd bhdVar5 = (bhd) mnzVar11;
                            bhdVar5.b |= 16;
                            bhdVar5.g = j13;
                            if (i19 == 0) {
                                if (lwkVar.c == 10) {
                                    lvvVar15 = (lvv) lwkVar.d;
                                } else {
                                    lvvVar15 = lvv.a;
                                }
                                if (lvvVar15.b == 2) {
                                    lvnVar6 = (lvn) lvvVar15.c;
                                } else {
                                    lvnVar6 = lvn.a;
                                }
                                i4 = (int) lvnVar6.e;
                                i3 = 0;
                            } else {
                                i3 = i19;
                                i4 = 0;
                            }
                            if (!mnzVar11.isMutable()) {
                                createBuilder4.o();
                            }
                            mnz mnzVar12 = createBuilder4.b;
                            bhd bhdVar6 = (bhd) mnzVar12;
                            bhdVar6.b |= 32;
                            bhdVar6.h = i4;
                            if (!mnzVar12.isMutable()) {
                                createBuilder4.o();
                            }
                            bhd bhdVar7 = (bhd) createBuilder4.b;
                            bhdVar7.b |= 64;
                            bhdVar7.i = i3;
                            if (lwkVar.c == 10) {
                                lvvVar13 = (lvv) lwkVar.d;
                            } else {
                                lvvVar13 = lvv.a;
                            }
                            if (lvvVar13.b == 2) {
                                lvnVar4 = (lvn) lvvVar13.c;
                            } else {
                                lvnVar4 = lvn.a;
                            }
                            if (lvnVar4.c == 4) {
                                lvkVar2 = (lvk) lvnVar4.d;
                            } else {
                                lvkVar2 = lvk.a;
                            }
                            int i20 = ((lvj) lvkVar2.b.get(i3)).c;
                            if (!createBuilder4.b.isMutable()) {
                                createBuilder4.o();
                            }
                            bhd bhdVar8 = (bhd) createBuilder4.b;
                            bhdVar8.b |= 128;
                            bhdVar8.j = i20;
                            if (lwkVar.c == 10) {
                                lvvVar14 = (lvv) lwkVar.d;
                            } else {
                                lvvVar14 = lvv.a;
                            }
                            if (lvvVar14.b == 2) {
                                lvnVar5 = (lvn) lvvVar14.c;
                            } else {
                                lvnVar5 = lvn.a;
                            }
                            if (lvnVar5.c == 4) {
                                lvkVar3 = (lvk) lvnVar5.d;
                            } else {
                                lvkVar3 = lvk.a;
                            }
                            int i21 = ((lvj) lvkVar3.b.get(i3)).d;
                            if (!createBuilder4.b.isMutable()) {
                                createBuilder4.o();
                            }
                            bhd bhdVar9 = (bhd) createBuilder4.b;
                            bhdVar9.b |= 256;
                            bhdVar9.k = i21;
                            lglVar2.h((bhd) createBuilder4.m());
                            i19 = i3 + 1;
                        }
                        lgq f2 = lglVar2.f();
                        int i22 = ((lmc) f2).c;
                        while (i7 < i22) {
                            ((egr) this.b.a()).D((bhd) f2.get(i7));
                            i7++;
                        }
                    }
                }
            }
        }
    }
}
