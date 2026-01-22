.class final Lj$/util/stream/f2;
.super Lj$/util/stream/j2;
.source "SourceFile"

# interfaces
.implements Lj$/util/stream/w2;


# virtual methods
.method public final accept(D)V
    .locals 2

    .line 2
    iget-wide p1, p0, Lj$/util/stream/j2;->b:J

    const-wide/16 v0, 0x1

    add-long/2addr p1, v0

    iput-wide p1, p0, Lj$/util/stream/j2;->b:J

    return-void
.end method

.method public final bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/stream/F0;->f(Lj$/util/stream/w2;Ljava/lang/Object;)V

    return-void
.end method

.method public final synthetic andThen(Ljava/util/function/DoubleConsumer;)Ljava/util/function/DoubleConsumer;
    .locals 0

    invoke-static {p0, p1}, Lj$/nio/channels/c;->a(Ljava/util/function/DoubleConsumer;Ljava/util/function/DoubleConsumer;)Lj$/util/function/c;

    move-result-object p1

    return-object p1
.end method

.method public final synthetic q(Ljava/lang/Double;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/stream/F0;->e(Lj$/util/stream/w2;Ljava/lang/Double;)V

    return-void
.end method
