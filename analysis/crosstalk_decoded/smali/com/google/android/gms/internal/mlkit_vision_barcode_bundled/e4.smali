.class public final Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u4;


# static fields
.field public static final zza:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;

.field private static final zzd:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;


# instance fields
.field private zze:I

.field private zzf:Ljava/lang/String;

.field private zzg:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

.field private zzh:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

.field private zzi:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

.field private zzj:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n9;

.field private zzk:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;

.field private zzl:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/ba;

.field private zzm:B


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v2, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;

    invoke-direct {v2}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;-><init>()V

    sput-object v2, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;->zzd:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;

    const-class v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;

    invoke-static {v0, v2}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->B(Ljava/lang/Class;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;)V

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n9;->K()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n9;

    move-result-object v0

    sget-object v5, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;->zzk:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;

    const-class v6, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;

    const/4 v3, 0x0

    const v4, 0xba4a86

    move-object v1, v2

    invoke-static/range {v0 .. v6}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->m(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Ljava/lang/Object;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k3;ILcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;Ljava/lang/Class;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;

    move-result-object v0

    sput-object v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;->zza:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;-><init>()V

    const/4 v0, 0x2

    iput-byte v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;->zzm:B

    const-string v0, ""

    iput-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;->zzf:Ljava/lang/String;

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->v()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;->zzg:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->v()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;->zzh:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->v()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;->zzi:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    return-void
.end method

.method static synthetic I()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;
    .locals 1

    sget-object v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;->zzd:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;

    return-object v0
.end method


# virtual methods
.method protected final H(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    const-class p3, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/i8;

    add-int/lit8 p1, p1, -0x1

    if-eqz p1, :cond_5

    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x5

    const/4 v3, 0x4

    const/4 v4, 0x3

    const/4 v5, 0x2

    if-eq p1, v5, :cond_4

    if-eq p1, v4, :cond_3

    const/4 p3, 0x0

    if-eq p1, v3, :cond_2

    if-eq p1, v2, :cond_1

    if-nez p2, :cond_0

    const/4 v0, 0x0

    :cond_0
    iput-byte v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;->zzm:B

    return-object p3

    :cond_1
    sget-object p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;->zzd:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;

    return-object p1

    :cond_2
    new-instance p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e3;

    invoke-direct {p1, p3}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e3;-><init>(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/d2;)V

    return-object p1

    :cond_3
    new-instance p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;

    invoke-direct {p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;-><init>()V

    return-object p1

    :cond_4
    const/16 p1, 0xb

    new-array p1, p1, [Ljava/lang/Object;

    const-string p2, "zze"

    aput-object p2, p1, v1

    const-string p2, "zzg"

    aput-object p2, p1, v0

    aput-object p3, p1, v5

    const-string p2, "zzi"

    aput-object p2, p1, v4

    aput-object p3, p1, v3

    const-string p2, "zzh"

    aput-object p2, p1, v2

    const/4 p2, 0x6

    const-class p3, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p9;

    aput-object p3, p1, p2

    const/4 p2, 0x7

    const-string p3, "zzj"

    aput-object p3, p1, p2

    const/16 p2, 0x8

    const-string p3, "zzf"

    aput-object p3, p1, p2

    const/16 p2, 0x9

    const-string p3, "zzk"

    aput-object p3, p1, p2

    const/16 p2, 0xa

    const-string p3, "zzl"

    aput-object p3, p1, p2

    sget-object p2, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;->zzd:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;

    const-string p3, "\u0001\u0007\u0000\u0001\u0002\u01f4\u0007\u0000\u0003\u0004\u0002\u041b\u0005\u041b\u0006\u001b\u0008\u1409\u0001\n\u1008\u0000\u000b\u1409\u0002\u01f4\u1009\u0003"

    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->y(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_5
    iget-byte p1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e4;->zzm:B

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method
