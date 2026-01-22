package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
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
public final class t3 {
    public static final t3 zza;
    public static final t3 zzb;
    public static final t3 zzc;
    public static final t3 zzd;
    public static final t3 zze;
    public static final t3 zzf;
    public static final t3 zzg;
    public static final t3 zzh;
    public static final t3 zzi;
    public static final t3 zzj;
    private static final /* synthetic */ t3[] zzk;
    private final Class zzl;
    private final Class zzm;
    private final Object zzn;

    static {
        t3 t3Var = new t3("VOID", 0, Void.class, Void.class, null);
        zza = t3Var;
        Class cls = Integer.TYPE;
        t3 t3Var2 = new t3("INT", 1, cls, Integer.class, 0);
        zzb = t3Var2;
        t3 t3Var3 = new t3("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = t3Var3;
        t3 t3Var4 = new t3("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = t3Var4;
        t3 t3Var5 = new t3("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = t3Var5;
        t3 t3Var6 = new t3("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = t3Var6;
        t3 t3Var7 = new t3("STRING", 6, String.class, String.class, "");
        zzg = t3Var7;
        t3 t3Var8 = new t3("BYTE_STRING", 7, f2.class, f2.class, f2.f6535f);
        zzh = t3Var8;
        t3 t3Var9 = new t3("ENUM", 8, cls, Integer.class, null);
        zzi = t3Var9;
        t3 t3Var10 = new t3("MESSAGE", 9, Object.class, Object.class, null);
        zzj = t3Var10;
        zzk = new t3[]{t3Var, t3Var2, t3Var3, t3Var4, t3Var5, t3Var6, t3Var7, t3Var8, t3Var9, t3Var10};
    }

    private t3(String str, int i10, Class cls, Class cls2, Object obj) {
        this.zzl = cls;
        this.zzm = cls2;
        this.zzn = obj;
    }

    public static t3[] values() {
        return (t3[]) zzk.clone();
    }

    public final Class g() {
        return this.zzm;
    }
}
