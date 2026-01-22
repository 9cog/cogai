package defpackage;
/* compiled from: PG */
/* renamed from: okf  reason: default package */
/* loaded from: classes.dex */
public final class okf extends oec implements omg {
    public static final omn b = new omn();
    public final long a;

    public okf(long j) {
        super(b);
        this.a = j;
    }

    @Override // defpackage.omg
    public final /* synthetic */ Object bG(oeo oeoVar) {
        String str;
        int lastIndexOf;
        okg okgVar = (okg) oeoVar.get(okg.b);
        if (okgVar != null) {
            str = okgVar.a;
        } else {
            str = "coroutine";
        }
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        int o = ogy.o(name);
        ogo.e(name, "<this>");
        if (!(name instanceof String)) {
            lastIndexOf = ogy.C(name, " @", o, 0, true);
        } else {
            lastIndexOf = name.lastIndexOf(" @", o);
        }
        if (lastIndexOf < 0) {
            lastIndexOf = name.length();
        }
        StringBuilder sb = new StringBuilder(str.length() + lastIndexOf + 10);
        String substring = name.substring(0, lastIndexOf);
        ogo.d(substring, "substring(...)");
        sb.append(substring);
        sb.append(" @");
        sb.append(str);
        sb.append('#');
        sb.append(this.a);
        currentThread.setName(sb.toString());
        return name;
    }

    @Override // defpackage.omg
    public final /* bridge */ /* synthetic */ void bH(Object obj) {
        Thread.currentThread().setName((String) obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof okf) && this.a == ((okf) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return a.l(this.a);
    }

    public final String toString() {
        return "CoroutineId(" + this.a + ")";
    }
}
