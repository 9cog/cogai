.class public final synthetic Lbrz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lbrz;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lbrz;->a:Ljava/lang/Object;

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
.method public final accept(Ljava/lang/Object;)V
    .locals 10

    .line 1
    iget v0, p0, Lbrz;->b:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x3

    .line 5
    const/4 v3, 0x0

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    check-cast p1, Lfqf;

    .line 11
    .line 12
    sget v0, Lcom/google/android/apps/miphone/aiai/app/AiAiPredictionService;->c:I

    .line 13
    .line 14
    iget-object p0, p0, Lbrz;->a:Ljava/lang/Object;

    .line 15
    .line 16
    const-string v0, "sessionId"

    .line 17
    .line 18
    invoke-static {p0, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, Leyd;

    .line 22
    .line 23
    move-object v6, p0

    .line 24
    check-cast v6, Landroid/app/prediction/AppPredictionSessionId;

    .line 25
    .line 26
    const/4 v8, 0x2

    .line 27
    const/4 v9, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    move-object v4, v0

    .line 30
    move-object v5, p1

    .line 31
    invoke-direct/range {v4 .. v9}, Leyd;-><init>(Lfqf;Landroid/app/prediction/AppPredictionSessionId;Loei;I[B)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p1, Lfqf;->b:Ljava/lang/Object;

    .line 35
    .line 36
    invoke-static {p0, v3, v3, v0, v2}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    check-cast p1, Lfqf;

    .line 41
    .line 42
    sget v0, Lcom/google/android/apps/miphone/aiai/app/AiAiPredictionService;->c:I

    .line 43
    .line 44
    iget-object p0, p0, Lbrz;->a:Ljava/lang/Object;

    .line 45
    .line 46
    if-nez p0, :cond_1

    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    iget-object v0, p1, Lfqf;->b:Ljava/lang/Object;

    .line 50
    .line 51
    new-instance v1, Leyd;

    .line 52
    .line 53
    check-cast p0, Landroid/app/prediction/AppPredictionSessionId;

    .line 54
    .line 55
    const/4 v4, 0x0

    .line 56
    invoke-direct {v1, p1, p0, v3, v4}, Leyd;-><init>(Lfqf;Landroid/app/prediction/AppPredictionSessionId;Loei;I)V

    .line 57
    .line 58
    .line 59
    invoke-static {v0, v3, v3, v1, v2}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    check-cast p1, Lfqf;

    .line 64
    .line 65
    iget-object p0, p0, Lbrz;->a:Ljava/lang/Object;

    .line 66
    .line 67
    new-instance v0, Lbsd;

    .line 68
    .line 69
    check-cast p0, Lcom/google/android/apps/miphone/aiai/app/AiAiPredictionService;

    .line 70
    .line 71
    invoke-direct {v0, p0}, Lbsd;-><init>(Lcom/google/android/apps/miphone/aiai/app/AiAiPredictionService;)V

    .line 72
    .line 73
    .line 74
    new-instance p0, Leyd;

    .line 75
    .line 76
    invoke-direct {p0, p1, v0, v3, v1}, Leyd;-><init>(Lfqf;Ljava/util/function/BiConsumer;Loei;I)V

    .line 77
    .line 78
    .line 79
    iget-object p1, p1, Lfqf;->b:Ljava/lang/Object;

    .line 80
    .line 81
    invoke-static {p1, v3, v3, p0, v2}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 82
    .line 83
    .line 84
    return-void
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

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 2

    .line 1
    iget v0, p0, Lbrz;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_1
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
    .line 23
    .line 24
    .line 25
.end method
