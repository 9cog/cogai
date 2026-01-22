.class public final Lx4/i;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u4;


# direct methods
.method private constructor <init>()V
    .locals 1

    invoke-static {}, Lx4/j;->J()Lx4/j;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;-><init>(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;)V

    return-void
.end method

.method synthetic constructor <init>(Lx4/h;)V
    .locals 0

    invoke-static {}, Lx4/j;->J()Lx4/j;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;-><init>(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;)V

    return-void
.end method


# virtual methods
.method public final u(Lx4/f;)Lx4/i;
    .locals 1

    invoke-virtual {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;->r()V

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;

    check-cast v0, Lx4/j;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;->p()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;

    move-result-object p1

    check-cast p1, Lx4/g;

    invoke-static {v0, p1}, Lx4/j;->K(Lx4/j;Lx4/g;)V

    return-object p0
.end method

.method public final v(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;)Lx4/i;
    .locals 1

    invoke-virtual {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;->r()V

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;

    check-cast v0, Lx4/j;

    invoke-static {v0, p1}, Lx4/j;->L(Lx4/j;Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/f2;)V

    return-object p0
.end method
