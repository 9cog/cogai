package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
/* compiled from: PG */
/* renamed from: bat  reason: default package */
/* loaded from: classes.dex */
public final class bat implements bau, bar {
    private final Path a = new Path();
    private final Path b = new Path();
    private final Path c = new Path();
    private final List d = new ArrayList();
    private final bcz e;

    public bat(bcz bczVar) {
        this.e = bczVar;
    }

    private final void a(Path.Op op) {
        this.b.reset();
        this.a.reset();
        int size = this.d.size();
        while (true) {
            size--;
            if (size <= 0) {
                break;
            }
            bau bauVar = (bau) this.d.get(size);
            if (bauVar instanceof bal) {
                bal balVar = (bal) bauVar;
                List j = balVar.j();
                int size2 = j.size();
                while (true) {
                    size2--;
                    if (size2 >= 0) {
                        Path i = ((bau) j.get(size2)).i();
                        i.transform(balVar.h());
                        this.b.addPath(i);
                    }
                }
            } else {
                this.b.addPath(bauVar.i());
            }
        }
        bau bauVar2 = (bau) this.d.get(0);
        if (bauVar2 instanceof bal) {
            bal balVar2 = (bal) bauVar2;
            List j2 = balVar2.j();
            for (int i2 = 0; i2 < j2.size(); i2++) {
                Path i3 = ((bau) j2.get(i2)).i();
                i3.transform(balVar2.h());
                this.a.addPath(i3);
            }
        } else {
            this.a.set(bauVar2.i());
        }
        this.c.op(this.a, this.b, op);
    }

    @Override // defpackage.bak
    public final void f(List list, List list2) {
        for (int i = 0; i < this.d.size(); i++) {
            ((bau) this.d.get(i)).f(list, list2);
        }
    }

    @Override // defpackage.bak
    public final String g() {
        throw null;
    }

    @Override // defpackage.bar
    public final void h(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            bak bakVar = (bak) listIterator.previous();
            if (bakVar instanceof bau) {
                this.d.add((bau) bakVar);
                listIterator.remove();
            }
        }
    }

    @Override // defpackage.bau
    public final Path i() {
        this.c.reset();
        bcz bczVar = this.e;
        if (!bczVar.a) {
            int i = bczVar.b;
            if (i != 0) {
                int i2 = i - 1;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 == 4) {
                                    a(Path.Op.XOR);
                                }
                            } else {
                                a(Path.Op.INTERSECT);
                            }
                        } else {
                            a(Path.Op.REVERSE_DIFFERENCE);
                        }
                    } else {
                        a(Path.Op.UNION);
                    }
                } else {
                    for (int i3 = 0; i3 < this.d.size(); i3++) {
                        this.c.addPath(((bau) this.d.get(i3)).i());
                    }
                }
            } else {
                throw null;
            }
        }
        return this.c;
    }
}
