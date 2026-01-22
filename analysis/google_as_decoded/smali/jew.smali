.class final Ljew;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:J

.field final synthetic c:J


# direct methods
.method public constructor <init>(JJ)V
    .locals 1

    .line 1
    const-string v0, "\n    DELETE FROM blobs\n    WHERE createdTimestampMillis >= ?\n      AND createdTimestampMillis < ?\n    "

    .line 2
    .line 3
    iput-object v0, p0, Ljew;->a:Ljava/lang/String;

    .line 4
    .line 5
    iput-wide p1, p0, Ljew;->b:J

    .line 6
    .line 7
    iput-wide p3, p0, Ljew;->c:J

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Logp;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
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
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lbdx;

    .line 2
    .line 3
    const-string v0, "_connection"

    .line 4
    .line 5
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Ljew;->a:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lbdx;->l(Ljava/lang/String;)Laih;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :try_start_0
    iget-wide v1, p0, Ljew;->b:J

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    invoke-interface {v0, v3, v1, v2}, Lajk;->g(IJ)V

    .line 18
    .line 19
    .line 20
    iget-wide v1, p0, Ljew;->c:J

    .line 21
    .line 22
    const/4 p0, 0x2

    .line 23
    invoke-interface {v0, p0, v1, v2}, Lajk;->g(IJ)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0}, Lajk;->m()Z

    .line 27
    .line 28
    .line 29
    invoke-static {p1}, Lwn;->R(Lbdx;)I

    .line 30
    .line 31
    .line 32
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    invoke-interface {v0}, Lajk;->j()V

    .line 34
    .line 35
    .line 36
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :catchall_0
    move-exception p0

    .line 42
    invoke-interface {v0}, Lajk;->j()V

    .line 43
    .line 44
    .line 45
    throw p0
    .line 46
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
