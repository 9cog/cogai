.class public final Lx4/d;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u4;


# static fields
.field private static final zza:Lx4/d;


# instance fields
.field private zzd:I

.field private zze:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m3;

.field private zzf:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m3;

.field private zzg:I

.field private zzh:I

.field private zzi:I

.field private zzj:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lx4/d;

    invoke-direct {v0}, Lx4/d;-><init>()V

    sput-object v0, Lx4/d;->zza:Lx4/d;

    const-class v1, Lx4/d;

    invoke-static {v1, v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->B(Ljava/lang/Class;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;)V

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;-><init>()V

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->r()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m3;

    move-result-object v0

    iput-object v0, p0, Lx4/d;->zze:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m3;

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->r()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m3;

    move-result-object v0

    iput-object v0, p0, Lx4/d;->zzf:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m3;

    return-void
.end method

.method public static I()Lx4/c;
    .locals 1

    sget-object v0, Lx4/d;->zza:Lx4/d;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->k()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;

    move-result-object v0

    check-cast v0, Lx4/c;

    return-object v0
.end method

.method static synthetic J()Lx4/d;
    .locals 1

    sget-object v0, Lx4/d;->zza:Lx4/d;

    return-object v0
.end method

.method static synthetic K(Lx4/d;I)V
    .locals 1

    iget v0, p0, Lx4/d;->zzd:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lx4/d;->zzd:I

    iput p1, p0, Lx4/d;->zzh:I

    return-void
.end method

.method static synthetic L(Lx4/d;F)V
    .locals 2

    iget-object v0, p0, Lx4/d;->zze:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m3;

    invoke-interface {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;->a()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->t(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m3;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m3;

    move-result-object v0

    iput-object v0, p0, Lx4/d;->zze:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m3;

    :cond_0
    iget-object p0, p0, Lx4/d;->zze:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m3;

    invoke-interface {p0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m3;->p(F)V

    return-void
.end method

.method static synthetic M(Lx4/d;F)V
    .locals 2

    iget-object v0, p0, Lx4/d;->zzf:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m3;

    invoke-interface {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;->a()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->t(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m3;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m3;

    move-result-object v0

    iput-object v0, p0, Lx4/d;->zzf:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m3;

    :cond_0
    iget-object p0, p0, Lx4/d;->zzf:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m3;

    invoke-interface {p0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m3;->p(F)V

    return-void
.end method

.method static synthetic N(Lx4/d;I)V
    .locals 1

    iget v0, p0, Lx4/d;->zzd:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lx4/d;->zzd:I

    iput p1, p0, Lx4/d;->zzg:I

    return-void
.end method


# virtual methods
.method protected final H(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    add-int/lit8 p1, p1, -0x1

    const/4 p2, 0x1

    if-eqz p1, :cond_4

    const/4 p3, 0x5

    const/4 v0, 0x4

    const/4 v1, 0x3

    const/4 v2, 0x2

    if-eq p1, v2, :cond_3

    if-eq p1, v1, :cond_2

    const/4 p2, 0x0

    if-eq p1, v0, :cond_1

    if-eq p1, p3, :cond_0

    return-object p2

    :cond_0
    sget-object p1, Lx4/d;->zza:Lx4/d;

    return-object p1

    :cond_1
    new-instance p1, Lx4/c;

    invoke-direct {p1, p2}, Lx4/c;-><init>(Lx4/b;)V

    return-object p1

    :cond_2
    new-instance p1, Lx4/d;

    invoke-direct {p1}, Lx4/d;-><init>()V

    return-object p1

    :cond_3
    const/4 p1, 0x7

    new-array p1, p1, [Ljava/lang/Object;

    const/4 v3, 0x0

    const-string v4, "zzd"

    aput-object v4, p1, v3

    const-string v3, "zze"

    aput-object v3, p1, p2

    const-string p2, "zzf"

    aput-object p2, p1, v2

    const-string p2, "zzg"

    aput-object p2, p1, v1

    const-string p2, "zzh"

    aput-object p2, p1, v0

    const-string p2, "zzi"

    aput-object p2, p1, p3

    const/4 p2, 0x6

    const-string p3, "zzj"

    aput-object p3, p1, p2

    sget-object p2, Lx4/d;->zza:Lx4/d;

    const-string p3, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001\u0013\u0002\u0013\u0003\u100b\u0000\u0004\u100b\u0001\u0005\u100b\u0002\u0006\u100b\u0003"

    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->y(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method
