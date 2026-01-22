.class public final Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u4;


# static fields
.field public static final zza:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;

.field private static final zzd:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;


# instance fields
.field private zze:I

.field private zzf:J

.field private zzg:J

.field private zzh:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n9;

.field private zzi:B


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v2, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;

    invoke-direct {v2}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;-><init>()V

    sput-object v2, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;->zzd:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;

    const-class v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;

    invoke-static {v0, v2}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->B(Ljava/lang/Class;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;)V

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n9;->K()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/n9;

    move-result-object v0

    sget-object v5, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;->zzk:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;

    const-class v6, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;

    const/4 v3, 0x0

    const v4, 0xca4e15

    move-object v1, v2

    invoke-static/range {v0 .. v6}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->m(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Ljava/lang/Object;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k3;ILcom/google/android/gms/internal/mlkit_vision_barcode_bundled/v6;Ljava/lang/Class;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;

    move-result-object v0

    sput-object v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;->zza:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g3;

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;-><init>()V

    const/4 v0, 0x2

    iput-byte v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;->zzi:B

    return-void
.end method

.method static synthetic I()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;
    .locals 1

    sget-object v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;->zzd:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;

    return-object v0
.end method


# virtual methods
.method protected final H(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    add-int/lit8 p1, p1, -0x1

    if-eqz p1, :cond_5

    const/4 p3, 0x1

    const/4 v0, 0x0

    const/4 v1, 0x4

    const/4 v2, 0x3

    const/4 v3, 0x2

    if-eq p1, v3, :cond_4

    if-eq p1, v2, :cond_3

    const/4 v2, 0x0

    if-eq p1, v1, :cond_2

    const/4 v1, 0x5

    if-eq p1, v1, :cond_1

    if-nez p2, :cond_0

    const/4 p3, 0x0

    :cond_0
    iput-byte p3, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;->zzi:B

    return-object v2

    :cond_1
    sget-object p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;->zzd:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;

    return-object p1

    :cond_2
    new-instance p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x9;

    invoke-direct {p1, v2}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x9;-><init>(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/w9;)V

    return-object p1

    :cond_3
    new-instance p1, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;

    invoke-direct {p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;-><init>()V

    return-object p1

    :cond_4
    new-array p1, v1, [Ljava/lang/Object;

    const-string p2, "zze"

    aput-object p2, p1, v0

    const-string p2, "zzf"

    aput-object p2, p1, p3

    const-string p2, "zzg"

    aput-object p2, p1, v3

    const-string p2, "zzh"

    aput-object p2, p1, v2

    sget-object p2, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;->zzd:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;

    const-string p3, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001\u1505\u0000\u0002\u1505\u0001\u0003\u1409\u0002"

    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->y(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_5
    iget-byte p1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/y9;->zzi:B

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method
