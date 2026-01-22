.class public final synthetic Lgii;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lgil;

.field public final synthetic b:Ljava/io/InputStream;


# direct methods
.method public synthetic constructor <init>(Lgil;Ljava/io/InputStream;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgii;->a:Lgil;

    .line 5
    .line 6
    iput-object p2, p0, Lgii;->b:Ljava/io/InputStream;

    .line 7
    .line 8
    return-void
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
.method public final call()Ljava/lang/Object;
    .locals 13

    .line 1
    iget-object v0, p0, Lgii;->a:Lgil;

    .line 2
    .line 3
    invoke-virtual {v0}, Lgil;->b()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0}, Lgil;->a()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    iget-object v0, v0, Lgil;->c:Ljtg;

    .line 12
    .line 13
    invoke-static {v0}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    add-int/2addr v1, v1

    .line 17
    div-int/lit16 v1, v1, 0x3e8

    .line 18
    .line 19
    mul-int/lit8 v1, v1, 0x14

    .line 20
    .line 21
    mul-int/2addr v1, v2

    .line 22
    new-array v1, v1, [B

    .line 23
    .line 24
    const/high16 v2, 0x42960000    # 75.0f

    .line 25
    .line 26
    :cond_0
    :goto_0
    iget-object v3, p0, Lgii;->b:Ljava/io/InputStream;

    .line 27
    .line 28
    invoke-virtual {v3, v1}, Ljava/io/InputStream;->read([B)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    const/4 v4, -0x1

    .line 33
    if-ne v3, v4, :cond_1

    .line 34
    .line 35
    const/4 p0, 0x0

    .line 36
    invoke-static {p0, v0}, Lgkb;->f(ILjtg;)V

    .line 37
    .line 38
    .line 39
    const/4 p0, 0x0

    .line 40
    return-object p0

    .line 41
    :cond_1
    if-eqz v3, :cond_0

    .line 42
    .line 43
    if-gtz v3, :cond_2

    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    int-to-double v4, v3

    .line 48
    const-wide/16 v6, 0x0

    .line 49
    .line 50
    move-wide v8, v6

    .line 51
    :goto_1
    const/4 v10, 0x2

    .line 52
    if-lt v3, v10, :cond_3

    .line 53
    .line 54
    add-int/lit8 v10, v3, -0x1

    .line 55
    .line 56
    aget-byte v10, v1, v10

    .line 57
    .line 58
    shl-int/lit8 v10, v10, 0x8

    .line 59
    .line 60
    add-int/lit8 v3, v3, -0x2

    .line 61
    .line 62
    aget-byte v11, v1, v3

    .line 63
    .line 64
    and-int/lit16 v11, v11, 0xff

    .line 65
    .line 66
    add-int/2addr v10, v11

    .line 67
    int-to-long v11, v10

    .line 68
    add-long/2addr v8, v11

    .line 69
    mul-int/2addr v10, v10

    .line 70
    int-to-long v10, v10

    .line 71
    add-long/2addr v6, v10

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    const-wide/high16 v10, 0x4000000000000000L    # 2.0

    .line 74
    .line 75
    div-double/2addr v4, v10

    .line 76
    long-to-double v6, v6

    .line 77
    mul-long/2addr v8, v8

    .line 78
    mul-double/2addr v6, v4

    .line 79
    long-to-double v8, v8

    .line 80
    sub-double/2addr v6, v8

    .line 81
    mul-double/2addr v4, v4

    .line 82
    div-double/2addr v6, v4

    .line 83
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    .line 84
    .line 85
    .line 86
    move-result-wide v3

    .line 87
    double-to-float v3, v3

    .line 88
    :goto_2
    cmpg-float v4, v2, v3

    .line 89
    .line 90
    if-gez v4, :cond_4

    .line 91
    .line 92
    const v4, 0x3f7fbe77    # 0.999f

    .line 93
    .line 94
    .line 95
    mul-float/2addr v2, v4

    .line 96
    const v4, 0x3a83126f    # 0.001f

    .line 97
    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_4
    const v4, 0x3f733333    # 0.95f

    .line 101
    .line 102
    .line 103
    mul-float/2addr v2, v4

    .line 104
    const v4, 0x3d4ccccd    # 0.05f

    .line 105
    .line 106
    .line 107
    :goto_3
    mul-float/2addr v4, v3

    .line 108
    add-float/2addr v2, v4

    .line 109
    float-to-double v4, v2

    .line 110
    const-wide/16 v6, 0x0

    .line 111
    .line 112
    cmpl-double v4, v4, v6

    .line 113
    .line 114
    const/high16 v5, 0x41200000    # 10.0f

    .line 115
    .line 116
    const/high16 v6, -0x3d100000    # -120.0f

    .line 117
    .line 118
    if-lez v4, :cond_5

    .line 119
    .line 120
    div-float/2addr v3, v2

    .line 121
    float-to-double v3, v3

    .line 122
    const-wide v7, 0x3eb0c6f7a0b5ed8dL    # 1.0E-6

    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    cmpl-double v7, v3, v7

    .line 128
    .line 129
    if-lez v7, :cond_5

    .line 130
    .line 131
    invoke-static {v3, v4}, Ljava/lang/Math;->log10(D)D

    .line 132
    .line 133
    .line 134
    move-result-wide v3

    .line 135
    double-to-float v3, v3

    .line 136
    mul-float v6, v3, v5

    .line 137
    .line 138
    :cond_5
    const/high16 v3, -0x40000000    # -2.0f

    .line 139
    .line 140
    invoke-static {v6, v3}, Ljava/lang/Math;->max(FF)F

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    invoke-static {v3, v5}, Ljava/lang/Math;->min(FF)F

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    const/high16 v4, 0x40000000    # 2.0f

    .line 149
    .line 150
    add-float/2addr v3, v4

    .line 151
    const/high16 v4, 0x42c80000    # 100.0f

    .line 152
    .line 153
    mul-float/2addr v3, v4

    .line 154
    const/high16 v4, 0x41400000    # 12.0f

    .line 155
    .line 156
    div-float/2addr v3, v4

    .line 157
    float-to-int v3, v3

    .line 158
    invoke-static {v3, v0}, Lgkb;->f(ILjtg;)V

    .line 159
    .line 160
    .line 161
    goto/16 :goto_0
    .line 162
    .line 163
    .line 164
.end method
