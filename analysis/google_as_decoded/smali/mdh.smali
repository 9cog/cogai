.class public final Lmdh;
.super Landroid/content/BroadcastReceiver;
.source "PG"


# instance fields
.field final synthetic a:Lmpe;


# direct methods
.method public constructor <init>(Lmpe;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lmdh;->a:Lmpe;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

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
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 4

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string p2, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_6

    .line 12
    .line 13
    iget-object p1, p0, Lmdh;->a:Lmpe;

    .line 14
    .line 15
    iget-object p1, p1, Lmpe;->b:Ljava/lang/Object;

    .line 16
    .line 17
    monitor-enter p1

    .line 18
    :try_start_0
    iget-object p0, p0, Lmdh;->a:Lmpe;

    .line 19
    .line 20
    iget-object p0, p0, Lmpe;->b:Ljava/lang/Object;

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    if-eqz p2, :cond_5

    .line 31
    .line 32
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    check-cast p2, Lmem;

    .line 37
    .line 38
    iget-object v0, p2, Lmem;->c:Lnzn;

    .line 39
    .line 40
    iget-object v0, v0, Lnzn;->b:Ljava/lang/Object;

    .line 41
    .line 42
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 43
    :try_start_1
    iget-object v1, p2, Lmem;->a:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    :cond_0
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_1

    .line 54
    .line 55
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Lmer;

    .line 60
    .line 61
    invoke-static {v2}, Lnzn;->e(Lmer;)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_0

    .line 66
    .line 67
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 68
    .line 69
    .line 70
    iget-object v3, p2, Lmem;->c:Lnzn;

    .line 71
    .line 72
    iget-object v3, v3, Lnzn;->c:Ljava/lang/Object;

    .line 73
    .line 74
    invoke-interface {v3, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_1
    iget-object v1, p2, Lmem;->a:Ljava/util/List;

    .line 79
    .line 80
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_3

    .line 85
    .line 86
    iget-object v1, p2, Lmem;->b:Lmpe;

    .line 87
    .line 88
    iget-object v2, v1, Lmpe;->b:Ljava/lang/Object;

    .line 89
    .line 90
    monitor-enter v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 91
    :try_start_2
    iget-object v3, v1, Lmpe;->b:Ljava/lang/Object;

    .line 92
    .line 93
    invoke-interface {v3, p2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    iget-object v3, v1, Lmpe;->b:Ljava/lang/Object;

    .line 97
    .line 98
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    if-eqz v3, :cond_2

    .line 103
    .line 104
    iget-object v3, v1, Lmpe;->c:Ljava/lang/Object;

    .line 105
    .line 106
    iget-object v1, v1, Lmpe;->a:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v1, Landroid/content/BroadcastReceiver;

    .line 109
    .line 110
    check-cast v3, Landroid/content/Context;

    .line 111
    .line 112
    invoke-virtual {v3, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 113
    .line 114
    .line 115
    :cond_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 116
    :try_start_3
    iget-object v1, p2, Lmem;->c:Lnzn;

    .line 117
    .line 118
    iget-object v1, v1, Lnzn;->b:Ljava/lang/Object;

    .line 119
    .line 120
    iget-object v2, p2, Lmem;->b:Lmpe;

    .line 121
    .line 122
    check-cast v1, Ljava/util/IdentityHashMap;

    .line 123
    .line 124
    invoke-virtual {v1, v2}, Ljava/util/IdentityHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 125
    .line 126
    .line 127
    goto :goto_2

    .line 128
    :catchall_0
    move-exception p0

    .line 129
    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 130
    :try_start_5
    throw p0

    .line 131
    :cond_3
    :goto_2
    iget-object v1, p2, Lmem;->c:Lnzn;

    .line 132
    .line 133
    iget-object v1, v1, Lnzn;->b:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v1, Ljava/util/IdentityHashMap;

    .line 136
    .line 137
    invoke-virtual {v1}, Ljava/util/IdentityHashMap;->isEmpty()Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-eqz v1, :cond_4

    .line 142
    .line 143
    iget-object p2, p2, Lmem;->c:Lnzn;

    .line 144
    .line 145
    iget-object p2, p2, Lnzn;->a:Ljava/lang/Object;

    .line 146
    .line 147
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    if-eqz v1, :cond_4

    .line 156
    .line 157
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    check-cast v1, Lpac;

    .line 162
    .line 163
    invoke-virtual {v1}, Lpac;->l()V

    .line 164
    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_4
    monitor-exit v0

    .line 168
    goto/16 :goto_0

    .line 169
    .line 170
    :catchall_1
    move-exception p0

    .line 171
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 172
    :try_start_6
    throw p0

    .line 173
    :cond_5
    monitor-exit p1

    .line 174
    return-void

    .line 175
    :catchall_2
    move-exception p0

    .line 176
    monitor-exit p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 177
    throw p0

    .line 178
    :cond_6
    return-void
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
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
