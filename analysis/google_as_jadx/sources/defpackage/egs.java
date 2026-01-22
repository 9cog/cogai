package defpackage;

import android.util.StatsEvent;
import android.util.StatsLog;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: egs  reason: default package */
/* loaded from: classes.dex */
public final class egs implements egr {
    private static final lph a = fmc.a;
    private final hdy b;

    public egs(hdy hdyVar) {
        this.b = hdyVar;
    }

    private final boolean S() {
        if (!((egu) this.b.f()).a) {
            ((lpe) ((lpe) ((lpe) a.h()).g(15, TimeUnit.MINUTES)).j("com/google/android/apps/miphone/aiai/common/logging/IntelligenceStatsLoggerImpl", "isEnabled", 55, "IntelligenceStatsLoggerImpl.java")).s("Westworld/Statsd logging disabled.");
            return false;
        }
        return true;
    }

    @Override // defpackage.egr
    public final void A(bgx bgxVar) {
        if (S()) {
            int L = mic.L(bgxVar.c);
            if (L == 0) {
                L = 1;
            }
            doz.s(200052, L - 1, bgxVar.d);
        }
    }

    @Override // defpackage.egr
    public final void B(bhb bhbVar) {
        if (!S()) {
            return;
        }
        doz.u(200031, bhbVar.c, bhbVar.d, bhbVar.e, bhbVar.f, bhbVar.g, bhbVar.h);
    }

    @Override // defpackage.egr
    public final void C(bhc bhcVar) {
        if (!S()) {
            return;
        }
        String str = bhcVar.c;
        String str2 = bhcVar.d;
        long j = bhcVar.e;
        long j2 = bhcVar.f;
        long j3 = bhcVar.g;
        int i = bhcVar.h;
        long j4 = bhcVar.i;
        long j5 = bhcVar.j;
        int i2 = bhcVar.k;
        StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
        newBuilder.setAtomId(200027);
        newBuilder.writeString(str);
        newBuilder.writeString(str2);
        newBuilder.writeLong(j);
        newBuilder.writeLong(j2);
        newBuilder.writeLong(j3);
        newBuilder.writeInt(i);
        newBuilder.writeLong(j4);
        newBuilder.writeLong(j5);
        newBuilder.writeInt(i2);
        newBuilder.usePooledBuffer();
        StatsLog.write(newBuilder.build());
    }

    @Override // defpackage.egr
    public final void D(bhd bhdVar) {
        if (!S()) {
            return;
        }
        String str = bhdVar.c;
        String str2 = bhdVar.d;
        long j = bhdVar.e;
        long j2 = bhdVar.f;
        long j3 = bhdVar.g;
        int i = bhdVar.h;
        int i2 = bhdVar.i;
        int i3 = bhdVar.j;
        int i4 = bhdVar.k;
        StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
        newBuilder.setAtomId(200030);
        newBuilder.writeString(str);
        newBuilder.writeString(str2);
        newBuilder.writeLong(j);
        newBuilder.writeLong(j2);
        newBuilder.writeLong(j3);
        newBuilder.writeInt(i);
        newBuilder.writeInt(i2);
        newBuilder.writeInt(i3);
        newBuilder.writeInt(i4);
        newBuilder.usePooledBuffer();
        StatsLog.write(newBuilder.build());
    }

    @Override // defpackage.egr
    public final void E(bhe bheVar) {
        if (!S()) {
            return;
        }
        doz.u(200025, bheVar.c, bheVar.d, bheVar.e, bheVar.f, bheVar.g, bheVar.h);
    }

    @Override // defpackage.egr
    public final void F(bhf bhfVar) {
        if (!S()) {
            return;
        }
        doz.u(200028, bhfVar.c, bhfVar.d, bhfVar.e, bhfVar.f, bhfVar.g, bhfVar.h);
    }

    @Override // defpackage.egr
    public final void G(bhg bhgVar) {
        if (!S()) {
            return;
        }
        doz.u(200026, bhgVar.c, bhgVar.d, bhgVar.e, bhgVar.f, bhgVar.g, bhgVar.h);
    }

    @Override // defpackage.egr
    public final void H(bhh bhhVar) {
        if (!S()) {
            return;
        }
        doz.u(200029, bhhVar.c, bhhVar.d, bhhVar.e, bhhVar.f, bhhVar.g, bhhVar.h);
    }

    @Override // defpackage.egr
    public final void I(bhi bhiVar) {
        if (S()) {
            String str = bhiVar.c;
            String str2 = bhiVar.d;
            long j = bhiVar.e;
            long j2 = bhiVar.f;
            long j3 = bhiVar.g;
            mst b = mst.b(bhiVar.h);
            if (b == null) {
                b = mst.STREAM_STATUS_UNKNOWN;
            }
            doz.u(200032, str, str2, j, j2, j3, b.f);
        }
    }

