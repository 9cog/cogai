package defpackage;

import com.google.intelligence.micore.pir.core.PirClientModuleJNI;
import com.google.intelligence.micore.pir.core.PirClientSwig;
import java.io.IOException;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: mdx  reason: default package */
/* loaded from: classes.dex */
final class mdx extends mds {
    final /* synthetic */ mei e;
    private final int f;
    private final long g;
    private final long h;
    private final int i;
    private int j;
    private int k;
    private final PirClientSwig l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mdx(mei meiVar, nim nimVar, mdj mdjVar, PirClientSwig pirClientSwig, obe obeVar, int i, int i2) {
        super(meiVar, nimVar, obeVar);
        mmf mmfVar;
        mmf mmfVar2;
        this.e = meiVar;
        this.l = pirClientSwig;
        int i3 = mdjVar.b;
        int i4 = mgb.i(i3);
        if (i4 != 0) {
            if (i4 - 1 == 0) {
                if (i3 == 1) {
                    mmfVar = (mmf) mdjVar.c;
                } else {
                    mmfVar = mmf.a;
                }
                mme mmeVar = mmfVar.b;
                int i5 = 1 << (mmeVar == null ? mme.a : mmeVar).b;
                if (mdjVar.b == 1) {
                    mmfVar2 = (mmf) mdjVar.c;
                } else {
                    mmfVar2 = mmf.a;
                }
                mme mmeVar2 = mmfVar2.b;
                int f = mgb.f(i5, (mmeVar2 == null ? mme.a : mmeVar2).c);
                mmd mmdVar = mdjVar.d;
                int i6 = ((mmdVar == null ? mmd.a : mmdVar).c + (f - 1)) / f;
                this.f = i6;
                this.g = mgb.g(mdjVar);
                this.h = mgb.h(mdjVar);
                this.i = i2;
                this.j = i;
                this.k = Math.min(i + i2, i6) - 1;
                meiVar.g.b(i6);
                return;
            }
            throw new IllegalArgumentException("Unrecognized PIR configuration scheme.");
        }
        throw null;
    }

    private final mdp l() {
        int i = this.f;
        int i2 = this.j;
        if (i - i2 <= 0) {
            return new mdw(this.e, this.c, this.d);
        }
        int i3 = this.k - i2;
        this.e.j.b("PirDownloadTask requesting chunk %d to chunk %d", Integer.valueOf(i2), Integer.valueOf(this.k));
        obe obeVar = this.d;
        mns createBuilder = mfz.a.createBuilder();
        mns createBuilder2 = mfv.a.createBuilder();
        mns createBuilder3 = mfu.a.createBuilder();
        int i4 = this.j;
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        mnz mnzVar = createBuilder3.b;
        ((mfu) mnzVar).b = i4;
        if (!mnzVar.isMutable()) {
            createBuilder3.o();
        }
        ((mfu) createBuilder3.b).c = i3 + 1;
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mfv mfvVar = (mfv) createBuilder2.b;
        mfu mfuVar = (mfu) createBuilder3.m();
        mfuVar.getClass();
        moo mooVar = mfvVar.b;
        if (!mooVar.c()) {
            mfvVar.b = mnz.mutableCopy(mooVar);
        }
        mfvVar.b.add(mfuVar);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mfz mfzVar = (mfz) createBuilder.b;
        mfv mfvVar2 = (mfv) createBuilder2.m();
        mfvVar2.getClass();
        mfzVar.c = mfvVar2;
        mfzVar.b = 3;
        obeVar.d((mfz) createBuilder.m());
        return this;
    }

    @Override // defpackage.mdp, defpackage.mdl
    public final /* bridge */ /* synthetic */ mdl a() {
        super.j();
        return l();
    }

    @Override // defpackage.mdl
    public final String c() {
        return String.format(Locale.US, "Downloading[chunk range %d to %d of %d]", Integer.valueOf(this.j), Integer.valueOf(this.k), Integer.valueOf(this.f));
    }

    @Override // defpackage.mdp
    public final lwb e() {
        return lwb.DOWNLOADING;
    }

