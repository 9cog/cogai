.class public final Lg6/g;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u4;


# static fields
.field private static final zza:Lg6/g;


# instance fields
.field private zzd:I

.field private zze:I

.field private zzf:I

.field private zzg:B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lg6/g;

    invoke-direct {v0}, Lg6/g;-><init>()V

    sput-object v0, Lg6/g;->zza:Lg6/g;

    const-class v1, Lg6/g;

    invoke-static {v1, v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->B(Ljava/lang/Class;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;)V

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;-><init>()V

    const/4 v0, 0x2

    iput-byte v0, p0, Lg6/g;->zzg:B

    return-void
.end method

.method public static K()Lg6/f;
    .locals 1

    sget-object v0, Lg6/g;->zza:Lg6/g;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->k()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;

    move-result-object v0

    check-cast v0, Lg6/f;

    return-object v0
.end method

.method static synthetic L()Lg6/g;
    .locals 1

    sget-object v0, Lg6/g;->zza:Lg6/g;

    return-object v0
.end method

.method static synthetic M(Lg6/g;I)V
    .locals 1

    iget v0, p0, Lg6/g;->zzd:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lg6/g;->zzd:I

    iput p1, p0, Lg6/g;->zze:I

    return-void
.end method

.method static synthetic N(Lg6/g;I)V
    .locals 1

    iget v0, p0, Lg6/g;->zzd:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lg6/g;->zzd:I

    iput p1, p0, Lg6/g;->zzf:I

    return-void
.end method


# virtual methods
.method protected final H(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    add-int/lit8 p1, p1, -0x1

    if-eqz p1, :cond_5

    const/4 p3, 0x1

    const/4 v0, 0x0

    const/4 v1, 0x3

    const/4 v2, 0x2

    if-eq p1, v2, :cond_4

    if-eq p1, v1, :cond_3

    const/4 v1, 0x4

    const/4 v2, 0x0

    if-eq p1, v1, :cond_2

    const/4 v1, 0x5

    if-eq p1, v1, :cond_1

    if-nez p2, :cond_0

    const/4 p3, 0x0

    :cond_0
    iput-byte p3, p0, Lg6/g;->zzg:B

    return-object v2

    :cond_1
    sget-object p1, Lg6/g;->zza:Lg6/g;

    return-object p1

    :cond_2
    new-instance p1, Lg6/f;

    invoke-direct {p1, v2}, Lg6/f;-><init>(Lg6/b;)V

    return-object p1

    :cond_3
    new-instance p1, Lg6/g;

    invoke-direct {p1}, Lg6/g;-><init>()V

    return-object p1

    :cond_4
    new-array p1, v1, [Ljava/lang/Object;

    const-string p2, "zzd"

    aput-object p2, p1, v0

    const-string p2, "zze"

    aput-object p2, p1, p3

    const-string p2, "zzf"

    aput-object p2, p1, v2

    sget-object p2, Lg6/g;->zza:Lg6/g;

    const-string p3, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001\u1504\u0000\u0002\u1504\u0001"

    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->y(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_5
    iget-byte p1, p0, Lg6/g;->zzg:B

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method

.method public final I()I
    .locals 1

    iget v0, p0, Lg6/g;->zze:I

    return v0
.end method

.method public final J()I
    .locals 1

    iget v0, p0, Lg6/g;->zzf:I

    return v0
.end method
