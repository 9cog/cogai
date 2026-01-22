.class public final enum Lq3/pd;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lq3/p2;


# static fields
.field public static final enum zza:Lq3/pd;

.field public static final enum zzb:Lq3/pd;

.field public static final enum zzc:Lq3/pd;

.field public static final enum zzd:Lq3/pd;

.field public static final enum zze:Lq3/pd;

.field public static final enum zzf:Lq3/pd;

.field public static final enum zzg:Lq3/pd;

.field public static final enum zzh:Lq3/pd;

.field public static final enum zzi:Lq3/pd;

.field public static final enum zzj:Lq3/pd;

.field public static final enum zzk:Lq3/pd;

.field public static final enum zzl:Lq3/pd;

.field public static final enum zzm:Lq3/pd;

.field public static final enum zzn:Lq3/pd;

.field private static final synthetic zzo:[Lq3/pd;


# instance fields
.field private final zzp:I


# direct methods
.method static constructor <clinit>()V
    .locals 17

    new-instance v0, Lq3/pd;

    const-string v1, "FORMAT_UNKNOWN"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lq3/pd;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lq3/pd;->zza:Lq3/pd;

    new-instance v1, Lq3/pd;

    const-string v3, "FORMAT_CODE_128"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4, v4}, Lq3/pd;-><init>(Ljava/lang/String;II)V

    sput-object v1, Lq3/pd;->zzb:Lq3/pd;

    new-instance v3, Lq3/pd;

    const-string v5, "FORMAT_CODE_39"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6, v6}, Lq3/pd;-><init>(Ljava/lang/String;II)V

    sput-object v3, Lq3/pd;->zzc:Lq3/pd;

    new-instance v5, Lq3/pd;

    const-string v7, "FORMAT_CODE_93"

    const/4 v8, 0x3

    const/4 v9, 0x4

    invoke-direct {v5, v7, v8, v9}, Lq3/pd;-><init>(Ljava/lang/String;II)V

    sput-object v5, Lq3/pd;->zzd:Lq3/pd;

    new-instance v7, Lq3/pd;

    const-string v10, "FORMAT_CODABAR"

    const/16 v11, 0x8

    invoke-direct {v7, v10, v9, v11}, Lq3/pd;-><init>(Ljava/lang/String;II)V

    sput-object v7, Lq3/pd;->zze:Lq3/pd;

    new-instance v10, Lq3/pd;

    const-string v12, "FORMAT_DATA_MATRIX"

    const/4 v13, 0x5

    const/16 v14, 0x10

    invoke-direct {v10, v12, v13, v14}, Lq3/pd;-><init>(Ljava/lang/String;II)V

    sput-object v10, Lq3/pd;->zzf:Lq3/pd;

    new-instance v12, Lq3/pd;

    const-string v14, "FORMAT_EAN_13"

    const/4 v15, 0x6

    const/16 v13, 0x20

    invoke-direct {v12, v14, v15, v13}, Lq3/pd;-><init>(Ljava/lang/String;II)V

    sput-object v12, Lq3/pd;->zzg:Lq3/pd;

    new-instance v13, Lq3/pd;

    const-string v14, "FORMAT_EAN_8"

    const/4 v15, 0x7

    const/16 v9, 0x40

    invoke-direct {v13, v14, v15, v9}, Lq3/pd;-><init>(Ljava/lang/String;II)V

    sput-object v13, Lq3/pd;->zzh:Lq3/pd;

    new-instance v9, Lq3/pd;

    const-string v14, "FORMAT_ITF"

    const/16 v15, 0x80

    invoke-direct {v9, v14, v11, v15}, Lq3/pd;-><init>(Ljava/lang/String;II)V

    sput-object v9, Lq3/pd;->zzi:Lq3/pd;

    new-instance v14, Lq3/pd;

    const-string v15, "FORMAT_QR_CODE"

    const/16 v11, 0x9

    const/16 v8, 0x100

    invoke-direct {v14, v15, v11, v8}, Lq3/pd;-><init>(Ljava/lang/String;II)V

    sput-object v14, Lq3/pd;->zzj:Lq3/pd;

    new-instance v8, Lq3/pd;

    const-string v15, "FORMAT_UPC_A"

    const/16 v11, 0xa

    const/16 v6, 0x200

    invoke-direct {v8, v15, v11, v6}, Lq3/pd;-><init>(Ljava/lang/String;II)V

    sput-object v8, Lq3/pd;->zzk:Lq3/pd;

    new-instance v6, Lq3/pd;

    const-string v15, "FORMAT_UPC_E"

    const/16 v11, 0xb

    const/16 v4, 0x400

    invoke-direct {v6, v15, v11, v4}, Lq3/pd;-><init>(Ljava/lang/String;II)V

    sput-object v6, Lq3/pd;->zzl:Lq3/pd;

    new-instance v4, Lq3/pd;

    const-string v15, "FORMAT_PDF417"

    const/16 v11, 0xc

    const/16 v2, 0x800

    invoke-direct {v4, v15, v11, v2}, Lq3/pd;-><init>(Ljava/lang/String;II)V

    sput-object v4, Lq3/pd;->zzm:Lq3/pd;

    new-instance v2, Lq3/pd;

    const-string v15, "FORMAT_AZTEC"

    const/16 v11, 0xd

    move-object/from16 v16, v4

    const/16 v4, 0x1000

    invoke-direct {v2, v15, v11, v4}, Lq3/pd;-><init>(Ljava/lang/String;II)V

    sput-object v2, Lq3/pd;->zzn:Lq3/pd;

    const/16 v4, 0xe

    new-array v4, v4, [Lq3/pd;

    const/4 v15, 0x0

    aput-object v0, v4, v15

    const/4 v0, 0x1

    aput-object v1, v4, v0

    const/4 v0, 0x2

    aput-object v3, v4, v0

    const/4 v0, 0x3

    aput-object v5, v4, v0

    const/4 v0, 0x4

    aput-object v7, v4, v0

    const/4 v0, 0x5

    aput-object v10, v4, v0

    const/4 v0, 0x6

    aput-object v12, v4, v0

    const/4 v0, 0x7

    aput-object v13, v4, v0

    const/16 v0, 0x8

    aput-object v9, v4, v0

    const/16 v0, 0x9

    aput-object v14, v4, v0

    const/16 v0, 0xa

    aput-object v8, v4, v0

    const/16 v0, 0xb

    aput-object v6, v4, v0

    const/16 v0, 0xc

    aput-object v16, v4, v0

    aput-object v2, v4, v11

    sput-object v4, Lq3/pd;->zzo:[Lq3/pd;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lq3/pd;->zzp:I

    return-void
.end method

.method public static values()[Lq3/pd;
    .locals 1

    sget-object v0, Lq3/pd;->zzo:[Lq3/pd;

    invoke-virtual {v0}, [Lq3/pd;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lq3/pd;

    return-object v0
.end method


# virtual methods
.method public final zza()I
    .locals 1

    iget v0, p0, Lq3/pd;->zzp:I

    return v0
.end method