    @Override // defpackage.egr
    public final void J(bhj bhjVar) {
        if (!S()) {
            return;
        }
        String str = bhjVar.c;
        String str2 = bhjVar.d;
        long j = bhjVar.e;
        long j2 = bhjVar.f;
        StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
        newBuilder.setAtomId(200017);
        newBuilder.writeString(str);
        newBuilder.writeString(str2);
        newBuilder.writeLong(j);
        newBuilder.writeLong(j2);
        newBuilder.usePooledBuffer();
        StatsLog.write(newBuilder.build());
    }

    @Override // defpackage.egr
    public final void K(bhk bhkVar) {
        if (!S()) {
            return;
        }
        doz.v(200022, bhkVar.c, bhkVar.d, bhkVar.e, bhkVar.f, bhkVar.g, bhkVar.h);
    }

    @Override // defpackage.egr
    public final void L(bhl bhlVar) {
        if (!S()) {
            return;
        }
        doz.v(200023, bhlVar.c, bhlVar.d, bhlVar.e, bhlVar.f, bhlVar.g, bhlVar.h);
    }

    @Override // defpackage.egr
    public final void M(bhm bhmVar) {
        if (!S()) {
            return;
        }
        String str = bhmVar.c;
        String str2 = bhmVar.d;
        long j = bhmVar.e;
        long j2 = bhmVar.f;
        long j3 = bhmVar.g;
        long j4 = bhmVar.h;
        long j5 = bhmVar.i;
        StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
        newBuilder.setAtomId(200024);
        newBuilder.writeString(str);
        newBuilder.writeString(str2);
        newBuilder.writeLong(j);
        newBuilder.writeLong(j2);
        newBuilder.writeLong(j3);
        newBuilder.writeLong(j4);
        newBuilder.writeLong(j5);
        newBuilder.usePooledBuffer();
        StatsLog.write(newBuilder.build());
    }

    @Override // defpackage.egr
    public final void N(bhn bhnVar) {
        if (S()) {
            String str = bhnVar.c;
            String str2 = bhnVar.d;
            long j = bhnVar.e;
            long j2 = bhnVar.f;
            long j3 = bhnVar.g;
            mss b = mss.b(bhnVar.h);
            if (b == null) {
                b = mss.STATE_UNKNOWN;
            }
            msq b2 = msq.b(bhnVar.i);
            if (b2 == null) {
                b2 = msq.FAILURE_CODE_UNKNOWN;
            }
            int i = b.k;
            StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
            newBuilder.setAtomId(200019);
            newBuilder.writeString(str);
            newBuilder.writeString(str2);
            newBuilder.writeLong(j);
            newBuilder.writeLong(j2);
            newBuilder.writeLong(j3);
            newBuilder.writeInt(i);
            newBuilder.writeInt(b2.x);
            newBuilder.usePooledBuffer();
            StatsLog.write(newBuilder.build());
        }
    }

    @Override // defpackage.egr
    public final void O(bho bhoVar) {
        if (S()) {
            String str = bhoVar.c;
            String str2 = bhoVar.d;
            long j = bhoVar.e;
            long j2 = bhoVar.f;
            long j3 = bhoVar.g;
            mss b = mss.b(bhoVar.h);
            if (b == null) {
                b = mss.STATE_UNKNOWN;
            }
            doz.u(200020, str, str2, j, j2, j3, b.k);
        }
    }

    @Override // defpackage.egr
    public final void P(bhp bhpVar) {
        if (S()) {
            String str = bhpVar.c;
            String str2 = bhpVar.d;
            long j = bhpVar.e;
            long j2 = bhpVar.f;
            long j3 = bhpVar.g;
            mss b = mss.b(bhpVar.h);
            if (b == null) {
                b = mss.STATE_UNKNOWN;
            }
            long j4 = bhpVar.i;
            StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
            newBuilder.setAtomId(200021);
            newBuilder.writeString(str);
            newBuilder.writeString(str2);
            newBuilder.writeLong(j);
            newBuilder.writeLong(j2);
            newBuilder.writeLong(j3);
            newBuilder.writeInt(b.k);
            newBuilder.writeLong(j4);
            newBuilder.usePooledBuffer();
            StatsLog.write(newBuilder.build());
        }
    }

    @Override // defpackage.egr
    public final void Q(bhq bhqVar) {
        if (!S()) {
            return;
        }
        String str = bhqVar.c;
        String str2 = bhqVar.d;
        long j = bhqVar.e;
        long j2 = bhqVar.f;
        long j3 = bhqVar.g;
        StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
        newBuilder.setAtomId(200018);
        newBuilder.writeString(str);
        newBuilder.writeString(str2);
        newBuilder.writeLong(j);
        newBuilder.writeLong(j2);
        newBuilder.writeLong(j3);
        newBuilder.usePooledBuffer();
        StatsLog.write(newBuilder.build());
    }

