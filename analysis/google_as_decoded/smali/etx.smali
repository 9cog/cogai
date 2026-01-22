.class final Letx;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "SELECT * FROM echo_in_app_interaction_event ORDER BY trigger_time asc; "

    .line 2
    .line 3
    iput-object v0, p0, Letx;->a:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-direct {p0, v0}, Logp;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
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


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lbdx;

    .line 4
    .line 5
    const-string v1, "_connection"

    .line 6
    .line 7
    invoke-static {v0, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p0

    .line 11
    .line 12
    iget-object v1, v1, Letx;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lbdx;->l(Ljava/lang/String;)Laih;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    :try_start_0
    const-string v0, "echo_in_app_interaction_event_id"

    .line 19
    .line 20
    invoke-static {v1, v0}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const-string v2, "trigger_time"

    .line 25
    .line 26
    invoke-static {v1, v2}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const-string v3, "package_name"

    .line 31
    .line 32
    invoke-static {v1, v3}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const-string v4, "conversation_title"

    .line 37
    .line 38
    invoke-static {v1, v4}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    const-string v5, "chat_event_type"

    .line 43
    .line 44
    invoke-static {v1, v5}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    const-string v6, "pecan_conversation_thread_id"

    .line 49
    .line 50
    invoke-static {v1, v6}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    new-instance v7, Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 57
    .line 58
    .line 59
    :goto_0
    invoke-interface {v1}, Lajk;->m()Z

    .line 60
    .line 61
    .line 62
    move-result v8

    .line 63
    if-eqz v8, :cond_0

    .line 64
    .line 65
    invoke-interface {v1, v0}, Lajk;->c(I)J

    .line 66
    .line 67
    .line 68
    move-result-wide v8

    .line 69
    long-to-int v11, v8

    .line 70
    invoke-interface {v1, v2}, Lajk;->c(I)J

    .line 71
    .line 72
    .line 73
    move-result-wide v12

    .line 74
    invoke-interface {v1, v3}, Lajk;->e(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v14

    .line 78
    invoke-interface {v1, v4}, Lajk;->e(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v15

    .line 82
    invoke-interface {v1, v5}, Lajk;->c(I)J

    .line 83
    .line 84
    .line 85
    move-result-wide v8

    .line 86
    long-to-int v8, v8

    .line 87
    invoke-interface {v1, v6}, Lajk;->e(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v17

    .line 91
    new-instance v9, Letz;

    .line 92
    .line 93
    move-object v10, v9

    .line 94
    move/from16 v16, v8

    .line 95
    .line 96
    invoke-direct/range {v10 .. v17}, Letz;-><init>(IJLjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-interface {v7, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_0
    invoke-interface {v1}, Lajk;->j()V

    .line 104
    .line 105
    .line 106
    return-object v7

    .line 107
    :catchall_0
    move-exception v0

    .line 108
    invoke-interface {v1}, Lajk;->j()V

    .line 109
    .line 110
    .line 111
    throw v0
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
