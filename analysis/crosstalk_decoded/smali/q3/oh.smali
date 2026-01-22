.class public final synthetic Lq3/oh;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lq3/rh;

.field public final synthetic f:Lq3/ed;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:J

.field public final synthetic i:Lcom/google/mlkit/vision/barcode/internal/h;


# direct methods
.method public synthetic constructor <init>(Lq3/rh;Lq3/ed;Ljava/lang/Object;JLcom/google/mlkit/vision/barcode/internal/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq3/oh;->e:Lq3/rh;

    iput-object p2, p0, Lq3/oh;->f:Lq3/ed;

    iput-object p3, p0, Lq3/oh;->g:Ljava/lang/Object;

    iput-wide p4, p0, Lq3/oh;->h:J

    iput-object p6, p0, Lq3/oh;->i:Lcom/google/mlkit/vision/barcode/internal/h;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget-object v0, p0, Lq3/oh;->e:Lq3/rh;

    iget-object v1, p0, Lq3/oh;->f:Lq3/ed;

    iget-object v2, p0, Lq3/oh;->g:Ljava/lang/Object;

    iget-wide v3, p0, Lq3/oh;->h:J

    iget-object v5, p0, Lq3/oh;->i:Lcom/google/mlkit/vision/barcode/internal/h;

    invoke-virtual/range {v0 .. v5}, Lq3/rh;->h(Lq3/ed;Ljava/lang/Object;JLcom/google/mlkit/vision/barcode/internal/h;)V

    return-void
.end method
