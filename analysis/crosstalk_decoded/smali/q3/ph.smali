.class public final synthetic Lq3/ph;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lq3/rh;

.field public final synthetic f:Lq3/ed;

.field public final synthetic g:Lcom/google/mlkit/vision/barcode/internal/h;


# direct methods
.method public synthetic constructor <init>(Lq3/rh;Lq3/ed;Lcom/google/mlkit/vision/barcode/internal/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq3/ph;->e:Lq3/rh;

    iput-object p2, p0, Lq3/ph;->f:Lq3/ed;

    iput-object p3, p0, Lq3/ph;->g:Lcom/google/mlkit/vision/barcode/internal/h;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lq3/ph;->e:Lq3/rh;

    iget-object v1, p0, Lq3/ph;->f:Lq3/ed;

    iget-object v2, p0, Lq3/ph;->g:Lcom/google/mlkit/vision/barcode/internal/h;

    invoke-virtual {v0, v1, v2}, Lq3/rh;->g(Lq3/ed;Lcom/google/mlkit/vision/barcode/internal/h;)V

    return-void
.end method
