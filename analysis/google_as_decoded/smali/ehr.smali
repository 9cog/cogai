.class final Lehr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lehs;


# direct methods
.method public constructor <init>(Lehs;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lehr;->a:Lehs;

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
    sget-object v0, Lehs;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v4, "onFailure"

    .line 8
    .line 9
    const/16 v5, 0x95

    .line 10
    .line 11
    const-string v2, "Failed to schedule uploading atoms."

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/common/logging/activeusers/schedule/ScheduledExecutorScheduler$1"

    .line 14
    .line 15
    const-string v6, "ScheduledExecutorScheduler.java"

    .line 16
    .line 17
    move-object v7, p1

    .line 18
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    sget-object p1, Lbgp;->a:Lbgp;

    .line 22
    .line 23
    invoke-virtual {p1}, Lmnz;->createBuilder()Lmns;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    sget-object v0, Lmrz;->i:Lmrz;

    .line 28
    .line 29
    iget-object v1, p1, Lmns;->b:Lmnz;

    .line 30
    .line 31
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    invoke-virtual {p1}, Lmns;->o()V

    .line 38
    .line 39
    .line 40
    :cond_0
    iget-object v1, p0, Lehr;->a:Lehs;

    .line 41
    .line 42
    iget-object v2, p1, Lmns;->b:Lmnz;

    .line 43
    .line 44
    check-cast v2, Lbgp;

    .line 45
    .line 46
    iget v0, v0, Lmrz;->bu:I

    .line 47
    .line 48
    iput v0, v2, Lbgp;->c:I

    .line 49
    .line 50
    iget v0, v2, Lbgp;->b:I

    .line 51
    .line 52
    or-int/lit8 v0, v0, 0x1

    .line 53
    .line 54
    iput v0, v2, Lbgp;->b:I

    .line 55
    .line 56
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Lbgp;

    .line 61
    .line 62
    iget-object v0, v1, Lehs;->e:Legr;

    .line 63
    .line 64
    invoke-interface {v0, p1}, Legr;->s(Lbgp;)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lehr;->a:Lehs;

    .line 68
    .line 69
    iget-object v0, p1, Lehs;->c:Lhdy;

    .line 70
    .line 71
    iget p1, p1, Lehs;->g:I

    .line 72
    .line 73
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Legu;

    .line 78
    .line 79
    iget v0, v0, Legu;->f:I

    .line 80
    .line 81
    if-le p1, v0, :cond_1

    .line 82
    .line 83
    return-void

    .line 84
    :cond_1
    iget-object p0, p0, Lehr;->a:Lehs;

    .line 85
    .line 86
    const/4 p1, 0x0

    .line 87
    iput-object p1, p0, Lehs;->f:Lman;

    .line 88
    .line 89
    iget p1, p0, Lehs;->g:I

    .line 90
    .line 91
    add-int/lit8 p1, p1, 0x1

    .line 92
    .line 93
    iput p1, p0, Lehs;->g:I

    .line 94
    .line 95
    invoke-virtual {p0}, Lehs;->b()V

    .line 96
    .line 97
    .line 98
    return-void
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

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
