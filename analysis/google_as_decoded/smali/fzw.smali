.class public final Lfzw;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lfzw;


# instance fields
.field private final b:Z

.field private final c:Z

.field private final d:Z

.field private final e:Z

.field private final f:Z

.field private final g:Z

.field private final h:Z

.field private final i:Z

.field private final j:Z

.field private final k:Z

.field private final l:Z

.field private final m:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lfzw;

    .line 2
    .line 3
    invoke-direct {v0}, Lfzw;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lfzw;->a:Lfzw;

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
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lfzw;->b:Z

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-boolean v1, p0, Lfzw;->c:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Lfzw;->d:Z

    .line 11
    .line 12
    iput-boolean v0, p0, Lfzw;->e:Z

    .line 13
    .line 14
    iput-boolean v1, p0, Lfzw;->f:Z

    .line 15
    .line 16
    iput-boolean v0, p0, Lfzw;->g:Z

    .line 17
    .line 18
    iput-boolean v0, p0, Lfzw;->h:Z

    .line 19
    .line 20
    iput-boolean v1, p0, Lfzw;->i:Z

    .line 21
    .line 22
    iput-boolean v1, p0, Lfzw;->j:Z

    .line 23
    .line 24
    iput-boolean v1, p0, Lfzw;->k:Z

    .line 25
    .line 26
    iput-boolean v1, p0, Lfzw;->l:Z

    .line 27
    .line 28
    iput-boolean v1, p0, Lfzw;->m:Z

    .line 29
    .line 30
    return-void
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


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of p0, p1, Lfzw;

    .line 6
    .line 7
    if-nez p0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    check-cast p1, Lfzw;

    .line 12
    .line 13
    iget-boolean p0, p1, Lfzw;->b:Z

    .line 14
    .line 15
    iget-boolean p0, p1, Lfzw;->c:Z

    .line 16
    .line 17
    iget-boolean p0, p1, Lfzw;->d:Z

    .line 18
    .line 19
    iget-boolean p0, p1, Lfzw;->e:Z

    .line 20
    .line 21
    iget-boolean p0, p1, Lfzw;->f:Z

    .line 22
    .line 23
    iget-boolean p0, p1, Lfzw;->g:Z

    .line 24
    .line 25
    iget-boolean p0, p1, Lfzw;->h:Z

    .line 26
    .line 27
    iget-boolean p0, p1, Lfzw;->i:Z

    .line 28
    .line 29
    iget-boolean p0, p1, Lfzw;->j:Z

    .line 30
    .line 31
    iget-boolean p0, p1, Lfzw;->k:Z

    .line 32
    .line 33
    iget-boolean p0, p1, Lfzw;->l:Z

    .line 34
    .line 35
    iget-boolean p0, p1, Lfzw;->m:Z

    .line 36
    .line 37
    return v0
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

.method public final hashCode()I
    .locals 3

    .line 1
    const/4 p0, 0x1

    .line 2
    invoke-static {p0}, La;->g(Z)I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    mul-int/lit8 v0, v0, 0x1f

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v1}, La;->g(Z)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    add-int/2addr v0, v2

    .line 14
    mul-int/lit8 v0, v0, 0x1f

    .line 15
    .line 16
    invoke-static {p0}, La;->g(Z)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    add-int/2addr v0, v2

    .line 21
    mul-int/lit8 v0, v0, 0x1f

    .line 22
    .line 23
    invoke-static {p0}, La;->g(Z)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    add-int/2addr v0, v2

    .line 28
    mul-int/lit8 v0, v0, 0x1f

    .line 29
    .line 30
    invoke-static {v1}, La;->g(Z)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    add-int/2addr v0, v2

    .line 35
    mul-int/lit8 v0, v0, 0x1f

    .line 36
    .line 37
    invoke-static {p0}, La;->g(Z)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    add-int/2addr v0, v2

    .line 42
    mul-int/lit8 v0, v0, 0x1f

    .line 43
    .line 44
    invoke-static {p0}, La;->g(Z)I

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    add-int/2addr v0, p0

    .line 49
    mul-int/lit8 v0, v0, 0x1f

    .line 50
    .line 51
    invoke-static {v1}, La;->g(Z)I

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    add-int/2addr v0, p0

    .line 56
    mul-int/lit8 v0, v0, 0x1f

    .line 57
    .line 58
    invoke-static {v1}, La;->g(Z)I

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    add-int/2addr v0, p0

    .line 63
    mul-int/lit8 v0, v0, 0x1f

    .line 64
    .line 65
    invoke-static {v1}, La;->g(Z)I

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    add-int/2addr v0, p0

    .line 70
    mul-int/lit8 v0, v0, 0x1f

    .line 71
    .line 72
    invoke-static {v1}, La;->g(Z)I

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    add-int/2addr v0, p0

    .line 77
    mul-int/lit8 v0, v0, 0x1f

    .line 78
    .line 79
    invoke-static {v1}, La;->g(Z)I

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    add-int/2addr v0, p0

    .line 84
    return v0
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

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "PecanSettings(enablePecan=true, enablePecanPlugins=false, enablePecanScroll=true, enableLabelerFilter=true, enableLabelerValidation=false, forceEnableFeatureSafeComm=true, forceEnableFeatureBcTranslate=true, enablePecanAsyncDataStorage=false, enablePecanContextRecorder=false, enablePecanContextTextClassifier=false, enablePecanSearchSuggestion=false, disableLauncherStateListener=false)"

    .line 2
    .line 3
    return-object p0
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