    @Override // defpackage.mdp
    public final mdp g(mgk mgkVar) {
        mgj mgjVar;
        int i;
        byte[] byteArray;
        mgh mghVar;
        this.e.e();
        int i2 = mgkVar.b;
        int D = a.D(i2);
        if (D != 0) {
            int i3 = D - 1;
            if (i3 != 0) {
                if (i3 == 1) {
                    if (i2 == 2) {
                        mghVar = (mgh) mgkVar.c;
                    } else {
                        mghVar = mgh.a;
                    }
                    if (mgd.a(mghVar.b).ordinal() != 0) {
                        nqj nqjVar = new nqj();
                        nqjVar.c("Get Chunks failed; unrecognized error code: %s", mgd.a(mghVar.b));
                        nqjVar.c = lwf.UNRECOGNIZED_GET_CHUNKS_FAILURE;
                        throw new mel(nqjVar);
                    }
                    nqj nqjVar2 = new nqj();
                    nqjVar2.a = "Get Chunks failed; invalid chunk range.";
                    nqjVar2.c = lwf.SERVER_REJECTED_CHUNK_RANGE;
                    throw new mel(nqjVar2);
                }
                throw new IllegalStateException(String.format(Locale.US, "Unrecognized output: %s", mgb.b(a.D(mgkVar.b))));
            }
            if (i2 == 1) {
                mgjVar = (mgj) mgkVar.c;
            } else {
                mgjVar = mgj.a;
            }
            if (mgjVar.b.size() == 1) {
                mgi mgiVar = (mgi) mgjVar.b.get(0);
                int i4 = mgiVar.b;
                int i5 = this.j;
                if (i4 == i5) {
                    int i6 = (this.k - i5) + 1;
                    if (mgiVar.c.size() == i6) {
                        for (int i7 = 0; i7 < i6; i7++) {
                            met metVar = (met) mgiVar.c.get(i7);
                            mei meiVar = this.e;
                            PirClientSwig pirClientSwig = this.l;
                            kzz b = kzz.b(meiVar.b);
                            long j = pirClientSwig.a;
                            if (metVar == null) {
                                byteArray = null;
                            } else {
                                byteArray = metVar.toByteArray();
                            }
                            byte[] PirClientSwig_processResponseChunk = PirClientModuleJNI.PirClientSwig_processResponseChunk(j, pirClientSwig, byteArray);
                            mei meiVar2 = this.e;
                            int i8 = this.j + i7;
                            mns createBuilder = lvz.a.createBuilder();
                            mns createBuilder2 = lvy.a.createBuilder();
                            if (!createBuilder2.b.isMutable()) {
                                createBuilder2.o();
                            }
                            lvy lvyVar = (lvy) createBuilder2.b;
                            lvyVar.b |= 1;
                            lvyVar.c = i8;
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            lvz lvzVar = (lvz) createBuilder.b;
                            lvy lvyVar2 = (lvy) createBuilder2.m();
                            lvyVar2.getClass();
                            lvzVar.d = lvyVar2;
                            lvzVar.c = 5;
                            meiVar2.g(createBuilder, b);
                            long j2 = this.g;
                            long j3 = (this.j + i7) * j2;
                            try {
                                this.e.l.A(PirClientSwig_processResponseChunk, j3, (int) Math.min(j2, this.h - j3));
                            } catch (IOException e) {
                                nqj nqjVar3 = new nqj();
                                nqjVar3.b = e;
                                nqjVar3.a = "IOException occurred while writing processed PIR chunks to disk.";
                                nqjVar3.c = lwf.IO_ERROR_WRITING_TO_DISK;
                                throw new mel(nqjVar3);
                            }
                        }
                        this.j = this.k + 1;
                        this.k = Math.min(i + this.i, this.f) - 1;
                        return l();
                    }
                    nqj nqjVar4 = new nqj();
                    nqjVar4.c("PIR server returned 1 chunk range, but not exactly %d chunks in that range.", Integer.valueOf(i6));
                    nqjVar4.c = lwf.UNEXPECTED_NUMBER_OF_CHUNKS;
                    throw new mel(nqjVar4);
                }
                nqj nqjVar5 = new nqj();
                nqjVar5.c("PIR server returned chunks starting from an unexpected index (expected: %d, received: %d).", Integer.valueOf(i5), Integer.valueOf(mgiVar.b));
                nqjVar5.c = lwf.UNEXPECTED_CHUNK_INDEX;
                throw new mel(nqjVar5);
            }
            nqj nqjVar6 = new nqj();
            nqjVar6.a = "PIR server did not return a single range of chunks";
            nqjVar6.c = lwf.UNEXPECTED_NUMBER_OF_CHUNK_RANGES;
            throw new mel(nqjVar6);
        }
        throw null;
    }
}
