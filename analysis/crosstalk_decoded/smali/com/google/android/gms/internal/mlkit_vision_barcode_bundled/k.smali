.class public final Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u4;


# static fields
.field public static final zza:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;

.field private static final zzd:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/o3;

.field private static final zze:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;


# instance fields
.field private zzf:I

.field private zzg:Ljava/lang/String;

.field private zzh:Ljava/lang/String;

.field private zzi:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n3;

.field private zzj:Ljava/lang/String;

.field private zzk:Ljava/lang/String;

.field private zzl:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/ba;

.field private zzm:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n9;

.field private zzn:B


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h;

    invoke-direct {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h;-><init>()V

    sput-object v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;->zzd:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/o3;

    new-instance v3, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;

    invoke-direct {v3}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;-><init>()V

    sput-object v3, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;->zze:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;

    const-class v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;

    invoke-static {v0, v3}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->B(Ljava/lang/Class;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;)V

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n9;->K()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n9;

    move-result-object v1

    sget-object v6, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;->zzk:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;

    const-class v7, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;

    const/4 v4, 0x0

    const v5, 0x12660614

    move-object v2, v3

    invoke-static/range {v1 .. v7}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->m(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Ljava/lang/Object;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k3;ILcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;Ljava/lang/Class;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;

    move-result-object v0

    sput-object v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;->zza:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;

    return-void
.end method

.method private constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;-><init>()V

    const/4 v0, 0x2

    iput-byte v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;->zzn:B

    const-string v0, ""

    iput-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;->zzg:Ljava/lang/String;

    iput-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;->zzh:Ljava/lang/String;

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->u()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n3;

    move-result-object v1

    iput-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;->zzi:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n3;

    iput-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;->zzj:Ljava/lang/String;

    iput-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;->zzk:Ljava/lang/String;

    return-void
.end method

.method static synthetic I()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;
    .locals 1

    sget-object v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;->zze:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;

    return-object v0
.end method


# virtual methods
.method protected final H(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    add-int/lit8 p1, p1, -0x1

    if-eqz p1, :cond_5

    const/4 p3, 0x1

    const/4 v0, 0x0

    const/4 v1, 0x5

    const/4 v2, 0x4

    const/4 v3, 0x3

    const/4 v4, 0x2

    if-eq p1, v4, :cond_4

    if-eq p1, v3, :cond_3

    const/4 v3, 0x0

    if-eq p1, v2, :cond_2

    if-eq p1, v1, :cond_1

    if-nez p2, :cond_0

    const/4 p3, 0x0

    :cond_0
    iput-byte p3, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;->zzn:B

    return-object v3

    :cond_1
    sget-object p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;->zze:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;

    return-object p1

    :cond_2
    new-instance p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/i;

    invoke-direct {p1, v3}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/i;-><init>(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g;)V

    return-object p1

    :cond_3
    new-instance p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;

    invoke-direct {p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;-><init>()V

    return-object p1

    :cond_4
    const/16 p1, 0x9

    new-array p1, p1, [Ljava/lang/Object;

    const-string p2, "zzf"

    aput-object p2, p1, v0

    const-string p2, "zzg"

    aput-object p2, p1, p3

    const-string p2, "zzh"

    aput-object p2, p1, v4

    const-string p2, "zzi"

    aput-object p2, p1, v3

    sget-object p2, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/j;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/l3;

    aput-object p2, p1, v2

    const-string p2, "zzj"

    aput-object p2, p1, v1

    const/4 p2, 0x6

    const-string p3, "zzk"

    aput-object p3, p1, p2

    const/4 p2, 0x7

    const-string p3, "zzm"

    aput-object p3, p1, p2

    const/16 p2, 0x8

    const-string p3, "zzl"

    aput-object p3, p1, p2

    sget-object p2, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;->zze:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;

    const-string p3, "\u0001\u0007\u0000\u0001\u0001\u01f4\u0007\u0000\u0001\u0002\u0001\u1508\u0000\u0002\u1008\u0001\u0003\u081e\u0005\u1008\u0002\u0006\u1008\u0003\u000f\u1409\u0005\u01f4\u1009\u0004"

    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->y(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_5
    iget-byte p1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k;->zzn:B

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method
