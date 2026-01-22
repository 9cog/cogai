package defpackage;

import android.os.Build;
import android.text.TextUtils;
/* compiled from: PG */
/* renamed from: hql  reason: default package */
/* loaded from: classes.dex */
public final class hql {
    public static final lob a = lob.m("com/google/android/libraries/assistant/soda/SodaUtils");

    public static void a(mnu mnuVar, int i, int i2) {
        mns createBuilder = nba.a.createBuilder();
        mns createBuilder2 = nbc.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar = createBuilder2.b;
        nbc nbcVar = (nbc) mnzVar;
        nbcVar.c = 0;
        nbcVar.b |= 1;
        if (!mnzVar.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar2 = createBuilder2.b;
        nbc nbcVar2 = (nbc) mnzVar2;
        nbcVar2.f = 0;
        nbcVar2.b |= 32;
        if (!mnzVar2.isMutable()) {
            createBuilder2.o();
        }
        nbc nbcVar3 = (nbc) createBuilder2.b;
        nbcVar3.d = 2;
        nbcVar3.b |= 2;
        mns createBuilder3 = mxx.a.createBuilder();
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        mnz mnzVar3 = createBuilder3.b;
        mxx mxxVar = (mxx) mnzVar3;
        mxxVar.c = 1;
        mxxVar.b |= 1;
        if (!mnzVar3.isMutable()) {
            createBuilder3.o();
        }
        mnz mnzVar4 = createBuilder3.b;
        mxx mxxVar2 = (mxx) mnzVar4;
        mxxVar2.b |= 4;
        mxxVar2.e = i2;
        if (!mnzVar4.isMutable()) {
            createBuilder3.o();
        }
        mxx mxxVar3 = (mxx) createBuilder3.b;
        mxxVar3.b = 2 | mxxVar3.b;
        mxxVar3.d = i;
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        nbc nbcVar4 = (nbc) createBuilder2.b;
        mxx mxxVar4 = (mxx) createBuilder3.m();
        mxxVar4.getClass();
        nbcVar4.e = mxxVar4;
        nbcVar4.b |= 4;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        nba nbaVar = (nba) createBuilder.b;
        nbc nbcVar5 = (nbc) createBuilder2.m();
        nbcVar5.getClass();
        nbaVar.c = nbcVar5;
        nbaVar.b = 1;
        if (!mnuVar.b.isMutable()) {
            mnuVar.o();
        }
        nbd nbdVar = (nbd) mnuVar.b;
        nba nbaVar2 = (nba) createBuilder.m();
        nbd nbdVar2 = nbd.a;
        nbaVar2.getClass();
        nbdVar.d = nbaVar2;
        nbdVar.b |= 8;
    }

    public static mnu b(String str, String str2, String str3, int i) {
        mnu mnuVar = (mnu) mza.a.createBuilder();
        if (!mnuVar.b.isMutable()) {
            mnuVar.o();
        }
        mza mzaVar = (mza) mnuVar.b;
        str3.getClass();
        mzaVar.b |= 64;
        mzaVar.g = str3;
        mnu mnuVar2 = (mnu) myz.a.createBuilder();
        if (!mnuVar2.b.isMutable()) {
            mnuVar2.o();
        }
        myz myzVar = (myz) mnuVar2.b;
        str.getClass();
        myzVar.b |= 65536;
        myzVar.f = str;
        if (!mnuVar.b.isMutable()) {
            mnuVar.o();
        }
        mza mzaVar2 = (mza) mnuVar.b;
        myz myzVar2 = (myz) mnuVar2.m();
        myzVar2.getClass();
        mzaVar2.e = myzVar2;
        mzaVar2.b |= 4;
        mns createBuilder = myo.a.createBuilder();
        mns createBuilder2 = mxx.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar = createBuilder2.b;
        mxx mxxVar = (mxx) mnzVar;
        mxxVar.c = 1;
        mxxVar.b |= 1;
        if (!mnzVar.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar2 = createBuilder2.b;
        mxx mxxVar2 = (mxx) mnzVar2;
        mxxVar2.b |= 4;
        mxxVar2.e = 1;
        if (!mnzVar2.isMutable()) {
            createBuilder2.o();
        }
        mxx mxxVar3 = (mxx) createBuilder2.b;
        mxxVar3.b |= 2;
        mxxVar3.d = 16000;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        myo myoVar = (myo) createBuilder.b;
        mxx mxxVar4 = (mxx) createBuilder2.m();
        mxxVar4.getClass();
        myoVar.c = mxxVar4;
        myoVar.b |= 1;
        if (!mnuVar.b.isMutable()) {
            mnuVar.o();
        }
        mza mzaVar3 = (mza) mnuVar.b;
        myo myoVar2 = (myo) createBuilder.m();
        myoVar2.getClass();
        mzaVar3.c = myoVar2;
        mzaVar3.b |= 1;
        mxy c = c(1);
        if (!mnuVar.b.isMutable()) {
            mnuVar.o();
        }
        mza mzaVar4 = (mza) mnuVar.b;
        c.getClass();
        mzaVar4.j = c;
        mzaVar4.b |= 512;
        if (str2 != null && !str2.isEmpty()) {
            mnu mnuVar3 = (mnu) mys.a.createBuilder();
            mns createBuilder3 = myr.a.createBuilder();
            if (!createBuilder3.b.isMutable()) {
                createBuilder3.o();
            }
            myr myrVar = (myr) createBuilder3.b;
            myrVar.b = 5;
            myrVar.c = str2;
            mnuVar3.ar(createBuilder3);
            if (!mnuVar.b.isMutable()) {
                mnuVar.o();
            }
            mza mzaVar5 = (mza) mnuVar.b;
            mys mysVar = (mys) mnuVar3.m();
            mysVar.getClass();
            mzaVar5.d = mysVar;
            mzaVar5.b |= 2;
        }
        return mnuVar;
    }

    private static mxy c(int i) {
        try {
            TextUtils.isEmpty("");
        } catch (NoClassDefFoundError unused) {
        }
        mns createBuilder = mxy.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        mxy mxyVar = (mxy) mnzVar;
        mxyVar.c = 0;
        mxyVar.b |= 1;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        mxy mxyVar2 = (mxy) mnzVar2;
        mxyVar2.b |= 64;
        mxyVar2.i = "";
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mxy mxyVar3 = (mxy) createBuilder.b;
        mxyVar3.b |= 16;
        mxyVar3.g = "Android";
        try {
            String str = Build.MODEL;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mxy mxyVar4 = (mxy) createBuilder.b;
            str.getClass();
            mxyVar4.b |= 32;
            mxyVar4.h = str;
        } catch (NoClassDefFoundError unused2) {
        }
        return (mxy) createBuilder.m();
    }
}
