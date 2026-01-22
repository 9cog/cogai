.class final Loxt;
.super Loxy;
.source "PG"


# instance fields
.field final a:Loyj;

.field b:J


# direct methods
.method public constructor <init>(J)V
    .locals 3

    .line 1
    invoke-direct {p0}, Loxy;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Loyj;

    .line 5
    .line 6
    invoke-direct {v0}, Loyj;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Loxt;->a:Loyj;

    .line 10
    .line 11
    const-wide/16 v1, -0x1

    .line 12
    .line 13
    iput-wide v1, p0, Loxt;->b:J

    .line 14
    .line 15
    invoke-virtual {p0, v0, p1, p2}, Loxy;->e(Loyk;J)V

    .line 16
    .line 17
    .line 18
    return-void
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-wide v0, p0, Loxt;->b:J

    .line 2
    .line 3
    return-wide v0
    .line 4
    .line 5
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
.end method

.method public final b(Loyk;)V
    .locals 6

    .line 1
    iget-object v0, p0, Loxt;->a:Loyj;

    .line 2
    .line 3
    iget-wide v4, v0, Loyj;->b:J

    .line 4
    .line 5
    check-cast p1, Loza;

    .line 6
    .line 7
    iget-object v1, p1, Loza;->b:Loyj;

    .line 8
    .line 9
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    invoke-virtual/range {v0 .. v5}, Loyj;->D(Loyj;JJ)V

    .line 12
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

.method public final d(Lotp;)Lotp;
    .locals 3

    .line 1
    const-string v0, "Content-Length"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lotp;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object v1, p0, Loxt;->e:Ljava/io/OutputStream;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Loxt;->a:Loyj;

    .line 16
    .line 17
    iget-wide v1, v1, Loyj;->b:J

    .line 18
    .line 19
    iput-wide v1, p0, Loxt;->b:J

    .line 20
    .line 21
    new-instance v1, Loto;

    .line 22
    .line 23
    invoke-direct {v1, p1}, Loto;-><init>(Lotp;)V

    .line 24
    .line 25
    .line 26
    const-string p1, "Transfer-Encoding"

    .line 27
    .line 28
    invoke-virtual {v1, p1}, Loto;->d(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, Loxt;->a:Loyj;

    .line 32
    .line 33
    iget-wide p0, p0, Loyj;->b:J

    .line 34
    .line 35
    invoke-static {p0, p1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {v1, v0, p0}, Loto;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Loto;->a()Lotp;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
