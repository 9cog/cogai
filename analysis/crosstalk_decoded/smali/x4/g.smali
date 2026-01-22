.class public final Lx4/g;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u4;


# static fields
.field private static final zza:Lx4/g;


# instance fields
.field private zzd:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lx4/g;

    invoke-direct {v0}, Lx4/g;-><init>()V

    sput-object v0, Lx4/g;->zza:Lx4/g;

    const-class v1, Lx4/g;

    invoke-static {v1, v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->B(Ljava/lang/Class;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;)V

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;-><init>()V

    invoke-static {}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->v()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    move-result-object v0

    iput-object v0, p0, Lx4/g;->zzd:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    return-void
.end method

.method public static I()Lx4/f;
    .locals 1

    sget-object v0, Lx4/g;->zza:Lx4/g;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->k()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;

    move-result-object v0

    check-cast v0, Lx4/f;

    return-object v0
.end method

.method static synthetic J()Lx4/g;
    .locals 1

    sget-object v0, Lx4/g;->zza:Lx4/g;

    return-object v0
.end method

.method static synthetic K(Lx4/g;Lx4/d;)V
    .locals 2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lx4/g;->zzd:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    invoke-interface {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;->a()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->w(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;)Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    move-result-object v0

    iput-object v0, p0, Lx4/g;->zzd:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    :cond_0
    iget-object p0, p0, Lx4/g;->zzd:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/p3;

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method


# virtual methods
.method protected final H(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    add-int/lit8 p1, p1, -0x1

    const/4 p2, 0x1

    if-eqz p1, :cond_4

    const/4 p3, 0x2

    if-eq p1, p3, :cond_3

    const/4 p2, 0x3

    if-eq p1, p2, :cond_2

    const/4 p2, 0x4

    const/4 p3, 0x0

    if-eq p1, p2, :cond_1

    const/4 p2, 0x5

    if-eq p1, p2, :cond_0

    return-object p3

    :cond_0
    sget-object p1, Lx4/g;->zza:Lx4/g;

    return-object p1

    :cond_1
    new-instance p1, Lx4/f;

    invoke-direct {p1, p3}, Lx4/f;-><init>(Lx4/e;)V

    return-object p1

    :cond_2
    new-instance p1, Lx4/g;

    invoke-direct {p1}, Lx4/g;-><init>()V

    return-object p1

    :cond_3
    new-array p1, p3, [Ljava/lang/Object;

    const/4 p3, 0x0

    const-string v0, "zzd"

    aput-object v0, p1, p3

    const-class p3, Lx4/d;

    aput-object p3, p1, p2

    sget-object p2, Lx4/g;->zza:Lx4/g;

    const-string p3, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b"

    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;->y(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/t4;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method
