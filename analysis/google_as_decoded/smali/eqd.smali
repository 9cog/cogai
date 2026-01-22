.class public final Leqd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Leps;


# direct methods
.method public constructor <init>(Leps;)V
    .locals 0

    .line 1
    iput-object p1, p0, Leqd;->a:Leps;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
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


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 8

    .line 1
    sget-object v0, Leqe;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v4, "onFailure"

    .line 8
    .line 9
    const/16 v5, 0x99

    .line 10
    .line 11
    const-string v2, "Survey cancelled"

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerImpl$3$1"

    .line 14
    .line 15
    const-string v6, "SurveyManagerImpl.java"

    .line 16
    .line 17
    move-object v7, p1

    .line 18
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Leqd;->a:Leps;

    .line 22
    .line 23
    iget-object p0, p0, Leps;->b:Landroid/app/Activity;

    .line 24
    .line 25
    const/4 p1, 0x3

    .line 26
    invoke-static {p0, p1}, Leqe;->a(Landroid/app/Activity;I)V

    .line 27
    .line 28
    .line 29
    return-void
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

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    sget-object p1, Leqe;->a:Llph;

    .line 4
    .line 5
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Llpe;

    .line 10
    .line 11
    const-string v0, "onSuccess"

    .line 12
    .line 13
    const/16 v1, 0x8f

    .line 14
    .line 15
    const-string v2, "com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerImpl$3$1"

    .line 16
    .line 17
    const-string v3, "SurveyManagerImpl.java"

    .line 18
    .line 19
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Llpe;

    .line 24
    .line 25
    const-string v0, "Survey uploaded"

    .line 26
    .line 27
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Leqd;->a:Leps;

    .line 31
    .line 32
    iget-object p1, p0, Leps;->a:Lepu;

    .line 33
    .line 34
    check-cast p1, Leqb;

    .line 35
    .line 36
    iget-object p1, p1, Leqb;->e:Lmvt;

    .line 37
    .line 38
    new-instance v0, Lkgd;

    .line 39
    .line 40
    invoke-direct {v0}, Lkgd;-><init>()V

    .line 41
    .line 42
    .line 43
    new-instance v1, Landroid/os/Bundle;

    .line 44
    .line 45
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 46
    .line 47
    .line 48
    const-string v2, "DisplayLogoResId"

    .line 49
    .line 50
    const v3, 0x7f0800f7

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Lmmh;->toByteArray()[B

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    const-string v2, "Completion"

    .line 61
    .line 62
    invoke-virtual {v1, v2, p1}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v1}, Lac;->aa(Landroid/os/Bundle;)V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, Leps;->b:Landroid/app/Activity;

    .line 69
    .line 70
    instance-of v1, p1, Lah;

    .line 71
    .line 72
    if-eqz v1, :cond_0

    .line 73
    .line 74
    iget p0, p0, Leps;->f:I

    .line 75
    .line 76
    move-object v1, p1

    .line 77
    check-cast v1, Lah;

    .line 78
    .line 79
    invoke-virtual {v1}, Lah;->bj()Lbd;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    new-instance v2, Ld;

    .line 84
    .line 85
    invoke-direct {v2, v1}, Ld;-><init>(Lbd;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2, p0, v0}, Lbp;->u(ILac;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2}, Lbp;->j()V

    .line 92
    .line 93
    .line 94
    new-instance p0, Lkbj;

    .line 95
    .line 96
    invoke-direct {p0, v0, v1, p1}, Lkbj;-><init>(Lac;Lbd;Landroid/app/Activity;)V

    .line 97
    .line 98
    .line 99
    iget-object p1, v1, Lbd;->w:Lcsx;

    .line 100
    .line 101
    iget-object p1, p1, Lcsx;->b:Ljava/lang/Object;

    .line 102
    .line 103
    new-instance v0, Lbdx;

    .line 104
    .line 105
    const/4 v1, 0x0

    .line 106
    invoke-direct {v0, p0, v1}, Lbdx;-><init>(Ljava/lang/Object;[B)V

    .line 107
    .line 108
    .line 109
    check-cast p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 110
    .line 111
    invoke-virtual {p1, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    :cond_0
    return-void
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
