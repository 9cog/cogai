.class public final Laca;
.super Laci;
.source "PG"

# interfaces
.implements Lacg;


# instance fields
.field private a:Landroid/app/Application;

.field private final b:Lacg;

.field private c:Landroid/os/Bundle;

.field private d:Laaz;

.field private e:Lchy;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Laci;-><init>()V

    new-instance v0, Lacf;

    invoke-direct {v0}, Lacf;-><init>()V

    iput-object v0, p0, Laca;->b:Lacg;

    return-void
.end method

.method public constructor <init>(Landroid/app/Application;Lajg;Landroid/os/Bundle;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Laci;-><init>()V

    invoke-interface {p2}, Lajg;->au()Lchy;

    move-result-object v0

    iput-object v0, p0, Laca;->e:Lchy;

    .line 3
    invoke-interface {p2}, Lajg;->J()Laaz;

    move-result-object p2

    iput-object p2, p0, Laca;->d:Laaz;

    iput-object p3, p0, Laca;->c:Landroid/os/Bundle;

    iput-object p1, p0, Laca;->a:Landroid/app/Application;

    if-eqz p1, :cond_1

    sget-object p2, Lacf;->a:Lacf;

    if-nez p2, :cond_0

    new-instance p2, Lacf;

    invoke-direct {p2, p1}, Lacf;-><init>(Landroid/app/Application;)V

    sput-object p2, Lacf;->a:Lacf;

    :cond_0
    sget-object p1, Lacf;->a:Lacf;

    .line 4
    invoke-static {p1}, Logo;->b(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    new-instance p1, Lacf;

    invoke-direct {p1}, Lacf;-><init>()V

    :goto_0
    iput-object p1, p0, Laca;->b:Lacg;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)Lace;
    .locals 1

    .line 1
    const-string v0, "modelClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, Laca;->d(Ljava/lang/String;Ljava/lang/Class;)Lace;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0
    .line 25
.end method

.method public final b(Ljava/lang/Class;Laco;)Lace;
    .locals 3

    .line 1
    const-string v0, "modelClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lacj;->a:Lacn;

    .line 7
    .line 8
    invoke-virtual {p2, v0}, Laco;->a(Lacn;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/String;

    .line 13
    .line 14
    if-eqz v0, :cond_5

    .line 15
    .line 16
    sget-object v1, Labw;->a:Lacn;

    .line 17
    .line 18
    invoke-virtual {p2, v1}, Laco;->a(Lacn;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_3

    .line 23
    .line 24
    sget-object v1, Labw;->b:Lacn;

    .line 25
    .line 26
    invoke-virtual {p2, v1}, Laco;->a(Lacn;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_3

    .line 31
    .line 32
    sget-object v0, Lacf;->b:Lacn;

    .line 33
    .line 34
    invoke-virtual {p2, v0}, Laco;->a(Lacn;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Landroid/app/Application;

    .line 39
    .line 40
    const-class v1, Laal;

    .line 41
    .line 42
    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_0

    .line 47
    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    sget-object v2, Lacb;->a:Ljava/util/List;

    .line 51
    .line 52
    invoke-static {p1, v2}, Lacb;->b(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    sget-object v2, Lacb;->b:Ljava/util/List;

    .line 58
    .line 59
    invoke-static {p1, v2}, Lacb;->b(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    :goto_0
    if-nez v2, :cond_1

    .line 64
    .line 65
    iget-object p0, p0, Laca;->b:Lacg;

    .line 66
    .line 67
    invoke-interface {p0, p1, p2}, Lacg;->b(Ljava/lang/Class;Laco;)Lace;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :cond_1
    if-eqz v1, :cond_2

    .line 73
    .line 74
    if-eqz v0, :cond_2

    .line 75
    .line 76
    invoke-static {p2}, Labw;->a(Laco;)Labs;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    filled-new-array {v0, p0}, [Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-static {p1, v2, p0}, Lacb;->a(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Lace;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    goto :goto_1

    .line 89
    :cond_2
    invoke-static {p2}, Labw;->a(Laco;)Labs;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-static {p1, v2, p0}, Lacb;->a(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Lace;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    goto :goto_1

    .line 102
    :cond_3
    iget-object p2, p0, Laca;->d:Laaz;

    .line 103
    .line 104
    if-eqz p2, :cond_4

    .line 105
    .line 106
    invoke-virtual {p0, v0, p1}, Laca;->d(Ljava/lang/String;Ljava/lang/Class;)Lace;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    :goto_1
    return-object p0

    .line 111
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 112
    .line 113
    const-string p1, "SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel."

    .line 114
    .line 115
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    throw p0

    .line 119
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 120
    .line 121
    const-string p1, "VIEW_MODEL_KEY must always be provided by ViewModelProvider"

    .line 122
    .line 123
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    throw p0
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
    .line 175
    .line 176
    .line 177
    .line 178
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

.method public final c(Lohn;Laco;)Lace;
    .locals 0

    .line 1
    invoke-static {p1}, Logl;->y(Lohn;)Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, Laca;->b(Ljava/lang/Class;Laco;)Lace;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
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

.method public final d(Ljava/lang/String;Ljava/lang/Class;)Lace;
    .locals 6

    .line 1
    const-string v0, "modelClass"

    .line 2
    .line 3
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Laca;->d:Laaz;

    .line 7
    .line 8
    if-eqz v0, :cond_6

    .line 9
    .line 10
    const-class v1, Laal;

    .line 11
    .line 12
    invoke-virtual {v1, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    iget-object v2, p0, Laca;->a:Landroid/app/Application;

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    sget-object v2, Lacb;->a:Ljava/util/List;

    .line 23
    .line 24
    invoke-static {p2, v2}, Lacb;->b(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    sget-object v2, Lacb;->b:Ljava/util/List;

    .line 30
    .line 31
    invoke-static {p2, v2}, Lacb;->b(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    :goto_0
    if-nez v2, :cond_3

    .line 36
    .line 37
    iget-object p1, p0, Laca;->a:Landroid/app/Application;

    .line 38
    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    iget-object p0, p0, Laca;->b:Lacg;

    .line 42
    .line 43
    invoke-interface {p0, p2}, Lacg;->a(Ljava/lang/Class;)Lace;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    sget-object p0, Lach;->c:Lach;

    .line 49
    .line 50
    if-nez p0, :cond_2

    .line 51
    .line 52
    new-instance p0, Lach;

    .line 53
    .line 54
    invoke-direct {p0}, Lach;-><init>()V

    .line 55
    .line 56
    .line 57
    sput-object p0, Lach;->c:Lach;

    .line 58
    .line 59
    :cond_2
    sget-object p0, Lach;->c:Lach;

    .line 60
    .line 61
    invoke-static {p0}, Logo;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, p2}, Lach;->a(Ljava/lang/Class;)Lace;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    :goto_1
    return-object p0

    .line 69
    :cond_3
    iget-object v3, p0, Laca;->e:Lchy;

    .line 70
    .line 71
    invoke-static {v3}, Logo;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iget-object v4, p0, Laca;->c:Landroid/os/Bundle;

    .line 75
    .line 76
    const-string v5, "registry"

    .line 77
    .line 78
    invoke-static {v3, v5}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v3, p1}, Lchy;->b(Ljava/lang/String;)Landroid/os/Bundle;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    invoke-static {v5, v4}, Labo;->b(Landroid/os/Bundle;Landroid/os/Bundle;)Labs;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    new-instance v5, Labu;

    .line 90
    .line 91
    invoke-direct {v5, p1, v4}, Labu;-><init>(Ljava/lang/String;Labs;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v5, v3, v0}, Labu;->b(Lchy;Laaz;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v3, v0}, Laaw;->e(Lchy;Laaz;)V

    .line 98
    .line 99
    .line 100
    if-eqz v1, :cond_4

    .line 101
    .line 102
    iget-object p0, p0, Laca;->a:Landroid/app/Application;

    .line 103
    .line 104
    if-eqz p0, :cond_4

    .line 105
    .line 106
    iget-object p1, v5, Labu;->a:Labs;

    .line 107
    .line 108
    filled-new-array {p0, p1}, [Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-static {p2, v2, p0}, Lacb;->a(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Lace;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    goto :goto_2

    .line 117
    :cond_4
    iget-object p0, v5, Labu;->a:Labs;

    .line 118
    .line 119
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    invoke-static {p2, v2, p0}, Lacb;->a(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Lace;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    :goto_2
    iget-object p1, p0, Lace;->h:Lacr;

    .line 128
    .line 129
    iget-boolean p2, p1, Lacr;->c:Z

    .line 130
    .line 131
    const-string v0, "androidx.lifecycle.savedstate.vm.tag"

    .line 132
    .line 133
    if-eqz p2, :cond_5

    .line 134
    .line 135
    invoke-static {v5}, Lacr;->a(Ljava/lang/AutoCloseable;)V

    .line 136
    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_5
    iget-object p2, p1, Lacr;->d:Lwq;

    .line 140
    .line 141
    monitor-enter p2

    .line 142
    :try_start_0
    iget-object p1, p1, Lacr;->a:Ljava/util/Map;

    .line 143
    .line 144
    invoke-interface {p1, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    check-cast p1, Ljava/lang/AutoCloseable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 149
    .line 150
    monitor-exit p2

    .line 151
    invoke-static {p1}, Lacr;->a(Ljava/lang/AutoCloseable;)V

    .line 152
    .line 153
    .line 154
    :goto_3
    return-object p0

    .line 155
    :catchall_0
    move-exception p0

    .line 156
    monitor-exit p2

    .line 157
    throw p0

    .line 158
    :cond_6
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 159
    .line 160
    const-string p1, "SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras)."

    .line 161
    .line 162
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    throw p0
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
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

.method public final e(Lace;)V
    .locals 1

    .line 1
    const-string v0, "viewModel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Laca;->d:Laaz;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Laca;->e:Lchy;

    .line 11
    .line 12
    invoke-static {v0}, Logo;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Laca;->d:Laaz;

    .line 16
    .line 17
    invoke-static {p0}, Logo;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-static {p1, v0, p0}, Laaw;->d(Lace;Lchy;Laaz;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
    .line 24
    .line 25
.end method
