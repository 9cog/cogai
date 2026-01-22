.class abstract Lq3/w0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# instance fields
.field e:I

.field f:I

.field g:I

.field final synthetic h:Lq3/a1;


# direct methods
.method synthetic constructor <init>(Lq3/a1;Lq3/v0;)V
    .locals 0

    iput-object p1, p0, Lq3/w0;->h:Lq3/a1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lq3/a1;->a(Lq3/a1;)I

    move-result p2

    iput p2, p0, Lq3/w0;->e:I

    invoke-virtual {p1}, Lq3/a1;->e()I

    move-result p1

    iput p1, p0, Lq3/w0;->f:I

    const/4 p1, -0x1

    iput p1, p0, Lq3/w0;->g:I

    return-void
.end method

.method private final c()V
    .locals 2

    iget-object v0, p0, Lq3/w0;->h:Lq3/a1;

    invoke-static {v0}, Lq3/a1;->a(Lq3/a1;)I

    move-result v0

    iget v1, p0, Lq3/w0;->e:I

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/util/ConcurrentModificationException;

    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw v0
.end method


# virtual methods
.method abstract b(I)Ljava/lang/Object;
.end method

.method public final hasNext()Z
    .locals 1

    iget v0, p0, Lq3/w0;->f:I

    if-ltz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 3

    invoke-direct {p0}, Lq3/w0;->c()V

    invoke-virtual {p0}, Lq3/w0;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Lq3/w0;->f:I

    iput v0, p0, Lq3/w0;->g:I

    invoke-virtual {p0, v0}, Lq3/w0;->b(I)Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Lq3/w0;->h:Lq3/a1;

    iget v2, p0, Lq3/w0;->f:I

    invoke-virtual {v1, v2}, Lq3/a1;->f(I)I

    move-result v1

    iput v1, p0, Lq3/w0;->f:I

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final remove()V
    .locals 3

    invoke-direct {p0}, Lq3/w0;->c()V

    iget v0, p0, Lq3/w0;->g:I

    if-ltz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v1, "no calls to next() since the last call to remove()"

    invoke-static {v0, v1}, Lq3/w;->e(ZLjava/lang/Object;)V

    iget v0, p0, Lq3/w0;->e:I

    add-int/lit8 v0, v0, 0x20

    iput v0, p0, Lq3/w0;->e:I

    iget-object v0, p0, Lq3/w0;->h:Lq3/a1;

    iget v1, p0, Lq3/w0;->g:I

    iget-object v2, v0, Lq3/a1;->g:[Ljava/lang/Object;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    aget-object v1, v2, v1

    invoke-virtual {v0, v1}, Lq3/a1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget v0, p0, Lq3/w0;->f:I

    const/4 v1, -0x1

    add-int/2addr v0, v1

    iput v0, p0, Lq3/w0;->f:I

    iput v1, p0, Lq3/w0;->g:I

    return-void
.end method
