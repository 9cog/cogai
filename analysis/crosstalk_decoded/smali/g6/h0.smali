.class public final Lg6/h0;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u4;


# static fields
.field private static final zza:Lg6/h0;


# instance fields
.field private zzd:I

.field private zze:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g1;

.field private zzf:Ljava/lang/String;

.field private zzg:Ljava/lang/String;

.field private zzh:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

.field private zzi:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

.field private zzj:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

.field private zzk:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

.field private zzl:Ljava/lang/String;

.field private zzm:B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lg6/h0;

    invoke-direct {v0}, Lg6/h0;-><init>()V

    sput-object v0, Lg6/h0;->zza:Lg6/h0;

    const-class v1, Lg6/h0;

    invoke-static {v1, v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->B(Ljava/lang/Class;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;)V

    return-void
.end method

.method private constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;-><init>()V

    const/4 v0, 0x2

    iput-byte v0, p0, Lg6/h0;->zzm:B

    const-string v0, ""

    iput-object v0, p0, Lg6/h0;->zzf:Ljava/lang/String;

    iput-object v0, p0, Lg6/h0;->zzg:Ljava/lang/String;

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->v()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    move-result-object v1

    iput-object v1, p0, Lg6/h0;->zzh:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->v()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    move-result-object v1

    iput-object v1, p0, Lg6/h0;->zzi:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->v()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    move-result-object v1

    iput-object v1, p0, Lg6/h0;->zzj:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->v()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    move-result-object v1

    iput-object v1, p0, Lg6/h0;->zzk:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    iput-object v0, p0, Lg6/h0;->zzl:Ljava/lang/String;

    return-void
.end method

.method static synthetic J()Lg6/h0;
    .locals 1

    sget-object v0, Lg6/h0;->zza:Lg6/h0;

    return-object v0
.end method

.method public static K()Lg6/h0;
    .locals 1

    sget-object v0, Lg6/h0;->zza:Lg6/h0;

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
    iput-byte p3, p0, Lg6/h0;->zzm:B

    return-object v3

    :cond_1
    sget-object p1, Lg6/h0;->zza:Lg6/h0;

    return-object p1

    :cond_2
    new-instance p1, Lg6/g0;

    invoke-direct {p1, v3}, Lg6/g0;-><init>(Lg6/b;)V

    return-object p1

    :cond_3
    new-instance p1, Lg6/h0;

    invoke-direct {p1}, Lg6/h0;-><init>()V

    return-object p1

    :cond_4
    const/16 p1, 0xc

    new-array p1, p1, [Ljava/lang/Object;

    const-string p2, "zzd"

    aput-object p2, p1, v0

    const-string p2, "zze"

    aput-object p2, p1, p3

    const-string p2, "zzf"

    aput-object p2, p1, v4

    const-string p2, "zzg"

    aput-object p2, p1, v3

    const-string p2, "zzh"

    aput-object p2, p1, v2

    const-class p2, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/l1;

    aput-object p2, p1, v1

    const/4 p2, 0x6

    const-string p3, "zzi"

    aput-object p3, p1, p2

    const/4 p2, 0x7

    const-class p3, Lg6/o0;

    aput-object p3, p1, p2

    const/16 p2, 0x8

    const-string p3, "zzj"

    aput-object p3, p1, p2

    const/16 p2, 0x9

    const-string p3, "zzk"

    aput-object p3, p1, p2

    const/16 p2, 0xa

    const-class p3, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/e1;

    aput-object p3, p1, p2

    const/16 p2, 0xb

    const-string p3, "zzl"

    aput-object p3, p1, p2

    sget-object p2, Lg6/h0;->zza:Lg6/h0;

    const-string p3, "\u0001\u0008\u0000\u0001\u0001\u0008\u0008\u0000\u0004\u0001\u0001\u1009\u0000\u0002\u1008\u0001\u0003\u1008\u0002\u0004\u001b\u0005\u001b\u0006\u001a\u0007\u041b\u0008\u1008\u0003"

    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->y(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_5
    iget-byte p1, p0, Lg6/h0;->zzm:B

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method

.method public final I()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g1;
    .locals 1

    iget-object v0, p0, Lg6/h0;->zze:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g1;

    if-nez v0, :cond_0

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g1;->J()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g1;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final L()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lg6/h0;->zzf:Ljava/lang/String;

    return-object v0
.end method

.method public final M()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lg6/h0;->zzg:Ljava/lang/String;

    return-object v0
.end method

.method public final N()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lg6/h0;->zzk:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    return-object v0
.end method

.method public final O()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lg6/h0;->zzi:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    return-object v0
.end method

.method public final P()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lg6/h0;->zzh:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    return-object v0
.end method

.method public final Q()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lg6/h0;->zzj:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    return-object v0
.end method