    @Override // defpackage.egr
    public final void R(bhs bhsVar) {
        if (S()) {
            int C = a.C(bhsVar.c);
            int i = 1;
            if (C == 0) {
                C = 1;
            }
            myf b = myf.b(bhsVar.d);
            if (b == null) {
                b = myf.ERRORTYPE_UNKNOWN;
            }
            int B = a.B(bhsVar.e);
            if (B != 0) {
                i = B;
            }
            int i2 = b.n;
            String str = bhsVar.f;
            String str2 = bhsVar.g;
            int i3 = bhsVar.h;
            int i4 = bhsVar.i;
            int i5 = bhsVar.j;
            int i6 = bhsVar.k;
            int i7 = bhsVar.l;
            int i8 = bhsVar.m;
            int i9 = bhsVar.n;
            int i10 = bhsVar.o;
            int i11 = bhsVar.p;
            StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
            newBuilder.setAtomId(200083);
            newBuilder.writeInt(C - 1);
            newBuilder.writeInt(i2);
            newBuilder.writeInt(i - 1);
            newBuilder.writeString(str);
            newBuilder.writeString(str2);
            newBuilder.writeInt(i3);
            newBuilder.writeInt(i4);
            newBuilder.writeInt(i5);
            newBuilder.writeInt(i6);
            newBuilder.writeInt(i7);
            newBuilder.writeInt(i8);
            newBuilder.writeInt(i9);
            newBuilder.writeInt(i10);
            newBuilder.writeInt(i11);
            newBuilder.usePooledBuffer();
            StatsLog.write(newBuilder.build());
        }
    }

    @Override // defpackage.egr
    public final void a(bht bhtVar) {
        if (S()) {
            bhz bhzVar = bhtVar.c;
            if (bhzVar == null) {
                bhzVar = bhz.a;
            }
            byte[] byteArray = bhzVar.toByteArray();
            StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
            newBuilder.setAtomId(200092);
            newBuilder.writeByteArray(byteArray);
            newBuilder.usePooledBuffer();
            StatsLog.write(newBuilder.build());
        }
    }

    @Override // defpackage.egr
    public final void b(bgh bghVar) {
        if (S()) {
            int B = a.B(bghVar.c);
            int i = 1;
            if (B == 0) {
                B = 1;
            }
            int i2 = bghVar.d;
            int i3 = bghVar.e;
            int i4 = bghVar.f;
            float f = bghVar.g;
            int A = a.A(bghVar.h);
            if (A != 0) {
                i = A;
            }
            bgg b = bgg.b(bghVar.i);
            if (b == null) {
                b = bgg.UNKNOWN;
            }
            bgf b2 = bgf.b(bghVar.j);
            if (b2 == null) {
                b2 = bgf.UNKNOWN_SOURCE;
            }
            bgc b3 = bgc.b(bghVar.k);
            if (b3 == null) {
                b3 = bgc.UNKNOWN_CONTAINER;
            }
            int i5 = bghVar.l;
            int i6 = bghVar.m;
            bge b4 = bge.b(bghVar.n);
            if (b4 == null) {
                b4 = bge.UNKNOWN_PROMOTER_STATE;
            }
            int i7 = b3.s;
            int i8 = b2.m;
            int i9 = b.e;
            boolean z = bghVar.o;
            int i10 = bghVar.p;
            StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
            newBuilder.setAtomId(200015);
            newBuilder.writeInt(B - 1);
            newBuilder.writeInt(i2);
            newBuilder.writeInt(i3);
            newBuilder.writeInt(i4);
            newBuilder.writeFloat(f);
            newBuilder.writeInt(i - 1);
            newBuilder.writeInt(i9);
            newBuilder.writeInt(i8);
            newBuilder.writeInt(i7);
            newBuilder.writeInt(i5);
            newBuilder.writeInt(i6);
            newBuilder.writeInt(b4.e);
            newBuilder.writeBoolean(z);
            newBuilder.writeInt(i10);
            newBuilder.usePooledBuffer();
            StatsLog.write(newBuilder.build());
        }
    }

