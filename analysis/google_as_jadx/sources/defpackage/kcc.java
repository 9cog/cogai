package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: kcc  reason: default package */
/* loaded from: classes.dex */
public final class kcc implements kay {
    final /* synthetic */ kcj a;
    private final mvi b;
    private final kce c;
    private final kcs d;

    public kcc(kcj kcjVar, mvi mviVar, kce kceVar, kcs kcsVar) {
        this.a = kcjVar;
        this.b = mviVar;
        this.c = kceVar;
        this.d = kcsVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    @Override // defpackage.kay
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        final mvj mvjVar;
        Runnable runnable;
        int i;
        int i2;
        char c;
        mxd mxdVar;
        mwl mwlVar;
        mwv mwvVar;
        mwm mwmVar;
        mxe mxeVar;
        if (this.c.f((kpr) obj)) {
            try {
                mvjVar = (mvj) mnz.parseFrom(mvj.a, (byte[]) ((kpr) obj).b, mnl.a());
            } catch (mor e) {
                Log.e("SurveyTriggerHttpRequest", "Parsing SurveyTriggerResponse failed!", e);
            }
            final kcj kcjVar = this.a;
            kcs kcsVar = this.d;
            if (mvjVar != null) {
                Log.e("SurveyNetworkConnection", "Survey trigger response was null for trigger id: ".concat(String.valueOf(kcjVar.b)));
                kcjVar.a(kbg.FAILED_TO_FETCH_SURVEY);
                return;
            }
            mwn mwnVar = mvjVar.d;
            if (mwnVar == null) {
                mwnVar = mwn.a;
            }
            if (mwnVar.g.size() == 0) {
                kcjVar.a(kbg.NO_AVAILABLE_SURVEY);
                return;
            }
            long j = kcu.a;
            if (kcjVar.f != null) {
                mwn mwnVar2 = mvjVar.d;
                if (mwnVar2 == null) {
                    mwnVar2 = mwn.a;
                }
                mvx mvxVar = mwnVar2.e;
                if (mvxVar == null) {
                    mvxVar = mvx.b;
                }
                mvv mvvVar = mvxVar.d;
                if (mvvVar == null) {
                    mvvVar = mvv.a;
                }
                TimeUnit timeUnit = TimeUnit.SECONDS;
                mnj mnjVar = mvvVar.b;
                if (mnjVar == null) {
                    mnjVar = mnj.a;
                }
                long millis = timeUnit.toMillis(mnjVar.b);
                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                mnj mnjVar2 = mvvVar.b;
                if (mnjVar2 == null) {
                    mnjVar2 = mnj.a;
                }
                final long millis2 = millis + timeUnit2.toMillis(mnjVar2.c);
                Handler handler = kcjVar.e;
                if (millis2 < 100) {
                    runnable = new kcg(kcjVar, mvjVar, 1);
                } else {
                    runnable = new Runnable() { // from class: kcf
                        @Override // java.lang.Runnable
                        public final void run() {
                            new kci(kcj.this, millis2, mvjVar).start();
                        }
                    };
                }
                handler.post(runnable);
                Context context = kcjVar.a;
                TextUtils.isEmpty(kcjVar.c);
                mvi mviVar = this.b;
                kgj kgjVar = kcr.c;
                Context context2 = kcr.b;
                kcr.d();
                mns createBuilder = mus.a.createBuilder();
                if ((mviVar.b & 1) != 0) {
                    mxg mxgVar = mviVar.c;
                    if (mxgVar == null) {
                        mxgVar = mxg.a;
                    }
                    mns createBuilder2 = muw.a.createBuilder();
                    String str = mxgVar.b;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    mnz mnzVar = createBuilder2.b;
                    str.getClass();
                    ((muw) mnzVar).b = str;
                    moo mooVar = mxgVar.c;
                    if (!mnzVar.isMutable()) {
                        createBuilder2.o();
                    }
                    muw muwVar = (muw) createBuilder2.b;
                    moo mooVar2 = muwVar.c;
                    if (!mooVar2.c()) {
                        muwVar.c = mnz.mutableCopy(mooVar2);
                    }
                    mmh.addAll(mooVar, muwVar.c);
                    boolean z = mxgVar.d;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    ((muw) createBuilder2.b).d = z;
                    muw muwVar2 = (muw) createBuilder2.m();
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    mus musVar = (mus) createBuilder.b;
                    muwVar2.getClass();
                    musVar.c = muwVar2;
                    musVar.b |= 1;
                }
                mns createBuilder3 = mut.a.createBuilder();
                String str2 = mvjVar.e;
                if (!createBuilder3.b.isMutable()) {
                    createBuilder3.o();
                }
                mnz mnzVar2 = createBuilder3.b;
                str2.getClass();
                ((mut) mnzVar2).e = str2;
                String str3 = mvjVar.g;
                if (!mnzVar2.isMutable()) {
                    createBuilder3.o();
                }
                str3.getClass();
                ((mut) createBuilder3.b).g = str3;
                if ((mvjVar.b & 1) != 0) {
                    mxc mxcVar = mvjVar.c;
                    if (mxcVar == null) {
                        mxcVar = mxc.a;
                    }
                    mns createBuilder4 = muo.a.createBuilder();
                    String str4 = mxcVar.b;
                    if (!createBuilder4.b.isMutable()) {
                        createBuilder4.o();
                    }
                    mnz mnzVar3 = createBuilder4.b;
                    str4.getClass();
                    ((muo) mnzVar3).b = str4;
                    mmy mmyVar = mxcVar.c;
                    if (!mnzVar3.isMutable()) {
                        createBuilder4.o();
                    }
                    mmyVar.getClass();
                    ((muo) createBuilder4.b).c = mmyVar;
                    if (!createBuilder3.b.isMutable()) {
                        createBuilder3.o();
                    }
                    mut mutVar = (mut) createBuilder3.b;
                    muo muoVar = (muo) createBuilder4.m();
                    muoVar.getClass();
                    mutVar.c = muoVar;
                    mutVar.b |= 1;
                }
                if ((mvjVar.b & 2) != 0) {
                    mwn mwnVar3 = mvjVar.d;
                    if (mwnVar3 == null) {
                        mwnVar3 = mwn.a;
                    }
                    mns createBuilder5 = muc.a.createBuilder();
                    if ((mwnVar3.b & 1) != 0) {
                        mwj mwjVar = mwnVar3.c;
                        if (mwjVar == null) {
                            mwjVar = mwj.a;
                        }
                        mns createBuilder6 = mts.a.createBuilder();
                        boolean z2 = mwjVar.b;
                        if (!createBuilder6.b.isMutable()) {
                            createBuilder6.o();
                        }
                        mnz mnzVar4 = createBuilder6.b;
                        ((mts) mnzVar4).b = z2;
                        String str5 = mwjVar.c;
                        if (!mnzVar4.isMutable()) {
                            createBuilder6.o();
                        }
                        str5.getClass();
                        ((mts) createBuilder6.b).c = str5;
                        if (!createBuilder5.b.isMutable()) {
                            createBuilder5.o();
                        }
                        muc mucVar = (muc) createBuilder5.b;
                        mts mtsVar = (mts) createBuilder6.m();
                        mtsVar.getClass();
                        mucVar.c = mtsVar;
                        mucVar.b |= 1;
                    }
                    if ((mwnVar3.b & 2) != 0) {
                        mvt mvtVar = mwnVar3.d;
                        if (mvtVar == null) {
                            mvtVar = mvt.b;
                        }
                        mns createBuilder7 = mtd.a.createBuilder();
                        String str6 = mvtVar.c;
                        if (!createBuilder7.b.isMutable()) {
                            createBuilder7.o();
                        }
                        mnz mnzVar5 = createBuilder7.b;
                        str6.getClass();
                        ((mtd) mnzVar5).b = str6;
                        String str7 = mvtVar.d;
                        if (!mnzVar5.isMutable()) {
                            createBuilder7.o();
                        }
                        mnz mnzVar6 = createBuilder7.b;
                        str7.getClass();
                        ((mtd) mnzVar6).c = str7;
                        String str8 = mvtVar.e;
                        if (!mnzVar6.isMutable()) {
                            createBuilder7.o();
                        }
                        str8.getClass();
                        ((mtd) createBuilder7.b).d = str8;
                        kgj kgjVar2 = kcr.c;
                        Context context3 = kcr.b;
                        kcr.d();
                        if (mvtVar.f.size() > 0) {
                            mof<Integer> mofVar = mvtVar.f;
                            if (!createBuilder7.b.isMutable()) {
                                createBuilder7.o();
                            }
                            mtd mtdVar = (mtd) createBuilder7.b;
                            mof mofVar2 = mtdVar.e;
                            if (!mofVar2.c()) {
                                mtdVar.e = mnz.mutableCopy(mofVar2);
                            }
                            for (Integer num : mofVar) {
                                mtdVar.e.g(num.intValue());
                            }
                        }
                        if (!createBuilder5.b.isMutable()) {
                            createBuilder5.o();
                        }
                        muc mucVar2 = (muc) createBuilder5.b;
                        mtd mtdVar2 = (mtd) createBuilder7.m();
                        mtdVar2.getClass();
                        mucVar2.d = mtdVar2;
                        mucVar2.b |= 2;
                    }
                    if ((mwnVar3.b & 4) != 0) {
                        mvx mvxVar2 = mwnVar3.e;
                        if (mvxVar2 == null) {
                            mvxVar2 = mvx.b;
                        }
                        mns createBuilder8 = mtf.a.createBuilder();
                        int i3 = mvxVar2.e;
                        if (!createBuilder8.b.isMutable()) {
                            createBuilder8.o();
                        }
                        ((mtf) createBuilder8.b).d = i3;
                        if ((mvxVar2.c & 1) != 0) {
                            mvv mvvVar2 = mvxVar2.d;
                            if (mvvVar2 == null) {
                                mvvVar2 = mvv.a;
                            }
                            mns createBuilder9 = mte.a.createBuilder();
                            mnj mnjVar3 = mvvVar2.b;
                            if (mnjVar3 == null) {
                                mnjVar3 = mnj.a;
                            }
                            if (!createBuilder9.b.isMutable()) {
                                createBuilder9.o();
                            }
                            mnz mnzVar7 = createBuilder9.b;
                            mte mteVar = (mte) mnzVar7;
                            mnjVar3.getClass();
                            mteVar.c = mnjVar3;
                            mteVar.b |= 1;
                            mnj mnjVar4 = mvvVar2.c;
                            if (mnjVar4 == null) {
                                mnjVar4 = mnj.a;
                            }
                            if (!mnzVar7.isMutable()) {
                                createBuilder9.o();
                            }
                            mte mteVar2 = (mte) createBuilder9.b;
                            mnjVar4.getClass();
                            mteVar2.d = mnjVar4;
                            mteVar2.b |= 2;
                            if (!createBuilder8.b.isMutable()) {
                                createBuilder8.o();
                            }
                            mtf mtfVar = (mtf) createBuilder8.b;
                            mte mteVar3 = (mte) createBuilder9.m();
                            mteVar3.getClass();
                            mtfVar.c = mteVar3;
                            mtfVar.b |= 1;
                        }
                        kgj kgjVar3 = kcr.c;
                        Context context4 = kcr.b;
                        kcr.d();
                        if (mvxVar2.f.size() > 0) {
                            mof<Integer> mofVar3 = mvxVar2.f;
                            if (!createBuilder8.b.isMutable()) {
                                createBuilder8.o();
                            }
                            mtf mtfVar2 = (mtf) createBuilder8.b;
                            mof mofVar4 = mtfVar2.e;
                            if (!mofVar4.c()) {
                                mtfVar2.e = mnz.mutableCopy(mofVar4);
                            }
                            for (Integer num2 : mofVar3) {
                                mtfVar2.e.g(num2.intValue());
                            }
                        }
                        if (!createBuilder5.b.isMutable()) {
                            createBuilder5.o();
                        }
                        muc mucVar3 = (muc) createBuilder5.b;
                        mtf mtfVar3 = (mtf) createBuilder8.m();
                        mtfVar3.getClass();
                        mucVar3.e = mtfVar3;
                        mucVar3.b |= 4;
                    }
                    if ((mwnVar3.b & 8) != 0) {
                        mwo mwoVar = mwnVar3.f;
                        if (mwoVar == null) {
                            mwoVar = mwo.a;
                        }
                        mns createBuilder10 = mud.a.createBuilder();
                        boolean z3 = mwoVar.b;
                        if (!createBuilder10.b.isMutable()) {
                            createBuilder10.o();
                        }
                        mnz mnzVar8 = createBuilder10.b;
                        ((mud) mnzVar8).b = z3;
                        boolean z4 = mwoVar.c;
                        if (!mnzVar8.isMutable()) {
                            createBuilder10.o();
                        }
                        ((mud) createBuilder10.b).c = z4;
                        if (!createBuilder5.b.isMutable()) {
                            createBuilder5.o();
                        }
                        muc mucVar4 = (muc) createBuilder5.b;
                        mud mudVar = (mud) createBuilder10.m();
                        mudVar.getClass();
                        mucVar4.f = mudVar;
                        mucVar4.b |= 8;
                    }
                    if (mwnVar3.g.size() > 0) {
                        for (mwt mwtVar : mwnVar3.g) {
                            mns createBuilder11 = mug.a.createBuilder();
                            int i4 = mwtVar.e;
                            if (!createBuilder11.b.isMutable()) {
                                createBuilder11.o();
                            }
                            mnz mnzVar9 = createBuilder11.b;
                            ((mug) mnzVar9).d = i4;
                            String str9 = mwtVar.f;
                            if (!mnzVar9.isMutable()) {
                                createBuilder11.o();
                            }
                            mnz mnzVar10 = createBuilder11.b;
                            str9.getClass();
                            ((mug) mnzVar10).e = str9;
                            String str10 = mwtVar.g;
                            if (!mnzVar10.isMutable()) {
                                createBuilder11.o();
                            }
                            mnz mnzVar11 = createBuilder11.b;
                            str10.getClass();
                            ((mug) mnzVar11).f = str10;
                            int i5 = mwtVar.i;
                            if (!mnzVar11.isMutable()) {
                                createBuilder11.o();
                            }
                            mnz mnzVar12 = createBuilder11.b;
                            ((mug) mnzVar12).h = i5;
                            boolean z5 = mwtVar.j;
                            if (!mnzVar12.isMutable()) {
                                createBuilder11.o();
                            }
                            ((mug) createBuilder11.b).i = z5;
                            if (mwtVar.h.size() > 0) {
                                for (mxf mxfVar : mwtVar.h) {
                                    mns createBuilder12 = muv.a.createBuilder();
                                    String str11 = mxfVar.d;
                                    if (!createBuilder12.b.isMutable()) {
                                        createBuilder12.o();
                                    }
                                    str11.getClass();
                                    ((muv) createBuilder12.b).d = str11;
                                    if (mxfVar.b == 2) {
                                        mns createBuilder13 = muu.a.createBuilder();
                                        if (mxfVar.b == 2) {
                                            mxeVar = (mxe) mxfVar.c;
                                        } else {
                                            mxeVar = mxe.a;
                                        }
                                        int i6 = mxeVar.b;
                                        if (!createBuilder13.b.isMutable()) {
                                            createBuilder13.o();
                                        }
                                        ((muu) createBuilder13.b).b = i6;
                                        if (!createBuilder12.b.isMutable()) {
                                            createBuilder12.o();
                                        }
                                        muv muvVar = (muv) createBuilder12.b;
                                        muu muuVar = (muu) createBuilder13.m();
                                        muuVar.getClass();
                                        muvVar.c = muuVar;
                                        muvVar.b = 2;
                                    }
                                    if (!createBuilder11.b.isMutable()) {
                                        createBuilder11.o();
                                    }
                                    mug mugVar = (mug) createBuilder11.b;
                                    muv muvVar2 = (muv) createBuilder12.m();
                                    muvVar2.getClass();
                                    moo mooVar3 = mugVar.g;
                                    if (!mooVar3.c()) {
                                        mugVar.g = mnz.mutableCopy(mooVar3);
                                    }
                                    mugVar.g.add(muvVar2);
                                }
                            }
                            int i7 = mwtVar.c;
                            int i8 = i7 != 0 ? i7 != 4 ? i7 != 5 ? i7 != 6 ? i7 != 7 ? 0 : 4 : 3 : 2 : 1 : 5;
                            int i9 = i8 - 1;
                            if (i8 != 0) {
                                if (i9 == 0) {
                                    if (i7 == 4) {
                                        mxdVar = (mxd) mwtVar.d;
                                    } else {
                                        mxdVar = mxd.a;
                                    }
                                    mns createBuilder14 = mup.a.createBuilder();
                                    int i10 = mxdVar.d;
                                    if (!createBuilder14.b.isMutable()) {
                                        createBuilder14.o();
                                    }
                                    ((mup) createBuilder14.b).d = i10;
                                    if ((mxdVar.b & 1) != 0) {
                                        mvl mvlVar = mxdVar.c;
                                        if (mvlVar == null) {
                                            mvlVar = mvl.a;
                                        }
                                        msx e2 = kgj.e(mvlVar);
                                        if (!createBuilder14.b.isMutable()) {
                                            createBuilder14.o();
                                        }
                                        mup mupVar = (mup) createBuilder14.b;
                                        e2.getClass();
                                        mupVar.c = e2;
                                        mupVar.b |= 1;
                                    }
                                    if (!createBuilder11.b.isMutable()) {
                                        createBuilder11.o();
                                    }
                                    mug mugVar2 = (mug) createBuilder11.b;
                                    mup mupVar2 = (mup) createBuilder14.m();
                                    mupVar2.getClass();
                                    mugVar2.c = mupVar2;
                                    mugVar2.b = 4;
                                } else if (i9 == 1) {
                                    if (i7 == 5) {
                                        mwlVar = (mwl) mwtVar.d;
                                    } else {
                                        mwlVar = mwl.a;
                                    }
                                    mns createBuilder15 = mua.a.createBuilder();
                                    if ((mwlVar.b & 1) != 0) {
                                        mvl mvlVar2 = mwlVar.c;
                                        if (mvlVar2 == null) {
                                            mvlVar2 = mvl.a;
                                        }
                                        msx e3 = kgj.e(mvlVar2);
                                        if (!createBuilder15.b.isMutable()) {
                                            createBuilder15.o();
                                        }
                                        mua muaVar = (mua) createBuilder15.b;
                                        e3.getClass();
                                        muaVar.c = e3;
                                        muaVar.b |= 1;
                                    }
                                    if (!createBuilder11.b.isMutable()) {
                                        createBuilder11.o();
                                    }
                                    mug mugVar3 = (mug) createBuilder11.b;
                                    mua muaVar2 = (mua) createBuilder15.m();
                                    muaVar2.getClass();
                                    mugVar3.c = muaVar2;
                                    mugVar3.b = 5;
                                } else if (i9 == 2) {
                                    if (i7 == 6) {
                                        mwvVar = (mwv) mwtVar.d;
                                    } else {
                                        mwvVar = mwv.a;
                                    }
                                    mns createBuilder16 = muh.a.createBuilder();
                                    int i11 = mwvVar.b;
                                    if (!createBuilder16.b.isMutable()) {
                                        createBuilder16.o();
                                    }
                                    mnz mnzVar13 = createBuilder16.b;
                                    ((muh) mnzVar13).b = i11;
                                    int i12 = mwvVar.c;
                                    if (!mnzVar13.isMutable()) {
                                        createBuilder16.o();
                                    }
                                    mnz mnzVar14 = createBuilder16.b;
                                    ((muh) mnzVar14).c = i12;
                                    String str12 = mwvVar.e;
                                    if (!mnzVar14.isMutable()) {
                                        createBuilder16.o();
                                    }
                                    mnz mnzVar15 = createBuilder16.b;
                                    str12.getClass();
                                    ((muh) mnzVar15).e = str12;
                                    String str13 = mwvVar.f;
                                    if (!mnzVar15.isMutable()) {
                                        createBuilder16.o();
                                    }
                                    str13.getClass();
                                    ((muh) createBuilder16.b).f = str13;
                                    if (mwvVar.d.size() > 0) {
                                        mof mofVar5 = mwvVar.d;
                                        if (!createBuilder16.b.isMutable()) {
                                            createBuilder16.o();
                                        }
                                        muh muhVar = (muh) createBuilder16.b;
                                        mof mofVar6 = muhVar.d;
                                        if (!mofVar6.c()) {
                                            muhVar.d = mnz.mutableCopy(mofVar6);
                                        }
                                        mmh.addAll(mofVar5, muhVar.d);
                                    }
                                    if (!createBuilder11.b.isMutable()) {
                                        createBuilder11.o();
                                    }
                                    mug mugVar4 = (mug) createBuilder11.b;
                                    muh muhVar2 = (muh) createBuilder16.m();
                                    muhVar2.getClass();
                                    mugVar4.c = muhVar2;
                                    mugVar4.b = 6;
                                } else if (i9 == 3) {
                                    if (i7 == 7) {
                                        mwmVar = (mwm) mwtVar.d;
                                    } else {
                                        mwmVar = mwm.a;
                                    }
                                    mns createBuilder17 = mub.a.createBuilder();
                                    String str14 = mwmVar.b;
                                    if (!createBuilder17.b.isMutable()) {
                                        createBuilder17.o();
                                    }
                                    mnz mnzVar16 = createBuilder17.b;
                                    str14.getClass();
                                    ((mub) mnzVar16).b = str14;
                                    String str15 = mwmVar.c;
                                    if (!mnzVar16.isMutable()) {
                                        createBuilder17.o();
                                    }
                                    str15.getClass();
                                    ((mub) createBuilder17.b).c = str15;
                                    if (!createBuilder11.b.isMutable()) {
                                        createBuilder11.o();
                                    }
                                    mug mugVar5 = (mug) createBuilder11.b;
                                    mub mubVar = (mub) createBuilder17.m();
                                    mubVar.getClass();
                                    mugVar5.c = mubVar;
                                    mugVar5.b = 7;
                                }
                                if (!createBuilder5.b.isMutable()) {
                                    createBuilder5.o();
                                }
                                muc mucVar5 = (muc) createBuilder5.b;
                                mug mugVar6 = (mug) createBuilder11.m();
                                mugVar6.getClass();
                                moo mooVar4 = mucVar5.g;
                                if (!mooVar4.c()) {
                                    mucVar5.g = mnz.mutableCopy(mooVar4);
                                }
                                mucVar5.g.add(mugVar6);
                            } else {
                                throw null;
                            }
                        }
                    }
                    i = 6;
                    i2 = 5;
                    if (mwnVar3.h.size() > 0) {
                        for (Integer num3 : mwnVar3.h) {
                            int intValue = num3.intValue();
                            if (!createBuilder5.b.isMutable()) {
                                createBuilder5.o();
                            }
                            muc mucVar6 = (muc) createBuilder5.b;
                            mof mofVar7 = mucVar6.h;
                            if (!mofVar7.c()) {
                                mucVar6.h = mnz.mutableCopy(mofVar7);
                            }
                            mucVar6.h.g(intValue);
                        }
                    }
                    if (!createBuilder3.b.isMutable()) {
                        createBuilder3.o();
                    }
                    mut mutVar2 = (mut) createBuilder3.b;
                    muc mucVar7 = (muc) createBuilder5.m();
                    mucVar7.getClass();
                    mutVar2.d = mucVar7;
                    mutVar2.b |= 2;
                } else {
                    i = 6;
                    i2 = 5;
                }
                if (mvjVar.f.size() > 0) {
                    for (String str16 : mvjVar.f) {
                        switch (str16.hashCode()) {
                            case -2076636191:
                                if (str16.equals("FAILED_TO_FETCH_SURVEY")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -2056938406:
                                if (str16.equals("UNSUPPORTED_CRONET_ENGINE")) {
                                    c = 4;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -1938530698:
                                if (str16.equals("BACKEND_TIMEOUT")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1577734254:
                                if (str16.equals("NO_AVAILABLE_SURVEY")) {
                                    c = 2;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2076341913:
                                if (str16.equals("TRIGGER_ID_NOT_SET")) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        int i13 = c != 0 ? c != 1 ? c != 2 ? c != 3 ? c != 4 ? 2 : 7 : i : i2 : 4 : 3;
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        mut mutVar3 = (mut) createBuilder3.b;
                        mof mofVar8 = mutVar3.f;
                        if (!mofVar8.c()) {
                            mutVar3.f = mnz.mutableCopy(mofVar8);
                        }
                        mutVar3.f.g(i13 - 2);
                    }
                }
                lzt e4 = lzt.e();
                mns createBuilder18 = mtr.a.createBuilder();
                if (!createBuilder18.b.isMutable()) {
                    createBuilder18.o();
                }
                mtr mtrVar = (mtr) createBuilder18.b;
                mus musVar2 = (mus) createBuilder.m();
                musVar2.getClass();
                mtrVar.c = musVar2;
                mtrVar.b = 2;
                if (!createBuilder18.b.isMutable()) {
                    createBuilder18.o();
                }
                mtr mtrVar2 = (mtr) createBuilder18.b;
                mut mutVar4 = (mut) createBuilder3.m();
                mutVar4.getClass();
                mtrVar2.e = mutVar4;
                mtrVar2.d = 4;
                e4.b((mtr) createBuilder18.m(), kcsVar.b(), kcsVar.a(), context);
                return;
            }
            Log.w("SurveyNetworkConnection", "RequestSurveyCallback was null for trigger request.");
            return;
        }
        mvjVar = null;
        final kcj kcjVar2 = this.a;
        kcs kcsVar2 = this.d;
        if (mvjVar != null) {
        }
    }
}
