package q0;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class f implements d {

    /* renamed from: d  reason: collision with root package name */
    m f12734d;

    /* renamed from: f  reason: collision with root package name */
    int f12736f;

    /* renamed from: g  reason: collision with root package name */
    public int f12737g;

    /* renamed from: a  reason: collision with root package name */
    public d f12731a = null;

    /* renamed from: b  reason: collision with root package name */
    public boolean f12732b = false;

    /* renamed from: c  reason: collision with root package name */
    public boolean f12733c = false;

    /* renamed from: e  reason: collision with root package name */
    a f12735e = a.UNKNOWN;

    /* renamed from: h  reason: collision with root package name */
    int f12738h = 1;

    /* renamed from: i  reason: collision with root package name */
    g f12739i = null;

    /* renamed from: j  reason: collision with root package name */
    public boolean f12740j = false;

    /* renamed from: k  reason: collision with root package name */
    List<d> f12741k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    List<f> f12742l = new ArrayList();

    /* loaded from: classes.dex */
    enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public f(m mVar) {
        this.f12734d = mVar;
    }

    @Override // q0.d
    public void a(d dVar) {
        for (f fVar : this.f12742l) {
            if (!fVar.f12740j) {
                return;
            }
        }
        this.f12733c = true;
        d dVar2 = this.f12731a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f12732b) {
            this.f12734d.a(this);
            return;
        }
        f fVar2 = null;
        int i10 = 0;
        for (f fVar3 : this.f12742l) {
            if (!(fVar3 instanceof g)) {
                i10++;
                fVar2 = fVar3;
            }
        }
        if (fVar2 != null && i10 == 1 && fVar2.f12740j) {
            g gVar = this.f12739i;
            if (gVar != null) {
                if (!gVar.f12740j) {
                    return;
                }
                this.f12736f = this.f12738h * gVar.f12737g;
            }
            d(fVar2.f12737g + this.f12736f);
        }
        d dVar3 = this.f12731a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f12741k.add(dVar);
        if (this.f12740j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f12742l.clear();
        this.f12741k.clear();
        this.f12740j = false;
        this.f12737g = 0;
        this.f12733c = false;
        this.f12732b = false;
    }

    public void d(int i10) {
        if (this.f12740j) {
            return;
        }
        this.f12740j = true;
        this.f12737g = i10;
        for (d dVar : this.f12741k) {
            dVar.a(dVar);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f12734d.f12758b.r());
        sb.append(":");
        sb.append(this.f12735e);
        sb.append("(");
        sb.append(this.f12740j ? Integer.valueOf(this.f12737g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f12742l.size());
        sb.append(":d=");
        sb.append(this.f12741k.size());
        sb.append(">");
        return sb.toString();
    }
}