    @Override // defpackage.egr
    public final void c(bgi bgiVar) {
        if (S()) {
            int i = bgiVar.c;
            boolean z = bgiVar.d;
            int A = dor.A(bgiVar.e);
            if (A == 0) {
                A = 1;
            }
            bhr bhrVar = bgiVar.f;
            if (bhrVar == null) {
                bhrVar = bhr.a;
            }
            byte[] byteArray = bhrVar.toByteArray();
            bhr bhrVar2 = bgiVar.g;
            if (bhrVar2 == null) {
                bhrVar2 = bhr.a;
            }
            byte[] byteArray2 = bhrVar2.toByteArray();
            bhr bhrVar3 = bgiVar.h;
            if (bhrVar3 == null) {
                bhrVar3 = bhr.a;
            }
            byte[] byteArray3 = bhrVar3.toByteArray();
            bhr bhrVar4 = bgiVar.i;
            if (bhrVar4 == null) {
                bhrVar4 = bhr.a;
            }
            byte[] byteArray4 = bhrVar4.toByteArray();
            int i2 = bgiVar.j;
            int i3 = bgiVar.k;
            int A2 = dor.A(bgiVar.l);
            if (A2 == 0) {
                A2 = 1;
            }
            int A3 = dor.A(bgiVar.m);
            if (A3 == 0) {
                A3 = 1;
            }
            int g = gkb.g(bgiVar.n);
            if (g == 0) {
                g = 1;
            }
            int i4 = bgiVar.o;
            int i5 = bgiVar.p;
            int i6 = bgiVar.q;
            StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
            newBuilder.setAtomId(200065);
            newBuilder.writeInt(i);
            newBuilder.writeBoolean(z);
            newBuilder.writeInt(A - 1);
            newBuilder.writeByteArray(byteArray);
            newBuilder.writeByteArray(byteArray2);
            newBuilder.writeByteArray(byteArray3);
            newBuilder.writeByteArray(byteArray4);
            newBuilder.writeInt(i2);
            newBuilder.writeInt(i3);
            newBuilder.writeInt(A2 - 1);
            newBuilder.writeInt(A3 - 1);
            newBuilder.writeInt(g - 1);
            newBuilder.writeInt(i4);
            newBuilder.addBooleanAnnotation((byte) 1, true);
            newBuilder.writeInt(i5);
            newBuilder.writeInt(i6);
            newBuilder.addBooleanAnnotation((byte) 1, true);
            newBuilder.usePooledBuffer();
            StatsLog.write(newBuilder.build());
        }
    }

    @Override // defpackage.egr
    public final void d(bgj bgjVar) {
        if (!S()) {
            return;
        }
        int i = bgjVar.c;
        int i2 = bgjVar.d;
        int i3 = bgjVar.e;
        int i4 = bgjVar.f;
        int i5 = bgjVar.g;
        int i6 = bgjVar.h;
        long j = bgjVar.i;
        int i7 = bgjVar.j;
        int i8 = bgjVar.k;
        int i9 = bgjVar.l;
        float f = bgjVar.m;
        float f2 = bgjVar.n;
        int i10 = bgjVar.o;
        boolean z = bgjVar.p;
        float f3 = bgjVar.q;
        float f4 = bgjVar.r;
        float f5 = bgjVar.s;
        float f6 = bgjVar.t;
        int i11 = bgjVar.u;
        int i12 = bgjVar.v;
        int i13 = bgjVar.w;
        boolean z2 = bgjVar.x;
        boolean z3 = bgjVar.y;
        boolean z4 = bgjVar.z;
        boolean z5 = bgjVar.A;
        float f7 = bgjVar.B;
        StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
        newBuilder.setAtomId(200001);
        newBuilder.writeInt(i);
        newBuilder.writeInt(i2);
        newBuilder.writeInt(i3);
        newBuilder.writeInt(i4);
        newBuilder.writeInt(i5);
        newBuilder.writeInt(i6);
        newBuilder.writeLong(j);
        newBuilder.writeInt(i7);
        newBuilder.writeInt(i8);
        newBuilder.writeInt(i9);
        newBuilder.writeFloat(f);
        newBuilder.writeFloat(f2);
        newBuilder.writeInt(i10);
        newBuilder.writeBoolean(z);
        newBuilder.writeFloat(f3);
        newBuilder.writeFloat(f4);
        newBuilder.writeFloat(f5);
        newBuilder.writeFloat(f6);
        newBuilder.writeInt(i11);
        newBuilder.writeInt(i12);
        newBuilder.writeInt(i13);
        newBuilder.writeBoolean(z2);
        newBuilder.writeBoolean(z3);
        newBuilder.writeBoolean(z4);
        newBuilder.writeBoolean(z5);
        newBuilder.writeFloat(f7);
        newBuilder.usePooledBuffer();
        StatsLog.write(newBuilder.build());
    }

    @Override // defpackage.egr
    public final void e(bhu bhuVar) {
        if (S()) {
            int C = a.C(bhuVar.c);
            if (C == 0) {
                C = 1;
            }
            doz.r(200098, C - 1);
        }
    }

    @Override // defpackage.egr
    public final void f(bhv bhvVar) {
        if (S()) {
            int N = mic.N(bhvVar.c);
            int i = 1;
            if (N == 0) {
                N = 1;
            }
            int B = a.B(bhvVar.d);
            if (B != 0) {
                i = B;
            }
            String str = bhvVar.e;
            StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
            newBuilder.setAtomId(200088);
            newBuilder.writeInt(N - 1);
            newBuilder.writeInt(i - 1);
            newBuilder.writeString(str);
            newBuilder.usePooledBuffer();
            StatsLog.write(newBuilder.build());
        }
    }

