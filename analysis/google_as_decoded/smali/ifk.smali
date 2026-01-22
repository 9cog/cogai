.class public final synthetic Lifk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkzk;


# instance fields
.field public final synthetic a:Lhvn;


# direct methods
.method public synthetic constructor <init>(Lhvn;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lifk;->a:Lhvn;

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


# virtual methods
.method public final a(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    check-cast p1, Lhvn;

    .line 2
    .line 3
    sget v0, Lifq;->d:I

    .line 4
    .line 5
    iget-object p0, p0, Lifk;->a:Lhvn;

    .line 6
    .line 7
    iget-object v0, p0, Lhvn;->c:Lhvs;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lhvs;->a:Lhvs;

    .line 12
    .line 13
    :cond_0
    iget-object v1, p1, Lhvn;->c:Lhvs;

    .line 14
    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    sget-object v1, Lhvs;->a:Lhvs;

    .line 18
    .line 19
    :cond_1
    invoke-virtual {v0, v1}, Lmnz;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    iget v0, p0, Lhvn;->f:I

    .line 26
    .line 27
    iget v1, p1, Lhvn;->f:I

    .line 28
    .line 29
    if-ne v0, v1, :cond_2

    .line 30
    .line 31
    iget-wide v0, p0, Lhvn;->d:J

    .line 32
    .line 33
    iget-wide p0, p1, Lhvn;->d:J

    .line 34
    .line 35
    cmp-long p0, v0, p0

    .line 36
    .line 37
    if-nez p0, :cond_2

    .line 38
    .line 39
    const/4 p0, 0x1

    .line 40
    return p0

    .line 41
    :cond_2
    const/4 p0, 0x0

    .line 42
    return p0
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
