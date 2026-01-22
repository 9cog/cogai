.class final Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g5;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x1;
.source "SourceFile"


# instance fields
.field final e:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;

.field f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/z1;

.field final synthetic g:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m5;


# direct methods
.method constructor <init>(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m5;)V
    .locals 2

    iput-object p1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g5;->g:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/m5;

    invoke-direct {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/x1;-><init>()V

    new-instance v0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;-><init>(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/j5;)V

    iput-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g5;->e:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;

    invoke-direct {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g5;->b()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/z1;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g5;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/z1;

    return-void
.end method

.method private final b()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/z1;
    .locals 2

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g5;->e:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/k5;->b()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/a2;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;->F()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/z1;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method


# virtual methods
.method public final hasNext()Z
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g5;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/z1;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final zza()B
    .locals 2

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g5;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/z1;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/z1;->zza()B

    move-result v0

    iget-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g5;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/z1;

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-direct {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g5;->b()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/z1;

    move-result-object v1

    iput-object v1, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/g5;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/z1;

    :cond_0
    return v0

    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method