    @Override // defpackage.egr
    public final void g(bhw bhwVar) {
        if (S()) {
            int D = dor.D(bhwVar.c);
            if (D == 0) {
                D = 1;
            }
            doz.r(200087, D - 1);
        }
    }

    @Override // defpackage.egr
    public final void h(bhx bhxVar) {
        if (S()) {
            int B = dor.B(bhxVar.c);
            int i = 1;
            if (B == 0) {
                B = 1;
            }
            int M = mic.M(bhxVar.d);
            if (M != 0) {
                i = M;
            }
            doz.s(200089, B - 1, i - 1);
        }
    }

    @Override // defpackage.egr
    public final void i(bhy bhyVar) {
        if (S()) {
            mry b = mry.b(bhyVar.c);
            if (b == null) {
                b = mry.CAPTIONS_SETTINGS_ACTION_UNSPECIFIED;
            }
            doz.s(200090, b.m, bhyVar.d);
        }
    }

    @Override // defpackage.egr
    public final void j(bgk bgkVar) {
        if (S()) {
            int C = a.C(bgkVar.c);
            int i = 1;
            if (C == 0) {
                C = 1;
            }
            myf b = myf.b(bgkVar.d);
            if (b == null) {
                b = myf.ERRORTYPE_UNKNOWN;
            }
            int b2 = gbt.b(bgkVar.e);
            if (b2 != 0) {
                i = b2;
            }
            int i2 = b.n;
            String str = bgkVar.f;
            long j = bgkVar.g;
            int i3 = bgkVar.h;
            StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
            newBuilder.setAtomId(200082);
            newBuilder.writeInt(C - 1);
            newBuilder.writeInt(i2);
            newBuilder.writeInt(i - 1);
            newBuilder.writeString(str);
            newBuilder.writeLong(j);
            newBuilder.writeInt(i3);
            newBuilder.usePooledBuffer();
            StatsLog.write(newBuilder.build());
        }
    }

    @Override // defpackage.egr
    public final void k(bgl bglVar) {
        if (S()) {
            int E = a.E(bglVar.c);
            if (E == 0) {
                E = 1;
            }
            nav b = nav.b(bglVar.d);
            if (b == null) {
                b = nav.STOP_TYPE_UNKNOWN;
            }
            doz.t(200081, E - 1, b.f, bglVar.e);
        }
    }

    @Override // defpackage.egr
    public final void l(bgm bgmVar) {
        if (S()) {
            int C = a.C(bgmVar.c);
            int i = 1;
            if (C == 0) {
                C = 1;
            }
            int C2 = a.C(bgmVar.d);
            if (C2 != 0) {
                i = C2;
            }
            doz.t(200055, C - 1, i - 1, bgmVar.e);
        }
    }

    @Override // defpackage.egr
    public final void m(bgn bgnVar) {
        if (S()) {
            long j = bgnVar.c;
            String str = bgnVar.d;
            msi b = msi.b(bgnVar.e);
            if (b == null) {
                b = msi.SUGGESTION_UNKNOWN;
            }
            mrt b2 = mrt.b(bgnVar.f);
            if (b2 == null) {
                b2 = mrt.CANDIDATE_UNKNOWN;
            }
            boolean z = bgnVar.g;
            long j2 = bgnVar.h;
            mrv b3 = mrv.b(bgnVar.i);
            if (b3 == null) {
                b3 = mrv.CANDIDATE_STATUS_UNKNOWN;
            }
            int i = bgnVar.j;
            int i2 = bgnVar.k;
            int N = mic.N(bgnVar.l);
            if (N == 0) {
                N = 1;
            }
            gbe b4 = gbe.b(bgnVar.m);
            if (b4 == null) {
                b4 = gbe.SCENARIO_UNKNOWN;
            }
            int i3 = b3.g;
            int i4 = b2.k;
            int i5 = b.W;
            long j3 = bgnVar.n;
            boolean z2 = bgnVar.o;
            boolean z3 = bgnVar.p;
            long j4 = bgnVar.q;
            long j5 = bgnVar.r;
            long j6 = bgnVar.s;
            StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
            newBuilder.setAtomId(200004);
            newBuilder.writeLong(j);
            newBuilder.writeString(str);
            newBuilder.writeInt(i5);
            newBuilder.writeInt(i4);
            newBuilder.writeBoolean(z);
            newBuilder.writeLong(j2);
            newBuilder.writeInt(i3);
            newBuilder.writeInt(i);
            newBuilder.writeInt(i2);
            newBuilder.writeInt(N - 1);
            newBuilder.writeInt(b4.B);
            newBuilder.writeLong(j3);
            newBuilder.writeBoolean(z2);
            newBuilder.writeBoolean(z3);
            newBuilder.writeLong(j4);
            newBuilder.writeLong(j5);
            newBuilder.writeLong(j6);
            newBuilder.usePooledBuffer();
            StatsLog.write(newBuilder.build());
        }
    }

