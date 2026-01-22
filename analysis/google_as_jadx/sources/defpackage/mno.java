package defpackage;
/* compiled from: PG */
/* renamed from: mno  reason: default package */
/* loaded from: classes.dex */
public enum mno {
    DOUBLE(0, 1, mot.DOUBLE),
    FLOAT(1, 1, mot.FLOAT),
    INT64(2, 1, mot.LONG),
    UINT64(3, 1, mot.LONG),
    INT32(4, 1, mot.INT),
    FIXED64(5, 1, mot.LONG),
    FIXED32(6, 1, mot.INT),
    BOOL(7, 1, mot.BOOLEAN),
    STRING(8, 1, mot.STRING),
    MESSAGE(9, 1, mot.MESSAGE),
    BYTES(10, 1, mot.BYTE_STRING),
    UINT32(11, 1, mot.INT),
    ENUM(12, 1, mot.ENUM),
    SFIXED32(13, 1, mot.INT),
    SFIXED64(14, 1, mot.LONG),
    SINT32(15, 1, mot.INT),
    SINT64(16, 1, mot.LONG),
    GROUP(17, 1, mot.MESSAGE),
    DOUBLE_LIST(18, 2, mot.DOUBLE),
    FLOAT_LIST(19, 2, mot.FLOAT),
    INT64_LIST(20, 2, mot.LONG),
    UINT64_LIST(21, 2, mot.LONG),
    INT32_LIST(22, 2, mot.INT),
    FIXED64_LIST(23, 2, mot.LONG),
    FIXED32_LIST(24, 2, mot.INT),
    BOOL_LIST(25, 2, mot.BOOLEAN),
    STRING_LIST(26, 2, mot.STRING),
    MESSAGE_LIST(27, 2, mot.MESSAGE),
    BYTES_LIST(28, 2, mot.BYTE_STRING),
    UINT32_LIST(29, 2, mot.INT),
    ENUM_LIST(30, 2, mot.ENUM),
    SFIXED32_LIST(31, 2, mot.INT),
    SFIXED64_LIST(32, 2, mot.LONG),
    SINT32_LIST(33, 2, mot.INT),
    SINT64_LIST(34, 2, mot.LONG),
    DOUBLE_LIST_PACKED(35, 3, mot.DOUBLE),
    FLOAT_LIST_PACKED(36, 3, mot.FLOAT),
    INT64_LIST_PACKED(37, 3, mot.LONG),
    UINT64_LIST_PACKED(38, 3, mot.LONG),
    INT32_LIST_PACKED(39, 3, mot.INT),
    FIXED64_LIST_PACKED(40, 3, mot.LONG),
    FIXED32_LIST_PACKED(41, 3, mot.INT),
    BOOL_LIST_PACKED(42, 3, mot.BOOLEAN),
    UINT32_LIST_PACKED(43, 3, mot.INT),
    ENUM_LIST_PACKED(44, 3, mot.ENUM),
    SFIXED32_LIST_PACKED(45, 3, mot.INT),
    SFIXED64_LIST_PACKED(46, 3, mot.LONG),
    SINT32_LIST_PACKED(47, 3, mot.INT),
    SINT64_LIST_PACKED(48, 3, mot.LONG),
    GROUP_LIST(49, 2, mot.MESSAGE),
    MAP(50, 4, mot.VOID);
    
    private static final mno[] aa;
    public final int Z;

    static {
        mno[] values = values();
        aa = new mno[values.length];
        for (mno mnoVar : values) {
            aa[mnoVar.Z] = mnoVar;
        }
    }

    mno(int i, int i2, mot motVar) {
        this.Z = i;
        int i3 = i2 - 1;
        if (i3 == 1 || i3 == 3) {
            Class cls = motVar.k;
        }
        if (i2 == 1) {
            mot motVar2 = mot.VOID;
            motVar.ordinal();
        }
    }
}
