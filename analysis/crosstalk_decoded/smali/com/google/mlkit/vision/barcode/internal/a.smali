.class public final synthetic Lcom/google/mlkit/vision/barcode/internal/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq3/qh;


# instance fields
.field public final synthetic a:Lq3/dd;


# direct methods
.method public synthetic constructor <init>(Lq3/dd;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/mlkit/vision/barcode/internal/a;->a:Lq3/dd;

    return-void
.end method


# virtual methods
.method public final zza()Lq3/gh;
    .locals 3

    iget-object v0, p0, Lcom/google/mlkit/vision/barcode/internal/a;->a:Lq3/dd;

    new-instance v1, Lq3/fd;

    invoke-direct {v1}, Lq3/fd;-><init>()V

    invoke-static {}, Lcom/google/mlkit/vision/barcode/internal/b;->f()Z

    move-result v2

    if-eqz v2, :cond_0

    sget-object v2, Lq3/cd;->zzc:Lq3/cd;

    goto :goto_0

    :cond_0
    sget-object v2, Lq3/cd;->zzb:Lq3/cd;

    :goto_0
    invoke-virtual {v1, v2}, Lq3/fd;->e(Lq3/cd;)Lq3/fd;

    new-instance v2, Lq3/vd;

    invoke-direct {v2}, Lq3/vd;-><init>()V

    invoke-virtual {v2, v0}, Lq3/vd;->b(Lq3/dd;)Lq3/vd;

    invoke-virtual {v2}, Lq3/vd;->c()Lq3/xd;

    move-result-object v0

    invoke-virtual {v1, v0}, Lq3/fd;->h(Lq3/xd;)Lq3/fd;

    invoke-static {v1}, Lq3/vh;->e(Lq3/fd;)Lq3/gh;

    move-result-object v0

    return-object v0
.end method
