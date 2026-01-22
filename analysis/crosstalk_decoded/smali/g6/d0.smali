.class public final Lg6/d0;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u4;


# static fields
.field private static final zza:Lg6/d0;


# instance fields
.field private zzd:I

.field private zze:I

.field private zzf:I

.field private zzg:I

.field private zzh:I

.field private zzi:I

.field private zzj:I

.field private zzk:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lg6/d0;

    invoke-direct {v0}, Lg6/d0;-><init>()V

    sput-object v0, Lg6/d0;->zza:Lg6/d0;

    const-class v1, Lg6/d0;

    invoke-static {v1, v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->B(Ljava/lang/Class;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;)V

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;-><init>()V

    return-void
.end method

.method static synthetic O()Lg6/d0;
    .locals 1

    sget-object v0, Lg6/d0;->zza:Lg6/d0;

    return-object v0
.end method

.method public static P()Lg6/d0;
    .locals 1

    sget-object v0, Lg6/d0;->zza:Lg6/d0;

    return-object v0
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
    sget-object p1, Lg6/d0;->zza:Lg6/d0;

    return-object p1

    :cond_1
    new-instance p1, Lg6/c0;

    invoke-direct {p1, p2}, Lg6/c0;-><init>(Lg6/b;)V

    return-object p1

    :cond_2
    new-instance p1, Lg6/d0;

    invoke-direct {p1}, Lg6/d0;-><init>()V

    return-object p1

    :cond_3
    const/16 p1, 0x8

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

    const/4 p2, 0x7

    const-string p3, "zzk"

    aput-object p3, p1, p2

    sget-object p2, Lg6/d0;->zza:Lg6/d0;

    const-string p3, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u1004\u0000\u0002\u1004\u0001\u0003\u1004\u0002\u0004\u1004\u0003\u0005\u1004\u0004\u0006\u1004\u0005\u0007\u1007\u0006"

    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->y(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method

.method public final I()I
    .locals 1

    iget v0, p0, Lg6/d0;->zzg:I

    return v0
.end method

.method public final J()I
    .locals 1

    iget v0, p0, Lg6/d0;->zzh:I

    return v0
.end method

.method public final K()I
    .locals 1

    iget v0, p0, Lg6/d0;->zzi:I

    return v0
.end method

.method public final L()I
    .locals 1

    iget v0, p0, Lg6/d0;->zzf:I

    return v0
.end method

.method public final M()I
    .locals 1

    iget v0, p0, Lg6/d0;->zzj:I

    return v0
.end method

.method public final N()I
    .locals 1

    iget v0, p0, Lg6/d0;->zze:I

    return v0
.end method

.method public final Q()Z
    .locals 1

    iget-boolean v0, p0, Lg6/d0;->zzk:Z

    return v0
.end method
