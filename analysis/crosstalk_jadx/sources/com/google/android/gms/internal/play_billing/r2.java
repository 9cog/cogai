package com.google.android.gms.internal.play_billing;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum zzb uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:391)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:320)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class r2 {
    public static final r2 zza;
    public static final r2 zzb;
    public static final r2 zzc;
    public static final r2 zzd;
    public static final r2 zze;
    public static final r2 zzf;
    public static final r2 zzg;
    public static final r2 zzh;
    public static final r2 zzi;
    public static final r2 zzj;
    private static final /* synthetic */ r2[] zzk;
    private final Class zzl;
    private final Class zzm;
    private final Object zzn;

    static {
        r2 r2Var = new r2("VOID", 0, Void.class, Void.class, null);
        zza = r2Var;
        Class cls = Integer.TYPE;
        r2 r2Var2 = new r2("INT", 1, cls, Integer.class, 0);
        zzb = r2Var2;
        r2 r2Var3 = new r2("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = r2Var3;
        r2 r2Var4 = new r2("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = r2Var4;
        r2 r2Var5 = new r2("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = r2Var5;
        r2 r2Var6 = new r2("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = r2Var6;
        r2 r2Var7 = new r2("STRING", 6, String.class, String.class, "");
        zzg = r2Var7;
        r2 r2Var8 = new r2("BYTE_STRING", 7, f1.class, f1.class, f1.f6798f);
        zzh = r2Var8;
        r2 r2Var9 = new r2("ENUM", 8, cls, Integer.class, null);
        zzi = r2Var9;
        r2 r2Var10 = new r2("MESSAGE", 9, Object.class, Object.class, null);
        zzj = r2Var10;
        zzk = new r2[]{r2Var, r2Var2, r2Var3, r2Var4, r2Var5, r2Var6, r2Var7, r2Var8, r2Var9, r2Var10};
    }

    private r2(String str, int i10, Class cls, Class cls2, Object obj) {
        this.zzl = cls;
        this.zzm = cls2;
        this.zzn = obj;
    }

    public static r2[] values() {
        return (r2[]) zzk.clone();
    }

    public final Class g() {
        return this.zzm;
    }
}
