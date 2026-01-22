package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: bal  reason: default package */
/* loaded from: classes.dex */
public final class bal implements bam, bau, bbc, bcf {
    public final List a;
    private final Matrix b;
    private final Path c;
    private final RectF d;
    private final String e;
    private final boolean f;
    private final azw g;
    private List h;
    private bbx i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bal(azw azwVar, bdl bdlVar, bdg bdgVar, azj azjVar) {
        this(azwVar, bdlVar, r3, r4, r5, r6);
        bcs bcsVar;
        String str = bdgVar.a;
        boolean z = bdgVar.c;
        List list = bdgVar.b;
        ArrayList arrayList = new ArrayList(list.size());
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            bak a = ((bcw) list.get(i2)).a(azwVar, azjVar, bdlVar);
            if (a != null) {
                arrayList.add(a);
            }
        }
        List list2 = bdgVar.b;
        while (true) {
            if (i >= list2.size()) {
                bcsVar = null;
                break;
            }
            bcw bcwVar = (bcw) list2.get(i);
            if (bcwVar instanceof bcs) {
                bcsVar = (bcs) bcwVar;
                break;
            }
            i++;
        }
    }

    @Override // defpackage.bcf
    public final void a(Object obj, bga bgaVar) {
        bbx bbxVar = this.i;
        if (bbxVar != null) {
            bbxVar.e(obj, bgaVar);
        }
    }

    @Override // defpackage.bam
    public final void b(Canvas canvas, Matrix matrix, int i) {
        int intValue;
        if (!this.f) {
            this.b.set(matrix);
            bbx bbxVar = this.i;
            if (bbxVar != null) {
                this.b.preConcat(bbxVar.a());
                bbh bbhVar = this.i.e;
                if (bbhVar == null) {
                    intValue = 100;
                } else {
                    intValue = ((Integer) bbhVar.e()).intValue();
                }
                i = (int) ((((intValue / 100.0f) * i) / 255.0f) * 255.0f);
            }
            int size = this.a.size();
            while (true) {
                size--;
                if (size >= 0) {
                    Object obj = this.a.get(size);
                    if (obj instanceof bam) {
                        ((bam) obj).b(canvas, this.b, i);
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override // defpackage.bam
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        this.b.set(matrix);
        bbx bbxVar = this.i;
        if (bbxVar != null) {
            this.b.preConcat(bbxVar.a());
        }
        this.d.set(0.0f, 0.0f, 0.0f, 0.0f);
        int size = this.a.size();
        while (true) {
            size--;
            if (size >= 0) {
                bak bakVar = (bak) this.a.get(size);
                if (bakVar instanceof bam) {
                    ((bam) bakVar).c(this.d, this.b, z);
                    rectF.union(this.d);
                }
            } else {
                return;
            }
        }
    }

    @Override // defpackage.bbc
    public final void d() {
        this.g.invalidateSelf();
    }

    @Override // defpackage.bcf
    public final void e(bce bceVar, int i, List list, bce bceVar2) {
        if (bceVar.e(this.e, i) || "__container".equals(this.e)) {
            if (!"__container".equals(this.e)) {
                bceVar2 = bceVar2.b(this.e);
                if (bceVar.d(this.e, i)) {
                    list.add(bceVar2.c(this));
                }
            }
            if (bceVar.f(this.e, i)) {
                int a = i + bceVar.a(this.e, i);
                for (int i2 = 0; i2 < this.a.size(); i2++) {
                    bak bakVar = (bak) this.a.get(i2);
                    if (bakVar instanceof bcf) {
                        ((bcf) bakVar).e(bceVar, a, list, bceVar2);
                    }
                }
            }
        }
    }

    @Override // defpackage.bak
    public final void f(List list, List list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.a.size());
        arrayList.addAll(list);
        int size = this.a.size();
        while (true) {
            size--;
            if (size >= 0) {
                bak bakVar = (bak) this.a.get(size);
                bakVar.f(arrayList, this.a.subList(0, size));
                arrayList.add(bakVar);
            } else {
                return;
            }
        }
    }

    @Override // defpackage.bak
    public final String g() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Matrix h() {
        bbx bbxVar = this.i;
        if (bbxVar != null) {
            return bbxVar.a();
        }
        this.b.reset();
        return this.b;
    }

    @Override // defpackage.bau
    public final Path i() {
        this.b.reset();
        bbx bbxVar = this.i;
        if (bbxVar != null) {
            this.b.set(bbxVar.a());
        }
        this.c.reset();
        if (!this.f) {
            int size = this.a.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                bak bakVar = (bak) this.a.get(size);
                if (bakVar instanceof bau) {
                    this.c.addPath(((bau) bakVar).i(), this.b);
                }
            }
        }
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final List j() {
        if (this.h == null) {
            this.h = new ArrayList();
            for (int i = 0; i < this.a.size(); i++) {
                bak bakVar = (bak) this.a.get(i);
                if (bakVar instanceof bau) {
                    this.h.add((bau) bakVar);
                }
            }
        }
        return this.h;
    }

    public bal(azw azwVar, bdl bdlVar, String str, boolean z, List list, bcs bcsVar) {
        new bai();
        new RectF();
        this.b = new Matrix();
        this.c = new Path();
        this.d = new RectF();
        this.e = str;
        this.g = azwVar;
        this.f = z;
        this.a = list;
        if (bcsVar != null) {
            bbx bbxVar = new bbx(bcsVar);
            this.i = bbxVar;
            bbxVar.c(bdlVar);
            this.i.d(this);
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            bak bakVar = (bak) list.get(size);
            if (bakVar instanceof bar) {
                arrayList.add((bar) bakVar);
            }
        }
        int size2 = arrayList.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                return;
            }
            ((bar) arrayList.get(size2)).h(list.listIterator(list.size()));
        }
    }
}
