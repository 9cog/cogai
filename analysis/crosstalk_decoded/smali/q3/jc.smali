.class public final enum Lq3/jc;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lq3/p2;


# static fields
.field public static final enum zza:Lq3/jc;

.field public static final enum zzb:Lq3/jc;

.field public static final enum zzc:Lq3/jc;

.field public static final enum zzd:Lq3/jc;

.field public static final enum zze:Lq3/jc;

.field public static final enum zzf:Lq3/jc;

.field public static final enum zzg:Lq3/jc;

.field public static final enum zzh:Lq3/jc;

.field public static final enum zzi:Lq3/jc;

.field public static final enum zzj:Lq3/jc;

.field private static final synthetic zzk:[Lq3/jc;


# instance fields
.field private final zzl:I


# direct methods
.method static constructor <clinit>()V
    .locals 16

    new-instance v0, Lq3/jc;

    const-string v1, "UNKNOWN_FORMAT"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lq3/jc;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lq3/jc;->zza:Lq3/jc;

    new-instance v1, Lq3/jc;

    const-string v3, "NV16"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4, v4}, Lq3/jc;-><init>(Ljava/lang/String;II)V

    sput-object v1, Lq3/jc;->zzb:Lq3/jc;

    new-instance v3, Lq3/jc;

    const-string v5, "NV21"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6, v6}, Lq3/jc;-><init>(Ljava/lang/String;II)V

    sput-object v3, Lq3/jc;->zzc:Lq3/jc;

    new-instance v5, Lq3/jc;

    const-string v7, "YV12"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8, v8}, Lq3/jc;-><init>(Ljava/lang/String;II)V

    sput-object v5, Lq3/jc;->zzd:Lq3/jc;

    new-instance v7, Lq3/jc;

    const-string v9, "YUV_420_888"

    const/4 v10, 0x4

    const/4 v11, 0x7

    invoke-direct {v7, v9, v10, v11}, Lq3/jc;-><init>(Ljava/lang/String;II)V

    sput-object v7, Lq3/jc;->zze:Lq3/jc;

    new-instance v9, Lq3/jc;

    const-string v12, "JPEG"

    const/4 v13, 0x5

    const/16 v14, 0x8

    invoke-direct {v9, v12, v13, v14}, Lq3/jc;-><init>(Ljava/lang/String;II)V

    sput-object v9, Lq3/jc;->zzf:Lq3/jc;

    new-instance v12, Lq3/jc;

    const-string v15, "BITMAP"

    const/4 v8, 0x6

    invoke-direct {v12, v15, v8, v10}, Lq3/jc;-><init>(Ljava/lang/String;II)V

    sput-object v12, Lq3/jc;->zzg:Lq3/jc;

    new-instance v15, Lq3/jc;

    const-string v10, "CM_SAMPLE_BUFFER_REF"

    invoke-direct {v15, v10, v11, v13}, Lq3/jc;-><init>(Ljava/lang/String;II)V

    sput-object v15, Lq3/jc;->zzh:Lq3/jc;

    new-instance v10, Lq3/jc;

    const-string v11, "UI_IMAGE"

    invoke-direct {v10, v11, v14, v8}, Lq3/jc;-><init>(Ljava/lang/String;II)V

    sput-object v10, Lq3/jc;->zzi:Lq3/jc;

    new-instance v11, Lq3/jc;

    const-string v14, "CV_PIXEL_BUFFER_REF"

    const/16 v8, 0x9

    invoke-direct {v11, v14, v8, v8}, Lq3/jc;-><init>(Ljava/lang/String;II)V

    sput-object v11, Lq3/jc;->zzj:Lq3/jc;

    const/16 v14, 0xa

    new-array v14, v14, [Lq3/jc;

    aput-object v0, v14, v2

    aput-object v1, v14, v4

    aput-object v3, v14, v6

    const/4 v0, 0x3

    aput-object v5, v14, v0

    const/4 v0, 0x4

    aput-object v7, v14, v0

    aput-object v9, v14, v13

    const/4 v0, 0x6

    aput-object v12, v14, v0

    const/4 v0, 0x7

    aput-object v15, v14, v0

    const/16 v0, 0x8

    aput-object v10, v14, v0

    aput-object v11, v14, v8

    sput-object v14, Lq3/jc;->zzk:[Lq3/jc;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lq3/jc;->zzl:I

    return-void
.end method

.method public static values()[Lq3/jc;
    .locals 1

    sget-object v0, Lq3/jc;->zzk:[Lq3/jc;

    invoke-virtual {v0}, [Lq3/jc;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lq3/jc;

    return-object v0
.end method


# virtual methods
.method public final zza()I
    .locals 1

    iget v0, p0, Lq3/jc;->zzl:I

    return v0
.end method
