package com.google.android.gms.internal.play_billing;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum zzc uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:391)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:320)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class f5 {
    public static final f5 zza;
    public static final f5 zzb;
    public static final f5 zzc;
    public static final f5 zzd;
    public static final f5 zze;
    public static final f5 zzf;
    public static final f5 zzg;
    public static final f5 zzh;
    public static final f5 zzi;
    public static final f5 zzj;
    public static final f5 zzk;
    public static final f5 zzl;
    public static final f5 zzm;
    public static final f5 zzn;
    public static final f5 zzo;
    public static final f5 zzp;
    public static final f5 zzq;
    public static final f5 zzr;
    private static final /* synthetic */ f5[] zzs;
    private final g5 zzt;

    static {
        f5 f5Var = new f5("DOUBLE", 0, g5.DOUBLE, 1);
        zza = f5Var;
        f5 f5Var2 = new f5("FLOAT", 1, g5.FLOAT, 5);
        zzb = f5Var2;
        g5 g5Var = g5.LONG;
        f5 f5Var3 = new f5("INT64", 2, g5Var, 0);
        zzc = f5Var3;
        f5 f5Var4 = new f5("UINT64", 3, g5Var, 0);
        zzd = f5Var4;
        g5 g5Var2 = g5.INT;
        f5 f5Var5 = new f5("INT32", 4, g5Var2, 0);
        zze = f5Var5;
        f5 f5Var6 = new f5("FIXED64", 5, g5Var, 1);
        zzf = f5Var6;
        f5 f5Var7 = new f5("FIXED32", 6, g5Var2, 5);
        zzg = f5Var7;
        f5 f5Var8 = new f5("BOOL", 7, g5.BOOLEAN, 0);
        zzh = f5Var8;
        f5 f5Var9 = new f5("STRING", 8, g5.STRING, 2);
        zzi = f5Var9;
        g5 g5Var3 = g5.MESSAGE;
        f5 f5Var10 = new f5("GROUP", 9, g5Var3, 3);
        zzj = f5Var10;
        f5 f5Var11 = new f5("MESSAGE", 10, g5Var3, 2);
        zzk = f5Var11;
        f5 f5Var12 = new f5("BYTES", 11, g5.BYTE_STRING, 2);
        zzl = f5Var12;
        f5 f5Var13 = new f5("UINT32", 12, g5Var2, 0);
        zzm = f5Var13;
        f5 f5Var14 = new f5("ENUM", 13, g5.ENUM, 0);
        zzn = f5Var14;
        f5 f5Var15 = new f5("SFIXED32", 14, g5Var2, 5);
        zzo = f5Var15;
        f5 f5Var16 = new f5("SFIXED64", 15, g5Var, 1);
        zzp = f5Var16;
        f5 f5Var17 = new f5("SINT32", 16, g5Var2, 0);
        zzq = f5Var17;
        f5 f5Var18 = new f5("SINT64", 17, g5Var, 0);
        zzr = f5Var18;
        zzs = new f5[]{f5Var, f5Var2, f5Var3, f5Var4, f5Var5, f5Var6, f5Var7, f5Var8, f5Var9, f5Var10, f5Var11, f5Var12, f5Var13, f5Var14, f5Var15, f5Var16, f5Var17, f5Var18};
    }

    private f5(String str, int i10, g5 g5Var, int i11) {
        this.zzt = g5Var;
    }

    public static f5[] values() {
        return (f5[]) zzs.clone();
    }

    public final g5 g() {
        return this.zzt;
    }
}
