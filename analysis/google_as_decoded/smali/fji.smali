.class final Lfji;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field final synthetic a:Lfjk;

.field final synthetic b:Landroid/content/IntentFilter;


# direct methods
.method public constructor <init>(Lfjk;Landroid/content/IntentFilter;Loei;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lfji;->a:Lfjk;

    .line 2
    .line 3
    iput-object p2, p0, Lfji;->b:Landroid/content/IntentFilter;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lofb;-><init>(ILoei;)V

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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lokh;

    .line 2
    .line 3
    check-cast p2, Loei;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p1, Locn;->a:Locn;

    .line 10
    .line 11
    check-cast p0, Lfji;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lfji;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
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

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lfji;->a:Lfjk;

    .line 5
    .line 6
    iget-object v0, p1, Lfjk;->b:Landroid/content/pm/ShortcutManager;

    .line 7
    .line 8
    iget-object v1, p0, Lfji;->b:Landroid/content/IntentFilter;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/pm/ShortcutManager;->getShareTargets(Landroid/content/IntentFilter;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "getShareTargets(...)"

    .line 15
    .line 16
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Landroid/content/pm/ShortcutManager$ShareShortcutInfo;

    .line 39
    .line 40
    new-instance v10, Lewi;

    .line 41
    .line 42
    sget-object v4, Levx;->c:Levx;

    .line 43
    .line 44
    invoke-virtual {v2}, Landroid/content/pm/ShortcutManager$ShareShortcutInfo;->getTargetComponent()Landroid/content/ComponentName;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v3}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    const-string v3, "getPackageName(...)"

    .line 53
    .line 54
    invoke-static {v5, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2}, Landroid/content/pm/ShortcutManager$ShareShortcutInfo;->getTargetComponent()Landroid/content/ComponentName;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v3}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    const-string v3, "getClassName(...)"

    .line 66
    .line 67
    invoke-static {v6, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-static {}, Landroid/os/Process;->myUserHandle()Landroid/os/UserHandle;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-virtual {v3}, Landroid/os/UserHandle;->getIdentifier()I

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    invoke-virtual {v2}, Landroid/content/pm/ShortcutManager$ShareShortcutInfo;->getShortcutInfo()Landroid/content/pm/ShortcutInfo;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    const/4 v9, 0x0

    .line 83
    move-object v3, v10

    .line 84
    invoke-direct/range {v3 .. v9}, Lewi;-><init>(Levx;Ljava/lang/String;Ljava/lang/String;ILandroid/content/pm/ShortcutInfo;F)V

    .line 85
    .line 86
    .line 87
    invoke-interface {v1, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_0
    iput-object v1, p1, Lfjk;->k:Ljava/util/List;

    .line 92
    .line 93
    sget-object p1, Lfli;->a:Llph;

    .line 94
    .line 95
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    check-cast p1, Llpe;

    .line 100
    .line 101
    iget-object v0, p0, Lfji;->a:Lfjk;

    .line 102
    .line 103
    iget-object v0, v0, Lfjk;->k:Ljava/util/List;

    .line 104
    .line 105
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    const-string v1, " shortcutManager#getShareTargets finished with %s shortcuts."

    .line 110
    .line 111
    invoke-interface {p1, v1, v0}, Llpe;->t(Ljava/lang/String;I)V

    .line 112
    .line 113
    .line 114
    iget-object p1, p0, Lfji;->a:Lfjk;

    .line 115
    .line 116
    iget-object p1, p1, Lfjk;->j:Lj$/util/Optional;

    .line 117
    .line 118
    invoke-virtual {p1}, Lj$/util/Optional;->isPresent()Z

    .line 119
    .line 120
    .line 121
    iget-object p1, p0, Lfji;->a:Lfjk;

    .line 122
    .line 123
    iget-object p1, p1, Lfjk;->j:Lj$/util/Optional;

    .line 124
    .line 125
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-interface {p1}, Lhdy;->f()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    check-cast p1, Lggi;

    .line 134
    .line 135
    iget-boolean p1, p1, Lggi;->d:Z

    .line 136
    .line 137
    if-eqz p1, :cond_1

    .line 138
    .line 139
    iget-object p0, p0, Lfji;->a:Lfjk;

    .line 140
    .line 141
    iget-object p0, p0, Lfjk;->i:Lj$/util/Optional;

    .line 142
    .line 143
    invoke-virtual {p0}, Lj$/util/Optional;->isPresent()Z

    .line 144
    .line 145
    .line 146
    :cond_1
    sget-object p0, Locn;->a:Locn;

    .line 147
    .line 148
    return-object p0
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

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 1

    .line 1
    new-instance p1, Lfji;

    .line 2
    .line 3
    iget-object v0, p0, Lfji;->a:Lfjk;

    .line 4
    .line 5
    iget-object p0, p0, Lfji;->b:Landroid/content/IntentFilter;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lfji;-><init>(Lfjk;Landroid/content/IntentFilter;Loei;)V

    .line 8
    .line 9
    .line 10
    return-object p1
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