    @Override // defpackage.egr
    public final void n(bgo bgoVar) {
        if (S()) {
            int i = bgoVar.c;
            long j = bgoVar.d;
            String str = bgoVar.e;
            String str2 = bgoVar.f;
            msh b = msh.b(bgoVar.g);
            if (b == null) {
                b = msh.REQUEST_STATUS_UNKNOWN;
            }
            long j2 = bgoVar.h;
            long j3 = bgoVar.i;
            msf b2 = msf.b(bgoVar.j);
            if (b2 == null) {
                b2 = msf.MODEL_STATUS_UNKNOWN;
            }
            msf b3 = msf.b(bgoVar.k);
            if (b3 == null) {
                b3 = msf.MODEL_STATUS_UNKNOWN;
            }
            long j4 = bgoVar.l;
            long j5 = bgoVar.m;
            long j6 = bgoVar.n;
            long j7 = bgoVar.o;
            long j8 = bgoVar.p;
            long j9 = bgoVar.q;
            long j10 = bgoVar.r;
            msf b4 = msf.b(bgoVar.s);
            if (b4 == null) {
                b4 = msf.MODEL_STATUS_UNKNOWN;
            }
            int i2 = b3.p;
            int i3 = b2.p;
            int i4 = b.h;
            StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
            newBuilder.setAtomId(200003);
            newBuilder.writeInt(i);
            newBuilder.writeLong(j);
            newBuilder.writeString(str);
            newBuilder.writeString(str2);
            newBuilder.writeInt(i4);
            newBuilder.writeLong(j2);
            newBuilder.writeLong(j3);
            newBuilder.writeInt(i3);
            newBuilder.writeInt(i2);
            newBuilder.writeLong(j4);
            newBuilder.writeLong(j5);
            newBuilder.writeLong(j6);
            newBuilder.writeLong(j7);
            newBuilder.writeLong(j8);
            newBuilder.writeLong(j9);
            newBuilder.writeLong(j10);
            newBuilder.writeInt(b4.p);
            newBuilder.usePooledBuffer();
            StatsLog.write(newBuilder.build());
        }
    }

    @Override // defpackage.egr
    public final void o(bib bibVar) {
        if (S()) {
            mrw b = mrw.b(bibVar.c);
            if (b == null) {
                b = mrw.DOWNLOAD_STATE_UNKNOWN;
            }
            int z = dor.z(bibVar.d);
            int i = 1;
            if (z == 0) {
                z = 1;
            }
            String str = bibVar.e;
            int B = dor.B(bibVar.f);
            if (B == 0) {
                B = 1;
            }
            int J = dor.J(bibVar.g);
            if (J != 0) {
                i = J;
            }
            int i2 = b.i;
            StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
            newBuilder.setAtomId(200006);
            newBuilder.writeInt(i2);
            newBuilder.writeInt(z - 1);
            newBuilder.writeString(str);
            newBuilder.writeInt(B - 1);
            newBuilder.writeInt(i - 1);
            newBuilder.usePooledBuffer();
            StatsLog.write(newBuilder.build());
        }
    }

    @Override // defpackage.egr
    public final void p(bic bicVar) {
        if (!S()) {
            return;
        }
        String str = bicVar.c;
        StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
        newBuilder.setAtomId(200063);
        newBuilder.writeString(str);
        newBuilder.usePooledBuffer();
        StatsLog.write(newBuilder.build());
    }

