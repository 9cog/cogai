.class final Loxz;
.super Loxy;
.source "PG"


# instance fields
.field private final a:Loyz;


# direct methods
.method public constructor <init>(J)V
    .locals 1

    .line 1
    invoke-direct {p0}, Loxy;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Loyz;

    .line 5
    .line 6
    invoke-direct {v0}, Loyz;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Loxz;->a:Loyz;

    .line 10
    .line 11
    iget-object v0, v0, Loyz;->f:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-static {v0}, Lobr;->br(Lozg;)Loyk;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0, v0, p1, p2}, Loxy;->e(Loyk;J)V

    .line 18
    .line 19
    .line 20
    return-void
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final b(Loyk;)V
    .locals 5

    .line 1
    new-instance v0, Loyj;

    .line 2
    .line 3
    invoke-direct {v0}, Loyj;-><init>()V

    .line 4
    .line 5
    .line 6
    :goto_0
    iget-object v1, p0, Loxz;->a:Loyz;

    .line 7
    .line 8
    iget-object v1, v1, Loyz;->g:Ljava/lang/Object;

    .line 9
    .line 10
    const-wide/16 v2, 0x2000

    .line 11
    .line 12
    invoke-interface {v1, v0, v2, v3}, Lozi;->b(Loyj;J)J

    .line 13
    .line 14
    .line 15
    move-result-wide v1

    .line 16
    const-wide/16 v3, -0x1

    .line 17
    .line 18
    cmp-long v1, v1, v3

    .line 19
    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    iget-wide v1, v0, Loyj;->b:J

    .line 23
    .line 24
    invoke-interface {p1, v0, v1, v2}, Loyk;->bV(Loyj;J)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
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

.method public final c()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
    .line 3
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
