.class public final Ldzr;
.super Ljava/io/InputStream;
.source "PG"

# interfaces
.implements Lj$/io/InputStreamRetargetInterface;


# instance fields
.field public final a:Lluc;

.field public volatile b:Z


# direct methods
.method public constructor <init>(Ljava/io/InputStream;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Ldzr;->b:Z

    .line 6
    .line 7
    new-instance v0, Lluc;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Lluc;-><init>(Ljava/io/InputStream;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Ldzr;->a:Lluc;

    .line 13
    .line 14
    return-void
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
    iget-object p0, p0, Ldzr;->a:Lluc;

    .line 2
    .line 3
    invoke-virtual {p0}, Lluc;->available()I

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

.method public final close()V
    .locals 0

    .line 1
    iget-object p0, p0, Ldzr;->a:Lluc;

    .line 2
    .line 3
    invoke-virtual {p0}, Lluc;->close()V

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
    iget-object p0, p0, Ldzr;->a:Lluc;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lluc;->mark(I)V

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
    iget-object p0, p0, Ldzr;->a:Lluc;

    .line 2
    .line 3
    invoke-virtual {p0}, Lluc;->markSupported()Z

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

    .line 1
    iget-boolean v0, p0, Ldzr;->b:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Ldzr;->close()V

    const/4 p0, -0x1

    return p0

    :cond_0
    iget-object p0, p0, Ldzr;->a:Lluc;

    .line 2
    invoke-virtual {p0}, Lluc;->read()I

    move-result p0

    return p0
.end method

.method public final read([B)I
    .locals 1

    .line 3
    iget-boolean v0, p0, Ldzr;->b:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Ldzr;->close()V

    const/4 p0, -0x1

    return p0

    :cond_0
    iget-object p0, p0, Ldzr;->a:Lluc;

    .line 4
    invoke-virtual {p0, p1}, Lluc;->read([B)I

    move-result p0

    return p0
.end method

.method public final read([BII)I
    .locals 1

    .line 5
    iget-boolean v0, p0, Ldzr;->b:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Ldzr;->close()V

    const/4 p0, -0x1

    return p0

    :cond_0
    iget-object p0, p0, Ldzr;->a:Lluc;

    .line 6
    invoke-virtual {p0, p1, p2, p3}, Lluc;->read([BII)I

    move-result p0

    return p0
.end method

.method public final reset()V
    .locals 0

    .line 1
    iget-object p0, p0, Ldzr;->a:Lluc;

    .line 2
    .line 3
    invoke-virtual {p0}, Lluc;->reset()V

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
    .locals 0

    .line 1
    iget-object p0, p0, Ldzr;->a:Lluc;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lluc;->skip(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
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
