package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import com.google.android.libraries.barhopper.Barcode;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: bdm  reason: default package */
/* loaded from: classes.dex */
public final class bdm extends bdl {
    public boolean j;
    private bbh k;
    private final List l;
    private final RectF m;
    private final RectF n;

    public bdm(azw azwVar, bdo bdoVar, List list, azj azjVar) {
        super(azwVar, bdoVar);
        bdl bdlVar;
        bdl bdmVar;
        String str;
        this.l = new ArrayList();
        this.m = new RectF();
        this.n = new RectF();
        new Paint();
        this.j = true;
        bcj bcjVar = bdoVar.q;
        if (bcjVar != null) {
            bbh a = bcjVar.a();
            this.k = a;
            i(a);
            this.k.h(this);
        } else {
            this.k = null;
        }
        px pxVar = new px(azjVar.f.size());
        int size = list.size() - 1;
        bdl bdlVar2 = null;
        while (true) {
            if (size >= 0) {
                bdo bdoVar2 = (bdo) list.get(size);
                int i = bdoVar2.t;
                int i2 = i - 1;
                if (i != 0) {
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    if (i2 != 4) {
                                        if (i2 != 5) {
                                            switch (i) {
                                                case 1:
                                                    str = "PRE_COMP";
                                                    break;
                                                case 2:
                                                    str = "SOLID";
                                                    break;
                                                case 3:
                                                    str = "IMAGE";
                                                    break;
                                                case 4:
                                                    str = "NULL";
                                                    break;
                                                case Barcode.PRODUCT /* 5 */:
                                                    str = "SHAPE";
                                                    break;
                                                case Barcode.SMS /* 6 */:
                                                    str = "TEXT";
                                                    break;
                                                default:
                                                    str = "UNKNOWN";
                                                    break;
                                            }
                                            bfq.a("Unknown layer type ".concat(str));
                                            bdmVar = null;
                                        } else {
                                            bdmVar = new bdu(azwVar, bdoVar2);
                                        }
                                    } else {
                                        bdmVar = new bdq(azwVar, bdoVar2, this, azjVar);
                                    }
                                } else {
                                    bdmVar = new bdp(azwVar, bdoVar2);
                                }
                            } else {
                                bdmVar = new bdn(azwVar, bdoVar2);
                            }
                        } else {
                            bdmVar = new bdr(azwVar, bdoVar2);
                        }
                    } else {
                        bdmVar = new bdm(azwVar, bdoVar2, (List) azjVar.a.get(bdoVar2.f), azjVar);
                    }
                    if (bdmVar != null) {
                        pxVar.f(bdmVar.c.d, bdmVar);
                        if (bdlVar2 != null) {
                            bdlVar2.e = bdmVar;
                            bdlVar2 = null;
                        } else {
                            this.l.add(0, bdmVar);
                            int i3 = bdoVar2.u;
                            int i4 = i3 - 1;
                            if (i3 != 0) {
                                if (i4 == 1 || i4 == 2) {
                                    bdlVar2 = bdmVar;
                                }
                            } else {
                                throw null;
                            }
                        }
                    }
                    size--;
                } else {
                    throw null;
                }
            } else {
                for (int i5 = 0; i5 < pxVar.a(); i5++) {
                    bdl bdlVar3 = (bdl) pxVar.c(pxVar.b(i5));
                    if (bdlVar3 != null && (bdlVar = (bdl) pxVar.c(bdlVar3.c.e)) != null) {
                        bdlVar3.f = bdlVar;
                    }
                }
                return;
            }
        }
    }

    @Override // defpackage.bdl, defpackage.bcf
    public final void a(Object obj, bga bgaVar) {
        super.a(obj, bgaVar);
        if (obj == baa.E) {
            bby bbyVar = new bby(bgaVar);
            this.k = bbyVar;
            bbyVar.h(this);
            i(this.k);
        }
    }

    @Override // defpackage.bdl, defpackage.bam
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        super.c(rectF, matrix, z);
        int size = this.l.size();
        while (true) {
            size--;
            if (size >= 0) {
                this.m.set(0.0f, 0.0f, 0.0f, 0.0f);
                ((bdl) this.l.get(size)).c(this.m, this.a, true);
                rectF.union(this.m);
            } else {
                return;
            }
        }
    }

    @Override // defpackage.bdl
    public final void j(Canvas canvas, Matrix matrix, int i) {
        bdo bdoVar = this.c;
        this.n.set(0.0f, 0.0f, bdoVar.n, bdoVar.o);
        matrix.mapRect(this.n);
        canvas.save();
        int size = this.l.size();
        while (true) {
            size--;
            if (size >= 0) {
                if ((!this.j && "__container".equals(this.c.c)) || this.n.isEmpty() || canvas.clipRect(this.n)) {
                    ((bdl) this.l.get(size)).b(canvas, matrix, i);
                }
            } else {
                canvas.restore();
                ayz.a();
                return;
            }
        }
    }

    @Override // defpackage.bdl
    public final void l(bce bceVar, int i, List list, bce bceVar2) {
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            ((bdl) this.l.get(i2)).e(bceVar, i, list, bceVar2);
        }
    }

    @Override // defpackage.bdl
    public final void m(float f) {
        super.m(f);
        if (this.k != null) {
            f = ((((Float) this.k.e()).floatValue() * this.c.b.j) - this.c.b.h) / (this.b.a.b() + 0.01f);
        }
        if (this.k == null) {
            bdo bdoVar = this.c;
            f -= bdoVar.m / bdoVar.b.b();
        }
        bdo bdoVar2 = this.c;
        if (bdoVar2.l != 0.0f && !"__container".equals(bdoVar2.c)) {
            f /= this.c.l;
        }
        int size = this.l.size();
        while (true) {
            size--;
            if (size >= 0) {
                ((bdl) this.l.get(size)).m(f);
            } else {
                return;
            }
        }
    }
}
