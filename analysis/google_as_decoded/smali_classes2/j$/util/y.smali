.class public final synthetic Lj$/util/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj$/util/A;
.implements Lj$/util/v;


# instance fields
.field public final synthetic a:Ljava/util/PrimitiveIterator$OfDouble;


# direct methods
.method private synthetic constructor <init>(Ljava/util/PrimitiveIterator$OfDouble;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj$/util/y;->a:Ljava/util/PrimitiveIterator$OfDouble;

    return-void
.end method

.method public static synthetic a(Ljava/util/PrimitiveIterator$OfDouble;)Lj$/util/A;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    instance-of v0, p0, Lj$/util/z;

    if-eqz v0, :cond_1

    check-cast p0, Lj$/util/z;

    iget-object p0, p0, Lj$/util/z;->a:Lj$/util/A;

    return-object p0

    :cond_1
    new-instance v0, Lj$/util/y;

    invoke-direct {v0, p0}, Lj$/util/y;-><init>(Ljava/util/PrimitiveIterator$OfDouble;)V

    return-object v0
.end method


# virtual methods
.method public final synthetic equals(Ljava/lang/Object;)Z
    .locals 2

    iget-object v0, p0, Lj$/util/y;->a:Ljava/util/PrimitiveIterator$OfDouble;

    instance-of v1, p1, Lj$/util/y;

    if-eqz v1, :cond_0

    check-cast p1, Lj$/util/y;

    iget-object p1, p1, Lj$/util/y;->a:Ljava/util/PrimitiveIterator$OfDouble;

    :cond_0
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final synthetic forEachRemaining(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj$/util/y;->a:Ljava/util/PrimitiveIterator$OfDouble;

    invoke-static {v0, p1}, Lj$/nio/file/z;->u(Ljava/util/PrimitiveIterator$OfDouble;Ljava/lang/Object;)V

    return-void
.end method

.method public final synthetic forEachRemaining(Ljava/util/function/Consumer;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lj$/util/y;->a:Ljava/util/PrimitiveIterator$OfDouble;

    invoke-static {v0, p1}, Lj$/nio/file/z;->v(Ljava/util/PrimitiveIterator$OfDouble;Ljava/util/function/Consumer;)V

    return-void
.end method

.method public final synthetic forEachRemaining(Ljava/util/function/DoubleConsumer;)V
    .locals 1

    .line 3
    iget-object v0, p0, Lj$/util/y;->a:Ljava/util/PrimitiveIterator$OfDouble;

    invoke-static {v0, p1}, Lj$/nio/file/z;->w(Ljava/util/PrimitiveIterator$OfDouble;Ljava/util/function/DoubleConsumer;)V

    return-void
.end method

.method public final synthetic hasNext()Z
    .locals 1

    iget-object v0, p0, Lj$/util/y;->a:Ljava/util/PrimitiveIterator$OfDouble;

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    return v0
.end method

.method public final synthetic hashCode()I
    .locals 1

    iget-object v0, p0, Lj$/util/y;->a:Ljava/util/PrimitiveIterator$OfDouble;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final synthetic next()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Lj$/util/y;->a:Ljava/util/PrimitiveIterator$OfDouble;

    invoke-static {v0}, Lj$/nio/file/z;->g(Ljava/util/PrimitiveIterator$OfDouble;)Ljava/lang/Double;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic next()Ljava/lang/Object;
    .locals 1

    .line 2
    iget-object v0, p0, Lj$/util/y;->a:Ljava/util/PrimitiveIterator$OfDouble;

    invoke-static {v0}, Lj$/nio/file/z;->j(Ljava/util/PrimitiveIterator$OfDouble;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic nextDouble()D
    .locals 2

    iget-object v0, p0, Lj$/util/y;->a:Ljava/util/PrimitiveIterator$OfDouble;

    invoke-static {v0}, Lj$/nio/file/z;->b(Ljava/util/PrimitiveIterator$OfDouble;)D

    move-result-wide v0

    return-wide v0
.end method

.method public final synthetic remove()V
    .locals 1

    iget-object v0, p0, Lj$/util/y;->a:Ljava/util/PrimitiveIterator$OfDouble;

    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    return-void
.end method
