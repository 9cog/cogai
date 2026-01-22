.class public final Lfjk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lfjf;


# static fields
.field public static final a:Lj$/time/Duration;

.field private static final n:Ljava/lang/String; = "intent_filter"

.field private static final o:J


# instance fields
.field public final b:Landroid/content/pm/ShortcutManager;

.field public final c:Landroid/content/Context;

.field public final d:Leyv;

.field public final e:Lfck;

.field public final f:Landroid/app/usage/UsageStatsManager;

.field public final g:Lokh;

.field public final h:Lj$/util/Optional;

.field public final i:Lj$/util/Optional;

.field public final j:Lj$/util/Optional;

.field public k:Ljava/util/List;

.field public final l:J

.field public final m:Llxu;

.field private final p:Lhdy;

.field private q:Ljava/util/List;

.field private r:Ljava/lang/String;

.field private s:Z

.field private t:Ljava/util/List;

.field private final u:Ljava/util/Map;

.field private v:Landroid/content/IntentFilter;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-wide/16 v0, 0xe

    .line 2
    .line 3
    invoke-static {v0, v1}, Lj$/time/Duration;->ofDays(J)Lj$/time/Duration;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "ofDays(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lfjk;->a:Lj$/time/Duration;

    .line 13
    .line 14
    const-wide/16 v0, 0x7530

    .line 15
    .line 16
    sput-wide v0, Lfjk;->o:J

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(Landroid/content/pm/ShortcutManager;Landroid/content/Context;Leyv;Lfck;Llxu;Landroid/app/usage/UsageStatsManager;Lokh;Lj$/util/Optional;Lhdy;Lj$/util/Optional;Lj$/util/Optional;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "eventBuffer"

    .line 7
    .line 8
    invoke-static {p3, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "echoEventDao"

    .line 12
    .line 13
    invoke-static {p4, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "timeSource"

    .line 17
    .line 18
    invoke-static {p5, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "echoCoroutineScope"

    .line 22
    .line 23
    invoke-static {p7, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "screenshotSharingEnabled"

    .line 27
    .line 28
    invoke-static {p8, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "configReader"

    .line 32
    .line 33
    invoke-static {p9, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "pecanEventsReader"

    .line 37
    .line 38
    invoke-static {p10, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "sharesheetConfigReader"

    .line 42
    .line 43
    invoke-static {p11, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, Lfjk;->b:Landroid/content/pm/ShortcutManager;

    .line 50
    .line 51
    iput-object p2, p0, Lfjk;->c:Landroid/content/Context;

    .line 52
    .line 53
    iput-object p3, p0, Lfjk;->d:Leyv;

    .line 54
    .line 55
    iput-object p4, p0, Lfjk;->e:Lfck;

    .line 56
    .line 57
    iput-object p5, p0, Lfjk;->m:Llxu;

    .line 58
    .line 59
    iput-object p6, p0, Lfjk;->f:Landroid/app/usage/UsageStatsManager;

    .line 60
    .line 61
    iput-object p7, p0, Lfjk;->g:Lokh;

    .line 62
    .line 63
    iput-object p8, p0, Lfjk;->h:Lj$/util/Optional;

    .line 64
    .line 65
    iput-object p9, p0, Lfjk;->p:Lhdy;

    .line 66
    .line 67
    iput-object p10, p0, Lfjk;->i:Lj$/util/Optional;

    .line 68
    .line 69
    iput-object p11, p0, Lfjk;->j:Lj$/util/Optional;

    .line 70
    .line 71
    sget-object p1, Lodc;->a:Lodc;

    .line 72
    .line 73
    iput-object p1, p0, Lfjk;->q:Ljava/util/List;

    .line 74
    .line 75
    iput-object p1, p0, Lfjk;->k:Ljava/util/List;

    .line 76
    .line 77
    iput-object p1, p0, Lfjk;->t:Ljava/util/List;

    .line 78
    .line 79
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 80
    .line 81
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 82
    .line 83
    .line 84
    iput-object p1, p0, Lfjk;->u:Ljava/util/Map;

    .line 85
    .line 86
    sget-wide p1, Lfjk;->o:J

    .line 87
    .line 88
    iput-wide p1, p0, Lfjk;->l:J

    .line 89
    .line 90
    return-void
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
.end method

.method public static final i(Lewi;)Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lewi;->e:Landroid/content/pm/ShortcutInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/pm/ShortcutInfo;->getShortLabel()Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v1, p0, Lewi;->b:Ljava/lang/String;

    .line 12
    .line 13
    iget-object p0, p0, Lewi;->c:Ljava/lang/String;

    .line 14
    .line 15
    const-string v2, "chooser_target"

    .line 16
    .line 17
    filled-new-array {v0, v1, p0, v2}, [Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const/4 v0, 0x4

    .line 22
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const-string v0, "%s/%s/%s/%s"

    .line 27
    .line 28
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const-string v0, "format(...)"

    .line 33
    .line 34
    invoke-static {p0, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-object p0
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

.method private final j()V
    .locals 2

    .line 1
    sget-object v0, Lodc;->a:Lodc;

    .line 2
    .line 3
    iput-object v0, p0, Lfjk;->q:Ljava/util/List;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput-object v1, p0, Lfjk;->r:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v0, p0, Lfjk;->k:Ljava/util/List;

    .line 9
    .line 10
    iput-object v0, p0, Lfjk;->t:Ljava/util/List;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Lfjk;->s:Z

    .line 14
    .line 15
    iget-object p0, p0, Lfjk;->u:Ljava/util/Map;

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Map;->clear()V

    .line 18
    .line 19
    .line 20
    return-void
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method


# virtual methods
.method public final a()Llgq;
    .locals 10

    .line 1
    iget-object v0, p0, Lfjk;->p:Lhdy;

    .line 2
    .line 3
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lexb;

    .line 8
    .line 9
    iget-boolean v0, v0, Lexb;->r:Z

    .line 10
    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    iget-object v0, p0, Lfjk;->v:Landroid/content/IntentFilter;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Lfjk;->k:Ljava/util/List;

    .line 18
    .line 19
    invoke-static {p0}, Lhgz;->C(Ljava/util/Collection;)Llgq;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    iget-object v1, p0, Lfjk;->k:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    iget-object p0, p0, Lfjk;->b:Landroid/content/pm/ShortcutManager;

    .line 33
    .line 34
    invoke-virtual {p0, v0}, Landroid/content/pm/ShortcutManager;->getShareTargets(Landroid/content/IntentFilter;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    const-string v0, "getShareTargets(...)"

    .line 39
    .line 40
    invoke-static {p0, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    new-instance v0, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_1

    .line 57
    .line 58
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Landroid/content/pm/ShortcutManager$ShareShortcutInfo;

    .line 63
    .line 64
    new-instance v9, Lewi;

    .line 65
    .line 66
    sget-object v3, Levx;->c:Levx;

    .line 67
    .line 68
    invoke-virtual {v1}, Landroid/content/pm/ShortcutManager$ShareShortcutInfo;->getTargetComponent()Landroid/content/ComponentName;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v2}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    const-string v2, "getPackageName(...)"

    .line 77
    .line 78
    invoke-static {v4, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1}, Landroid/content/pm/ShortcutManager$ShareShortcutInfo;->getTargetComponent()Landroid/content/ComponentName;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v2}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    const-string v2, "getClassName(...)"

    .line 90
    .line 91
    invoke-static {v5, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-static {}, Landroid/os/Process;->myUserHandle()Landroid/os/UserHandle;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-virtual {v2}, Landroid/os/UserHandle;->getIdentifier()I

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    invoke-virtual {v1}, Landroid/content/pm/ShortcutManager$ShareShortcutInfo;->getShortcutInfo()Landroid/content/pm/ShortcutInfo;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    const/4 v8, 0x0

    .line 107
    move-object v2, v9

    .line 108
    invoke-direct/range {v2 .. v8}, Lewi;-><init>(Levx;Ljava/lang/String;Ljava/lang/String;ILandroid/content/pm/ShortcutInfo;F)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v0, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_1
    invoke-static {v0}, Lhgz;->C(Ljava/util/Collection;)Llgq;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    return-object p0

    .line 120
    :cond_2
    iget-object v0, p0, Lfjk;->k:Ljava/util/List;

    .line 121
    .line 122
    invoke-static {v0}, Lhgz;->C(Ljava/util/Collection;)Llgq;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    sget-object v1, Lodc;->a:Lodc;

    .line 127
    .line 128
    iput-object v1, p0, Lfjk;->k:Ljava/util/List;

    .line 129
    .line 130
    return-object v0

    .line 131
    :cond_3
    iget-object p0, p0, Lfjk;->k:Ljava/util/List;

    .line 132
    .line 133
    invoke-static {p0}, Lhgz;->C(Ljava/util/Collection;)Llgq;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    return-object p0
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
.end method

.method public final b()Llgq;
    .locals 0

    .line 1
    iget-object p0, p0, Lfjk;->q:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {p0}, Lhgz;->C(Ljava/util/Collection;)Llgq;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final c()Llgy;
    .locals 1

    .line 1
    iget-object p0, p0, Lfjk;->u:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p0}, Llgy;->h(Ljava/util/Map;)Llgy;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "copyOf(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final d()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lfjk;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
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

.method public final e(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 7

    .line 1
    const-string v0, "uiSurface"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "share"

    .line 7
    .line 8
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_5

    .line 13
    .line 14
    if-nez p2, :cond_0

    .line 15
    .line 16
    goto/16 :goto_3

    .line 17
    .line 18
    :cond_0
    sget-object p1, Lfjk;->n:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {p2, p1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Landroid/content/IntentFilter;

    .line 25
    .line 26
    iput-object p1, p0, Lfjk;->v:Landroid/content/IntentFilter;

    .line 27
    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    invoke-direct {p0}, Lfjk;->j()V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    invoke-virtual {p1}, Landroid/content/IntentFilter;->countDataTypes()I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    const/4 v0, 0x0

    .line 39
    const/4 v1, 0x0

    .line 40
    if-lez p2, :cond_2

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/content/IntentFilter;->getDataType(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    move-object p2, v1

    .line 48
    :goto_0
    iput-object p2, p0, Lfjk;->r:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/content/IntentFilter;->countDataPaths()I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-nez p2, :cond_3

    .line 55
    .line 56
    sget-object p2, Lodc;->a:Lodc;

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_3
    invoke-virtual {p1, v0}, Landroid/content/IntentFilter;->getDataScheme(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p1, v0}, Landroid/content/IntentFilter;->getDataAuthority(I)Landroid/content/IntentFilter$AuthorityEntry;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v2}, Landroid/content/IntentFilter$AuthorityEntry;->getHost()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    new-instance v3, Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, Landroid/content/IntentFilter;->countDataPaths()I

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    :goto_1
    if-ge v0, v4, :cond_4

    .line 81
    .line 82
    new-instance v5, Landroid/net/Uri$Builder;

    .line 83
    .line 84
    invoke-direct {v5}, Landroid/net/Uri$Builder;-><init>()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v5, p2}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    invoke-virtual {v5, v2}, Landroid/net/Uri$Builder;->encodedAuthority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    invoke-virtual {p1, v0}, Landroid/content/IntentFilter;->getDataPath(I)Landroid/os/PatternMatcher;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    invoke-virtual {v6}, Landroid/os/PatternMatcher;->getPath()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    invoke-virtual {v5, v6}, Landroid/net/Uri$Builder;->path(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    invoke-virtual {v5}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    const-string v6, "build(...)"

    .line 112
    .line 113
    invoke-static {v5, v6}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    add-int/lit8 v0, v0, 0x1

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_4
    move-object p2, v3

    .line 123
    :goto_2
    iput-object p2, p0, Lfjk;->q:Ljava/util/List;

    .line 124
    .line 125
    iget-object p2, p0, Lfjk;->g:Lokh;

    .line 126
    .line 127
    new-instance v0, Lfji;

    .line 128
    .line 129
    invoke-direct {v0, p0, p1, v1}, Lfji;-><init>(Lfjk;Landroid/content/IntentFilter;Loei;)V

    .line 130
    .line 131
    .line 132
    const/4 p0, 0x3

    .line 133
    invoke-static {p2, v1, v1, v0, p0}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 134
    .line 135
    .line 136
    sget-object p0, Lfli;->a:Llph;

    .line 137
    .line 138
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    check-cast p0, Llpe;

    .line 143
    .line 144
    const-string p1, "SharesheetManagerImpl#onCreatePredictionSession finished."

    .line 145
    .line 146
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    return-void

    .line 150
    :cond_5
    :goto_3
    invoke-direct {p0}, Lfjk;->j()V

    .line 151
    .line 152
    .line 153
    return-void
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

.method public final f()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lfjk;->j()V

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
.end method

.method public final g(Ljava/lang/String;Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "launchLocation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "direct_share"

    .line 7
    .line 8
    invoke-static {v0, p1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-static {p2}, Lobr;->au(Ljava/util/Collection;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lfjk;->t:Ljava/util/List;

    .line 19
    .line 20
    :cond_0
    return-void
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

.method public final h(Ljava/lang/String;Lewk;)V
    .locals 8

    .line 1
    const-string v0, "uiSurface"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "share"

    .line 7
    .line 8
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    goto/16 :goto_2

    .line 15
    .line 16
    :cond_0
    iget-object p1, p2, Lewk;->d:Ljava/lang/String;

    .line 17
    .line 18
    const-string v0, "direct_share"

    .line 19
    .line 20
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    new-instance p1, Locb;

    .line 27
    .line 28
    sget-object v0, Lewz;->b:Lewz;

    .line 29
    .line 30
    sget-object v1, Lodc;->a:Lodc;

    .line 31
    .line 32
    invoke-direct {p1, v0, v1}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    new-instance p1, Locb;

    .line 37
    .line 38
    sget-object v0, Lewz;->c:Lewz;

    .line 39
    .line 40
    iget-object v1, p0, Lfjk;->t:Ljava/util/List;

    .line 41
    .line 42
    invoke-direct {p1, v0, v1}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :goto_0
    iget-object v0, p1, Locb;->a:Ljava/lang/Object;

    .line 46
    .line 47
    move-object v6, v0

    .line 48
    check-cast v6, Lewz;

    .line 49
    .line 50
    iget-object p1, p1, Locb;->b:Ljava/lang/Object;

    .line 51
    .line 52
    move-object v5, p1

    .line 53
    check-cast v5, Ljava/util/List;

    .line 54
    .line 55
    sget-object p1, Lewz;->b:Lewz;

    .line 56
    .line 57
    if-ne v6, p1, :cond_2

    .line 58
    .line 59
    const/4 p1, 0x1

    .line 60
    iput-boolean p1, p0, Lfjk;->s:Z

    .line 61
    .line 62
    :cond_2
    iget-object v2, p2, Lewk;->c:Lewi;

    .line 63
    .line 64
    new-instance p1, Lewq;

    .line 65
    .line 66
    iget-object v3, p0, Lfjk;->r:Ljava/lang/String;

    .line 67
    .line 68
    iget-object v0, p0, Lfjk;->h:Lj$/util/Optional;

    .line 69
    .line 70
    const/4 v1, 0x0

    .line 71
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-static {v0, v1}, Logy;->d(Lj$/util/Optional;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Ljava/lang/Boolean;

    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_3

    .line 86
    .line 87
    iget-object v0, p0, Lfjk;->q:Ljava/util/List;

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_3
    sget-object v0, Lodc;->a:Lodc;

    .line 91
    .line 92
    :goto_1
    move-object v4, v0

    .line 93
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    const-string v0, "instant(...)"

    .line 98
    .line 99
    invoke-static {v7, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    move-object v1, p1

    .line 103
    invoke-direct/range {v1 .. v7}, Lewq;-><init>(Lewi;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lewz;Lj$/time/Instant;)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Lfjk;->d:Leyv;

    .line 107
    .line 108
    invoke-interface {v0, p1}, Leyv;->e(Lewl;)V

    .line 109
    .line 110
    .line 111
    iget-object v0, p0, Lfjk;->p:Lhdy;

    .line 112
    .line 113
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Lexb;

    .line 118
    .line 119
    iget-boolean v0, v0, Lexb;->p:Z

    .line 120
    .line 121
    if-eqz v0, :cond_4

    .line 122
    .line 123
    iget-boolean v0, p0, Lfjk;->s:Z

    .line 124
    .line 125
    if-nez v0, :cond_4

    .line 126
    .line 127
    iget-object v0, p2, Lewk;->c:Lewi;

    .line 128
    .line 129
    iget-object v0, v0, Lewi;->b:Ljava/lang/String;

    .line 130
    .line 131
    sget-object v1, Lewd;->w:Ljava/util/Set;

    .line 132
    .line 133
    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_4

    .line 138
    .line 139
    iget-object v0, p0, Lfjk;->g:Lokh;

    .line 140
    .line 141
    new-instance v1, Lfjj;

    .line 142
    .line 143
    const/4 v2, 0x0

    .line 144
    invoke-direct {v1, p0, p1, p2, v2}, Lfjj;-><init>(Lfjk;Lewq;Lewk;Loei;)V

    .line 145
    .line 146
    .line 147
    const/4 p0, 0x3

    .line 148
    invoke-static {v0, v2, v2, v1, p0}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 149
    .line 150
    .line 151
    :cond_4
    :goto_2
    return-void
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
