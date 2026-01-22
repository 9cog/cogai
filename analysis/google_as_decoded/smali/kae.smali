.class public final synthetic Lkae;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Lkal;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lkal;I)V
    .locals 0

    .line 1
    iput p2, p0, Lkae;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lkae;->a:Lkal;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 2

    .line 1
    iget v0, p0, Lkae;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_2

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lkae;->a:Lkal;

    .line 12
    .line 13
    iget-object v0, p0, Lkal;->d:Ljava/lang/Object;

    .line 14
    .line 15
    monitor-enter v0

    .line 16
    :try_start_0
    iget-object p0, p0, Lkal;->e:Lman;

    .line 17
    .line 18
    monitor-exit v0

    .line 19
    return-object p0

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw p0

    .line 23
    :cond_0
    check-cast p1, Landroid/net/Uri;

    .line 24
    .line 25
    const-string v0, ".bak"

    .line 26
    .line 27
    invoke-static {p1, v0}, Lhfc;->y(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object p0, p0, Lkae;->a:Lkal;

    .line 32
    .line 33
    :try_start_1
    iget-object v1, p0, Lkal;->f:Lnzn;

    .line 34
    .line 35
    invoke-virtual {v1, v0}, Lnzn;->o(Landroid/net/Uri;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    iget-object p0, p0, Lkal;->f:Lnzn;

    .line 42
    .line 43
    invoke-virtual {p0, v0, p1}, Lnzn;->n(Landroid/net/Uri;Landroid/net/Uri;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 44
    .line 45
    .line 46
    :cond_1
    sget-object p0, Lmai;->a:Lman;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catch_0
    move-exception p0

    .line 50
    invoke-static {p0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    :goto_0
    return-object p0

    .line 55
    :cond_2
    iget-object p0, p0, Lkae;->a:Lkal;

    .line 56
    .line 57
    iget-object v0, p0, Lkal;->a:Lman;

    .line 58
    .line 59
    invoke-static {v0}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Landroid/net/Uri;

    .line 64
    .line 65
    invoke-virtual {p0, v0, p1}, Lkal;->c(Landroid/net/Uri;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    sget-object p0, Lmai;->a:Lman;

    .line 69
    .line 70
    return-object p0

    .line 71
    :cond_3
    check-cast p1, Ljava/lang/Void;

    .line 72
    .line 73
    iget-object p0, p0, Lkae;->a:Lkal;

    .line 74
    .line 75
    iget-object p1, p0, Lkal;->a:Lman;

    .line 76
    .line 77
    invoke-static {p1}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Landroid/net/Uri;

    .line 82
    .line 83
    invoke-virtual {p0, p1}, Lkal;->b(Landroid/net/Uri;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0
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
