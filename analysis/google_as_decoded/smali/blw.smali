.class public final Lblw;
.super Lagt;
.source "PG"


# instance fields
.field final synthetic d:Lcom/google/android/apps/miphone/aiai/actions/data/federated/ActionDatabase_Impl;


# direct methods
.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/actions/data/federated/ActionDatabase_Impl;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lblw;->d:Lcom/google/android/apps/miphone/aiai/actions/data/federated/ActionDatabase_Impl;

    .line 2
    .line 3
    const-string p1, "cafc4dc42da4057c2f1ff16c4ff3b276"

    .line 4
    .line 5
    const-string v0, "e7f6ae090a162b2e80a3f9af85f15797"

    .line 6
    .line 7
    const/4 v1, 0x5

    .line 8
    invoke-direct {p0, v1, p1, v0}, Lagt;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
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
.method public final a()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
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
.end method

.method public final b()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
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
.end method

.method public final c(Lbdx;)V
    .locals 0

    .line 1
    const-string p0, "CREATE TABLE IF NOT EXISTS `actions` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT, `timestamp_millis` INTEGER NOT NULL, `invoked` INTEGER NOT NULL, `vertical` TEXT, `is_random` INTEGER NOT NULL, `selections` TEXT)"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'cafc4dc42da4057c2f1ff16c4ff3b276\')"

    .line 12
    .line 13
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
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

.method public final d(Lbdx;)V
    .locals 0

    .line 1
    const-string p0, "DROP TABLE IF EXISTS `actions`"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lwp;->x(Lbdx;Ljava/lang/String;)V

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

.method public final e(Lbdx;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lblw;->d:Lcom/google/android/apps/miphone/aiai/actions/data/federated/ActionDatabase_Impl;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lagp;->y(Lbdx;)V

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

.method public final f(Lbdx;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lwl;->A(Lbdx;)V

    .line 2
    .line 3
    .line 4
    return-void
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

.method public final g(Lbdx;)Lngw;
    .locals 9

    .line 1
    new-instance p0, Ljava/util/HashMap;

    .line 2
    .line 3
    const/4 v0, 0x7

    .line 4
    invoke-direct {p0, v0}, Ljava/util/HashMap;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Laiw;

    .line 8
    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v7, 0x1

    .line 11
    const-string v2, "id"

    .line 12
    .line 13
    const-string v3, "INTEGER"

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    const/4 v5, 0x1

    .line 17
    move-object v1, v0

    .line 18
    invoke-direct/range {v1 .. v7}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 19
    .line 20
    .line 21
    const-string v1, "id"

    .line 22
    .line 23
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    new-instance v0, Laiw;

    .line 27
    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v8, 0x1

    .line 30
    const-string v3, "name"

    .line 31
    .line 32
    const-string v4, "TEXT"

    .line 33
    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v6, 0x0

    .line 36
    move-object v2, v0

    .line 37
    invoke-direct/range {v2 .. v8}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 38
    .line 39
    .line 40
    const-string v1, "name"

    .line 41
    .line 42
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    new-instance v0, Laiw;

    .line 46
    .line 47
    const-string v3, "timestamp_millis"

    .line 48
    .line 49
    const-string v4, "INTEGER"

    .line 50
    .line 51
    const/4 v5, 0x1

    .line 52
    move-object v2, v0

    .line 53
    invoke-direct/range {v2 .. v8}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 54
    .line 55
    .line 56
    const-string v1, "timestamp_millis"

    .line 57
    .line 58
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    new-instance v0, Laiw;

    .line 62
    .line 63
    const-string v3, "invoked"

    .line 64
    .line 65
    const-string v4, "INTEGER"

    .line 66
    .line 67
    move-object v2, v0

    .line 68
    invoke-direct/range {v2 .. v8}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 69
    .line 70
    .line 71
    const-string v1, "invoked"

    .line 72
    .line 73
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    new-instance v0, Laiw;

    .line 77
    .line 78
    const-string v3, "vertical"

    .line 79
    .line 80
    const-string v4, "TEXT"

    .line 81
    .line 82
    const/4 v5, 0x0

    .line 83
    move-object v2, v0

    .line 84
    invoke-direct/range {v2 .. v8}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 85
    .line 86
    .line 87
    const-string v1, "vertical"

    .line 88
    .line 89
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    new-instance v0, Laiw;

    .line 93
    .line 94
    const-string v3, "is_random"

    .line 95
    .line 96
    const-string v4, "INTEGER"

    .line 97
    .line 98
    const/4 v5, 0x1

    .line 99
    move-object v2, v0

    .line 100
    invoke-direct/range {v2 .. v8}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 101
    .line 102
    .line 103
    const-string v1, "is_random"

    .line 104
    .line 105
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    new-instance v0, Laiw;

    .line 109
    .line 110
    const-string v3, "selections"

    .line 111
    .line 112
    const-string v4, "TEXT"

    .line 113
    .line 114
    const/4 v5, 0x0

    .line 115
    move-object v2, v0

    .line 116
    invoke-direct/range {v2 .. v8}, Laiw;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 117
    .line 118
    .line 119
    const-string v1, "selections"

    .line 120
    .line 121
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    new-instance v0, Ljava/util/HashSet;

    .line 125
    .line 126
    const/4 v1, 0x0

    .line 127
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(I)V

    .line 128
    .line 129
    .line 130
    new-instance v2, Ljava/util/HashSet;

    .line 131
    .line 132
    invoke-direct {v2, v1}, Ljava/util/HashSet;-><init>(I)V

    .line 133
    .line 134
    .line 135
    new-instance v3, Laiz;

    .line 136
    .line 137
    const-string v4, "actions"

    .line 138
    .line 139
    invoke-direct {v3, v4, p0, v0, v2}, Laiz;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    .line 140
    .line 141
    .line 142
    invoke-static {p1, v4}, Lwo;->w(Lbdx;Ljava/lang/String;)Laiz;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    invoke-static {v3, p0}, Lwo;->m(Laiz;Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    if-nez p1, :cond_0

    .line 151
    .line 152
    new-instance p1, Lngw;

    .line 153
    .line 154
    const-string v0, "actions(com.google.android.apps.miphone.aiai.actions.data.federated.Action).\n Expected:\n"

    .line 155
    .line 156
    invoke-static {p0, v3, v0}, Lbfn;->b(Laiz;Laiz;Ljava/lang/String;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    invoke-direct {p1, v1, p0}, Lngw;-><init>(ZLjava/lang/String;)V

    .line 161
    .line 162
    .line 163
    return-object p1

    .line 164
    :cond_0
    new-instance p0, Lngw;

    .line 165
    .line 166
    const/4 p1, 0x1

    .line 167
    const/4 v0, 0x0

    .line 168
    invoke-direct {p0, p1, v0}, Lngw;-><init>(ZLjava/lang/String;)V

    .line 169
    .line 170
    .line 171
    return-object p0
    .line 172
    .line 173
    .line 174
.end method
