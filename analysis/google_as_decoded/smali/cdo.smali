.class public final Lcdo;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcdl;


# static fields
.field public static final a:Llgq;


# instance fields
.field public final b:Lnce;


# direct methods
.method static constructor <clinit>()V
    .locals 29

    .line 1
    const-string v14, "Surprise (positive)"

    .line 2
    .line 3
    const-string v15, "Tiredness"

    .line 4
    .line 5
    const-string v0, "Determination"

    .line 6
    .line 7
    const-string v1, "Disappointment"

    .line 8
    .line 9
    const-string v2, "Disgust"

    .line 10
    .line 11
    const-string v3, "Distress"

    .line 12
    .line 13
    const-string v4, "Excitement"

    .line 14
    .line 15
    const-string v5, "Fear"

    .line 16
    .line 17
    const-string v6, "Horror"

    .line 18
    .line 19
    const-string v7, "Interest"

    .line 20
    .line 21
    const-string v8, "Joy"

    .line 22
    .line 23
    const-string v9, "Realization"

    .line 24
    .line 25
    const-string v10, "Relief"

    .line 26
    .line 27
    const-string v11, "Sadness"

    .line 28
    .line 29
    const-string v12, "Satisfaction"

    .line 30
    .line 31
    const-string v13, "Surprise (negative)"

    .line 32
    .line 33
    filled-new-array/range {v0 .. v15}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v28

    .line 37
    const-string v26, "Contempt"

    .line 38
    .line 39
    const-string v27, "Craving"

    .line 40
    .line 41
    const-string v16, "Adoration"

    .line 42
    .line 43
    const-string v17, "Amusement"

    .line 44
    .line 45
    const-string v18, "Anger"

    .line 46
    .line 47
    const-string v19, "Anxiety"

    .line 48
    .line 49
    const-string v20, "Awe"

    .line 50
    .line 51
    const-string v21, "Awkwardness"

    .line 52
    .line 53
    const-string v22, "Boredom"

    .line 54
    .line 55
    const-string v23, "Calmness"

    .line 56
    .line 57
    const-string v24, "Concentration"

    .line 58
    .line 59
    const-string v25, "Confusion"

    .line 60
    .line 61
    invoke-static/range {v16 .. v28}, Llgq;->v(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)Llgq;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lcdo;->a:Llgq;

    .line 66
    .line 67
    return-void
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
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method public constructor <init>(Lnce;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcdo;->b:Lnce;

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

.method public static d()Lcdo;
    .locals 6

    .line 1
    new-instance v0, Lcdo;

    .line 2
    .line 3
    sget-object v1, Lnce;->a:Lnce;

    .line 4
    .line 5
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 10
    .line 11
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1}, Lmns;->o()V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 21
    .line 22
    move-object v3, v2

    .line 23
    check-cast v3, Lnce;

    .line 24
    .line 25
    const-wide/16 v4, -0x1

    .line 26
    .line 27
    iput-wide v4, v3, Lnce;->b:J

    .line 28
    .line 29
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    invoke-virtual {v1}, Lmns;->o()V

    .line 36
    .line 37
    .line 38
    :cond_1
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 39
    .line 40
    check-cast v2, Lnce;

    .line 41
    .line 42
    iput-wide v4, v2, Lnce;->c:J

    .line 43
    .line 44
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Lnce;

    .line 49
    .line 50
    invoke-direct {v0, v1}, Lcdo;-><init>(Lnce;)V

    .line 51
    .line 52
    .line 53
    return-object v0
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method


# virtual methods
.method public final a()F
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v0

    .line 4
    move v3, v1

    .line 5
    :goto_0
    sget-object v4, Lcdo;->a:Llgq;

    .line 6
    .line 7
    check-cast v4, Llmc;

    .line 8
    .line 9
    iget v4, v4, Llmc;->c:I

    .line 10
    .line 11
    if-ge v2, v4, :cond_2

    .line 12
    .line 13
    if-ltz v2, :cond_0

    .line 14
    .line 15
    if-ge v2, v4, :cond_0

    .line 16
    .line 17
    move v4, v0

    .line 18
    move v5, v1

    .line 19
    :goto_1
    iget-object v6, p0, Lcdo;->b:Lnce;

    .line 20
    .line 21
    iget-object v6, v6, Lnce;->d:Lmoo;

    .line 22
    .line 23
    invoke-interface {v6}, Lmoo;->size()I

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    if-ge v4, v6, :cond_1

    .line 28
    .line 29
    iget-object v6, p0, Lcdo;->b:Lnce;

    .line 30
    .line 31
    iget-object v6, v6, Lnce;->d:Lmoo;

    .line 32
    .line 33
    invoke-interface {v6, v4}, Lmoo;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    check-cast v6, Lncd;

    .line 38
    .line 39
    iget-object v6, v6, Lncd;->c:Lmoe;

    .line 40
    .line 41
    invoke-interface {v6, v2}, Lmoe;->e(I)F

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    invoke-static {v5, v6}, Ljava/lang/Math;->max(FF)F

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    add-int/lit8 v4, v4, 0x1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_0
    move v5, v1

    .line 53
    :cond_1
    invoke-static {v3, v5}, Ljava/lang/Math;->max(FF)F

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    add-int/lit8 v2, v2, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    return v3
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
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method public final b()Lj$/util/Optional;
    .locals 0

    .line 1
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final c(I)F
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcdo;->b:Lnce;

    .line 4
    .line 5
    iget-object v0, v0, Lnce;->d:Lmoo;

    .line 6
    .line 7
    invoke-interface {v0}, Lmoo;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-ge p1, v0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lcdo;->b:Lnce;

    .line 14
    .line 15
    iget-object p0, p0, Lnce;->d:Lmoo;

    .line 16
    .line 17
    invoke-interface {p0, p1}, Lmoo;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Lncd;

    .line 22
    .line 23
    iget p0, p0, Lncd;->b:F

    .line 24
    .line 25
    return p0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0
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
.end method

.method public final bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcdl;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcdo;->a()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-interface {p1}, Lcdl;->a()F

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-static {p0, p1}, Ljava/lang/Float;->compare(FF)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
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
