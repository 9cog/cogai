.class public final Llar;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field private final a:J

.field private final b:J

.field private final c:J

.field private final d:J

.field private final e:J

.field private final f:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-static {v0}, Lhgz;->aa(Z)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0}, Lhgz;->aa(Z)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Lhgz;->aa(Z)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Lhgz;->aa(Z)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Lhgz;->aa(Z)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, Lhgz;->aa(Z)V

    .line 21
    .line 22
    .line 23
    const-wide/16 v0, 0x0

    .line 24
    .line 25
    iput-wide v0, p0, Llar;->a:J

    .line 26
    .line 27
    iput-wide v0, p0, Llar;->b:J

    .line 28
    .line 29
    iput-wide v0, p0, Llar;->c:J

    .line 30
    .line 31
    iput-wide v0, p0, Llar;->d:J

    .line 32
    .line 33
    iput-wide v0, p0, Llar;->e:J

    .line 34
    .line 35
    iput-wide v0, p0, Llar;->f:J

    .line 36
    .line 37
    return-void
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
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of p0, p1, Llar;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, Llar;

    .line 6
    .line 7
    iget-wide v0, p1, Llar;->a:J

    .line 8
    .line 9
    iget-wide v0, p1, Llar;->b:J

    .line 10
    .line 11
    iget-wide v0, p1, Llar;->c:J

    .line 12
    .line 13
    iget-wide v0, p1, Llar;->d:J

    .line 14
    .line 15
    iget-wide v0, p1, Llar;->e:J

    .line 16
    .line 17
    iget-wide p0, p1, Llar;->f:J

    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
    .line 23
    .line 24
    .line 25
.end method

.method public final hashCode()I
    .locals 8

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v7

    .line 7
    move-object v2, v7

    .line 8
    move-object v3, v7

    .line 9
    move-object v4, v7

    .line 10
    move-object v5, v7

    .line 11
    move-object v6, v7

    .line 12
    filled-new-array/range {v2 .. v7}, [Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {p0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {p0}, Lhgz;->aA(Ljava/lang/Object;)Lkzh;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "hitCount"

    .line 6
    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1, v2}, Lkzh;->f(Ljava/lang/String;J)V

    .line 10
    .line 11
    .line 12
    const-string v0, "missCount"

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1, v2}, Lkzh;->f(Ljava/lang/String;J)V

    .line 15
    .line 16
    .line 17
    const-string v0, "loadSuccessCount"

    .line 18
    .line 19
    invoke-virtual {p0, v0, v1, v2}, Lkzh;->f(Ljava/lang/String;J)V

    .line 20
    .line 21
    .line 22
    const-string v0, "loadExceptionCount"

    .line 23
    .line 24
    invoke-virtual {p0, v0, v1, v2}, Lkzh;->f(Ljava/lang/String;J)V

    .line 25
    .line 26
    .line 27
    const-string v0, "totalLoadTime"

    .line 28
    .line 29
    invoke-virtual {p0, v0, v1, v2}, Lkzh;->f(Ljava/lang/String;J)V

    .line 30
    .line 31
    .line 32
    const-string v0, "evictionCount"

    .line 33
    .line 34
    invoke-virtual {p0, v0, v1, v2}, Lkzh;->f(Ljava/lang/String;J)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lkzh;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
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
.end method
