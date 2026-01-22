package androidx.recyclerview.widget;

import androidx.recyclerview.widget.a;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    final a f5124a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface a {
        void a(a.b bVar);

        a.b b(int i10, int i11, int i12, Object obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(a aVar) {
        this.f5124a = aVar;
    }

    private int a(List<a.b> list) {
        boolean z9 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f5001a != 8) {
                z9 = true;
            } else if (z9) {
                return size;
            }
        }
        return -1;
    }

    private void c(List<a.b> list, int i10, a.b bVar, int i11, a.b bVar2) {
        int i12 = bVar.f5004d;
        int i13 = bVar2.f5002b;
        int i14 = i12 < i13 ? -1 : 0;
        int i15 = bVar.f5002b;
        if (i15 < i13) {
            i14++;
        }
        if (i13 <= i15) {
            bVar.f5002b = i15 + bVar2.f5004d;
        }
        int i16 = bVar2.f5002b;
        if (i16 <= i12) {
            bVar.f5004d = i12 + bVar2.f5004d;
        }
        bVar2.f5002b = i16 + i14;
        list.set(i10, bVar2);
        list.set(i11, bVar);
    }

    private void d(List<a.b> list, int i10, int i11) {
        a.b bVar = list.get(i10);
        a.b bVar2 = list.get(i11);
        int i12 = bVar2.f5001a;
        if (i12 == 1) {
            c(list, i10, bVar, i11, bVar2);
        } else if (i12 == 2) {
            e(list, i10, bVar, i11, bVar2);
        } else if (i12 != 4) {
        } else {
            f(list, i10, bVar, i11, bVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(List<a.b> list) {
        while (true) {
            int a10 = a(list);
            if (a10 == -1) {
                return;
            }
            d(list, a10, a10 + 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x009d, code lost:
        if (r0 > r14.f5002b) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00c7, code lost:
        if (r0 >= r14.f5002b) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c9, code lost:
        r12.f5004d = r0 - r14.f5004d;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void e(List<a.b> list, int i10, a.b bVar, int i11, a.b bVar2) {
        boolean z9;
        int i12;
        int i13 = bVar.f5002b;
        int i14 = bVar.f5004d;
        boolean z10 = false;
        int i15 = bVar2.f5002b;
        if (i13 < i14) {
            if (i15 == i13 && bVar2.f5004d == i14 - i13) {
                z9 = false;
                z10 = true;
            } else {
                z9 = false;
            }
        } else if (i15 == i14 + 1 && bVar2.f5004d == i13 - i14) {
            z9 = true;
            z10 = true;
        } else {
            z9 = true;
        }
        int i16 = bVar2.f5002b;
        if (i14 < i16) {
            bVar2.f5002b = i16 - 1;
        } else {
            int i17 = bVar2.f5004d;
            if (i14 < i16 + i17) {
                bVar2.f5004d = i17 - 1;
                bVar.f5001a = 2;
                bVar.f5004d = 1;
                if (bVar2.f5004d == 0) {
                    list.remove(i11);
                    this.f5124a.a(bVar2);
                    return;
                }
                return;
            }
        }
        int i18 = bVar.f5002b;
        int i19 = bVar2.f5002b;
        a.b bVar3 = null;
        if (i18 <= i19) {
            bVar2.f5002b = i19 + 1;
        } else {
            int i20 = bVar2.f5004d;
            if (i18 < i19 + i20) {
                bVar3 = this.f5124a.b(2, i18 + 1, (i19 + i20) - i18, null);
                bVar2.f5004d = bVar.f5002b - bVar2.f5002b;
            }
        }
        if (z10) {
            list.set(i10, bVar2);
            list.remove(i11);
            this.f5124a.a(bVar);
            return;
        }
        if (z9) {
            if (bVar3 != null) {
                int i21 = bVar.f5002b;
                if (i21 > bVar3.f5002b) {
                    bVar.f5002b = i21 - bVar3.f5004d;
                }
                int i22 = bVar.f5004d;
                if (i22 > bVar3.f5002b) {
                    bVar.f5004d = i22 - bVar3.f5004d;
                }
            }
            int i23 = bVar.f5002b;
            if (i23 > bVar2.f5002b) {
                bVar.f5002b = i23 - bVar2.f5004d;
            }
            i12 = bVar.f5004d;
        } else {
            if (bVar3 != null) {
                int i24 = bVar.f5002b;
                if (i24 >= bVar3.f5002b) {
                    bVar.f5002b = i24 - bVar3.f5004d;
                }
                int i25 = bVar.f5004d;
                if (i25 >= bVar3.f5002b) {
                    bVar.f5004d = i25 - bVar3.f5004d;
                }
            }
            int i26 = bVar.f5002b;
            if (i26 >= bVar2.f5002b) {
                bVar.f5002b = i26 - bVar2.f5004d;
            }
            i12 = bVar.f5004d;
        }
        list.set(i10, bVar2);
        if (bVar.f5002b != bVar.f5004d) {
            list.set(i11, bVar);
        } else {
            list.remove(i11);
        }
        if (bVar3 != null) {
            list.add(i10, bVar3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void f(List<a.b> list, int i10, a.b bVar, int i11, a.b bVar2) {
        a.b b10;
        int i12;
        int i13;
        int i14 = bVar.f5004d;
        int i15 = bVar2.f5002b;
        a.b bVar3 = null;
        if (i14 < i15) {
            bVar2.f5002b = i15 - 1;
        } else {
            int i16 = bVar2.f5004d;
            if (i14 < i15 + i16) {
                bVar2.f5004d = i16 - 1;
                b10 = this.f5124a.b(4, bVar.f5002b, 1, bVar2.f5003c);
                i12 = bVar.f5002b;
                i13 = bVar2.f5002b;
                if (i12 > i13) {
                    bVar2.f5002b = i13 + 1;
                } else {
                    int i17 = bVar2.f5004d;
                    if (i12 < i13 + i17) {
                        int i18 = (i13 + i17) - i12;
                        bVar3 = this.f5124a.b(4, i12 + 1, i18, bVar2.f5003c);
                        bVar2.f5004d -= i18;
                    }
                }
                list.set(i11, bVar);
                if (bVar2.f5004d <= 0) {
                    list.set(i10, bVar2);
                } else {
                    list.remove(i10);
                    this.f5124a.a(bVar2);
                }
                if (b10 != null) {
                    list.add(i10, b10);
                }
                if (bVar3 == null) {
                    list.add(i10, bVar3);
                    return;
                }
                return;
            }
        }
        b10 = null;
        i12 = bVar.f5002b;
        i13 = bVar2.f5002b;
        if (i12 > i13) {
        }
        list.set(i11, bVar);
        if (bVar2.f5004d <= 0) {
        }
        if (b10 != null) {
        }
        if (bVar3 == null) {
        }
    }
}
