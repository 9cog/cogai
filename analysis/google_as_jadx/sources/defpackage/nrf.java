package defpackage;
/* compiled from: PG */
/* renamed from: nrf  reason: default package */
/* loaded from: classes.dex */
public enum nrf {
    NO_ERROR(0, nkf.k),
    PROTOCOL_ERROR(1, nkf.j),
    INTERNAL_ERROR(2, nkf.j),
    FLOW_CONTROL_ERROR(3, nkf.j),
    SETTINGS_TIMEOUT(4, nkf.j),
    STREAM_CLOSED(5, nkf.j),
    FRAME_SIZE_ERROR(6, nkf.j),
    REFUSED_STREAM(7, nkf.k),
    CANCEL(8, nkf.c),
    COMPRESSION_ERROR(9, nkf.j),
    CONNECT_ERROR(10, nkf.j),
    ENHANCE_YOUR_CALM(11, nkf.g.f("Bandwidth exhausted")),
    INADEQUATE_SECURITY(12, nkf.f.f("Permission denied as protocol is not secure enough to call")),
    HTTP_1_1_REQUIRED(13, nkf.d);
    
    public static final nrf[] o;
    public final nkf p;
    private final int r;

    static {
        nrf[] values = values();
        nrf[] nrfVarArr = new nrf[((int) values[values.length - 1].a()) + 1];
        for (nrf nrfVar : values) {
            nrfVarArr[(int) nrfVar.a()] = nrfVar;
        }
        o = nrfVarArr;
    }

    nrf(int i, nkf nkfVar) {
        this.r = i;
        String concat = "HTTP/2 error code: ".concat(String.valueOf(name()));
        String str = nkfVar.o;
        if (str != null) {
            concat = concat + " (" + str + ")";
        }
        this.p = nkfVar.f(concat);
    }

    public final long a() {
        return this.r;
    }
}
