package q0;

import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class k {

    /* renamed from: h  reason: collision with root package name */
    public static int f12746h;

    /* renamed from: c  reason: collision with root package name */
    m f12749c;

    /* renamed from: d  reason: collision with root package name */
    m f12750d;

    /* renamed from: f  reason: collision with root package name */
    int f12752f;

    /* renamed from: g  reason: collision with root package name */
    int f12753g;

    /* renamed from: a  reason: collision with root package name */
    public int f12747a = 0;

    /* renamed from: b  reason: collision with root package name */
    public boolean f12748b = false;

    /* renamed from: e  reason: collision with root package name */
    ArrayList<m> f12751e = new ArrayList<>();

    public k(m mVar, int i10) {
        this.f12749c = null;
        this.f12750d = null;
        int i11 = f12746h;
        this.f12752f = i11;
        f12746h = i11 + 1;
        this.f12749c = mVar;
        this.f12750d = mVar;
        this.f12753g = i10;
    }

    private long c(f fVar, long j10) {
        m mVar = fVar.f12734d;
        if (mVar instanceof i) {
            return j10;
        }
        int size = fVar.f12741k.size();
        long j11 = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = fVar.f12741k.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f12734d != mVar) {
                    j11 = Math.min(j11, c(fVar2, fVar2.f12736f + j10));
                }
            }
        }
        if (fVar == mVar.f12765i) {
            long j12 = j10 - mVar.j();
            return Math.min(Math.min(j11, c(mVar.f12764h, j12)), j12 - mVar.f12764h.f12736f);
        }
        return j11;
    }

    private long d(f fVar, long j10) {
        m mVar = fVar.f12734d;
        if (mVar instanceof i) {
            return j10;
        }
        int size = fVar.f12741k.size();
        long j11 = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = fVar.f12741k.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f12734d != mVar) {
                    j11 = Math.max(j11, d(fVar2, fVar2.f12736f + j10));
                }
            }
        }
        if (fVar == mVar.f12764h) {
            long j12 = j10 + mVar.j();
            return Math.max(Math.max(j11, d(mVar.f12765i, j12)), j12 - mVar.f12765i.f12736f);
        }
        return j11;
    }

    public void a(m mVar) {
        this.f12751e.add(mVar);
        this.f12750d = mVar;
    }

    public long b(p0.f fVar, int i10) {
        long j10;
        m mVar;
        long j11;
        long j12;
        m mVar2 = this.f12749c;
        if (mVar2 instanceof c) {
            if (((c) mVar2).f12762f != i10) {
                return 0L;
            }
        } else if (i10 == 0) {
            if (!(mVar2 instanceof j)) {
                return 0L;
            }
        } else if (!(mVar2 instanceof l)) {
            return 0L;
        }
        f fVar2 = (i10 == 0 ? fVar.f12431e : fVar.f12433f).f12764h;
        f fVar3 = (i10 == 0 ? fVar.f12431e : fVar.f12433f).f12765i;
        boolean contains = mVar2.f12764h.f12742l.contains(fVar2);
        boolean contains2 = this.f12749c.f12765i.f12742l.contains(fVar3);
        long j13 = this.f12749c.j();
        if (!contains || !contains2) {
            if (contains) {
                f fVar4 = this.f12749c.f12764h;
                j12 = d(fVar4, fVar4.f12736f);
                j11 = this.f12749c.f12764h.f12736f + j13;
            } else if (contains2) {
                f fVar5 = this.f12749c.f12765i;
                long c10 = c(fVar5, fVar5.f12736f);
                j11 = (-this.f12749c.f12765i.f12736f) + j13;
                j12 = -c10;
            } else {
                m mVar3 = this.f12749c;
                j10 = mVar3.f12764h.f12736f + mVar3.j();
                mVar = this.f12749c;
            }
            return Math.max(j12, j11);
        }
        long d10 = d(this.f12749c.f12764h, 0L);
        long c11 = c(this.f12749c.f12765i, 0L);
        long j14 = d10 - j13;
        m mVar4 = this.f12749c;
        int i11 = mVar4.f12765i.f12736f;
        if (j14 >= (-i11)) {
            j14 += i11;
        }
        int i12 = mVar4.f12764h.f12736f;
        long j15 = ((-c11) - j13) - i12;
        if (j15 >= i12) {
            j15 -= i12;
        }
        float o10 = mVar4.f12758b.o(i10);
        float f10 = (float) (o10 > 0.0f ? (((float) j15) / o10) + (((float) j14) / (1.0f - o10)) : 0L);
        long j16 = (f10 * o10) + 0.5f + j13 + (f10 * (1.0f - o10)) + 0.5f;
        mVar = this.f12749c;
        j10 = mVar.f12764h.f12736f + j16;
        return j10 - mVar.f12765i.f12736f;
    }
}
