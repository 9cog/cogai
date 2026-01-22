package p0;

import java.util.HashSet;
import java.util.Iterator;
import o0.i;
/* loaded from: classes.dex */
public class d {

    /* renamed from: b  reason: collision with root package name */
    public final e f12415b;

    /* renamed from: c  reason: collision with root package name */
    public final b f12416c;

    /* renamed from: d  reason: collision with root package name */
    public d f12417d;

    /* renamed from: g  reason: collision with root package name */
    o0.i f12420g;

    /* renamed from: a  reason: collision with root package name */
    private HashSet<d> f12414a = null;

    /* renamed from: e  reason: collision with root package name */
    public int f12418e = 0;

    /* renamed from: f  reason: collision with root package name */
    int f12419f = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f12421a;

        static {
            int[] iArr = new int[b.values().length];
            f12421a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12421a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12421a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12421a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12421a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12421a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12421a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12421a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12421a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public d(e eVar, b bVar) {
        this.f12415b = eVar;
        this.f12416c = bVar;
    }

    public boolean a(d dVar, int i10) {
        return b(dVar, i10, -1, false);
    }

    public boolean b(d dVar, int i10, int i11, boolean z9) {
        if (dVar == null) {
            l();
            return true;
        } else if (z9 || k(dVar)) {
            this.f12417d = dVar;
            if (dVar.f12414a == null) {
                dVar.f12414a = new HashSet<>();
            }
            this.f12417d.f12414a.add(this);
            if (i10 > 0) {
                this.f12418e = i10;
            } else {
                this.f12418e = 0;
            }
            this.f12419f = i11;
            return true;
        } else {
            return false;
        }
    }

    public int c() {
        d dVar;
        if (this.f12415b.O() == 8) {
            return 0;
        }
        return (this.f12419f <= -1 || (dVar = this.f12417d) == null || dVar.f12415b.O() != 8) ? this.f12418e : this.f12419f;
    }

    public final d d() {
        switch (a.f12421a[this.f12416c.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f12415b.D;
            case 3:
                return this.f12415b.B;
            case 4:
                return this.f12415b.E;
            case 5:
                return this.f12415b.C;
            default:
                throw new AssertionError(this.f12416c.name());
        }
    }

    public e e() {
        return this.f12415b;
    }

    public o0.i f() {
        return this.f12420g;
    }

    public d g() {
        return this.f12417d;
    }

    public b h() {
        return this.f12416c;
    }

    public boolean i() {
        HashSet<d> hashSet = this.f12414a;
        if (hashSet == null) {
            return false;
        }
        Iterator<d> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().d().j()) {
                return true;
            }
        }
        return false;
    }

    public boolean j() {
        return this.f12417d != null;
    }

    public boolean k(d dVar) {
        boolean z9 = false;
        if (dVar == null) {
            return false;
        }
        b h10 = dVar.h();
        b bVar = this.f12416c;
        if (h10 == bVar) {
            return bVar != b.BASELINE || (dVar.e().S() && e().S());
        }
        switch (a.f12421a[bVar.ordinal()]) {
            case 1:
                return (h10 == b.BASELINE || h10 == b.CENTER_X || h10 == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z10 = h10 == b.LEFT || h10 == b.RIGHT;
                if (dVar.e() instanceof h) {
                    return (z10 || h10 == b.CENTER_X) ? true : true;
                }
                return z10;
            case 4:
            case 5:
                boolean z11 = h10 == b.TOP || h10 == b.BOTTOM;
                if (dVar.e() instanceof h) {
                    return (z11 || h10 == b.CENTER_Y) ? true : true;
                }
                return z11;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f12416c.name());
        }
    }

    public void l() {
        HashSet<d> hashSet;
        d dVar = this.f12417d;
        if (dVar != null && (hashSet = dVar.f12414a) != null) {
            hashSet.remove(this);
        }
        this.f12417d = null;
        this.f12418e = 0;
        this.f12419f = -1;
    }

    public void m(o0.c cVar) {
        o0.i iVar = this.f12420g;
        if (iVar == null) {
            this.f12420g = new o0.i(i.a.UNRESTRICTED, null);
        } else {
            iVar.d();
        }
    }

    public void n(int i10) {
        if (j()) {
            this.f12419f = i10;
        }
    }

    public String toString() {
        return this.f12415b.r() + ":" + this.f12416c.toString();
    }
}