    @Override // defpackage.egr
    public final void q(bih bihVar) {
        if (S()) {
            int N = mic.N(bihVar.d);
            if (N == 0) {
                N = 1;
            }
            String str = bihVar.e;
            int z = dor.z(bihVar.f);
            if (z == 0) {
                z = 1;
            }
            int i = bihVar.g;
            int i2 = bihVar.h;
            int i3 = bihVar.i;
            int i4 = bihVar.j;
            int i5 = bihVar.k;
            int C = a.C(bihVar.l);
            if (C == 0) {
                C = 1;
            }
            int C2 = a.C(bihVar.m);
            if (C2 == 0) {
                C2 = 1;
            }
            int A = dor.A(bihVar.n);
            if (A == 0) {
                A = 1;
            }
            long j = bihVar.o;
            int i6 = bihVar.p;
            String str2 = bihVar.q;
            String str3 = bihVar.r;
            int i7 = bihVar.s;
            int i8 = bihVar.t;
            String str4 = bihVar.u;
            boolean z2 = bihVar.v;
            String str5 = bihVar.w;
            String str6 = bihVar.x;
            String str7 = bihVar.y;
            String str8 = bihVar.z;
            bie bieVar = bihVar.A;
            if (bieVar == null) {
                bieVar = bie.a;
            }
            byte[] byteArray = bieVar.toByteArray();
            big bigVar = bihVar.B;
            if (bigVar == null) {
                bigVar = big.a;
            }
            byte[] byteArray2 = bigVar.toByteArray();
            int i9 = bihVar.C;
            boolean z3 = bihVar.D;
            boolean z4 = bihVar.E;
            mrx b = mrx.b(bihVar.F);
            if (b == null) {
                b = mrx.CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_UNSPECIFIED;
            }
            int i10 = bihVar.G;
            int i11 = bihVar.H;
            int i12 = bihVar.I;
            int i13 = bihVar.J;
            boolean z5 = bihVar.K;
            int i14 = bihVar.L;
            boolean z6 = bihVar.M;
            int i15 = bihVar.N;
            int i16 = bihVar.O;
            int C3 = a.C(bihVar.P);
            if (C3 == 0) {
                C3 = 1;
            }
            int i17 = b.i;
            int i18 = C3;
            boolean z7 = bihVar.Q;
            boolean z8 = bihVar.R;
            StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
            newBuilder.setAtomId(200007);
            newBuilder.writeInt(N - 1);
            newBuilder.writeString(str);
            newBuilder.writeInt(z - 1);
            newBuilder.writeInt(i);
            newBuilder.writeInt(i2);
            newBuilder.writeInt(i3);
            newBuilder.writeInt(i4);
            newBuilder.writeInt(i5);
            newBuilder.writeInt(C - 1);
            newBuilder.writeInt(C2 - 1);
            newBuilder.writeInt(A - 1);
            newBuilder.writeLong(j);
            newBuilder.writeInt(i6);
            newBuilder.writeString(str2);
            newBuilder.writeString(str3);
            newBuilder.writeInt(i7);
            newBuilder.writeInt(i8);
            newBuilder.writeString(str4);
            newBuilder.writeBoolean(z2);
            newBuilder.writeString(str5);
            newBuilder.writeString(str6);
            newBuilder.writeString(str7);
            newBuilder.writeString(str8);
            newBuilder.writeByteArray(byteArray);
            newBuilder.writeByteArray(byteArray2);
            newBuilder.writeInt(i9);
            newBuilder.writeBoolean(z3);
            newBuilder.writeBoolean(z4);
            newBuilder.writeInt(i17);
            newBuilder.writeInt(i10);
            newBuilder.writeInt(i11);
            newBuilder.writeInt(i12);
            newBuilder.writeInt(i13);
            newBuilder.writeBoolean(z5);
            newBuilder.writeInt(i14);
            newBuilder.writeBoolean(z6);
            newBuilder.writeInt(i15);
            newBuilder.writeInt(i16);
            newBuilder.writeInt(i18 - 1);
            newBuilder.writeBoolean(z7);
            newBuilder.writeBoolean(z8);
            newBuilder.usePooledBuffer();
            StatsLog.write(newBuilder.build());
        }
    }

    @Override // defpackage.egr
    public final void r(bii biiVar) {
        if (S()) {
            int N = mic.N(biiVar.c);
            if (N == 0) {
                N = 1;
            }
            doz.r(200008, N - 1);
        }
    }

    @Override // defpackage.egr
    public final void s(bgp bgpVar) {
        if (S()) {
            mrz b = mrz.b(bgpVar.c);
            if (b == null) {
                b = mrz.UNKNOWN_COUNT;
            }
            doz.r(200053, b.bu);
        }
    }

    @Override // defpackage.egr
    public final void t(bgq bgqVar) {
        if (!S()) {
            return;
        }
        long j = bgqVar.c;
        boolean z = bgqVar.d;
        boolean z2 = bgqVar.e;
        boolean z3 = bgqVar.f;
        boolean z4 = bgqVar.g;
        int i = bgqVar.h;
        long j2 = bgqVar.i;
        int i2 = bgqVar.j;
        String str = bgqVar.k;
        String str2 = bgqVar.l;
        String str3 = bgqVar.m;
        StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
        newBuilder.setAtomId(200039);
        newBuilder.writeLong(j);
        newBuilder.writeBoolean(z);
        newBuilder.writeBoolean(z2);
        newBuilder.writeBoolean(z3);
        newBuilder.writeBoolean(z4);
        newBuilder.writeInt(i);
        newBuilder.writeLong(j2);
        newBuilder.writeInt(i2);
        newBuilder.writeString(str);
        newBuilder.writeString(str2);
        newBuilder.writeString(str3);
        newBuilder.usePooledBuffer();
        StatsLog.write(newBuilder.build());
    }

    @Override // defpackage.egr
    public final void u(bgr bgrVar) {
        if (S()) {
            msg b = msg.b(bgrVar.c);
            if (b == null) {
                b = msg.OPERATION_UNKNOWN;
            }
            int D = dor.D(bgrVar.d);
            if (D == 0) {
                D = 1;
            }
            int i = b.X;
            int i2 = bgrVar.e;
            long j = bgrVar.f;
            StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
            newBuilder.setAtomId(200000);
            newBuilder.writeInt(i);
            newBuilder.writeInt(D - 1);
            newBuilder.writeInt(i2);
            newBuilder.writeLong(j);
            newBuilder.usePooledBuffer();
            StatsLog.write(newBuilder.build());
        }
    }

