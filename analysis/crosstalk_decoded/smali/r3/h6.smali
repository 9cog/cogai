.class abstract Lr3/h6;
.super Lr3/d;
.source "SourceFile"


# instance fields
.field private final e:I

.field private f:I


# direct methods
.method protected constructor <init>(II)V
    .locals 1

    invoke-direct {p0}, Lr3/d;-><init>()V

    const-string v0, "index"

    invoke-static {p2, p1, v0}, Lr3/f4;->b(IILjava/lang/String;)I

    iput p1, p0, Lr3/h6;->e:I

    iput p2, p0, Lr3/h6;->f:I

    return-void
.end method


# virtual methods
.method protected abstract b(I)Ljava/lang/Object;
.end method

.method public final hasNext()Z
    .locals 2

    iget v0, p0, Lr3/h6;->f:I

    iget v1, p0, Lr3/h6;->e:I

    if-ge v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final hasPrevious()Z
    .locals 1

    iget v0, p0, Lr3/h6;->f:I

    if-lez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 2

    invoke-virtual {p0}, Lr3/h6;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Lr3/h6;->f:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Lr3/h6;->f:I

    invoke-virtual {p0, v0}, Lr3/h6;->b(I)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final nextIndex()I
    .locals 1

    iget v0, p0, Lr3/h6;->f:I

    return v0
.end method

.method public final previous()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lr3/h6;->hasPrevious()Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Lr3/h6;->f:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lr3/h6;->f:I

    invoke-virtual {p0, v0}, Lr3/h6;->b(I)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final previousIndex()I
    .locals 1

    iget v0, p0, Lr3/h6;->f:I

    add-int/lit8 v0, v0, -0x1

    return v0
.end method
