package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
/* compiled from: PG */
/* renamed from: kcb  reason: default package */
/* loaded from: classes.dex */
public final class kcb implements kay {
    final /* synthetic */ kcj a;
    private final mvg b;
    private final kcd c;
    private final kcs d;

    public kcb(kcj kcjVar, mvg mvgVar, kcd kcdVar, kcs kcsVar) {
        this.a = kcjVar;
        this.b = mvgVar;
        this.c = kcdVar;
        this.d = kcsVar;
    }

    @Override // defpackage.kay
    public final /* synthetic */ void a(Object obj) {
        int i;
        mwf mwfVar;
        mvy mvyVar;
        mwe mweVar;
        mwd mwdVar;
        mvz mvzVar;
        mwb mwbVar;
        mwa mwaVar;
        if (this.c.f((kpr) obj)) {
            try {
                mvh mvhVar = (mvh) mnz.parseFrom(mvh.a, (byte[]) ((kpr) obj).b, mnl.a());
            } catch (mor e) {
                Log.e("SurveyRecordEventHttpRequest", "Parsing SurveyRecordEventResponse failed!", e);
            }
        }
        kcj kcjVar = this.a;
        mvg mvgVar = this.b;
        kcs kcsVar = this.d;
        long j = kcu.a;
        TextUtils.isEmpty(kcjVar.c);
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.d();
        mns createBuilder = muq.a.createBuilder();
        if ((mvgVar.b & 1) != 0) {
            mwi mwiVar = mvgVar.c;
            if (mwiVar == null) {
                mwiVar = mwi.a;
            }
            mns createBuilder2 = mtq.a.createBuilder();
            if ((mwiVar.b & 1) != 0) {
                mnj mnjVar = mwiVar.e;
                if (mnjVar == null) {
                    mnjVar = mnj.a;
                }
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                mtq mtqVar = (mtq) createBuilder2.b;
                mnjVar.getClass();
                mtqVar.e = mnjVar;
                mtqVar.b |= 1;
            }
            int i2 = mwiVar.c;
            if (i2 != 0) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                if (i2 != 6) {
                                    i = 0;
                                } else {
                                    i = 5;
                                }
                            } else {
                                i = 4;
                            }
                        } else {
                            i = 3;
                        }
                    } else {
                        i = 2;
                    }
                } else {
                    i = 1;
                }
            } else {
                i = 6;
            }
            if (i != 0) {
                int i3 = i - 1;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 == 4) {
                                    mto mtoVar = mto.a;
                                    if (!createBuilder2.b.isMutable()) {
                                        createBuilder2.o();
                                    }
                                    mtq mtqVar2 = (mtq) createBuilder2.b;
                                    mtoVar.getClass();
                                    mtqVar2.d = mtoVar;
                                    mtqVar2.c = 6;
                                }
                            } else {
                                if (i2 == 5) {
                                    mweVar = (mwe) mwiVar.d;
                                } else {
                                    mweVar = mwe.a;
                                }
                                mns createBuilder3 = mtm.a.createBuilder();
                                int i4 = mweVar.d;
                                if (!createBuilder3.b.isMutable()) {
                                    createBuilder3.o();
                                }
                                ((mtm) createBuilder3.b).d = i4;
                                int i5 = mweVar.b;
                                int F = a.F(i5);
                                int i6 = F - 1;
                                if (F != 0) {
                                    if (i6 != 0) {
                                        if (i6 != 1) {
                                            if (i6 != 2) {
                                                if (i6 == 3) {
                                                    mns createBuilder4 = mti.a.createBuilder();
                                                    if (mweVar.b == 5) {
                                                        mwaVar = (mwa) mweVar.c;
                                                    } else {
                                                        mwaVar = mwa.a;
                                                    }
                                                    String str = mwaVar.b;
                                                    if (!createBuilder4.b.isMutable()) {
                                                        createBuilder4.o();
                                                    }
                                                    str.getClass();
                                                    ((mti) createBuilder4.b).b = str;
                                                    if (!createBuilder3.b.isMutable()) {
                                                        createBuilder3.o();
                                                    }
                                                    mtm mtmVar = (mtm) createBuilder3.b;
                                                    mti mtiVar = (mti) createBuilder4.m();
                                                    mtiVar.getClass();
                                                    mtmVar.c = mtiVar;
                                                    mtmVar.b = 5;
                                                }
                                            } else {
                                                if (i5 == 4) {
                                                    mwbVar = (mwb) mweVar.c;
                                                } else {
                                                    mwbVar = mwb.a;
                                                }
                                                mns createBuilder5 = mtj.a.createBuilder();
                                                if ((mwbVar.b & 1) != 0) {
                                                    mwc mwcVar = mwbVar.c;
                                                    if (mwcVar == null) {
                                                        mwcVar = mwc.a;
                                                    }
                                                    mtk f = kgj.f(mwcVar);
                                                    if (!createBuilder5.b.isMutable()) {
                                                        createBuilder5.o();
                                                    }
                                                    mtj mtjVar = (mtj) createBuilder5.b;
                                                    f.getClass();
                                                    mtjVar.c = f;
                                                    mtjVar.b |= 1;
                                                }
                                                if (!createBuilder3.b.isMutable()) {
                                                    createBuilder3.o();
                                                }
                                                mtm mtmVar2 = (mtm) createBuilder3.b;
                                                mtj mtjVar2 = (mtj) createBuilder5.m();
                                                mtjVar2.getClass();
                                                mtmVar2.c = mtjVar2;
                                                mtmVar2.b = 4;
                                            }
                                        } else {
                                            if (i5 == 3) {
                                                mvzVar = (mvz) mweVar.c;
                                            } else {
                                                mvzVar = mvz.a;
                                            }
                                            mns createBuilder6 = mth.a.createBuilder();
                                            if (mvzVar.b.size() > 0) {
                                                for (mwc mwcVar2 : mvzVar.b) {
                                                    mtk f2 = kgj.f(mwcVar2);
                                                    if (!createBuilder6.b.isMutable()) {
                                                        createBuilder6.o();
                                                    }
                                                    mth mthVar = (mth) createBuilder6.b;
                                                    f2.getClass();
                                                    moo mooVar = mthVar.b;
                                                    if (!mooVar.c()) {
                                                        mthVar.b = mnz.mutableCopy(mooVar);
                                                    }
                                                    mthVar.b.add(f2);
                                                }
                                            }
                                            if (!createBuilder3.b.isMutable()) {
                                                createBuilder3.o();
                                            }
                                            mtm mtmVar3 = (mtm) createBuilder3.b;
                                            mth mthVar2 = (mth) createBuilder6.m();
                                            mthVar2.getClass();
                                            mtmVar3.c = mthVar2;
                                            mtmVar3.b = 3;
                                        }
                                    } else {
                                        if (i5 == 2) {
                                            mwdVar = (mwd) mweVar.c;
                                        } else {
                                            mwdVar = mwd.a;
                                        }
                                        mns createBuilder7 = mtl.a.createBuilder();
                                        if ((mwdVar.b & 1) != 0) {
                                            mwc mwcVar3 = mwdVar.c;
                                            if (mwcVar3 == null) {
                                                mwcVar3 = mwc.a;
                                            }
                                            mtk f3 = kgj.f(mwcVar3);
                                            if (!createBuilder7.b.isMutable()) {
                                                createBuilder7.o();
                                            }
                                            mtl mtlVar = (mtl) createBuilder7.b;
                                            f3.getClass();
                                            mtlVar.c = f3;
                                            mtlVar.b |= 1;
                                        }
                                        if (!createBuilder3.b.isMutable()) {
                                            createBuilder3.o();
                                        }
                                        mtm mtmVar4 = (mtm) createBuilder3.b;
                                        mtl mtlVar2 = (mtl) createBuilder7.m();
                                        mtlVar2.getClass();
                                        mtmVar4.c = mtlVar2;
                                        mtmVar4.b = 2;
                                    }
                                    if (!createBuilder2.b.isMutable()) {
                                        createBuilder2.o();
                                    }
                                    mtq mtqVar3 = (mtq) createBuilder2.b;
                                    mtm mtmVar5 = (mtm) createBuilder3.m();
                                    mtmVar5.getClass();
                                    mtqVar3.d = mtmVar5;
                                    mtqVar3.c = 5;
                                } else {
                                    throw null;
                                }
                            }
                        } else {
                            mns createBuilder8 = mtg.a.createBuilder();
                            if (mwiVar.c == 4) {
                                mvyVar = (mvy) mwiVar.d;
                            } else {
                                mvyVar = mvy.a;
                            }
                            boolean z = mvyVar.b;
                            if (!createBuilder8.b.isMutable()) {
                                createBuilder8.o();
                            }
                            ((mtg) createBuilder8.b).b = z;
                            if (!createBuilder2.b.isMutable()) {
                                createBuilder2.o();
                            }
                            mtq mtqVar4 = (mtq) createBuilder2.b;
                            mtg mtgVar = (mtg) createBuilder8.m();
                            mtgVar.getClass();
                            mtqVar4.d = mtgVar;
                            mtqVar4.c = 4;
                        }
                    } else {
                        if (i2 == 3) {
                            mwfVar = (mwf) mwiVar.d;
                        } else {
                            mwfVar = mwf.a;
                        }
                        mns createBuilder9 = mtn.a.createBuilder();
                        if ((mwfVar.b & 2) != 0) {
                            mwr mwrVar = mwfVar.c;
                            if (mwrVar == null) {
                                mwrVar = mwr.a;
                            }
                            mns createBuilder10 = muf.a.createBuilder();
                            String str2 = mwrVar.d;
                            if (!createBuilder10.b.isMutable()) {
                                createBuilder10.o();
                            }
                            str2.getClass();
                            ((muf) createBuilder10.b).d = str2;
                            if ((mwrVar.b & 1) != 0) {
                                mns createBuilder11 = mue.a.createBuilder();
                                mwq mwqVar = mwrVar.c;
                                if (mwqVar == null) {
                                    mwqVar = mwq.a;
                                }
                                moo mooVar2 = mwqVar.c;
                                if (!createBuilder11.b.isMutable()) {
                                    createBuilder11.o();
                                }
                                mue mueVar = (mue) createBuilder11.b;
                                moo mooVar3 = mueVar.b;
                                if (!mooVar3.c()) {
                                    mueVar.b = mnz.mutableCopy(mooVar3);
                                }
                                mmh.addAll(mooVar2, mueVar.b);
                                if (!createBuilder10.b.isMutable()) {
                                    createBuilder10.o();
                                }
                                muf mufVar = (muf) createBuilder10.b;
                                mue mueVar2 = (mue) createBuilder11.m();
                                mueVar2.getClass();
                                mufVar.c = mueVar2;
                                mufVar.b |= 1;
                            }
                            if (!createBuilder9.b.isMutable()) {
                                createBuilder9.o();
                            }
                            mtn mtnVar = (mtn) createBuilder9.b;
                            muf mufVar2 = (muf) createBuilder10.m();
                            mufVar2.getClass();
                            mtnVar.c = mufVar2;
                            mtnVar.b |= 1;
                        }
                        if ((mwfVar.b & 4) != 0) {
                            mxb mxbVar = mwfVar.d;
                            if (mxbVar == null) {
                                mxbVar = mxb.a;
                            }
                            mns createBuilder12 = mun.a.createBuilder();
                            if ((mxbVar.b & 1) != 0) {
                                mxa mxaVar = mxbVar.c;
                                if (mxaVar == null) {
                                    mxaVar = mxa.a;
                                }
                                mns createBuilder13 = mum.a.createBuilder();
                                if ((mxaVar.b & 2) != 0) {
                                    mwz mwzVar = mxaVar.c;
                                    if (mwzVar == null) {
                                        mwzVar = mwz.a;
                                    }
                                    mns createBuilder14 = mul.a.createBuilder();
                                    if ((mwzVar.b & 1) != 0) {
                                        mwy mwyVar = mwzVar.c;
                                        if (mwyVar == null) {
                                            mwyVar = mwy.a;
                                        }
                                        mns createBuilder15 = muk.a.createBuilder();
                                        String str3 = mwyVar.b;
                                        if (!createBuilder15.b.isMutable()) {
                                            createBuilder15.o();
                                        }
                                        mnz mnzVar = createBuilder15.b;
                                        str3.getClass();
                                        ((muk) mnzVar).b = str3;
                                        String str4 = mwyVar.c;
                                        if (!mnzVar.isMutable()) {
                                            createBuilder15.o();
                                        }
                                        mnz mnzVar2 = createBuilder15.b;
                                        str4.getClass();
                                        ((muk) mnzVar2).c = str4;
                                        String str5 = mwyVar.d;
                                        if (!mnzVar2.isMutable()) {
                                            createBuilder15.o();
                                        }
                                        mnz mnzVar3 = createBuilder15.b;
                                        str5.getClass();
                                        ((muk) mnzVar3).d = str5;
                                        String str6 = mwyVar.e;
                                        if (!mnzVar3.isMutable()) {
                                            createBuilder15.o();
                                        }
                                        mnz mnzVar4 = createBuilder15.b;
                                        str6.getClass();
                                        ((muk) mnzVar4).e = str6;
                                        String str7 = mwyVar.f;
                                        if (!mnzVar4.isMutable()) {
                                            createBuilder15.o();
                                        }
                                        str7.getClass();
                                        ((muk) createBuilder15.b).f = str7;
                                        muk mukVar = (muk) createBuilder15.m();
                                        if (!createBuilder14.b.isMutable()) {
                                            createBuilder14.o();
                                        }
                                        mul mulVar = (mul) createBuilder14.b;
                                        mukVar.getClass();
                                        mulVar.c = mukVar;
                                        mulVar.b |= 1;
                                    }
                                    if ((mwzVar.b & 2) != 0) {
                                        mwx mwxVar = mwzVar.d;
                                        if (mwxVar == null) {
                                            mwxVar = mwx.a;
                                        }
                                        mns createBuilder16 = muj.a.createBuilder();
                                        if (mwxVar.b.size() > 0) {
                                            for (mww mwwVar : mwxVar.b) {
                                                mns createBuilder17 = mui.a.createBuilder();
                                                String str8 = mwwVar.b;
                                                if (!createBuilder17.b.isMutable()) {
                                                    createBuilder17.o();
                                                }
                                                mnz mnzVar5 = createBuilder17.b;
                                                str8.getClass();
                                                ((mui) mnzVar5).b = str8;
                                                String str9 = mwwVar.c;
                                                if (!mnzVar5.isMutable()) {
                                                    createBuilder17.o();
                                                }
                                                str9.getClass();
                                                ((mui) createBuilder17.b).c = str9;
                                                mui muiVar = (mui) createBuilder17.m();
                                                if (!createBuilder16.b.isMutable()) {
                                                    createBuilder16.o();
                                                }
                                                muj mujVar = (muj) createBuilder16.b;
                                                muiVar.getClass();
                                                moo mooVar4 = mujVar.b;
                                                if (!mooVar4.c()) {
                                                    mujVar.b = mnz.mutableCopy(mooVar4);
                                                }
                                                mujVar.b.add(muiVar);
                                            }
                                        }
                                        if (!createBuilder14.b.isMutable()) {
                                            createBuilder14.o();
                                        }
                                        mul mulVar2 = (mul) createBuilder14.b;
                                        muj mujVar2 = (muj) createBuilder16.m();
                                        mujVar2.getClass();
                                        mulVar2.d = mujVar2;
                                        mulVar2.b |= 2;
                                    }
                                    if (!createBuilder13.b.isMutable()) {
                                        createBuilder13.o();
                                    }
                                    mum mumVar = (mum) createBuilder13.b;
                                    mul mulVar3 = (mul) createBuilder14.m();
                                    mulVar3.getClass();
                                    mumVar.c = mulVar3;
                                    mumVar.b |= 2;
                                }
                                if (!createBuilder12.b.isMutable()) {
                                    createBuilder12.o();
                                }
                                mun munVar = (mun) createBuilder12.b;
                                mum mumVar2 = (mum) createBuilder13.m();
                                mumVar2.getClass();
                                munVar.c = mumVar2;
                                munVar.b |= 1;
                            }
                            if (!createBuilder9.b.isMutable()) {
                                createBuilder9.o();
                            }
                            mtn mtnVar2 = (mtn) createBuilder9.b;
                            mun munVar2 = (mun) createBuilder12.m();
                            munVar2.getClass();
                            mtnVar2.d = munVar2;
                            mtnVar2.b |= 2;
                        }
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        mtq mtqVar5 = (mtq) createBuilder2.b;
                        mtn mtnVar3 = (mtn) createBuilder9.m();
                        mtnVar3.getClass();
                        mtqVar5.d = mtnVar3;
                        mtqVar5.c = 3;
                    }
                } else {
                    mtp mtpVar = mtp.a;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    mtq mtqVar6 = (mtq) createBuilder2.b;
                    mtpVar.getClass();
                    mtqVar6.d = mtpVar;
                    mtqVar6.c = 2;
                }
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                muq muqVar = (muq) createBuilder.b;
                mtq mtqVar7 = (mtq) createBuilder2.m();
                mtqVar7.getClass();
                muqVar.c = mtqVar7;
                muqVar.b |= 1;
            } else {
                throw null;
            }
        }
        if ((mvgVar.b & 2) != 0) {
            mns createBuilder18 = muo.a.createBuilder();
            mxc mxcVar = mvgVar.d;
            if (mxcVar == null) {
                mxcVar = mxc.a;
            }
            String str10 = mxcVar.b;
            if (!createBuilder18.b.isMutable()) {
                createBuilder18.o();
            }
            mnz mnzVar6 = createBuilder18.b;
            str10.getClass();
            ((muo) mnzVar6).b = str10;
            mxc mxcVar2 = mvgVar.d;
            if (mxcVar2 == null) {
                mxcVar2 = mxc.a;
            }
            mmy mmyVar = mxcVar2.c;
            if (!mnzVar6.isMutable()) {
                createBuilder18.o();
            }
            mmyVar.getClass();
            ((muo) createBuilder18.b).c = mmyVar;
            muo muoVar = (muo) createBuilder18.m();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            muq muqVar2 = (muq) createBuilder.b;
            muoVar.getClass();
            muqVar2.d = muoVar;
            muqVar2.b |= 2;
        }
        lzt e2 = lzt.e();
        mns createBuilder19 = mtr.a.createBuilder();
        if (!createBuilder19.b.isMutable()) {
            createBuilder19.o();
        }
        mtr mtrVar = (mtr) createBuilder19.b;
        muq muqVar3 = (muq) createBuilder.m();
        muqVar3.getClass();
        mtrVar.c = muqVar3;
        mtrVar.b = 3;
        mur murVar = mur.a;
        if (!createBuilder19.b.isMutable()) {
            createBuilder19.o();
        }
        Context context2 = kcjVar.a;
        mtr mtrVar2 = (mtr) createBuilder19.b;
        murVar.getClass();
        mtrVar2.e = murVar;
        mtrVar2.d = 5;
        e2.b((mtr) createBuilder19.m(), kcsVar.b(), kcsVar.a(), context2);
    }
}