    @Override // defpackage.egr
    public final void v(bgs bgsVar) {
        if (S()) {
            String str = bgsVar.c;
            int C = a.C(bgsVar.d);
            if (C == 0) {
                C = 1;
            }
            String str2 = bgsVar.e;
            StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
            newBuilder.setAtomId(200035);
            newBuilder.writeString(str);
            newBuilder.writeInt(C - 1);
            newBuilder.writeString(str2);
            newBuilder.usePooledBuffer();
            StatsLog.write(newBuilder.build());
        }
    }

    @Override // defpackage.egr
    public final void w(bgt bgtVar) {
        if (S()) {
            String str = bgtVar.c;
            int J = dor.J(bgtVar.d);
            int i = 1;
            if (J == 0) {
                J = 1;
            }
            int J2 = dor.J(bgtVar.e);
            if (J2 != 0) {
                i = J2;
            }
            StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
            newBuilder.setAtomId(200033);
            newBuilder.writeString(str);
            newBuilder.writeInt(J - 1);
            newBuilder.writeInt(i - 1);
            newBuilder.usePooledBuffer();
            StatsLog.write(newBuilder.build());
        }
    }

    @Override // defpackage.egr
    public final void x(bgu bguVar) {
        if (S()) {
            msj b = msj.b(bguVar.c);
            if (b == null) {
                b = msj.UNKNOWN;
            }
            String str = bguVar.d;
            String str2 = bguVar.e;
            int i = bguVar.f;
            long j = bguVar.g;
            mse b2 = mse.b(bguVar.h);
            if (b2 == null) {
                b2 = mse.FILE_DELETION_REASON_UNSPECIFIED;
            }
            msa b3 = msa.b(bguVar.i);
            if (b3 == null) {
                b3 = msa.DOWNLOAD_STOP_REASON_UNSPECIFIED;
            }
            msc b4 = msc.b(bguVar.j);
            if (b4 == null) {
                b4 = msc.FAILURE_REASON_UNSPECIFIED;
            }
            int i2 = b3.f;
            int i3 = b2.m;
            int i4 = b.s;
            long j2 = bguVar.k;
            StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
            newBuilder.setAtomId(200056);
            newBuilder.writeInt(i4);
            newBuilder.writeString(str);
            newBuilder.writeString(str2);
            newBuilder.writeInt(i);
            newBuilder.writeLong(j);
            newBuilder.writeInt(i3);
            newBuilder.writeInt(i2);
            newBuilder.writeInt(b4.A);
            newBuilder.writeLong(j2);
            newBuilder.usePooledBuffer();
            StatsLog.write(newBuilder.build());
        }
    }

    @Override // defpackage.egr
    public final void y(bgv bgvVar) {
        if (S()) {
            msg b = msg.b(bgvVar.c);
            if (b == null) {
                b = msg.OPERATION_UNKNOWN;
            }
            int D = dor.D(bgvVar.d);
            int i = 1;
            if (D == 0) {
                D = 1;
            }
            String str = bgvVar.e;
            int A = dor.A(bgvVar.f);
            if (A != 0) {
                i = A;
            }
            int i2 = b.X;
            StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
            newBuilder.setAtomId(200059);
            newBuilder.writeInt(i2);
            newBuilder.writeInt(D - 1);
            newBuilder.writeString(str);
            newBuilder.writeInt(i - 1);
            newBuilder.usePooledBuffer();
            StatsLog.write(newBuilder.build());
        }
    }

    @Override // defpackage.egr
    public final void z(bgw bgwVar) {
        if (S()) {
            String str = bgwVar.c;
            msb b = msb.b(bgwVar.d);
            if (b == null) {
                b = msb.EVENT_TYPE_UNKNOWN;
            }
            msi b2 = msi.b(bgwVar.e);
            if (b2 == null) {
                b2 = msi.SUGGESTION_UNKNOWN;
            }
            int i = b.r;
            long j = bgwVar.f;
            int i2 = bgwVar.g;
            int i3 = bgwVar.h;
            int i4 = bgwVar.i;
            int i5 = bgwVar.j;
            String str2 = bgwVar.k;
            String str3 = bgwVar.l;
            StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
            newBuilder.setAtomId(200016);
            newBuilder.writeString(str);
            newBuilder.writeInt(i);
            newBuilder.writeInt(b2.W);
            newBuilder.writeLong(j);
            newBuilder.writeInt(i2);
            newBuilder.writeInt(i3);
            newBuilder.writeInt(i4);
            newBuilder.writeInt(i5);
            newBuilder.writeString(str2);
            newBuilder.writeString(str3);
            newBuilder.usePooledBuffer();
            StatsLog.write(newBuilder.build());
        }
    }
}
