.class public final synthetic Libv;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Licb;

.field public final synthetic b:J

.field public final synthetic c:Lhvw;


# direct methods
.method public synthetic constructor <init>(Licb;JLhvw;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Libv;->a:Licb;

    .line 5
    .line 6
    iput-wide p2, p0, Libv;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Libv;->c:Lhvw;

    .line 9
    .line 10
    return-void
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 5

    .line 1
    check-cast p1, Lhvy;

    .line 2
    .line 3
    iget-wide v0, p1, Lhvy;->f:J

    .line 4
    .line 5
    iget-wide v2, p0, Libv;->b:J

    .line 6
    .line 7
    cmp-long v0, v2, v0

    .line 8
    .line 9
    if-lez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Lmnz;->toBuilder()Lmns;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 16
    .line 17
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1}, Lmns;->o()V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object v0, p0, Libv;->c:Lhvw;

    .line 27
    .line 28
    iget-object p0, p0, Libv;->a:Licb;

    .line 29
    .line 30
    iget-object v1, p1, Lmns;->b:Lmnz;

    .line 31
    .line 32
    check-cast v1, Lhvy;

    .line 33
    .line 34
    iget v4, v1, Lhvy;->b:I

    .line 35
    .line 36
    or-int/lit8 v4, v4, 0x8

    .line 37
    .line 38
    iput v4, v1, Lhvy;->b:I

    .line 39
    .line 40
    iput-wide v2, v1, Lhvy;->f:J

    .line 41
    .line 42
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Lhvy;

    .line 47
    .line 48
    iget-object p0, p0, Licb;->b:Licd;

    .line 49
    .line 50
    invoke-interface {p0, v0, p1}, Licd;->h(Lhvw;Lhvy;)Lman;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const/4 p0, 0x1

    .line 56
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    :goto_0
    return-object p0
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
