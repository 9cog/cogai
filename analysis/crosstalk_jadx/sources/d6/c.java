package d6;

import android.graphics.Point;
import android.graphics.Rect;
import b6.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import q3.m5;
import q3.n6;
import q3.o7;
import q3.p8;
import q3.q9;
import q3.ra;
import q3.sb;
import q3.tc;
import q3.tg;
import q3.ud;
import q3.uh;
import q3.ve;
import q3.wf;
/* loaded from: classes.dex */
public final class c implements c6.a {

    /* renamed from: a  reason: collision with root package name */
    private final uh f8344a;

    public c(uh uhVar) {
        this.f8344a = uhVar;
    }

    private static a.b o(n6 n6Var) {
        if (n6Var == null) {
            return null;
        }
        return new a.b(n6Var.f13341e, n6Var.f13342f, n6Var.f13343g, n6Var.f13344h, n6Var.f13345i, n6Var.f13346j, n6Var.f13347k, n6Var.f13348l);
    }

    @Override // c6.a
    public final a.i a() {
        ud udVar = this.f8344a.f13734k;
        if (udVar != null) {
            return new a.i(udVar.f13727f, udVar.f13726e);
        }
        return null;
    }

    @Override // c6.a
    public final a.e b() {
        q9 q9Var = this.f8344a.f13741r;
        if (q9Var == null) {
            return null;
        }
        return new a.e(q9Var.f13497e, q9Var.f13498f, q9Var.f13499g, q9Var.f13500h, q9Var.f13501i, q9Var.f13502j, q9Var.f13503k, q9Var.f13504l, q9Var.f13505m, q9Var.f13506n, q9Var.f13507o, q9Var.f13508p, q9Var.f13509q, q9Var.f13510r);
    }

    @Override // c6.a
    public final Rect c() {
        uh uhVar = this.f8344a;
        if (uhVar.f13732i == null) {
            return null;
        }
        int i10 = 0;
        int i11 = Integer.MIN_VALUE;
        int i12 = Integer.MIN_VALUE;
        int i13 = Integer.MAX_VALUE;
        int i14 = Integer.MAX_VALUE;
        while (true) {
            Point[] pointArr = uhVar.f13732i;
            if (i10 >= pointArr.length) {
                return new Rect(i13, i14, i11, i12);
            }
            Point point = pointArr[i10];
            i13 = Math.min(i13, point.x);
            i11 = Math.max(i11, point.x);
            i14 = Math.min(i14, point.y);
            i12 = Math.max(i12, point.y);
            i10++;
        }
    }

    @Override // c6.a
    public final String d() {
        return this.f8344a.f13729f;
    }

    @Override // c6.a
    public final a.c e() {
        o7 o7Var = this.f8344a.f13739p;
        if (o7Var == null) {
            return null;
        }
        return new a.c(o7Var.f13405e, o7Var.f13406f, o7Var.f13407g, o7Var.f13408h, o7Var.f13409i, o(o7Var.f13410j), o(o7Var.f13411k));
    }

    @Override // c6.a
    public final int f() {
        return this.f8344a.f13731h;
    }

    @Override // c6.a
    public final a.j g() {
        ve veVar = this.f8344a.f13735l;
        if (veVar != null) {
            return new a.j(veVar.f13787e, veVar.f13788f);
        }
        return null;
    }

    @Override // c6.a
    public final int getFormat() {
        return this.f8344a.f13728e;
    }

    @Override // c6.a
    public final a.k getUrl() {
        wf wfVar = this.f8344a.f13737n;
        if (wfVar != null) {
            return new a.k(wfVar.f13887e, wfVar.f13888f);
        }
        return null;
    }

    @Override // c6.a
    public final a.d h() {
        p8 p8Var = this.f8344a.f13740q;
        if (p8Var == null) {
            return null;
        }
        tc tcVar = p8Var.f13454e;
        a.h hVar = tcVar != null ? new a.h(tcVar.f13673e, tcVar.f13674f, tcVar.f13675g, tcVar.f13676h, tcVar.f13677i, tcVar.f13678j, tcVar.f13679k) : null;
        String str = p8Var.f13455f;
        String str2 = p8Var.f13456g;
        ud[] udVarArr = p8Var.f13457h;
        ArrayList arrayList = new ArrayList();
        if (udVarArr != null) {
            for (ud udVar : udVarArr) {
                if (udVar != null) {
                    arrayList.add(new a.i(udVar.f13727f, udVar.f13726e));
                }
            }
        }
        ra[] raVarArr = p8Var.f13458i;
        ArrayList arrayList2 = new ArrayList();
        if (raVarArr != null) {
            for (ra raVar : raVarArr) {
                if (raVar != null) {
                    arrayList2.add(new a.f(raVar.f13555e, raVar.f13556f, raVar.f13557g, raVar.f13558h));
                }
            }
        }
        String[] strArr = p8Var.f13459j;
        List asList = strArr != null ? Arrays.asList(strArr) : new ArrayList();
        m5[] m5VarArr = p8Var.f13460k;
        ArrayList arrayList3 = new ArrayList();
        if (m5VarArr != null) {
            for (m5 m5Var : m5VarArr) {
                if (m5Var != null) {
                    arrayList3.add(new a.C0077a(m5Var.f13297e, m5Var.f13298f));
                }
            }
        }
        return new a.d(hVar, str, str2, arrayList, arrayList2, asList, arrayList3);
    }

    @Override // c6.a
    public final String i() {
        return this.f8344a.f13730g;
    }

    @Override // c6.a
    public final byte[] j() {
        return this.f8344a.f13742s;
    }

    @Override // c6.a
    public final Point[] k() {
        return this.f8344a.f13732i;
    }

    @Override // c6.a
    public final a.f l() {
        ra raVar = this.f8344a.f13733j;
        if (raVar != null) {
            return new a.f(raVar.f13555e, raVar.f13556f, raVar.f13557g, raVar.f13558h);
        }
        return null;
    }

    @Override // c6.a
    public final a.g m() {
        sb sbVar = this.f8344a.f13738o;
        if (sbVar != null) {
            return new a.g(sbVar.f13622e, sbVar.f13623f);
        }
        return null;
    }

    @Override // c6.a
    public final a.l n() {
        tg tgVar = this.f8344a.f13736m;
        if (tgVar != null) {
            return new a.l(tgVar.f13685e, tgVar.f13686f, tgVar.f13687g);
        }
        return null;
    }
}
