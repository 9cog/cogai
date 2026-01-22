.class public final synthetic Lj$/util/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj$/util/E;
.implements Lj$/util/v;


# instance fields
.field public final synthetic a:Ljava/util/PrimitiveIterator$OfInt;


# direct methods
.method private synthetic constructor <init>(Ljava/util/PrimitiveIterator$OfInt;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj$/util/C;->a:Ljava/util/PrimitiveIterator$OfInt;

    return-void
.end method

.method public static synthetic a(Ljava/util/PrimitiveIterator$OfInt;)Lj$/util/E;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    instance-of v0, p0, Lj$/util/D;

    if-eqz v0, :cond_1

    check-cast p0, Lj$/util/D;

    iget-object p0, p0, Lj$/util/D;->a:Lj$/util/E;

    return-object p0

    :cond_1
    new-instance v0, Lj$/util/C;

    invoke-direct {v0, p0}, Lj$/util/C;-><init>(Ljava/util/PrimitiveIterator$OfInt;)V

    return-object v0
.end method


# virtual methods
.method public final synthetic equals(Ljava/lang/Object;)Z
    .locals 2

    iget-object v0, p0, Lj$/util/C;->a:Ljava/util/PrimitiveIterator$OfInt;

    instance-of v1, p1, Lj$/util/C;

    if-eqz v1, :cond_0

    check-cast p1, Lj$/util/C;

    iget-object p1, p1, Lj$/util/C;->a:Ljava/util/PrimitiveIterator$OfInt;

    :cond_0
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final synthetic forEachRemaining(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj$/util/C;->a:Ljava/util/PrimitiveIterator$OfInt;

    invoke-static {v0, p1}, Lj$/nio/file/z;->x(Ljava/util/PrimitiveIterator$OfInt;Ljava/lang/Object;)V

    return-void
.end method

.method public final synthetic forEachRemaining(Ljava/util/function/Consumer;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lj$/util/C;->a:Ljava/util/PrimitiveIterator$OfInt;

    invoke-static {v0, p1}, Lj$/nio/file/z;->y(Ljava/util/PrimitiveIterator$OfInt;Ljava/util/function/Consumer;)V

    return-void
.end method

.method public final synthetic forEachRemaining(Ljava/util/function/IntConsumer;)V
    .locals 1

    .line 3
    iget-object v0, p0, Lj$/util/C;->a:Ljava/util/PrimitiveIterator$OfInt;

    invoke-static {v0, p1}, Lj$/nio/file/z;->z(Ljava/util/PrimitiveIterator$OfInt;Ljava/util/function/IntConsumer;)V

    return-void
.end method

.method public final synthetic hasNext()Z
    .locals 1

    iget-object v0, p0, Lj$/util/C;->a:Ljava/util/PrimitiveIterator$OfInt;

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    return v0
.end method

.method public final synthetic hashCode()I
    .locals 1

    iget-object v0, p0, Lj$/util/C;->a:Ljava/util/PrimitiveIterator$OfInt;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final synthetic next()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lj$/util/C;->a:Ljava/util/PrimitiveIterator$OfInt;

    invoke-static {v0}, Lj$/nio/file/z;->h(Ljava/util/PrimitiveIterator$OfInt;)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic next()Ljava/lang/Object;
    .locals 1

    .line 2
    iget-object v0, p0, Lj$/util/C;->a:Ljava/util/PrimitiveIterator$OfInt;

    invoke-static {v0}, Lj$/nio/file/z;->k(Ljava/util/PrimitiveIterator$OfInt;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic nextInt()I
    .locals 1

    iget-object v0, p0, Lj$/util/C;->a:Ljava/util/PrimitiveIterator$OfInt;

    invoke-static {v0}, Lj$/nio/file/z;->d(Ljava/util/PrimitiveIterator$OfInt;)I

    move-result v0

    return v0
.end method

.method public final synthetic remove()V
    .locals 1

    iget-object v0, p0, Lj$/util/C;->a:Ljava/util/PrimitiveIterator$OfInt;

    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    return-void
.end method
