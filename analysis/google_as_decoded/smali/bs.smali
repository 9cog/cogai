.class final Lbs;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Laat;
.implements Lajg;
.implements Lack;


# instance fields
.field public a:Laaz;

.field public b:Lcsx;

.field private final c:Lac;

.field private final d:Ljava/lang/Runnable;

.field private e:Lacg;

.field private final f:Lbdx;


# direct methods
.method public constructor <init>(Lac;Lbdx;Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lbs;->a:Laaz;

    .line 6
    .line 7
    iput-object v0, p0, Lbs;->b:Lcsx;

    .line 8
    .line 9
    iput-object p1, p0, Lbs;->c:Lac;

    .line 10
    .line 11
    iput-object p2, p0, Lbs;->f:Lbdx;

    .line 12
    .line 13
    iput-object p3, p0, Lbs;->d:Ljava/lang/Runnable;

    .line 14
    .line 15
    return-void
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
.method public final J()Laaz;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lbs;->b()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lbs;->a:Laaz;

    .line 5
    .line 6
    return-object p0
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

.method public final K()Lacg;
    .locals 4

    .line 1
    iget-object v0, p0, Lbs;->c:Lac;

    .line 2
    .line 3
    invoke-virtual {v0}, Lac;->K()Lacg;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v0, v0, Lac;->aa:Lacg;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iput-object v1, p0, Lbs;->e:Lacg;

    .line 16
    .line 17
    return-object v1

    .line 18
    :cond_0
    iget-object v0, p0, Lbs;->e:Lacg;

    .line 19
    .line 20
    if-nez v0, :cond_3

    .line 21
    .line 22
    iget-object v0, p0, Lbs;->c:Lac;

    .line 23
    .line 24
    invoke-virtual {v0}, Lac;->v()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :goto_0
    instance-of v1, v0, Landroid/content/ContextWrapper;

    .line 33
    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    instance-of v1, v0, Landroid/app/Application;

    .line 37
    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    check-cast v0, Landroid/app/Application;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    check-cast v0, Landroid/content/ContextWrapper;

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const/4 v0, 0x0

    .line 51
    :goto_1
    iget-object v1, p0, Lbs;->c:Lac;

    .line 52
    .line 53
    new-instance v2, Laca;

    .line 54
    .line 55
    iget-object v3, v1, Lac;->l:Landroid/os/Bundle;

    .line 56
    .line 57
    invoke-direct {v2, v0, v1, v3}, Laca;-><init>(Landroid/app/Application;Lajg;Landroid/os/Bundle;)V

    .line 58
    .line 59
    .line 60
    iput-object v2, p0, Lbs;->e:Lacg;

    .line 61
    .line 62
    :cond_3
    iget-object p0, p0, Lbs;->e:Lacg;

    .line 63
    .line 64
    return-object p0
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
.end method

.method public final L()Laco;
    .locals 3

    .line 1
    iget-object v0, p0, Lbs;->c:Lac;

    .line 2
    .line 3
    invoke-virtual {v0}, Lac;->v()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    instance-of v1, v0, Landroid/content/ContextWrapper;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    instance-of v1, v0, Landroid/app/Application;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    check-cast v0, Landroid/app/Application;

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    check-cast v0, Landroid/content/ContextWrapper;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    :goto_1
    new-instance v1, Lacp;

    .line 31
    .line 32
    invoke-direct {v1}, Lacp;-><init>()V

    .line 33
    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    sget-object v2, Lacf;->b:Lacn;

    .line 38
    .line 39
    invoke-virtual {v1, v2, v0}, Lacp;->b(Lacn;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget-object v0, p0, Lbs;->c:Lac;

    .line 43
    .line 44
    sget-object v2, Labw;->a:Lacn;

    .line 45
    .line 46
    invoke-virtual {v1, v2, v0}, Lacp;->b(Lacn;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    sget-object v0, Labw;->b:Lacn;

    .line 50
    .line 51
    invoke-virtual {v1, v0, p0}, Lacp;->b(Lacn;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object p0, p0, Lbs;->c:Lac;

    .line 55
    .line 56
    iget-object p0, p0, Lac;->l:Landroid/os/Bundle;

    .line 57
    .line 58
    if-eqz p0, :cond_3

    .line 59
    .line 60
    sget-object v0, Labw;->c:Lacn;

    .line 61
    .line 62
    invoke-virtual {v1, v0, p0}, Lacp;->b(Lacn;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    :cond_3
    return-object v1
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
.end method

.method final a(Laax;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lbs;->a:Laaz;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Laaz;->b(Laax;)V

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

.method public final au()Lchy;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lbs;->b()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lbs;->b:Lcsx;

    .line 5
    .line 6
    iget-object p0, p0, Lcsx;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lchy;

    .line 9
    .line 10
    return-object p0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final av()Lbdx;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lbs;->b()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lbs;->f:Lbdx;

    .line 5
    .line 6
    return-object p0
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

.method final b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lbs;->a:Laaz;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Laaz;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Laaz;-><init>(Labc;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lbs;->a:Laaz;

    .line 11
    .line 12
    invoke-static {p0}, Lwp;->y(Lajg;)Lcsx;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lbs;->b:Lcsx;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcsx;->b()V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lbs;->d:Ljava/lang/Runnable;

    .line 22
    .line 23
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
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
