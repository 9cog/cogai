.class public Lcom/google/android/gms/internal/play_billing/c2;
.super Lcom/google/android/gms/internal/play_billing/n0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<MessageType:",
        "Lcom/google/android/gms/internal/play_billing/g2<",
        "TMessageType;TBuilderType;>;BuilderType:",
        "Lcom/google/android/gms/internal/play_billing/c2<",
        "TMessageType;TBuilderType;>;>",
        "Lcom/google/android/gms/internal/play_billing/n0<",
        "TMessageType;TBuilderType;>;"
    }
.end annotation


# instance fields
.field private final e:Lcom/google/android/gms/internal/play_billing/g2;

.field protected f:Lcom/google/android/gms/internal/play_billing/g2;


# direct methods
.method protected constructor <init>(Lcom/google/android/gms/internal/play_billing/g2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TMessageType;)V"
        }
    .end annotation

    invoke-direct {p0}, Lcom/google/android/gms/internal/play_billing/n0;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/c2;->e:Lcom/google/android/gms/internal/play_billing/g2;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/g2;->y()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/g2;->m()Lcom/google/android/gms/internal/play_billing/g2;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/c2;->f:Lcom/google/android/gms/internal/play_billing/g2;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Default instance must be immutable."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public bridge synthetic b()Lcom/google/android/gms/internal/play_billing/m3;
    .locals 1

    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/c2;->j()Lcom/google/android/gms/internal/play_billing/g2;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/c2;->h()Lcom/google/android/gms/internal/play_billing/c2;

    move-result-object v0

    return-object v0
.end method

.method public final h()Lcom/google/android/gms/internal/play_billing/c2;
    .locals 3

    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/c2;->e:Lcom/google/android/gms/internal/play_billing/g2;

    const/4 v1, 0x5

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2, v2}, Lcom/google/android/gms/internal/play_billing/g2;->z(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/play_billing/c2;

    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/c2;->j()Lcom/google/android/gms/internal/play_billing/g2;

    move-result-object v1

    iput-object v1, v0, Lcom/google/android/gms/internal/play_billing/c2;->f:Lcom/google/android/gms/internal/play_billing/g2;

    return-object v0
.end method

.method public final i()Lcom/google/android/gms/internal/play_billing/g2;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TMessageType;"
        }
    .end annotation

    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/c2;->j()Lcom/google/android/gms/internal/play_billing/g2;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/g2;->x()Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    :cond_0
    new-instance v1, Lcom/google/android/gms/internal/play_billing/n4;

    invoke-direct {v1, v0}, Lcom/google/android/gms/internal/play_billing/n4;-><init>(Lcom/google/android/gms/internal/play_billing/m3;)V

    throw v1
.end method

.method public j()Lcom/google/android/gms/internal/play_billing/g2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TMessageType;"
        }
    .end annotation

    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/c2;->f:Lcom/google/android/gms/internal/play_billing/g2;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/g2;->y()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/c2;->f:Lcom/google/android/gms/internal/play_billing/g2;

    return-object v0

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/c2;->f:Lcom/google/android/gms/internal/play_billing/g2;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/g2;->t()V

    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/c2;->f:Lcom/google/android/gms/internal/play_billing/g2;

    return-object v0
.end method

.method protected final k()V
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/c2;->f:Lcom/google/android/gms/internal/play_billing/g2;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/g2;->y()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/c2;->l()V

    :cond_0
    return-void
.end method

.method protected l()V
    .locals 4

    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/c2;->e:Lcom/google/android/gms/internal/play_billing/g2;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/g2;->m()Lcom/google/android/gms/internal/play_billing/g2;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/gms/internal/play_billing/c2;->f:Lcom/google/android/gms/internal/play_billing/g2;

    invoke-static {}, Lcom/google/android/gms/internal/play_billing/u3;->a()Lcom/google/android/gms/internal/play_billing/u3;

    move-result-object v2

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/play_billing/u3;->b(Ljava/lang/Class;)Lcom/google/android/gms/internal/play_billing/x3;

    move-result-object v2

    invoke-interface {v2, v0, v1}, Lcom/google/android/gms/internal/play_billing/x3;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/c2;->f:Lcom/google/android/gms/internal/play_billing/g2;

    return-void
.end method
