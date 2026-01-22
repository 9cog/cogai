.class final Lnuy;
.super Ljava/io/InputStream;
.source "PG"

# interfaces
.implements Lj$/io/InputStreamRetargetInterface;
.implements Lnhu;


# instance fields
.field private final a:Lnux;


# direct methods
.method public constructor <init>(Lnux;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "buffer"

    .line 5
    .line 6
    invoke-static {p1, v0}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lnuy;->a:Lnux;

    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final available()I
    .locals 0

    .line 1
    iget-object p0, p0, Lnuy;->a:Lnux;

    .line 2
    .line 3
    check-cast p0, Lnpl;

    .line 4
    .line 5
    iget p0, p0, Lnpl;->a:I

    .line 6
    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final close()V
    .locals 0

    .line 1
    iget-object p0, p0, Lnuy;->a:Lnux;

    .line 2
    .line 3
    invoke-interface {p0}, Lnux;->close()V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final mark(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lnuy;->a:Lnux;

    .line 2
    .line 3
    invoke-interface {p0}, Lnux;->b()V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final markSupported()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lnuy;->a:Lnux;

    .line 2
    .line 3
    invoke-interface {p0}, Lnux;->d()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final read()I
    .locals 1

    iget-object p0, p0, Lnuy;->a:Lnux;

    move-object v0, p0

    check-cast v0, Lnpl;

    .line 1
    iget v0, v0, Lnpl;->a:I

    if-nez v0, :cond_0

    const/4 p0, -0x1

    return p0

    :cond_0
    invoke-interface {p0}, Lnux;->e()I

    move-result p0

    return p0
.end method

.method public final read([BII)I
    .locals 1

    iget-object v0, p0, Lnuy;->a:Lnux;

    check-cast v0, Lnpl;

    .line 2
    iget v0, v0, Lnpl;->a:I

    if-nez v0, :cond_0

    const/4 p0, -0x1

    return p0

    :cond_0
    invoke-static {v0, p3}, Ljava/lang/Math;->min(II)I

    move-result p3

    iget-object p0, p0, Lnuy;->a:Lnux;

    .line 3
    invoke-interface {p0, p1, p2, p3}, Lnux;->k([BII)V

    return p3
.end method

.method public final reset()V
    .locals 0

    .line 1
    iget-object p0, p0, Lnuy;->a:Lnux;

    .line 2
    .line 3
    invoke-interface {p0}, Lnux;->c()V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final skip(J)J
    .locals 2

    .line 1
    iget-object v0, p0, Lnuy;->a:Lnux;

    .line 2
    .line 3
    check-cast v0, Lnpl;

    .line 4
    .line 5
    iget v0, v0, Lnpl;->a:I

    .line 6
    .line 7
    int-to-long v0, v0

    .line 8
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->min(JJ)J

    .line 9
    .line 10
    .line 11
    move-result-wide p1

    .line 12
    long-to-int p1, p1

    .line 13
    iget-object p0, p0, Lnuy;->a:Lnux;

    .line 14
    .line 15
    invoke-interface {p0, p1}, Lnux;->l(I)V

    .line 16
    .line 17
    .line 18
    int-to-long p0, p1

    .line 19
    return-wide p0
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final synthetic transferTo(Ljava/io/OutputStream;)J
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/io/DesugarInputStream;->transferTo(Ljava/io/InputStream;Ljava/io/OutputStream;)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
