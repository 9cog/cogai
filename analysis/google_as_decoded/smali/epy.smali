.class final Lepy;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lkay;

.field final synthetic b:Leqb;


# direct methods
.method public constructor <init>(Leqb;Lkay;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lepy;->a:Lkay;

    .line 2
    .line 3
    iput-object p1, p0, Lepy;->b:Leqb;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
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
.method public final a(Ljava/lang/Throwable;)V
    .locals 8

    .line 1
    sget-object v0, Leqb;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v4, "onFailure"

    .line 8
    .line 9
    const/16 v5, 0x84

    .line 10
    .line 11
    const-string v2, "Trigger survey error"

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerClientImpl$1"

    .line 14
    .line 15
    const-string v6, "SurveyManagerClientImpl.java"

    .line 16
    .line 17
    move-object v7, p1

    .line 18
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    new-instance p1, Lkpr;

    .line 22
    .line 23
    sget-object v0, Llmh;->a:Llgy;

    .line 24
    .line 25
    sget-object v1, Lmvj;->a:Lmvj;

    .line 26
    .line 27
    invoke-virtual {v1}, Lmmh;->toByteArray()[B

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/4 v2, 0x0

    .line 32
    invoke-direct {p1, v2, v0, v1}, Lkpr;-><init>(ILjava/util/Map;[B)V

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, Lepy;->a:Lkay;

    .line 36
    .line 37
    invoke-interface {p0, p1}, Lkay;->a(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void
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

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 8

    .line 1
    check-cast p1, Lhhv;

    .line 2
    .line 3
    invoke-static {p1}, Leqb;->d(Lhhv;)Lkpr;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget v0, p1, Lkpr;->a:I

    .line 8
    .line 9
    const/16 v1, 0xc8

    .line 10
    .line 11
    if-ne v0, v1, :cond_3

    .line 12
    .line 13
    iget-object v0, p0, Lepy;->b:Leqb;

    .line 14
    .line 15
    iget-object v1, p1, Lkpr;->b:Ljava/lang/Object;

    .line 16
    .line 17
    :try_start_0
    invoke-static {}, Lmnl;->a()Lmnl;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    sget-object v3, Lmvj;->a:Lmvj;

    .line 22
    .line 23
    check-cast v1, [B

    .line 24
    .line 25
    invoke-static {v3, v1, v2}, Lmnz;->parseFrom(Lmnz;[BLmnl;)Lmnz;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lmvj;
    :try_end_0
    .catch Lmor; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    iget-object v2, v1, Lmvj;->d:Lmwn;

    .line 32
    .line 33
    if-nez v2, :cond_0

    .line 34
    .line 35
    sget-object v2, Lmwn;->a:Lmwn;

    .line 36
    .line 37
    :cond_0
    iget-object v2, v2, Lmwn;->d:Lmvt;

    .line 38
    .line 39
    if-nez v2, :cond_1

    .line 40
    .line 41
    sget-object v2, Lmvt;->b:Lmvt;

    .line 42
    .line 43
    :cond_1
    iput-object v2, v0, Leqb;->e:Lmvt;

    .line 44
    .line 45
    iget-object v1, v1, Lmvj;->d:Lmwn;

    .line 46
    .line 47
    if-nez v1, :cond_2

    .line 48
    .line 49
    sget-object v1, Lmwn;->a:Lmwn;

    .line 50
    .line 51
    :cond_2
    iget-object v1, v1, Lmwn;->g:Lmoo;

    .line 52
    .line 53
    new-instance v2, Lepx;

    .line 54
    .line 55
    invoke-direct {v2, v0}, Lepx;-><init>(Leqb;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v1, v2}, Lj$/util/Collection$-EL;->forEach(Ljava/util/Collection;Ljava/util/function/Consumer;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catch_0
    move-exception v0

    .line 63
    move-object v7, v0

    .line 64
    sget-object v0, Leqb;->a:Llph;

    .line 65
    .line 66
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    const-string v4, "updateTriggerSurveyInfo"

    .line 71
    .line 72
    const/16 v5, 0x101

    .line 73
    .line 74
    const-string v2, "updateTriggerSurveyInfo error"

    .line 75
    .line 76
    const-string v3, "com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerClientImpl"

    .line 77
    .line 78
    const-string v6, "SurveyManagerClientImpl.java"

    .line 79
    .line 80
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    :cond_3
    :goto_0
    iget-object p0, p0, Lepy;->a:Lkay;

    .line 84
    .line 85
    invoke-interface {p0, p1}, Lkay;->a(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    return-void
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
