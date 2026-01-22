.class public final Lknp;
.super Lknj;
.source "PG"


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lknj;-><init>([B)V

    .line 3
    .line 4
    .line 5
    return-void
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


# virtual methods
.method public final a(Lknz;FF)V
    .locals 6

    .line 1
    mul-float/2addr p3, p2

    .line 2
    const/high16 p0, 0x43340000    # 180.0f

    .line 3
    .line 4
    const/high16 p2, 0x42b40000    # 90.0f

    .line 5
    .line 6
    invoke-virtual {p1, p3, p0, p2}, Lknz;->f(FFF)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lknv;

    .line 10
    .line 11
    add-float/2addr p3, p3

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, v1, v1, p3, p3}, Lknv;-><init>(FFFF)V

    .line 14
    .line 15
    .line 16
    iput p0, v0, Lknv;->e:F

    .line 17
    .line 18
    iput p2, v0, Lknv;->f:F

    .line 19
    .line 20
    iget-object p2, p1, Lknz;->f:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    new-instance p2, Lkny;

    .line 26
    .line 27
    invoke-direct {p2}, Lkny;-><init>()V

    .line 28
    .line 29
    .line 30
    const/high16 v0, 0x43870000    # 270.0f

    .line 31
    .line 32
    invoke-virtual {p1, p2, p0, v0}, Lknz;->b(Lkny;FF)V

    .line 33
    .line 34
    .line 35
    const-wide v2, 0x4070e00000000000L    # 270.0

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    invoke-static {v2, v3}, Ljava/lang/Math;->toRadians(D)D

    .line 41
    .line 42
    .line 43
    move-result-wide v4

    .line 44
    invoke-static {v4, v5}, Ljava/lang/Math;->cos(D)D

    .line 45
    .line 46
    .line 47
    move-result-wide v4

    .line 48
    double-to-float p0, v4

    .line 49
    add-float/2addr p3, v1

    .line 50
    const/high16 p2, 0x40000000    # 2.0f

    .line 51
    .line 52
    div-float p2, p3, p2

    .line 53
    .line 54
    const/high16 v0, 0x3f000000    # 0.5f

    .line 55
    .line 56
    mul-float/2addr p3, v0

    .line 57
    mul-float/2addr p0, p2

    .line 58
    add-float/2addr p0, p3

    .line 59
    iput p0, p1, Lknz;->b:F

    .line 60
    .line 61
    invoke-static {v2, v3}, Ljava/lang/Math;->toRadians(D)D

    .line 62
    .line 63
    .line 64
    move-result-wide v0

    .line 65
    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    .line 66
    .line 67
    .line 68
    move-result-wide v0

    .line 69
    double-to-float p0, v0

    .line 70
    mul-float/2addr p2, p0

    .line 71
    add-float/2addr p3, p2

    .line 72
    iput p3, p1, Lknz;->c:F

    .line 73
    .line 74
    return-void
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
