.class public final Lcom/google/mlkit/vision/barcode/internal/f;
.super Lx5/e;
.source "SourceFile"


# instance fields
.field private final b:Lx5/i;


# direct methods
.method public constructor <init>(Lx5/i;)V
    .locals 0

    invoke-direct {p0}, Lx5/e;-><init>()V

    iput-object p1, p0, Lcom/google/mlkit/vision/barcode/internal/f;->b:Lx5/i;

    return-void
.end method


# virtual methods
.method protected final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    check-cast p1, Lz5/b;

    iget-object v0, p0, Lcom/google/mlkit/vision/barcode/internal/f;->b:Lx5/i;

    invoke-virtual {v0}, Lx5/i;->b()Landroid/content/Context;

    move-result-object v0

    invoke-static {}, Lcom/google/mlkit/vision/barcode/internal/b;->d()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lq3/di;->b(Ljava/lang/String;)Lq3/rh;

    move-result-object v1

    invoke-static {v0}, Lcom/google/mlkit/vision/barcode/internal/k;->c(Landroid/content/Context;)Z

    move-result v2

    if-nez v2, :cond_1

    invoke-static {}, Ly2/e;->f()Ly2/e;

    move-result-object v2

    invoke-virtual {v2, v0}, Ly2/e;->a(Landroid/content/Context;)I

    move-result v2

    const v3, 0xc306c20

    if-lt v2, v3, :cond_0

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/google/mlkit/vision/barcode/internal/l;

    invoke-direct {v2, v0, p1, v1}, Lcom/google/mlkit/vision/barcode/internal/l;-><init>(Landroid/content/Context;Lz5/b;Lq3/rh;)V

    goto :goto_1

    :cond_1
    :goto_0
    new-instance v2, Lcom/google/mlkit/vision/barcode/internal/k;

    invoke-direct {v2, v0, p1, v1}, Lcom/google/mlkit/vision/barcode/internal/k;-><init>(Landroid/content/Context;Lz5/b;Lq3/rh;)V

    :goto_1
    new-instance v0, Lcom/google/mlkit/vision/barcode/internal/i;

    iget-object v3, p0, Lcom/google/mlkit/vision/barcode/internal/f;->b:Lx5/i;

    invoke-direct {v0, v3, p1, v2, v1}, Lcom/google/mlkit/vision/barcode/internal/i;-><init>(Lx5/i;Lz5/b;Lcom/google/mlkit/vision/barcode/internal/j;Lq3/rh;)V

    return-object v0
.end method
