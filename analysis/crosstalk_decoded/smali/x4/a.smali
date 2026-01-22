.class public final Lx4/a;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u4;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3<",
        "Lx4/a;",
        "Lx4/l;",
        ">;",
        "Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u4;"
    }
.end annotation


# static fields
.field private static final zza:Lx4/a;


# instance fields
.field private zzd:I

.field private zze:Lx4/j;

.field private zzf:Lx4/o;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lx4/a;

    invoke-direct {v0}, Lx4/a;-><init>()V

    sput-object v0, Lx4/a;->zza:Lx4/a;

    const-class v1, Lx4/a;

    invoke-static {v1, v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->B(Ljava/lang/Class;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;)V

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;-><init>()V

    return-void
.end method

.method public static I()Lx4/l;
    .locals 1

    sget-object v0, Lx4/a;->zza:Lx4/a;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->k()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;

    move-result-object v0

    check-cast v0, Lx4/l;

    return-object v0
.end method

.method static synthetic J()Lx4/a;
    .locals 1

    sget-object v0, Lx4/a;->zza:Lx4/a;

    return-object v0
.end method

.method static synthetic K(Lx4/a;Lx4/j;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lx4/a;->zze:Lx4/j;

    iget p1, p0, Lx4/a;->zzd:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, Lx4/a;->zzd:I

    return-void
.end method

.method static synthetic L(Lx4/a;Lx4/o;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lx4/a;->zzf:Lx4/o;

    iget p1, p0, Lx4/a;->zzd:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lx4/a;->zzd:I

    return-void
.end method


# virtual methods
.method protected final H(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    add-int/lit8 p1, p1, -0x1

    const/4 p2, 0x1

    if-eqz p1, :cond_4

    const/4 p3, 0x3

    const/4 v0, 0x2

    if-eq p1, v0, :cond_3

    if-eq p1, p3, :cond_2

    const/4 p2, 0x4

    const/4 p3, 0x0

    if-eq p1, p2, :cond_1

    const/4 p2, 0x5

    if-eq p1, p2, :cond_0

    return-object p3

    :cond_0
    sget-object p1, Lx4/a;->zza:Lx4/a;

    return-object p1

    :cond_1
    new-instance p1, Lx4/l;

    invoke-direct {p1, p3}, Lx4/l;-><init>(Lx4/k;)V

    return-object p1

    :cond_2
    new-instance p1, Lx4/a;

    invoke-direct {p1}, Lx4/a;-><init>()V

    return-object p1

    :cond_3
    new-array p1, p3, [Ljava/lang/Object;

    const/4 p3, 0x0

    const-string v1, "zzd"

    aput-object v1, p1, p3

    const-string p3, "zze"

    aput-object p3, p1, p2

    const-string p2, "zzf"

    aput-object p2, p1, v0

    sget-object p2, Lx4/a;->zza:Lx4/a;

    const-string p3, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1009\u0001"

    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->y(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method
