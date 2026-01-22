.class public final Lg6/q;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u4;


# static fields
.field private static final zza:Lg6/q;


# instance fields
.field private zzd:I

.field private zze:Ljava/lang/String;

.field private zzf:I

.field private zzg:Ljava/lang/String;

.field private zzh:Z

.field private zzi:B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lg6/q;

    invoke-direct {v0}, Lg6/q;-><init>()V

    sput-object v0, Lg6/q;->zza:Lg6/q;

    const-class v1, Lg6/q;

    invoke-static {v1, v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->B(Ljava/lang/Class;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;)V

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;-><init>()V

    const/4 v0, 0x2

    iput-byte v0, p0, Lg6/q;->zzi:B

    const-string v0, ""

    iput-object v0, p0, Lg6/q;->zze:Ljava/lang/String;

    iput-object v0, p0, Lg6/q;->zzg:Ljava/lang/String;

    return-void
.end method

.method static synthetic I()Lg6/q;
    .locals 1

    sget-object v0, Lg6/q;->zza:Lg6/q;

    return-object v0
.end method

.method public static J()Lg6/q;
    .locals 1

    sget-object v0, Lg6/q;->zza:Lg6/q;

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
    iput-byte p3, p0, Lg6/q;->zzi:B

    return-object v3

    :cond_1
    sget-object p1, Lg6/q;->zza:Lg6/q;

    return-object p1

    :cond_2
    new-instance p1, Lg6/m;

    invoke-direct {p1, v3}, Lg6/m;-><init>(Lg6/b;)V

    return-object p1

    :cond_3
    new-instance p1, Lg6/q;

    invoke-direct {p1}, Lg6/q;-><init>()V

    return-object p1

    :cond_4
    const/4 p1, 0x6

    new-array p1, p1, [Ljava/lang/Object;

    const-string p2, "zzd"

    aput-object p2, p1, v0

    const-string p2, "zze"

    aput-object p2, p1, p3

    const-string p2, "zzf"

    aput-object p2, p1, v4

    sget-object p2, Lg6/o;->a:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/l3;

    aput-object p2, p1, v3

    const-string p2, "zzg"

    aput-object p2, p1, v2

    const-string p2, "zzh"

    aput-object p2, p1, v1

    sget-object p2, Lg6/q;->zza:Lg6/q;

    const-string p3, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001\u1508\u0000\u0002\u180c\u0001\u0003\u1008\u0002\u0004\u1007\u0003"

    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->y(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_5
    iget-byte p1, p0, Lg6/q;->zzi:B

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method

.method public final K()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lg6/q;->zzg:Ljava/lang/String;

    return-object v0
.end method

.method public final L()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lg6/q;->zze:Ljava/lang/String;

    return-object v0
.end method

.method public final M()I
    .locals 1

    iget v0, p0, Lg6/q;->zzf:I

    invoke-static {v0}, Lg6/p;->a(I)I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    :cond_0
    return v0
.end method
