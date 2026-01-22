package defpackage;

import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: mcu  reason: default package */
/* loaded from: classes.dex */
public final class mcu extends AbstractMap implements Serializable {
    public static final Comparator a = new mcn();
    mct b;
    int c;
    int d;
    final mct e;
    private final Comparator f;
    private final boolean g;
    private mcp h;
    private mcr i;

    public mcu() {
        this(a, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x002f, code lost:
        if (r10 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x005a, code lost:
        if (r10 == false) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0080 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f(mct mctVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        while (mctVar != null) {
            mct mctVar2 = mctVar.b;
            mct mctVar3 = mctVar.c;
            boolean z2 = false;
            if (mctVar2 != null) {
                i = mctVar2.i;
            } else {
                i = 0;
            }
            if (mctVar3 != null) {
                i2 = mctVar3.i;
            } else {
                i2 = 0;
            }
            int i7 = i - i2;
            boolean z3 = true;
            if (i7 == -2) {
                mct mctVar4 = mctVar3.b;
                mct mctVar5 = mctVar3.c;
                if (mctVar5 != null) {
                    i5 = mctVar5.i;
                } else {
                    i5 = 0;
                }
                if (mctVar4 != null) {
                    i6 = mctVar4.i;
                } else {
                    i6 = 0;
                }
                int i8 = i6 - i5;
                if (i8 != -1) {
                    if (i8 != 0) {
                        z3 = z;
                    }
                    i(mctVar3);
                    h(mctVar);
                    if (!z3) {
                        return;
                    }
                } else {
                    z2 = z;
                }
                h(mctVar);
                z3 = z2;
                if (!z3) {
                }
            } else if (i7 == 2) {
                mct mctVar6 = mctVar2.b;
                mct mctVar7 = mctVar2.c;
                if (mctVar7 != null) {
                    i3 = mctVar7.i;
                } else {
                    i3 = 0;
                }
                if (mctVar6 != null) {
                    i4 = mctVar6.i;
                } else {
                    i4 = 0;
                }
                int i9 = i4 - i3;
                if (i9 != 1) {
                    if (i9 != 0) {
                        z3 = z;
                    }
                    h(mctVar2);
                    i(mctVar);
                    if (!z3) {
                        return;
                    }
                } else {
                    z2 = z;
                }
                i(mctVar);
                z3 = z2;
                if (!z3) {
                }
            } else if (i7 == 0) {
                mctVar.i = i + 1;
                if (z) {
                    return;
                }
            } else {
                mctVar.i = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            mctVar = mctVar.a;
        }
    }

    private final void g(mct mctVar, mct mctVar2) {
        mct mctVar3 = mctVar.a;
        mctVar.a = null;
        if (mctVar2 != null) {
            mctVar2.a = mctVar3;
        }
        if (mctVar3 != null) {
            if (mctVar3.b == mctVar) {
                mctVar3.b = mctVar2;
                return;
            } else {
                mctVar3.c = mctVar2;
                return;
            }
        }
        this.b = mctVar2;
    }

    private final void h(mct mctVar) {
        int i;
        int i2;
        mct mctVar2 = mctVar.b;
        mct mctVar3 = mctVar.c;
        mct mctVar4 = mctVar3.b;
        mct mctVar5 = mctVar3.c;
        mctVar.c = mctVar4;
        if (mctVar4 != null) {
            mctVar4.a = mctVar;
        }
        g(mctVar, mctVar3);
        mctVar3.b = mctVar;
        mctVar.a = mctVar3;
        int i3 = 0;
        if (mctVar2 != null) {
            i = mctVar2.i;
        } else {
            i = 0;
        }
        if (mctVar4 != null) {
            i2 = mctVar4.i;
        } else {
            i2 = 0;
        }
        int max = Math.max(i, i2) + 1;
        mctVar.i = max;
        if (mctVar5 != null) {
            i3 = mctVar5.i;
        }
        mctVar3.i = Math.max(max, i3) + 1;
    }

    private final void i(mct mctVar) {
        int i;
        int i2;
        mct mctVar2 = mctVar.b;
        mct mctVar3 = mctVar.c;
        mct mctVar4 = mctVar2.b;
        mct mctVar5 = mctVar2.c;
        mctVar.b = mctVar5;
        if (mctVar5 != null) {
            mctVar5.a = mctVar;
        }
        g(mctVar, mctVar2);
        mctVar2.c = mctVar;
        mctVar.a = mctVar2;
        int i3 = 0;
        if (mctVar3 != null) {
            i = mctVar3.i;
        } else {
            i = 0;
        }
        if (mctVar5 != null) {
            i2 = mctVar5.i;
        } else {
            i2 = 0;
        }
        int max = Math.max(i, i2) + 1;
        mctVar.i = max;
        if (mctVar4 != null) {
            i3 = mctVar4.i;
        }
        mctVar2.i = Math.max(max, i3) + 1;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object writeReplace() {
        return new LinkedHashMap(this);
    }

    final mct a(Object obj, boolean z) {
        int i;
        mct mctVar;
        Comparable comparable;
        mct mctVar2;
        Comparator comparator = this.f;
        mct mctVar3 = this.b;
        if (mctVar3 != null) {
            if (comparator == a) {
                comparable = (Comparable) obj;
            } else {
                comparable = null;
            }
            while (true) {
                if (comparable != null) {
                    i = comparable.compareTo(mctVar3.f);
                } else {
                    i = comparator.compare(obj, mctVar3.f);
                }
                if (i == 0) {
                    return mctVar3;
                }
                if (i < 0) {
                    mctVar2 = mctVar3.b;
                } else {
                    mctVar2 = mctVar3.c;
                }
                if (mctVar2 == null) {
                    break;
                }
                mctVar3 = mctVar2;
            }
        } else {
            i = 0;
        }
        if (!z) {
            return null;
        }
        mct mctVar4 = this.e;
        if (mctVar3 == null) {
            if (comparator == a && !(obj instanceof Comparable)) {
                throw new ClassCastException(String.valueOf(obj.getClass().getName()).concat(" is not Comparable"));
            }
            mctVar = new mct(this.g, null, obj, mctVar4, mctVar4.e);
            this.b = mctVar;
        } else {
            mctVar = new mct(this.g, mctVar3, obj, mctVar4, mctVar4.e);
            if (i < 0) {
                mctVar3.b = mctVar;
            } else {
                mctVar3.c = mctVar;
            }
            f(mctVar3, true);
        }
        this.c++;
        this.d++;
        return mctVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final mct b(Map.Entry entry) {
        mct c = c(entry.getKey());
        if (c != null && Objects.equals(c.h, entry.getValue())) {
            return c;
        }
        return null;
    }

    final mct c(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return a(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.b = null;
        this.c = 0;
        this.d++;
        mct mctVar = this.e;
        mctVar.e = mctVar;
        mctVar.d = mctVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (c(obj) != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final mct d(Object obj) {
        mct c = c(obj);
        if (c != null) {
            e(c, true);
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e(mct mctVar, boolean z) {
        mct mctVar2;
        mct mctVar3;
        int i;
        if (z) {
            mct mctVar4 = mctVar.e;
            mctVar4.d = mctVar.d;
            mctVar.d.e = mctVar4;
        }
        mct mctVar5 = mctVar.b;
        mct mctVar6 = mctVar.c;
        mct mctVar7 = mctVar.a;
        int i2 = 0;
        if (mctVar5 != null && mctVar6 != null) {
            if (mctVar5.i > mctVar6.i) {
                do {
                    mctVar3 = mctVar5;
                    mctVar5 = mctVar5.c;
                } while (mctVar5 != null);
            } else {
                do {
                    mctVar2 = mctVar6;
                    mctVar6 = mctVar6.b;
                } while (mctVar6 != null);
                mctVar3 = mctVar2;
            }
            e(mctVar3, false);
            mct mctVar8 = mctVar.b;
            if (mctVar8 != null) {
                i = mctVar8.i;
                mctVar3.b = mctVar8;
                mctVar8.a = mctVar3;
                mctVar.b = null;
            } else {
                i = 0;
            }
            mct mctVar9 = mctVar.c;
            if (mctVar9 != null) {
                i2 = mctVar9.i;
                mctVar3.c = mctVar9;
                mctVar9.a = mctVar3;
                mctVar.c = null;
            }
            mctVar3.i = Math.max(i, i2) + 1;
            g(mctVar, mctVar3);
            return;
        }
        if (mctVar5 != null) {
            g(mctVar, mctVar5);
            mctVar.b = null;
        } else if (mctVar6 != null) {
            g(mctVar, mctVar6);
            mctVar.c = null;
        } else {
            g(mctVar, null);
        }
        f(mctVar7, false);
        this.c--;
        this.d++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        mcp mcpVar = this.h;
        if (mcpVar != null) {
            return mcpVar;
        }
        mcp mcpVar2 = new mcp(this);
        this.h = mcpVar2;
        return mcpVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        mct c = c(obj);
        if (c != null) {
            return c.h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        mcr mcrVar = this.i;
        if (mcrVar != null) {
            return mcrVar;
        }
        mcr mcrVar2 = new mcr(this);
        this.i = mcrVar2;
        return mcrVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj != null) {
            if (obj2 == null && !this.g) {
                throw new NullPointerException("value == null");
            }
            mct a2 = a(obj, true);
            Object obj3 = a2.h;
            a2.h = obj2;
            return obj3;
        }
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        mct d = d(obj);
        if (d != null) {
            return d.h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.c;
    }

    public mcu(Comparator comparator, boolean z) {
        this.c = 0;
        this.d = 0;
        this.f = comparator;
        this.g = z;
        this.e = new mct(z);
    }
}
