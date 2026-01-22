.class public final Leyc;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:I

.field final synthetic b:Ljava/lang/Object;

.field final synthetic c:Ljava/lang/Object;

.field final synthetic d:Lfqf;

.field private final synthetic e:I


# direct methods
.method public constructor <init>(Lfqf;Landroid/app/prediction/AppPredictionContext;Landroid/app/prediction/AppPredictionSessionId;Loei;I)V
    .locals 0

    .line 1
    iput p5, p0, Leyc;->e:I

    iput-object p1, p0, Leyc;->d:Lfqf;

    iput-object p2, p0, Leyc;->b:Ljava/lang/Object;

    iput-object p3, p0, Leyc;->c:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Lfqf;Landroid/app/prediction/AppPredictionSessionId;Landroid/app/prediction/AppTargetEvent;Loei;I)V
    .locals 0

    .line 2
    iput p5, p0, Leyc;->e:I

    iput-object p1, p0, Leyc;->d:Lfqf;

    iput-object p2, p0, Leyc;->b:Ljava/lang/Object;

    iput-object p3, p0, Leyc;->c:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Leyc;->e:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lokh;

    .line 6
    .line 7
    check-cast p2, Loei;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, Locn;->a:Locn;

    .line 14
    .line 15
    check-cast p0, Leyc;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Leyc;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    check-cast p1, Lokh;

    .line 23
    .line 24
    check-cast p2, Loei;

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object p1, Locn;->a:Locn;

    .line 31
    .line 32
    check-cast p0, Leyc;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Leyc;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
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

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Leyc;->e:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    sget-object v0, Loeq;->a:Loeq;

    .line 7
    .line 8
    iget v2, p0, Leyc;->a:I

    .line 9
    .line 10
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p0, Leyc;->d:Lfqf;

    .line 17
    .line 18
    iget-object v2, p0, Leyc;->b:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object v3, p0, Leyc;->c:Ljava/lang/Object;

    .line 21
    .line 22
    iput v1, p0, Leyc;->a:I

    .line 23
    .line 24
    iget-object p1, p1, Lfqf;->a:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p1, Leya;

    .line 27
    .line 28
    check-cast v3, Landroid/app/prediction/AppTargetEvent;

    .line 29
    .line 30
    check-cast v2, Landroid/app/prediction/AppPredictionSessionId;

    .line 31
    .line 32
    invoke-virtual {p1, v2, v3, p0}, Leya;->a(Landroid/app/prediction/AppPredictionSessionId;Landroid/app/prediction/AppTargetEvent;Loei;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-ne p0, v0, :cond_1

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_1
    :goto_0
    sget-object p0, Locn;->a:Locn;

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_2
    sget-object v0, Loeq;->a:Loeq;

    .line 43
    .line 44
    iget v2, p0, Leyc;->a:I

    .line 45
    .line 46
    if-eqz v2, :cond_3

    .line 47
    .line 48
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_3
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Leyc;->d:Lfqf;

    .line 56
    .line 57
    iget-object v2, p0, Leyc;->b:Ljava/lang/Object;

    .line 58
    .line 59
    iget-object v3, p0, Leyc;->c:Ljava/lang/Object;

    .line 60
    .line 61
    iput v1, p0, Leyc;->a:I

    .line 62
    .line 63
    iget-object p0, p1, Lfqf;->a:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p0, Leya;

    .line 66
    .line 67
    iget-object p1, p0, Leya;->g:Lhdy;

    .line 68
    .line 69
    invoke-interface {p1}, Lhdy;->f()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, Lfjw;

    .line 74
    .line 75
    iget-boolean p1, p1, Lfjw;->d:Z

    .line 76
    .line 77
    if-nez p1, :cond_4

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_4
    check-cast v3, Landroid/app/prediction/AppPredictionSessionId;

    .line 81
    .line 82
    check-cast v2, Landroid/app/prediction/AppPredictionContext;

    .line 83
    .line 84
    invoke-virtual {p0, v2, v3}, Leya;->d(Landroid/app/prediction/AppPredictionContext;Landroid/app/prediction/AppPredictionSessionId;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2}, Landroid/app/prediction/AppPredictionContext;->getUiSurface()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    const-string v1, "home"

    .line 92
    .line 93
    invoke-static {p1, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-eqz p1, :cond_5

    .line 98
    .line 99
    iget-object p1, p0, Leya;->c:Lofi;

    .line 100
    .line 101
    invoke-interface {p1}, Lofi;->a()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    check-cast p1, Ljava/lang/Boolean;

    .line 106
    .line 107
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    if-eqz p1, :cond_5

    .line 112
    .line 113
    iget-object p1, p0, Leya;->i:Lfhy;

    .line 114
    .line 115
    const-string v1, "hotseat"

    .line 116
    .line 117
    invoke-virtual {p1, v1}, Lfhy;->d(Ljava/lang/String;)Ljava/util/Set;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-static {p1}, Lobr;->ah(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    check-cast p1, Landroid/app/prediction/AppPredictionSessionId;

    .line 126
    .line 127
    if-eqz p1, :cond_6

    .line 128
    .line 129
    invoke-virtual {p0, p1}, Leya;->e(Landroid/app/prediction/AppPredictionSessionId;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    sget-object p1, Loeq;->a:Loeq;

    .line 134
    .line 135
    if-eq p0, p1, :cond_7

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_5
    invoke-virtual {p0, v3}, Leya;->e(Landroid/app/prediction/AppPredictionSessionId;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    sget-object p1, Loeq;->a:Loeq;

    .line 143
    .line 144
    if-ne p0, p1, :cond_6

    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_6
    :goto_1
    sget-object p0, Locn;->a:Locn;

    .line 148
    .line 149
    :cond_7
    :goto_2
    if-ne p0, v0, :cond_8

    .line 150
    .line 151
    return-object v0

    .line 152
    :cond_8
    :goto_3
    sget-object p0, Locn;->a:Locn;

    .line 153
    .line 154
    return-object p0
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

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 12

    .line 1
    iget p1, p0, Leyc;->e:I

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Leyc;

    .line 6
    .line 7
    iget-object v1, p0, Leyc;->d:Lfqf;

    .line 8
    .line 9
    iget-object v0, p0, Leyc;->b:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object p0, p0, Leyc;->c:Ljava/lang/Object;

    .line 12
    .line 13
    move-object v3, p0

    .line 14
    check-cast v3, Landroid/app/prediction/AppTargetEvent;

    .line 15
    .line 16
    move-object v2, v0

    .line 17
    check-cast v2, Landroid/app/prediction/AppPredictionSessionId;

    .line 18
    .line 19
    const/4 v5, 0x1

    .line 20
    move-object v0, p1

    .line 21
    move-object v4, p2

    .line 22
    invoke-direct/range {v0 .. v5}, Leyc;-><init>(Lfqf;Landroid/app/prediction/AppPredictionSessionId;Landroid/app/prediction/AppTargetEvent;Loei;I)V

    .line 23
    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_0
    new-instance p1, Leyc;

    .line 27
    .line 28
    iget-object v7, p0, Leyc;->d:Lfqf;

    .line 29
    .line 30
    iget-object v0, p0, Leyc;->b:Ljava/lang/Object;

    .line 31
    .line 32
    iget-object p0, p0, Leyc;->c:Ljava/lang/Object;

    .line 33
    .line 34
    move-object v9, p0

    .line 35
    check-cast v9, Landroid/app/prediction/AppPredictionSessionId;

    .line 36
    .line 37
    move-object v8, v0

    .line 38
    check-cast v8, Landroid/app/prediction/AppPredictionContext;

    .line 39
    .line 40
    const/4 v11, 0x0

    .line 41
    move-object v6, p1

    .line 42
    move-object v10, p2

    .line 43
    invoke-direct/range {v6 .. v11}, Leyc;-><init>(Lfqf;Landroid/app/prediction/AppPredictionContext;Landroid/app/prediction/AppPredictionSessionId;Loei;I)V

    .line 44
    .line 45
    .line 46
    return-object p1
    .line 47
    .line 48
    .line 49
    .line 50
.end method
