.class public final Lict;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lbjs;Lkzi;)V
    .locals 2

    const-string v0, "enqueueStatus"

    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lbjt;->a:Lbjt;

    .line 5
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    move-result-object v0

    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 6
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    move-result v1

    if-nez v1, :cond_0

    .line 7
    invoke-virtual {v0}, Lmns;->o()V

    :cond_0
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 8
    check-cast v1, Lbjt;

    iget p1, p1, Lbjs;->f:I

    iput p1, v1, Lbjt;->c:I

    iget p1, v1, Lbjt;->b:I

    or-int/lit8 p1, p1, 0x1

    iput p1, v1, Lbjt;->b:I

    .line 9
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    move-result-object p1

    check-cast p1, Lbjt;

    iput-object p1, p0, Lict;->a:Ljava/lang/Object;

    iput-object p2, p0, Lict;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lict;->a:Ljava/lang/Object;

    iput-object p2, p0, Lict;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lobt;Lobt;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lict;->a:Ljava/lang/Object;

    .line 3
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p2, p0, Lict;->b:Ljava/lang/Object;

    return-void
.end method

.method public static final a(Ljava/io/File;JJ)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_2

    .line 7
    .line 8
    const-wide/16 v1, 0x0

    .line 9
    .line 10
    cmp-long p0, p1, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-ltz p0, :cond_1

    .line 14
    .line 15
    cmp-long p0, p3, p1

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return v1

    .line 21
    :cond_1
    move v0, v1

    .line 22
    :cond_2
    :goto_0
    return v0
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
