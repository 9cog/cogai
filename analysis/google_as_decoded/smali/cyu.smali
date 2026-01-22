.class final Lcyu;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lcrk;

.field final synthetic b:Lcly;

.field final synthetic c:Lcyy;


# direct methods
.method public constructor <init>(Lcyy;Lcrk;Lcly;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcyu;->a:Lcrk;

    .line 2
    .line 3
    iput-object p3, p0, Lcyu;->b:Lcly;

    .line 4
    .line 5
    iput-object p1, p0, Lcyu;->c:Lcyy;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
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
.method public final a(Ljava/lang/Throwable;)V
    .locals 8

    .line 1
    sget-object v0, Lcyy;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v4, "onFailure"

    .line 8
    .line 9
    const/16 v5, 0x69

    .line 10
    .line 11
    const-string v2, "SettingsModelAvailableViewModel: Error checking model availability"

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/settingsui/data/SettingsModelAvailableViewModel$1"

    .line 14
    .line 15
    const-string v6, "SettingsModelAvailableViewModel.java"

    .line 16
    .line 17
    move-object v7, p1

    .line 18
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcyu;->c:Lcyy;

    .line 22
    .line 23
    iget-object p0, p0, Lcyy;->b:Labl;

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p0, p1}, Labl;->i(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-void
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

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 5

    .line 1
    check-cast p1, Lcix;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget-boolean v1, p1, Lcix;->a:Z

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    :cond_0
    iget-object v1, p0, Lcyu;->c:Lcyy;

    .line 12
    .line 13
    iget-object v1, v1, Lcyy;->b:Labl;

    .line 14
    .line 15
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, Labl;->i(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    if-nez v0, :cond_2

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p1, Lcix;->b:Lj$/util/Optional;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const-string p1, "unknown"

    .line 30
    .line 31
    :goto_0
    sget-object v0, Lcyy;->a:Llph;

    .line 32
    .line 33
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Llpe;

    .line 38
    .line 39
    const-string v1, "onSuccess"

    .line 40
    .line 41
    const/16 v2, 0x61

    .line 42
    .line 43
    const-string v3, "com/google/android/apps/miphone/aiai/captions/settingsui/data/SettingsModelAvailableViewModel$1"

    .line 44
    .line 45
    const-string v4, "SettingsModelAvailableViewModel.java"

    .line 46
    .line 47
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Llpe;

    .line 52
    .line 53
    const-string v1, "SettingsModelAvailableViewModel: Model is is not available (%s)"

    .line 54
    .line 55
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcyu;->c:Lcyy;

    .line 59
    .line 60
    iget-object v0, p0, Lcyu;->a:Lcrk;

    .line 61
    .line 62
    iget-object p0, p0, Lcyu;->b:Lcly;

    .line 63
    .line 64
    new-instance v1, Lcyx;

    .line 65
    .line 66
    invoke-direct {v1, p1, p0}, Lcyx;-><init>(Lcyy;Lcly;)V

    .line 67
    .line 68
    .line 69
    new-instance p0, Lcyt;

    .line 70
    .line 71
    invoke-direct {p0, p1, v0, v1}, Lcyt;-><init>(Lcyy;Lcrk;Lcrj;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, p0}, Lcyy;->d(Ljava/util/function/Function;)V

    .line 75
    .line 76
    .line 77
    invoke-interface {v0, v1}, Lcrk;->f(Lcrj;)V

    .line 78
    .line 79
    .line 80
    :cond_2
    return-void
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
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method
