.class public final Lx4/f;
.super Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/u4;


# direct methods
.method private constructor <init>()V
    .locals 1

    invoke-static {}, Lx4/g;->J()Lx4/g;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;-><init>(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;)V

    return-void
.end method

.method synthetic constructor <init>(Lx4/e;)V
    .locals 0

    invoke-static {}, Lx4/g;->J()Lx4/g;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;-><init>(Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;)V

    return-void
.end method


# virtual methods
.method public final u(Lx4/c;)Lx4/f;
    .locals 1

    invoke-virtual {p0}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;->r()V

    iget-object v0, p0, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;->f:Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;

    check-cast v0, Lx4/g;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/b3;->p()Lcom/google/android/gms/internal/mlkit_vision_barcode_bundled/h3;

    move-result-object p1

    check-cast p1, Lx4/d;

    invoke-static {v0, p1}, Lx4/g;->K(Lx4/g;Lx4/d;)V

    return-object p0
.end method
