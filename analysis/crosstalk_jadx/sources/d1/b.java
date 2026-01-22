package d1;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
/* loaded from: classes.dex */
class b {

    /* loaded from: classes.dex */
    public interface a<T> {
        void a(T t9, Rect rect);
    }

    /* renamed from: d1.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0107b<T, V> {
        V a(T t9, int i10);

        int b(T t9);
    }

    /* loaded from: classes.dex */
    private static class c<T> implements Comparator<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Rect f8305a = new Rect();

        /* renamed from: b  reason: collision with root package name */
        private final Rect f8306b = new Rect();

        /* renamed from: c  reason: collision with root package name */
        private final boolean f8307c;

        /* renamed from: d  reason: collision with root package name */
        private final a<T> f8308d;

        c(boolean z9, a<T> aVar) {
            this.f8307c = z9;
            this.f8308d = aVar;
        }

        @Override // java.util.Comparator
        public int compare(T t9, T t10) {
            Rect rect = this.f8305a;
            Rect rect2 = this.f8306b;
            this.f8308d.a(t9, rect);
            this.f8308d.a(t10, rect2);
            int i10 = rect.top;
            int i11 = rect2.top;
            if (i10 < i11) {
                return -1;
            }
            if (i10 > i11) {
                return 1;
            }
            int i12 = rect.left;
            int i13 = rect2.left;
            if (i12 < i13) {
                return this.f8307c ? 1 : -1;
            } else if (i12 > i13) {
                return this.f8307c ? -1 : 1;
            } else {
                int i14 = rect.bottom;
                int i15 = rect2.bottom;
                if (i14 < i15) {
                    return -1;
                }
                if (i14 > i15) {
                    return 1;
                }
                int i16 = rect.right;
                int i17 = rect2.right;
                if (i16 < i17) {
                    return this.f8307c ? 1 : -1;
                } else if (i16 > i17) {
                    return this.f8307c ? -1 : 1;
                } else {
                    return 0;
                }
            }
        }
    }

    private static boolean a(int i10, Rect rect, Rect rect2, Rect rect3) {
        boolean b10 = b(i10, rect, rect2);
        if (b(i10, rect, rect3) || !b10) {
            return false;
        }
        return !j(i10, rect, rect3) || i10 == 17 || i10 == 66 || k(i10, rect, rect2) < m(i10, rect, rect3);
    }

    private static boolean b(int i10, Rect rect, Rect rect2) {
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <L, T> T c(L l10, InterfaceC0107b<L, T> interfaceC0107b, a<T> aVar, T t9, Rect rect, int i10) {
        int width;
        int b10;
        int height;
        Rect rect2 = new Rect(rect);
        if (i10 != 17) {
            if (i10 == 33) {
                height = rect.height() + 1;
            } else if (i10 == 66) {
                width = -(rect.width() + 1);
            } else if (i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            } else {
                height = -(rect.height() + 1);
            }
            rect2.offset(0, height);
            T t10 = null;
            b10 = interfaceC0107b.b(l10);
            Rect rect3 = new Rect();
            for (int i11 = 0; i11 < b10; i11++) {
                T a10 = interfaceC0107b.a(l10, i11);
                if (a10 != t9) {
                    aVar.a(a10, rect3);
                    if (h(i10, rect, rect3, rect2)) {
                        rect2.set(rect3);
                        t10 = a10;
                    }
                }
            }
            return t10;
        }
        width = rect.width() + 1;
        rect2.offset(width, 0);
        T t102 = null;
        b10 = interfaceC0107b.b(l10);
        Rect rect32 = new Rect();
        while (i11 < b10) {
        }
        return t102;
    }

    public static <L, T> T d(L l10, InterfaceC0107b<L, T> interfaceC0107b, a<T> aVar, T t9, int i10, boolean z9, boolean z10) {
        int b10 = interfaceC0107b.b(l10);
        ArrayList arrayList = new ArrayList(b10);
        for (int i11 = 0; i11 < b10; i11++) {
            arrayList.add(interfaceC0107b.a(l10, i11));
        }
        Collections.sort(arrayList, new c(z9, aVar));
        if (i10 != 1) {
            if (i10 == 2) {
                return (T) e(t9, arrayList, z10);
            }
            throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
        }
        return (T) f(t9, arrayList, z10);
    }

    private static <T> T e(T t9, ArrayList<T> arrayList, boolean z9) {
        int size = arrayList.size();
        int lastIndexOf = (t9 == null ? -1 : arrayList.lastIndexOf(t9)) + 1;
        if (lastIndexOf < size) {
            return arrayList.get(lastIndexOf);
        }
        if (!z9 || size <= 0) {
            return null;
        }
        return arrayList.get(0);
    }

    private static <T> T f(T t9, ArrayList<T> arrayList, boolean z9) {
        int size = arrayList.size();
        int indexOf = (t9 == null ? size : arrayList.indexOf(t9)) - 1;
        if (indexOf >= 0) {
            return arrayList.get(indexOf);
        }
        if (!z9 || size <= 0) {
            return null;
        }
        return arrayList.get(size - 1);
    }

    private static int g(int i10, int i11) {
        return (i10 * 13 * i10) + (i11 * i11);
    }

    private static boolean h(int i10, Rect rect, Rect rect2, Rect rect3) {
        if (i(rect, rect2, i10)) {
            if (i(rect, rect3, i10) && !a(i10, rect, rect2, rect3)) {
                return !a(i10, rect, rect3, rect2) && g(k(i10, rect, rect2), o(i10, rect, rect2)) < g(k(i10, rect, rect3), o(i10, rect, rect3));
            }
            return true;
        }
        return false;
    }

    private static boolean i(Rect rect, Rect rect2, int i10) {
        if (i10 == 17) {
            int i11 = rect.right;
            int i12 = rect2.right;
            return (i11 > i12 || rect.left >= i12) && rect.left > rect2.left;
        } else if (i10 == 33) {
            int i13 = rect.bottom;
            int i14 = rect2.bottom;
            return (i13 > i14 || rect.top >= i14) && rect.top > rect2.top;
        } else if (i10 == 66) {
            int i15 = rect.left;
            int i16 = rect2.left;
            return (i15 < i16 || rect.right <= i16) && rect.right < rect2.right;
        } else if (i10 == 130) {
            int i17 = rect.top;
            int i18 = rect2.top;
            return (i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom;
        } else {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
    }

    private static boolean j(int i10, Rect rect, Rect rect2) {
        if (i10 == 17) {
            return rect.left >= rect2.right;
        } else if (i10 == 33) {
            return rect.top >= rect2.bottom;
        } else if (i10 == 66) {
            return rect.right <= rect2.left;
        } else if (i10 == 130) {
            return rect.bottom <= rect2.top;
        } else {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
    }

    private static int k(int i10, Rect rect, Rect rect2) {
        return Math.max(0, l(i10, rect, rect2));
    }

    private static int l(int i10, Rect rect, Rect rect2) {
        int i11;
        int i12;
        if (i10 == 17) {
            i11 = rect.left;
            i12 = rect2.right;
        } else if (i10 == 33) {
            i11 = rect.top;
            i12 = rect2.bottom;
        } else if (i10 == 66) {
            i11 = rect2.left;
            i12 = rect.right;
        } else if (i10 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        } else {
            i11 = rect2.top;
            i12 = rect.bottom;
        }
        return i11 - i12;
    }

    private static int m(int i10, Rect rect, Rect rect2) {
        return Math.max(1, n(i10, rect, rect2));
    }

    private static int n(int i10, Rect rect, Rect rect2) {
        int i11;
        int i12;
        if (i10 == 17) {
            i11 = rect.left;
            i12 = rect2.left;
        } else if (i10 == 33) {
            i11 = rect.top;
            i12 = rect2.top;
        } else if (i10 == 66) {
            i11 = rect2.right;
            i12 = rect.right;
        } else if (i10 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        } else {
            i11 = rect2.bottom;
            i12 = rect.bottom;
        }
        return i11 - i12;
    }

    private static int o(int i10, Rect rect, Rect rect2) {
        int height;
        int i11;
        int height2;
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            height = rect.left + (rect.width() / 2);
            i11 = rect2.left;
            height2 = rect2.width();
            return Math.abs(height - (i11 + (height2 / 2)));
        }
        height = rect.top + (rect.height() / 2);
        i11 = rect2.top;
        height2 = rect2.height();
        return Math.abs(height - (i11 + (height2 / 2)));
    }
}
