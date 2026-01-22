package defpackage;
/* compiled from: PG */
/* renamed from: mqr  reason: default package */
/* loaded from: classes.dex */
public enum mqr {
    DOUBLE(mqs.DOUBLE, 1),
    FLOAT(mqs.FLOAT, 5),
    INT64(mqs.LONG, 0),
    UINT64(mqs.LONG, 0),
    INT32(mqs.INT, 0),
    FIXED64(mqs.LONG, 1),
    FIXED32(mqs.INT, 5),
    BOOL(mqs.BOOLEAN, 0),
    STRING(mqs.STRING, 2),
    GROUP(mqs.MESSAGE, 3),
    MESSAGE(mqs.MESSAGE, 2),
    BYTES(mqs.BYTE_STRING, 2),
    UINT32(mqs.INT, 0),
    ENUM(mqs.ENUM, 0),
    SFIXED32(mqs.INT, 5),
    SFIXED64(mqs.LONG, 1),
    SINT32(mqs.INT, 0),
    SINT64(mqs.LONG, 0);
    
    public final mqs s;
    public final int t;

    mqr(mqs mqsVar, int i) {
        this.s = mqsVar;
        this.t = i;
    }
}
