.class final Lz/b;
.super Lz/o$b;
.source "SourceFile"


# instance fields
.field private final c:Landroid/util/Size;

.field private final d:I

.field private final e:I

.field private final f:Z

.field private final g:Lx/o0;

.field private final h:Lh0/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh0/v<",
            "Lz/f0;",
            ">;"
        }
    .end annotation
.end field

.field private final i:Lh0/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh0/v<",
            "Lx/j0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroid/util/Size;IIZLx/o0;Lh0/v;Lh0/v;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/Size;",
            "IIZ",
            "Lx/o0;",
            "Lh0/v<",
            "Lz/f0;",
            ">;",
            "Lh0/v<",
            "Lx/j0;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Lz/o$b;-><init>()V

    if-eqz p1, :cond_2

    iput-object p1, p0, Lz/b;->c:Landroid/util/Size;

    iput p2, p0, Lz/b;->d:I

    iput p3, p0, Lz/b;->e:I

    iput-boolean p4, p0, Lz/b;->f:Z

    iput-object p5, p0, Lz/b;->g:Lx/o0;

    if-eqz p6, :cond_1

    iput-object p6, p0, Lz/b;->h:Lh0/v;

    if-eqz p7, :cond_0

    iput-object p7, p0, Lz/b;->i:Lh0/v;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "Null errorEdge"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "Null requestEdge"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "Null size"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method b()Lh0/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lh0/v<",
            "Lx/j0;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lz/b;->i:Lh0/v;

    return-object v0
.end method

.method c()Lx/o0;
    .locals 1

    iget-object v0, p0, Lz/b;->g:Lx/o0;

    return-object v0
.end method

.method d()I
    .locals 1

    iget v0, p0, Lz/b;->d:I

    return v0
.end method

.method e()I
    .locals 1

    iget v0, p0, Lz/b;->e:I

    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p1, p0, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lz/o$b;

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    check-cast p1, Lz/o$b;

    iget-object v1, p0, Lz/b;->c:Landroid/util/Size;

    invoke-virtual {p1}, Lz/o$b;->g()Landroid/util/Size;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroid/util/Size;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget v1, p0, Lz/b;->d:I

    invoke-virtual {p1}, Lz/o$b;->d()I

    move-result v3

    if-ne v1, v3, :cond_2

    iget v1, p0, Lz/b;->e:I

    invoke-virtual {p1}, Lz/o$b;->e()I

    move-result v3

    if-ne v1, v3, :cond_2

    iget-boolean v1, p0, Lz/b;->f:Z

    invoke-virtual {p1}, Lz/o$b;->i()Z

    move-result v3

    if-ne v1, v3, :cond_2

    iget-object v1, p0, Lz/b;->g:Lx/o0;

    if-nez v1, :cond_1

    invoke-virtual {p1}, Lz/o$b;->c()Lx/o0;

    move-result-object v1

    if-nez v1, :cond_2

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Lz/o$b;->c()Lx/o0;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    :goto_0
    iget-object v1, p0, Lz/b;->h:Lh0/v;

    invoke-virtual {p1}, Lz/o$b;->f()Lh0/v;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lz/b;->i:Lh0/v;

    invoke-virtual {p1}, Lz/o$b;->b()Lh0/v;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_1
    return v0

    :cond_3
    return v2
.end method

.method f()Lh0/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lh0/v<",
            "Lz/f0;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lz/b;->h:Lh0/v;

    return-object v0
.end method

.method g()Landroid/util/Size;
    .locals 1

    iget-object v0, p0, Lz/b;->c:Landroid/util/Size;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lz/b;->c:Landroid/util/Size;

    invoke-virtual {v0}, Landroid/util/Size;->hashCode()I

    move-result v0

    const v1, 0xf4243

    xor-int/2addr v0, v1

    mul-int v0, v0, v1

    iget v2, p0, Lz/b;->d:I

    xor-int/2addr v0, v2

    mul-int v0, v0, v1

    iget v2, p0, Lz/b;->e:I

    xor-int/2addr v0, v2

    mul-int v0, v0, v1

    iget-boolean v2, p0, Lz/b;->f:Z

    if-eqz v2, :cond_0

    const/16 v2, 0x4cf

    goto :goto_0

    :cond_0
    const/16 v2, 0x4d5

    :goto_0
    xor-int/2addr v0, v2

    mul-int v0, v0, v1

    iget-object v2, p0, Lz/b;->g:Lx/o0;

    if-nez v2, :cond_1

    const/4 v2, 0x0

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_1
    xor-int/2addr v0, v2

    mul-int v0, v0, v1

    iget-object v2, p0, Lz/b;->h:Lh0/v;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    xor-int/2addr v0, v2

    mul-int v0, v0, v1

    iget-object v1, p0, Lz/b;->i:Lh0/v;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    xor-int/2addr v0, v1

    return v0
.end method

.method i()Z
    .locals 1

    iget-boolean v0, p0, Lz/b;->f:Z

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "In{size="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lz/b;->c:Landroid/util/Size;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", inputFormat="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lz/b;->d:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", outputFormat="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lz/b;->e:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", virtualCamera="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lz/b;->f:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", imageReaderProxyProvider="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lz/b;->g:Lx/o0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", requestEdge="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lz/b;->h:Lh0/v;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", errorEdge="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lz/b;->i:Lh0/v;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
