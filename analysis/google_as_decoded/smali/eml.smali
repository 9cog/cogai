.class public final synthetic Leml;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:Lemp;


# direct methods
.method public synthetic constructor <init>(Lemp;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Leml;->a:Lemp;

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
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 8

    .line 1
    iget-object p0, p0, Leml;->a:Lemp;

    .line 2
    .line 3
    iget-object p0, p0, Lemp;->b:Lemh;

    .line 4
    .line 5
    move-object p1, p0

    .line 6
    check-cast p1, Lemj;

    .line 7
    .line 8
    iget-object v0, p1, Lemj;->g:Lelk;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto/16 :goto_1

    .line 13
    .line 14
    :cond_0
    :try_start_0
    move-object p2, p0

    .line 15
    check-cast p2, Lemj;

    .line 16
    .line 17
    iget-object p2, p2, Lemj;->j:Lhnd;

    .line 18
    .line 19
    invoke-static {}, Lhnd;->K()Lj$/time/Instant;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p2}, Lj$/time/Instant;->toEpochMilli()J

    .line 24
    .line 25
    .line 26
    move-result-wide v5

    .line 27
    new-instance p2, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    move-object v1, p0

    .line 33
    check-cast v1, Lemj;

    .line 34
    .line 35
    iget-object v1, v1, Lemj;->i:Lemp;

    .line 36
    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    move-object v2, p0

    .line 40
    check-cast v2, Lemj;

    .line 41
    .line 42
    iget-object v2, v2, Lemj;->b:Ljava/util/List;

    .line 43
    .line 44
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_2

    .line 53
    .line 54
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    check-cast v3, Lekc;

    .line 59
    .line 60
    invoke-interface {v3}, Lekc;->a()I

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    iget-object v7, v1, Lemp;->d:Ljava/util/Map;

    .line 65
    .line 66
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-interface {v7, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    check-cast v4, Landroid/widget/CheckBox;

    .line 75
    .line 76
    invoke-static {v4}, Lhgz;->at(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v4}, Landroid/widget/CheckBox;->isChecked()Z

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-nez v4, :cond_1

    .line 84
    .line 85
    invoke-interface {v3}, Lekc;->a()I

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-interface {p2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_2
    move-object v1, p0

    .line 98
    check-cast v1, Lemj;

    .line 99
    .line 100
    iget v1, v1, Lemj;->h:I

    .line 101
    .line 102
    const/4 v2, 0x1

    .line 103
    const-wide/16 v3, 0x1

    .line 104
    .line 105
    if-eq v1, v2, :cond_4

    .line 106
    .line 107
    const/4 v2, 0x2

    .line 108
    if-eq v1, v2, :cond_3

    .line 109
    .line 110
    invoke-static {p2}, Lmgb;->ab(Ljava/util/Collection;)[I

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    check-cast p0, Lemj;

    .line 115
    .line 116
    iget-object p0, p0, Lemj;->e:Lelg;

    .line 117
    .line 118
    const/4 v1, 0x0

    .line 119
    invoke-interface {v0, v1, p2, p0}, Lelk;->e(I[ILelh;)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_3
    invoke-static {p2}, Lmgb;->ab(Ljava/util/Collection;)[I

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    sget-object p2, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    .line 128
    .line 129
    invoke-virtual {p2, v3, v4}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 130
    .line 131
    .line 132
    move-result-wide v3

    .line 133
    sub-long v3, v5, v3

    .line 134
    .line 135
    check-cast p0, Lemj;

    .line 136
    .line 137
    iget-object v7, p0, Lemj;->e:Lelg;

    .line 138
    .line 139
    const/4 v1, 0x0

    .line 140
    invoke-interface/range {v0 .. v7}, Lelk;->f(I[IJJLelh;)V

    .line 141
    .line 142
    .line 143
    return-void

    .line 144
    :cond_4
    invoke-static {p2}, Lmgb;->ab(Ljava/util/Collection;)[I

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    sget-object p2, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 149
    .line 150
    invoke-virtual {p2, v3, v4}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 151
    .line 152
    .line 153
    move-result-wide v3

    .line 154
    sub-long v3, v5, v3

    .line 155
    .line 156
    check-cast p0, Lemj;

    .line 157
    .line 158
    iget-object v7, p0, Lemj;->e:Lelg;

    .line 159
    .line 160
    const/4 v1, 0x0

    .line 161
    invoke-interface/range {v0 .. v7}, Lelk;->f(I[IJJLelh;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :catch_0
    move-exception p0

    .line 166
    move-object v6, p0

    .line 167
    sget-object p0, Lfkx;->a:Llph;

    .line 168
    .line 169
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    const-string v3, "onConfirm"

    .line 174
    .line 175
    const/16 v4, 0xa6

    .line 176
    .line 177
    const-string v1, "Could not clear data"

    .line 178
    .line 179
    const-string v2, "com/google/android/apps/miphone/aiai/common/settings/ui/ClearDataPresenterImpl"

    .line 180
    .line 181
    const-string v5, "ClearDataPresenterImpl.java"

    .line 182
    .line 183
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 184
    .line 185
    .line 186
    iget-object p0, p1, Lemj;->i:Lemp;

    .line 187
    .line 188
    if-eqz p0, :cond_5

    .line 189
    .line 190
    invoke-virtual {p0}, Lemp;->a()V

    .line 191
    .line 192
    .line 193
    :cond_5
    :goto_1
    return-void
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
.end method
